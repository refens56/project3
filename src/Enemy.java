import java.awt.*;

public class Enemy extends Entity {
    public Enemy(double x,double y,int hp) {
        super(x,y,hp,56);
    }
    @Override
    public void draw(Graphics graphics){
        graphics.setColor(Color.RED);
        graphics.fillRect((int) x,(int) y,size,size);
    }

}
