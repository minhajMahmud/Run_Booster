package components.MainGame;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JPanel;
public class GameSystem extends JPanel implements Runnable, KeyListener, GameInitial {
    private Thread mainThread = new Thread(this);
    public static boolean debug = false;
    public static int Speed = start_speed;
    public static boolean isGameSpeedChanged = false;
    public boolean running = false;
    public boolean paused = false;
    public boolean gameOver = false;
    public boolean intro = true;
    final Object PAUSE_LOCK = new Object();
    Mario mario = new Mario();
    Ground ground = new Ground();
    Barrier obstacles = new Barrier();
    BG background = new BG();
    Score score = new Score();
    Score scoreUI = new Score();
    Over gameOverUI = new Over();
  Paused pausedUI = new Paused();
    Intro introUI = new Intro();
    public GameSystem() {
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLayout(null);
        setVisible(true);
       add(introUI.introLabel);
        mainThread.start();
        System.out.println("FPS: " + game_fps);
    }
    public void startGame() {
        running = true;
        intro = false;
        if (running == true) {
        }
    }
    public void resetGame() {
        gameOver = false;
        running = true;
        Speed = start_speed;
        scoreUI.reset();
        mario.reset();
        obstacles.reset();
        ground.reset();
        background.reset();
        mainThread = new Thread(this);
        mainThread.start();
    }
    public void pauseGame() {
        paused = true;
    }
    public void resumeGame() {
          }
    private void changeGameSpeed() {
        if (Score.score > 0 && Score.score % 260 == 0 && !isGameSpeedChanged && Speed < game_max_speed) {
            isGameSpeedChanged = true;
            Speed =Speed+ 1;
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        background.draw(g);

        if (paused)
            pausedUI.draw(g);
        if (gameOver)
            gameOverUI.draw(g);
        if (!intro)
            scoreUI.draw(g);

        ground.draw(g);
        mario.draw(g);
        obstacles.draw(g);

       if (intro)
           introUI.draw(g);
    }
    public void run() {
        while (intro) {
            try {
                int msPerFrame = 5000 / game_fps;
                Thread.sleep(msPerFrame);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            repaint();
        }
        while (running) {
            try {
                int msPerFrame = 1000 / game_fps;
                Thread.sleep(msPerFrame);
                if (paused) {
                    synchronized (PAUSE_LOCK) {
                        repaint();
                        PAUSE_LOCK.wait();
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            changeGameSpeed();
            scoreUI.update();
            background.update();
            mario.update();
            ground.update();
            obstacles.update();

            if (obstacles.isCollision()) {
                mario.die();
                if (Mario.isMario)
                 scoreUI.writeHighScore();
                gameOver = true;
                running = false;
                System.out.println("Game over");
            }
            repaint();
        }
    }
    public void keyPressed(KeyEvent e) {
        if ( e.getKeyCode() == KeyEvent.VK_UP) {
            if (!paused && running) {
                mario.jump();
            } else if (paused && running) {
                resumeGame();
            }

            if (!running && !gameOver) {
                startGame();
                mario.run();
                mario.jump();
            } else if (gameOver) {
                resetGame();
            }
        }
   
    }
    public void keyReleased(KeyEvent e) {
         }
    public void keyTyped(KeyEvent e) {    
    }
}
