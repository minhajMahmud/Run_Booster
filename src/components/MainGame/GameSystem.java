package components.MainGame;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class GameSystem extends JPanel implements Runnable, KeyListener, MouseListener, GameInitial {
    private static final int SETTINGS_BUTTON_WIDTH = 96;
    private static final int SETTINGS_BUTTON_HEIGHT = 30;
    private static final int SETTINGS_BUTTON_MARGIN = 16;
    private static final int SETTINGS_PANEL_WIDTH = 260;
    private static final int SETTINGS_PANEL_HEIGHT = 140;

    private final Thread mainThread;
    private final Object pauseLock = new Object();

    private final Rectangle settingsButtonBounds = new Rectangle();
    private final Rectangle speedDownBounds = new Rectangle();
    private final Rectangle speedUpBounds = new Rectangle();

    private final Mario mario = new Mario();
    private final Ground ground = new Ground();
    private final Barrier obstacles = new Barrier();
    private final BG background = new BG();
    private final Score scoreUI = new Score();
    private final Over gameOverUI = new Over();
    private final Paused pausedUI = new Paused();

    public static boolean debug = false;
    public static int Speed = start_speed;
    public static boolean isGameSpeedChanged = false;

    private boolean running = false;
    private boolean paused = false;
    private boolean gameOver = false;
    private boolean settingsOpen = false;

    public GameSystem() {
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLayout(null);
        setVisible(true);
        setFocusable(true);

        addMouseListener(this);
        setupKeyBindings();

        mainThread = new Thread(this, "main-game-loop");
        running = true;
        mario.run();
        mainThread.start();

        requestFocusInWindow();
        System.out.println("FPS: " + game_fps);
    }

    public void resetGame() {
        gameOver = false;
        running = true;
        paused = false;
        settingsOpen = false;
        isGameSpeedChanged = false;
        Speed = start_speed;

        scoreUI.reset();
        mario.reset();
        obstacles.reset();
        ground.reset();
        background.reset();

        requestFocusInWindow();
        repaint();
    }

    public void pauseGame() {
        if (!running || gameOver) {
            return;
        }
        paused = true;
    }

    public void resumeGame() {
        synchronized (pauseLock) {
            paused = false;
            pauseLock.notifyAll();
        }
    }

    private void togglePause() {
        if (paused) {
            resumeGame();
        } else {
            pauseGame();
        }
    }

    private void changeGameSpeed() {
        if (Score.score > 0 && Score.score % 260 == 0 && !isGameSpeedChanged && Speed < game_max_speed) {
            isGameSpeedChanged = true;
            Speed = Speed + 1;
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        background.draw(g);
        ground.draw(g);
        mario.draw(g);
        obstacles.draw(g);

        scoreUI.draw(g);
        drawHud(g);

        if (paused) {
            pausedUI.draw(g);
        }
        if (gameOver) {
            gameOverUI.draw(g);
        }

    }

    private void drawHud(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        int buttonX = WINDOW_WIDTH - SETTINGS_BUTTON_WIDTH - SETTINGS_BUTTON_MARGIN;
        int buttonY = 12;
        settingsButtonBounds.setBounds(buttonX, buttonY, SETTINGS_BUTTON_WIDTH, SETTINGS_BUTTON_HEIGHT);

        g2.setColor(new Color(32, 48, 86, 210));
        g2.fillRoundRect(buttonX, buttonY, SETTINGS_BUTTON_WIDTH, SETTINGS_BUTTON_HEIGHT, 12, 12);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        String settingsLabel = "Settings";
        g2.drawString(settingsLabel,
            buttonX + (SETTINGS_BUTTON_WIDTH - g2.getFontMetrics().stringWidth(settingsLabel)) / 2,
                buttonY + 20);

        if (!settingsOpen) {
            return;
        }

        int panelX = WINDOW_WIDTH - SETTINGS_PANEL_WIDTH - SETTINGS_BUTTON_MARGIN;
        int panelY = 50;

        g2.setColor(new Color(255, 255, 255, 235));
        g2.fillRoundRect(panelX, panelY, SETTINGS_PANEL_WIDTH, SETTINGS_PANEL_HEIGHT, 14, 14);
        g2.setColor(new Color(40, 40, 40));
        g2.drawRoundRect(panelX, panelY, SETTINGS_PANEL_WIDTH, SETTINGS_PANEL_HEIGHT, 14, 14);

        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Settings", panelX + 12, panelY + 24);

        g2.setFont(new Font("Consolas", Font.PLAIN, 14));
        g2.drawString("Speed", panelX + 12, panelY + 55);

        int speedButtonSize = 28;
        int speedButtonY = panelY + 37;
        speedDownBounds.setBounds(panelX + 95, speedButtonY, speedButtonSize, speedButtonSize);
        speedUpBounds.setBounds(panelX + 165, speedButtonY, speedButtonSize, speedButtonSize);

        g2.setColor(new Color(180, 50, 50));
        g2.fillRoundRect(speedDownBounds.x, speedDownBounds.y, speedDownBounds.width, speedDownBounds.height, 8, 8);
        g2.setColor(new Color(40, 160, 70));
        g2.fillRoundRect(speedUpBounds.x, speedUpBounds.y, speedUpBounds.width, speedUpBounds.height, 8, 8);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("-", speedDownBounds.x + 10, speedDownBounds.y + 20);
        g2.drawString("+", speedUpBounds.x + 8, speedUpBounds.y + 20);

        g2.setColor(new Color(20, 20, 20));
        g2.setFont(new Font("Consolas", Font.BOLD, 16));
        g2.drawString(Integer.toString(Speed), panelX + 135, panelY + 58);

        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        g2.drawString("Owner: minhajmahmud", panelX + 12, panelY + 92);
        g2.drawString("Use +/- keys or click buttons", panelX + 12, panelY + 114);
    }

    private void setupKeyBindings() {
        final InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        final ActionMap actionMap = getActionMap();

        bindKey(inputMap, actionMap, "jump_up", KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), KeyEvent.VK_UP);
        bindKey(inputMap, actionMap, "jump_space", KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), KeyEvent.VK_SPACE);
        bindKey(inputMap, actionMap, "pause_p", KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), KeyEvent.VK_P);
        bindKey(inputMap, actionMap, "pause_esc", KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), KeyEvent.VK_ESCAPE);
        bindKey(inputMap, actionMap, "debug", KeyStroke.getKeyStroke(KeyEvent.VK_D, 0), KeyEvent.VK_D);
        bindKey(inputMap, actionMap, "settings_toggle", KeyStroke.getKeyStroke(KeyEvent.VK_S, 0), KeyEvent.VK_S);
        bindKey(inputMap, actionMap, "restart", KeyStroke.getKeyStroke(KeyEvent.VK_R, 0), KeyEvent.VK_R);
        bindKey(inputMap, actionMap, "enter", KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), KeyEvent.VK_ENTER);

        bindKey(inputMap, actionMap, "plus_shift_equals",
                KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, KeyEvent.SHIFT_DOWN_MASK), KeyEvent.VK_PLUS);
        bindKey(inputMap, actionMap, "plus_numpad", KeyStroke.getKeyStroke(KeyEvent.VK_ADD, 0), KeyEvent.VK_ADD);
        bindKey(inputMap, actionMap, "minus", KeyStroke.getKeyStroke(KeyEvent.VK_MINUS, 0), KeyEvent.VK_MINUS);
        bindKey(inputMap, actionMap, "minus_numpad", KeyStroke.getKeyStroke(KeyEvent.VK_SUBTRACT, 0), KeyEvent.VK_SUBTRACT);
    }

    private void bindKey(InputMap inputMap, ActionMap actionMap, String actionName, KeyStroke keyStroke, int keyCode) {
        inputMap.put(keyStroke, actionName);
        actionMap.put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleKeyPress(keyCode);
            }
        });
    }

    private void increaseSpeed() {
        if (Speed < game_max_speed) {
            Speed++;
            repaint();
        }
    }

    private void decreaseSpeed() {
        if (Speed > 1) {
            Speed--;
            repaint();
        }
    }

    private void handleKeyPress(int keyCode) {
        requestFocusInWindow();

        if (keyCode == KeyEvent.VK_PLUS || keyCode == KeyEvent.VK_ADD || keyCode == KeyEvent.VK_EQUALS) {
            increaseSpeed();
            return;
        }

        if (keyCode == KeyEvent.VK_MINUS || keyCode == KeyEvent.VK_SUBTRACT) {
            decreaseSpeed();
            return;
        }

        if (keyCode == KeyEvent.VK_D) {
            debug = !debug;
            return;
        }

        if (keyCode == KeyEvent.VK_S) {
            settingsOpen = !settingsOpen;
            repaint();
            return;
        }

        if (keyCode == KeyEvent.VK_ESCAPE || keyCode == KeyEvent.VK_P) {
            togglePause();
            repaint();
            return;
        }

        if (gameOver && (keyCode == KeyEvent.VK_R || keyCode == KeyEvent.VK_UP || keyCode == KeyEvent.VK_SPACE
                || keyCode == KeyEvent.VK_ENTER)) {
            resetGame();
            return;
        }

        if ((keyCode == KeyEvent.VK_UP || keyCode == KeyEvent.VK_SPACE) && running && !paused && !gameOver) {
            mario.jump();
        }
    }

    @Override
    public void run() {
        while (true) {
            try {
                int msPerFrame = 1000 / game_fps;
                Thread.sleep(msPerFrame);
                if (paused) {
                    synchronized (pauseLock) {
                        repaint();
                        pauseLock.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            if (!running) {
                repaint();
                continue;
            }

            changeGameSpeed();
            scoreUI.update();
            background.update();
            mario.update();
            ground.update();
            obstacles.update();

            if (obstacles.isCollision()) {
                mario.die();
                if (Mario.isMario) {
                    scoreUI.writeHighScore();
                }
                gameOver = true;
                running = false;
                System.out.println("Game over");
            }
            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        handleKeyPress(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {    
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        requestFocusInWindow();
        if (handleSettingsClick(e.getX(), e.getY())) {
            return;
        }

        if (!gameOver) {
            return;
        }

        if (gameOverUI.isRestartButtonClicked(e.getX(), e.getY())) {
            resetGame();
            return;
        }

        if (gameOverUI.isQuitButtonClicked(e.getX(), e.getY())) {
            System.exit(0);
        }
    }

    private boolean handleSettingsClick(int mouseX, int mouseY) {
        if (settingsButtonBounds.contains(mouseX, mouseY)) {
            settingsOpen = !settingsOpen;
            repaint();
            return true;
        }

        if (settingsOpen && speedDownBounds.contains(mouseX, mouseY)) {
            decreaseSpeed();
            return true;
        }

        if (settingsOpen && speedUpBounds.contains(mouseX, mouseY)) {
            increaseSpeed();
            return true;
        }

        return false;
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
