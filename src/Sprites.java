import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Sprites {
    public static BufferedImage load(String fileName){
        try {
            return ImageIO.read(Sprites.class.getResource("/images/"+ fileName));
        }catch (IOException | IllegalArgumentException exception){
            System.out.println("Не найдена картинка "+fileName);
            return null;
        }
    }
}
