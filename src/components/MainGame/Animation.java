package components.MainGame;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
public class Animation {
    private final DeltaTime DEL;
    private ArrayList<BufferedImage> frames;
    private int index;
    public Animation(int deltaTime) {
        frames = new ArrayList<>();
        index = 0;
        this.DEL = new DeltaTime(deltaTime);
    }
    public void update() {
        if (DEL.canExecute()) {
            index++;
            if (index >= frames.size()) {
                index = 0;
            }
        }
    }
    public void addFrame(BufferedImage frame) {
        frames.add(frame);
    }
    public BufferedImage getFrame() {
        return frames.get(index);
    }
}
