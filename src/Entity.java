import java.awt.*;
import java.awt.image.BufferedImage;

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
        hp=Math.max(0,hp-amount);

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
    public double getCenteredX(){
        return x+size/2.0;
    }
    public double getCenteredY(){
        return y+size/2.0;
    }
    protected void drawSprite(Graphics graphics, BufferedImage sprite,boolean facingLeft){
        int drawX = (int) x;
        int drawY =(int) y;
        if (facingLeft) {
            graphics.drawImage(sprite, drawX + size,drawY ,drawX ,drawY + size , 0, 0, sprite.getWidth(), sprite.getHeight(), null);
        } else {
            graphics.drawImage(sprite, drawX , drawY, size, size, null);
        }
    }

}
