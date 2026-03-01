package components.MainGame;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
public class Paused implements Drawable {
    public Paused() {
    }
    @Override
    public void draw(Graphics g) {
    g.setColor(new Color(0, 0, 0, 130));
    g.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);

    g.setFont(new Font("Arial", Font.BOLD, 42));
    g.setColor(Color.WHITE);
    String title = "PAUSED";
    g.drawString(title, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(title)) / 2, WINDOW_HEIGHT / 2 - 20);

    g.setFont(new Font("Arial", Font.PLAIN, 18));
    String action = "Press P or ESC to resume";
    g.drawString(action, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(action)) / 2, WINDOW_HEIGHT / 2 + 16);
    }
    @Override
    public void update() {
    }

    @Override
    public void reset() {
    }
}
