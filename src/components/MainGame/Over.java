
package components.MainGame;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
public class Over implements Drawable {
    public Over() {
    }
    @Override
    public void draw(Graphics g) {
     g.setFont(new Font("Times New Roman", Font.BOLD, 50));
     g.setColor(Color.ORANGE);
     g.drawString("Game Over", (WINDOW_WIDTH - g.getFontMetrics().stringWidth("Game Over")) / 2,
    (WINDOW_HEIGHT / 2) - 70);
  g.setFont(new Font("Arial", Font.PLAIN, 30));
   g.setColor(Color.BLUE);
     g.drawString( "",(WINDOW_WIDTH - g.getFontMetrics().stringWidth("")) / 2,  (WINDOW_HEIGHT / 2) - 30);
    }
    public void update() {      
    }
    public void reset() {
    }
}
