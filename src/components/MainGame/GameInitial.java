package components.MainGame;
import java.awt.Color;
import java.awt.GraphicsEnvironment;
public interface GameInitial {
    final public static boolean DEBUGGER = true;
    static final String WINDOW_TITLE = "Mario Game ";
    static final boolean WINDOW_RESIZABLE = true;
    static final boolean WINDOW_ALWAYS_ON_TOP = true;
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 260;
    final int game_fps = GraphicsEnvironment.getLocalGraphicsEnvironment().getScreenDevices()[0].getDisplayMode().getRefreshRate();
    float game_gravity = 0.55f;
    int game_speed = 6;
    static int start_speed = 6;
    static int game_max_speed = 12;
    final int GROUND_Y = 220;
    int ground_y_image_offset = -9;
    final Color DEFAULT_COLOR = new Color(150, 220, 250, 85);
    final int OBSTACLES_MIN_SPACE_BETWEEN = 250;
    final int OBSTACLES_MAX_SPACE_BETWEEN = 500;
    final int OBSTACLES_FIRST_OBSTACLE_X = 600;
    static int max_incoming_obstacles = 10;
    static final int MARIO_FRAME = 11;
    static final int MARIO_JUMP_STRENGTH = 11;
    static final int MARIO_FALL_STRENGTH = 9;
    static final float MARIO_START_X = 50;
    static int del = MARIO_FRAME * 2;
   
}
