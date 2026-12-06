import java.awt.*;

public abstract class Entity {
    protected double x;
    protected double y;
    protected int size;
    protected int hp;

    public Entity(double startX, double startY, int hp,int size) {
        this.x = startX;
        this.y = startY;
        this.hp = hp;
        this.size = size;

    }
    public void takeDamage(int amount){
        if (hp-amount>=0){
            hp-=amount;
        }
        else{
            hp=0;
        }
    }
    public boolean isDead() {
        return hp<=0;
    }
    public int getHp() {
        return hp;
    }
    public Rectangle getBounds(){
        return new Rectangle((int) x, (int) y, size, size);
    }
    public abstract void draw(Graphics graphics);
}
