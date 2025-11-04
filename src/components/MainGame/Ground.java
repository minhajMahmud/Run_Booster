package components.MainGame;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
public class Ground implements Drawable {
    private static final BufferedImage GROUND_IMAGE = new Resource().getResourceImage("/Ground.png");
    private static ArrayList<ComponentImage> groundImages;
    private static final ComponentImage FIRST_GROUND = new ComponentImage(GROUND_IMAGE, 0, Color.green);
    private static final ComponentImage SECOND_GROUND = new ComponentImage(GROUND_IMAGE, GROUND_IMAGE.getWidth(),Color.blue);
    public Ground() {
        groundInit();
    }
    private void groundInit() {
        groundImages = new ArrayList<>();

        groundImages.add(FIRST_GROUND);
        groundImages.add(SECOND_GROUND);
    }
    public void update() {
        FIRST_GROUND.x -= GameSystem.Speed;
        SECOND_GROUND.x -= GameSystem.Speed;

        if (FIRST_GROUND.x <= -FIRST_GROUND.image.getWidth()) {
            FIRST_GROUND.x = SECOND_GROUND.image.getWidth() + SECOND_GROUND.x;
        }
        if (SECOND_GROUND.x <= -SECOND_GROUND.image.getWidth()) {
            SECOND_GROUND.x = FIRST_GROUND.image.getWidth() + FIRST_GROUND.x;
        }
    }
    public void draw(Graphics g) {
        for (ComponentImage ground : groundImages) {
            if (GameSystem.debug) {
                g.setColor(ground.debugColor);
                g.drawLine(ground.x, GROUND_Y, ground.image.getWidth() + ground.x, GROUND_Y);
            }
            g.drawImage(ground.image, ground.x, GROUND_Y + ground_y_image_offset, null);
        }
    }
    @Override
    public void reset() {
        groundInit();
    }
}
