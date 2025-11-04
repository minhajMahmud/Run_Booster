package components.MainGame;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.JLabel;
public class Intro implements Drawable {
    private static BufferedImage image = ResizeImage.getResizedImage("/intro.png",140);
    public JLabel introLabel = new JLabel();
    public Intro() {
        introLabel.setBounds((WINDOW_WIDTH - image.getWidth()) / 2,
                (WINDOW_HEIGHT - image.getHeight()) / 2 - 50,
                image.getWidth(), image.getHeight());
    }
     public void draw(Graphics g) {
        g.drawImage(image, (WINDOW_WIDTH - image.getWidth()) / 2, (WINDOW_HEIGHT - image.getHeight()) / 2 - 50, null);
    }
    public void update() {
    }
    public void reset() {
    }
}
