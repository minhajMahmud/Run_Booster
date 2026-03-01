package components.MainGame;
import java.awt.Color;
import java.awt.Font;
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
          g.setFont(new Font("Arial", Font.BOLD, 20));
          g.setColor(new Color(20, 20, 20, 220));
          String start = "Press UP, SPACE or ENTER to Start";
          g.drawString(start, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(start)) / 2, WINDOW_HEIGHT - 42);
    }
    public void update() {
    }
    public void reset() {
    }
}
