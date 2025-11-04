package components.MainGame;
import javax.swing.SwingUtilities;
public class Game implements GameInitial {
    public static void main(String[] args) {
        if (DEBUGGER)
        SwingUtilities.invokeLater(() -> new GameWindow());
    }
}
