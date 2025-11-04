 package components.MainGame;
import java.awt.Graphics;
public interface Drawable extends GameInitial {
    void update();

    void draw(Graphics g);

    void reset();
}
