import java.awt.*;

public class Player {
    private double x;
    private double y;
    private final int size=48;
    private final double speed=4;
    public Player(double startX,double startY) {
        this.x=startX;
        this.y=startY;

    }
    public void move(int directionX,int directionY){
        x+=directionX*speed;
        y+=directionY*speed;
    }
    public void draw(Graphics graphics){
        graphics.setColor(Color.YELLOW);
        graphics.fillRect((int) x,(int) y,size,size);
    }



}
