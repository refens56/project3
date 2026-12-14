import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;

public class Enemy extends Entity {
    private boolean facingLeft = false;
    private final double speed;
    private final BufferedImage sprite;

    public Enemy(double x, double y, int hp, double speed,String spriteName) {
        super(x, y, hp, 64);
        this.speed=speed;
        this.sprite=Sprites.load(spriteName);

    }

    public void chase(Entity target) {
        double deltaX = target.getCenteredX() - getCenteredX();
        double deltaY = target.getCenteredY() - getCenteredY();
        double distance = Math.hypot(deltaX, deltaY);
        if (distance < 1) return;
        x += deltaX / distance * speed;
        y += deltaY / distance * speed;
        facingLeft = deltaX < 0;
    }

    public void keepDistance(List<Enemy> others) {
        for (Enemy other : others) {
            if (other == this) continue;
            double deltaX = getCenteredX() - other.getCenteredX();
            double deltaY = getCenteredY() - other.getCenteredY();
            double distance = Math.hypot(deltaX, deltaY);
            if (distance < 0.01) {
                x += 1;
                continue;
            }
            if (distance>=size) continue;
            double push=(size-distance)/2;
            x += deltaX / distance * push;
            y += deltaY / distance * push;
        }
    }

    @Override
    public void draw(Graphics graphics) {
        if (sprite == null) {
            graphics.setColor(Color.RED);
            graphics.fillRect((int) x, (int) y, size, size);
            return;
        }

        drawSprite(graphics, sprite, facingLeft);
    }

}
