import java.awt.*;
import java.awt.image.BufferedImage;

public class Enemy extends Entity {
    private final BufferedImage sprite = Sprites.load("wolf_0.png");
    private boolean facingLeft = false;
    private final double speed=1.5;
    public Enemy(double x, double y, int hp) {
        super(x, y, hp, 64);

    }
    public void chase(Entity target){
        double deltaX= target.getCenteredX()-getCenteredX();
        double deltaY= target.getCenteredY()-getCenteredY();
        double distance=Math.hypot(deltaX,deltaY);
        if (distance<1)return;
        x+=deltaX/distance*speed;
        y+=deltaY/distance*speed;
        facingLeft=deltaX<0;
    }

    @Override
    public void draw(Graphics graphics) {
        if (sprite == null) {
            graphics.setColor(Color.RED);
            graphics.fillRect((int) x, (int) y, size, size);
            return;
        }

        drawSprite(graphics, sprite,facingLeft);
    }

}
