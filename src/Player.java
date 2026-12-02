import java.awt.*;

public class Player {
    private double x;
    private double y;
    private final int size=48;
    private final double speed=4;
    private int hp=6;

    public Player(double startX,double startY) {
        this.x=startX;
        this.y=startY;

    }
    public void move(int directionX,int directionY){
        x+=directionX*speed;
        y+=directionY*speed;
        if (x<0) x=0;
        if (y<0) y=0;
        if(x>GamePanel.WIDTH-size) x=GamePanel.WIDTH-size;
        if(y>GamePanel.HEIGHT-size) y=GamePanel.HEIGHT-size;

    }
    public void draw(Graphics graphics){
        graphics.setColor(Color.YELLOW);
        graphics.fillRect((int) x,(int) y,size,size);
    }
    public void takeDamage(int amount){
        if (hp-amount>=0){
            hp-=amount;
            System.out.println("Получен урон "+ amount);
        }
        else{
            hp=0;
        }
    }
    public void heal(int amount) {
        if (hp+amount<=12){
            hp+=amount;
            System.out.println("Получено здоровье "+ amount);
        }
        else{
            hp=12;
        }
    }
    public boolean isDead() {
        if (hp<=0){
            return true;
        }
        else{
            return false;
        }
    }
    public int getHp() {
        return hp;
    }
    public Rectangle getBounds(){
        return new Rectangle((int) x, (int) y, size, size);
    }


}
