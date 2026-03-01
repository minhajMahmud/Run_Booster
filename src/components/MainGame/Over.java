
package components.MainGame;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
public class Over implements Drawable {
  private static final int BUTTON_WIDTH = 140;
  private static final int BUTTON_HEIGHT = 42;
  private static final int BUTTON_GAP = 20;

  private final Rectangle restartButtonBounds = new Rectangle();
  private final Rectangle quitButtonBounds = new Rectangle();

    public Over() {
    }

  public boolean isRestartButtonClicked(int x, int y) {
    return restartButtonBounds.contains(x, y);
  }

  public boolean isQuitButtonClicked(int x, int y) {
    return quitButtonBounds.contains(x, y);
  }

    @Override
    public void draw(Graphics g) {
         g.setFont(new Font("Times New Roman", Font.BOLD, 50));
         g.setColor(Color.ORANGE);
         String title = "Game Over";
         g.drawString(title, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(title)) / 2,
        (WINDOW_HEIGHT / 2) - 70);

         g.setFont(new Font("Arial", Font.BOLD, 22));
         g.setColor(new Color(32, 48, 140));
         String scoreText = "Score: " + Score.score;
         g.drawString(scoreText, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(scoreText)) / 2,
           (WINDOW_HEIGHT / 2) - 30);

         g.setFont(new Font("Arial", Font.PLAIN, 18));
         g.setColor(Color.DARK_GRAY);
         String restartText = "Press R / UP / SPACE / ENTER or click a button";
         g.drawString(restartText, (WINDOW_WIDTH - g.getFontMetrics().stringWidth(restartText)) / 2,
           (WINDOW_HEIGHT / 2) + 5);

         int totalWidth = BUTTON_WIDTH * 2 + BUTTON_GAP;
         int startX = (WINDOW_WIDTH - totalWidth) / 2;
         int buttonY = (WINDOW_HEIGHT / 2) + 26;

         restartButtonBounds.setBounds(startX, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);
         quitButtonBounds.setBounds(startX + BUTTON_WIDTH + BUTTON_GAP, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);

         Graphics2D g2 = (Graphics2D) g;
         g2.setColor(new Color(36, 171, 87));
         g2.fillRoundRect(restartButtonBounds.x, restartButtonBounds.y, restartButtonBounds.width, restartButtonBounds.height, 12, 12);
         g2.setColor(new Color(180, 40, 40));
         g2.fillRoundRect(quitButtonBounds.x, quitButtonBounds.y, quitButtonBounds.width, quitButtonBounds.height, 12, 12);

         g2.setColor(Color.WHITE);
         g2.setFont(new Font("Arial", Font.BOLD, 18));
         String restartLabel = "Restart";
         g2.drawString(restartLabel,
           restartButtonBounds.x + (restartButtonBounds.width - g2.getFontMetrics().stringWidth(restartLabel)) / 2,
           restartButtonBounds.y + 27);

         String quitLabel = "Quit";
         g2.drawString(quitLabel,
           quitButtonBounds.x + (quitButtonBounds.width - g2.getFontMetrics().stringWidth(quitLabel)) / 2,
           quitButtonBounds.y + 27);
    }

    @Override
    public void update() {      
    }

    @Override
    public void reset() {
    }
}
