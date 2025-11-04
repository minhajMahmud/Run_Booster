package components.MainGame;

import static components.MainGame.GameSystem.Speed;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Score implements Drawable {
    // Constants
    private static final int SCORE_DELTA_TIME = 100 / Speed * 5;
    private static final DeltaTime DELTA_TIME = new DeltaTime(SCORE_DELTA_TIME);
    private static final String SCORE_FILE_NAME = "highscore.txt"; 
    private static final int SCORE_MAX_HIGH_SCORE = 999999;
    private static final int SCORE_MAX_ZEROS = 6;
    
    // State variables
    private static boolean isPlayed = false;
    private static int highScore = readHighScore();
    public static int score = 0;

    // Constructor
    public Score() {
    }

    // Helper to format score with leading zeros
    private String scoreBuilder(int score) {
        StringBuilder ret = new StringBuilder(Integer.toString(score));
        char zero = '0';
        for (int i = 0; i < SCORE_MAX_ZEROS - Integer.toString(score).length(); i++) {
            ret.insert(0, zero);
        }
        return ret.toString();
    }

    // Check if the current score is higher than the high score
    private boolean isHighScore() {
        System.out.println("Current score: " + score + ", High score: " + highScore);
        return highScore < score;
    }

    // Return formatted score for display
    private String printScore(int score) {
        return score > SCORE_MAX_HIGH_SCORE ? Integer.toString(SCORE_MAX_HIGH_SCORE) : scoreBuilder(score);
    }

    // Check if high score file exists
    private static boolean checkFileExistence() {
        File file = new File(SCORE_FILE_NAME);
        return file.exists();
    }

    // Read the high score from file
    private static int readHighScore() {
        long highScore = 0;
        if (checkFileExistence()) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader(SCORE_FILE_NAME));
                highScore = Long.parseLong(reader.readLine());
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Score system: High score read");
        System.out.println("High score: " + highScore);
        return (int) highScore;
    }

    // Write the high score to the file if a new high score is achieved
    public void writeHighScore() {
        if (isHighScore()) {
            System.out.println("New high score detected: " + score);
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter(SCORE_FILE_NAME));
                writer.write(Integer.toString(score));
                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            highScore = score;
            System.out.println("Score system: New high score (" + highScore + ")");
        } else {
            System.out.println("No new high score. Current high score: " + highScore);
        }
    }

    // Update score over time
    @Override
    public void update() {
        if (DELTA_TIME.canExecute()) {
            isPlayed = false;
            GameSystem.isGameSpeedChanged = false;
            score += 1;
        }
    }

    // Draw the score and high score on screen
    @Override
    public void draw(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Consolas", Font.ROMAN_BASELINE, 18));
        g.drawString(printScore(score), WINDOW_WIDTH - 100, 40);
        g.setColor(Color.ORANGE);
        g.drawString("HI " + printScore(highScore), WINDOW_WIDTH - 200, 40);
    }

    // Reset the score (typically when starting a new game)
    @Override
    public void reset() {
        writeHighScore(); // Ensure high score is written before resetting
        score = 0;
    }
}
