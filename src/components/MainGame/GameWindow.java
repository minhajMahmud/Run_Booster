package components.MainGame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.Timer;
public class GameWindow implements GameInitial {
    private static final long FRAME_TIME = (long) (1000.0 / game_fps);
    public GameWindow() {
        JFrame Game = new JFrame(WINDOW_TITLE); 
    Game.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    Game.setResizable(WINDOW_RESIZABLE);
    GameSystem gamePanel = new GameSystem(); 
     Game.add(gamePanel);
      Game.addKeyListener(gamePanel); 
      Game.setFocusable(true);
      gamePanel.setFocusable(true);
    Game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        ImageIcon icon = new ImageIcon("lib/IconeGame.png");
        Game.setIconImage(icon.getImage());
    Game.setLocationRelativeTo(null); 
        Game.setVisible(true);
        gamePanel.requestFocusInWindow();
        Game.setAlwaysOnTop(WINDOW_ALWAYS_ON_TOP);
        startGameLoop(gamePanel);
    }
    private void startGameLoop(GameSystem gamePanel) {
        Timer timer = new Timer((int) FRAME_TIME, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.validate();
                gamePanel.repaint();
            }
        });
        timer.start();
    }
}
