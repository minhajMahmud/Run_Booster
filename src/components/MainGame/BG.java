package components.MainGame;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class BG implements Drawable {
    private BufferedImage backgroundImage;
    private int backgroundX1, backgroundX2;

    public BG() {
        backgroundInit();
    }

    private void backgroundInit() {
        backgroundImage = new Resource().getResourceImage("/intro.png");
        backgroundX1 = 0;
        backgroundX2 = backgroundImage.getWidth();
    }

    @Override
    public void update() {
        int backgroundSpeed = Math.max(1, GameSystem.Speed / 5);
        backgroundX1 -= backgroundSpeed;
        backgroundX2 -= backgroundSpeed;
        if (backgroundX1 + backgroundImage.getWidth() <= 0) {
            backgroundX1 = backgroundX2 + backgroundImage.getWidth();
        }
        if (backgroundX2 + backgroundImage.getWidth() <= 0) {
            backgroundX2 = backgroundX1 + backgroundImage.getWidth();
        }
    }
    @Override
    public void draw(Graphics g) {
        g.drawImage(backgroundImage, backgroundX1, 0, null);
        g.drawImage(backgroundImage, backgroundX2, 0, null);
    }

    public void reset() {
        backgroundInit();
    }
}
