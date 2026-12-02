import java.awt.*;

public class Enemy {
    private double x;
    private double y;
    private final int size=56;
    private int hp=10;

    public Enemy(double startX,double startY) {
        this.x=startX;
        this.y=startY;

    }

    public void draw(Graphics graphics){
        graphics.setColor(Color.RED);
        graphics.fillRect((int) x,(int) y,size,size);
    }
    public Rectangle getBounds(){
        return new Rectangle((int) x, (int) y, size, size);
    }


}
