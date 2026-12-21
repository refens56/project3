import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class Projectile {
    private static final double SPEED = 9;
    private static final double SIZE = 10;
    private static final double DAMAGE = 2;

    public enum Direction {
        UP(0, -1), DOWN(0, 1), LEFT(-1, 0), RIGHT(1, 0);
        private final int directionX;
        private final int directionY;

        Direction(int directionX, int directionY) {
            this.directionX = directionX;
            this.directionY = directionY;
        }
    }

    private double x;
    private double y;
    private final Direction direction;
    private boolean spent;

    public Projectile(double centerX, double centerY, Direction direction) {
        x = centerX - SIZE / 2.0;
        y = centerY - SIZE / 2.0;
        this.direction = direction;

    }

    public void move() {
        x += direction.directionX * SPEED;
        y += direction.directionY * SPEED;
    }

    public Rectangle2D getBounds() {
        return new Rectangle2D.Double(x, y, SIZE, SIZE);
    }

    public boolean isSpent() {
        return spent;
    }

    public boolean isOutSide(int width, int height) {
        return x + SIZE <= 0 || y + SIZE <= 0 || x >= width || y >= height;
    }

    public boolean hit(Enemy enemy) {
        if (spent || enemy.isDead() || !getBounds().intersects(enemy.getBounds())) return false;
        enemy.takeDamage((int) DAMAGE);
        spent=true;
        return true;
    }
    public void draw(Graphics2D graphics){
        graphics.setColor(new Color(235,220,180));
        graphics.fill(new Ellipse2D.Double(x,y,SIZE,SIZE));
    }
}
