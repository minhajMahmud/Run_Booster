package components.MainGame;
import static components.MainGame.GameInitial.GROUND_Y;

import java.awt.Color;
import java.awt.image.BufferedImage;
public class BarrierImage {
    private final ComponentImage OBSTACLE_IMAGE;
    private int spaceBehind;

    public Coordinates coordinates;

    public BarrierImage(BufferedImage OBSTACLE_IMAGE) {
this.OBSTACLE_IMAGE = new ComponentImage(OBSTACLE_IMAGE, 0, GROUND_Y - OBSTACLE_IMAGE.getHeight(), Color.red);
        this.spaceBehind = 0;
        coordinates = new Coordinates(this.OBSTACLE_IMAGE.x,this.OBSTACLE_IMAGE.y, OBSTACLE_IMAGE.getWidth(),
         OBSTACLE_IMAGE.getHeight());
    }

    public BarrierImage(BufferedImage OBSTACLE_IMAGE, int spaceBehind) {
        this.OBSTACLE_IMAGE = new ComponentImage(OBSTACLE_IMAGE, 0, GROUND_Y - OBSTACLE_IMAGE.getHeight(), Color.red);
        this.spaceBehind = spaceBehind;

        coordinates = new Coordinates(this.OBSTACLE_IMAGE.x,
                this.OBSTACLE_IMAGE.y,
                OBSTACLE_IMAGE.getWidth(),
                OBSTACLE_IMAGE.getHeight());
    }

    public BarrierImage(BufferedImage OBSTACLE_IMAGE, int x, int spaceBehind) {
        this.OBSTACLE_IMAGE = new ComponentImage(OBSTACLE_IMAGE, x, GROUND_Y - OBSTACLE_IMAGE.getHeight(), Color.red);
        this.spaceBehind = spaceBehind;

        coordinates = new Coordinates(this.OBSTACLE_IMAGE.x,
                this.OBSTACLE_IMAGE.y,
                OBSTACLE_IMAGE.getWidth(),
                OBSTACLE_IMAGE.getHeight());
    }
    public void setSpaceBehind(int spaceBehind) {
        this.spaceBehind = spaceBehind;
    }
    public void setX(int x) {
        this.OBSTACLE_IMAGE.x = x;
        coordinates.x = x;
    }
    public int getX() {
        return OBSTACLE_IMAGE.x;
    }
    public int getY() {
        return OBSTACLE_IMAGE.y;
    }

    public Color getDebugColor() {
        return OBSTACLE_IMAGE.debugColor;
    }
    public BufferedImage getOBSTACLE_IMAGE() {
        return OBSTACLE_IMAGE.image;
    }

    public int getSpaceBehind() {
        return spaceBehind;
    }
}
