package components.MainGame;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Resource {
     public BufferedImage getResourceImage(String path) {
        try {
            File file = new File("lib", path);
            if (!file.exists()) {
               // System.err.println("Image file not found: " + file.getAbsolutePath());
                return null;
            }
            BufferedImage img = ImageIO.read(file);
          //  System.out.println("Image: " + path);
            return img;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
