package components.MainGame;

import static components.MainGame.GameSystem.debug;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
public class Mario implements Drawable {
    private static final int MARIO_BORDER_SIZE = 1;
    private static final float X = MARIO_START_X;
    public static boolean isMario = false;
    public static boolean marioLoaded = false;
    private static MarioStates marioState = MarioStates.IDLE;
    private final static BufferedImage JUMP = ResizeImage.getResizedImage("/jump.png", 50);
    private static BufferedImage idleImage = JUMP;
    private static BufferedImage jumpImage = JUMP;
    private static BufferedImage fallImage = JUMP;
    private static BufferedImage dieImage;
    private static Animation runAnimation = new Animation(del);
      public static ArrayList<Coordinates> constructedCoordinates = new ArrayList<>();
    private static final Coordinates collisionLeft = new Coordinates(0, 15, 11 - MARIO_BORDER_SIZE,
            21 - MARIO_BORDER_SIZE);
    private static final Coordinates collisionMiddle = new Coordinates(10, 0, 22 - MARIO_BORDER_SIZE,
            45 - MARIO_BORDER_SIZE);
    private static final Coordinates collisionRight = new Coordinates(31, 0, 10 - MARIO_BORDER_SIZE,
            21 - MARIO_BORDER_SIZE);
    private static float y = GROUND_Y - idleImage.getHeight();
    private static float speedY;

    private static float TEMP_y;

    public boolean jumpRequested;
    public Mario() {
        for (int i = 0; i <= MARIO_FRAME; i++) {
            runAnimation.addFrame(ResizeImage.getResizedImage("/marioFrame/frame_" + i + ".png", 50));
        }
           constructedCoordinates.add(
                new Coordinates((int) X, (int) y + collisionLeft.y, collisionLeft.width, collisionLeft.height));
        constructedCoordinates.add(
                new Coordinates((int) X + collisionMiddle.x, (int) y, collisionMiddle.width, collisionMiddle.height));
        constructedCoordinates.add(
                new Coordinates((int) X + collisionRight.x, (int) y, collisionRight.width, collisionRight.height));
    }
    public void run() {
        marioState = MarioStates.RUNNING;
    }
    public void jump() {
        if (marioState == MarioStates.RUNNING) {
            marioState = MarioStates.JUMPING;

            speedY = -MARIO_JUMP_STRENGTH;
            y += speedY;
        } else if (isInAir()) {
            jumpRequested = true;
        }
    }

    public void fall() {
        if (isInAir()) {
            speedY = MARIO_FALL_STRENGTH;
            y += speedY;
        }
    }
    public void die() {
        marioState = MarioStates.DIE;
        if (marioState == MarioStates.DIE  ) {
        }
    }
    public boolean isInAir() {
        return marioState == MarioStates.JUMPING || marioState == MarioStates.FALL;
    }
    @Override
    public void draw(Graphics g) {
        if (debug) {
            for (Coordinates coordinates : constructedCoordinates) {
                g.setColor(Color.BLACK);
                g.drawRect(coordinates.x, coordinates.y, coordinates.width, coordinates.height);
            }
        }
        switch (marioState) {
            case IDLE:
                g.drawImage(idleImage, (int) X, (int) y, null);
                break;
            case JUMPING:
                g.drawImage(jumpImage, (int) X, (int) y, null);
                break;
            case FALL:
                g.drawImage(fallImage, (int) X, (int) y, null);
                break;
            case RUNNING:
                runAnimation.update();
                g.drawImage(runAnimation.getFrame(), (int) X, (int) y, null);
                break;
            case DIE:
                g.drawImage(dieImage, (int) X, (int) y, null);
                break;
            default:
                break;
        }
    }
    public void update() {
        if ((TEMP_y + speedY) >= GROUND_Y - idleImage.getHeight()) {
            speedY = 0;
            y = GROUND_Y - idleImage.getHeight();
            run();
            if (jumpRequested) {
                jump();
                jumpRequested = false;
            }
        } else if (isInAir()) {
            speedY += game_gravity;
            y += speedY;
            TEMP_y = y;

            if (speedY > 0)
                marioState = MarioStates.FALL;
        }
        if (constructedCoordinates.size() > 1) {
            constructedCoordinates.get(0).x = (int) X;
            constructedCoordinates.get(0).y = (int) y + collisionLeft.y;

            constructedCoordinates.get(1).x = (int) X + collisionMiddle.x;
            constructedCoordinates.get(1).y = (int) y;

            constructedCoordinates.get(2).x = (int) X + collisionRight.x;
            constructedCoordinates.get(2).y = (int) y;
        } else {
            constructedCoordinates.get(0).x = (int) X;
            constructedCoordinates.get(0).y = (int) y;
        }
    }
    public void reset() {
        y = GROUND_Y - idleImage.getHeight();
        run();
    }
}