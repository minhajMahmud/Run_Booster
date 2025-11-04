package components.MainGame;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

public class Barrier implements Drawable {
    private static final int RANGE_SPACE_BETWEEN_OBSTACLES = OBSTACLES_MAX_SPACE_BETWEEN - OBSTACLES_MIN_SPACE_BETWEEN + 1;
    private static final List<BarrierImage> OBSTACLE = new ArrayList<>();

    private List<BarrierImage> incomingObstacles;

    public Barrier() {
        loadObstacleImages(); 
        initFirstObstacles(); 
    }
    private void loadObstacleImages() {
        for (int i = 1; i <= 14; i++) {
            String fileName = "/obstacles/" + i + ".png";
            OBSTACLE.add(new BarrierImage(new Resource().getResourceImage(fileName)));
        }
    }
    private void initFirstObstacles() {
        incomingObstacles = new ArrayList<>();

        for (int i = 0; i < max_incoming_obstacles; i++) {
            BarrierImage rand = getRandomObstacle();
            incomingObstacles.add(rand);

            if (i == 0) {
                incomingObstacles.get(0).setX(OBSTACLES_FIRST_OBSTACLE_X);
            } else {
                incomingObstacles.get(i)
                        .setX(incomingObstacles.get(i - 1).getX() + incomingObstacles.get(i - 1).getSpaceBehind());
            }
        }
    }
    private BarrierImage getRandomObstacle() {
        int randIndex = (int) (Math.random() * OBSTACLE.size());
        BarrierImage randObstacle = OBSTACLE.get(randIndex);
        return new BarrierImage(randObstacle.getOBSTACLE_IMAGE(), getRandomSpace());
    }

    private BarrierImage getRandomObstacle(int x) {
        int randIndex = (int) (Math.random() * OBSTACLE.size());
        BarrierImage randObstacle = OBSTACLE.get(randIndex);
        return new BarrierImage(randObstacle.getOBSTACLE_IMAGE(), x, getRandomSpace());
    }

    private int getRandomSpace() {
        return (int) (Math.random() * RANGE_SPACE_BETWEEN_OBSTACLES) + OBSTACLES_MIN_SPACE_BETWEEN;
    }
    public boolean isCollision() {
        for (BarrierImage obstacle : incomingObstacles) {
            for (Coordinates marioCoordinates : Mario.constructedCoordinates) {
                if (marioCoordinates.intersects(obstacle.coordinates)) {
                    return true;
                }
            }
        }
        return false;
    }
    public void reset() {
        initFirstObstacles();
    }
    public void update() {
        for (BarrierImage obstacle : incomingObstacles) {
            obstacle.setX(obstacle.getX() - GameSystem.Speed);
        }
        if (incomingObstacles.get(0).getX() < -incomingObstacles.get(0).getOBSTACLE_IMAGE().getWidth()) {
            BarrierImage lastIncomingObstacle = incomingObstacles.get(incomingObstacles.size() - 1);

            incomingObstacles.remove(0);
            incomingObstacles.add(getRandomObstacle(lastIncomingObstacle.getX() + lastIncomingObstacle.getSpaceBehind()));
            incomingObstacles.get(incomingObstacles.size() - 1).setSpaceBehind(getRandomSpace());
        }
    }
    @Override
    public void draw(Graphics g) {
        for (BarrierImage obstacle : incomingObstacles) {
            g.drawImage(obstacle.getOBSTACLE_IMAGE(), obstacle.getX(), obstacle.getY(), null);
           if (GameSystem.debug) {
                g.setColor(obstacle.getDebugColor());
                g.drawRect(obstacle.coordinates.x, obstacle.coordinates.y, obstacle.coordinates.width,
                        obstacle.coordinates.height);
            }
        }
    }
}
