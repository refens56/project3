import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {
    private final double speed = 4;
    private final BufferedImage sprite = Sprites.load("prince_right_0.png");
    private boolean facingLeft = false;
    private static final int INVISIBLE_TICKS=60;
    private int invisibleTicks=0;

    public Player(double startX, double startY) {
        super(startX, startY, 6, 64);


    }

    public void move(int directionX, int directionY) {
        double length=Math.hypot(directionX,directionY);
        if(length>0){
            x += directionX/length * speed;
            y += directionY/length * speed;
        }

        if (x < 0) x = 0;
        if (y < 0) y = 0;
        if (x > GamePanel.WIDTH - size) x = GamePanel.WIDTH - size;
        if (y > GamePanel.HEIGHT - size) y = GamePanel.HEIGHT - size;
        if (directionX > 0) facingLeft = false;
        if (directionX < 0) facingLeft = true;



    }

    public void teleport(int x,int y){
        this.x=x;
        this.y=y;
    }






    @Override
    public void draw(Graphics graphics) {
        boolean hidden=invisibleTicks/6%2==1;
        if (hidden) return;
        if (sprite == null) {
            graphics.setColor(Color.YELLOW);
            graphics.fillRect((int) x, (int) y, size, size);
            return;
        }

        drawSprite(graphics, sprite,facingLeft);
    }

    public void heal(int amount) {
        hp=Math.min(12,hp+amount);
    }

    public void updateTimers(){
        if (invisibleTicks>0) invisibleTicks--;
    }
    @Override
    public void takeDamage(int amount){
        if (invisibleTicks>0) return;
        super.takeDamage(amount);
        invisibleTicks=INVISIBLE_TICKS;
    }
}
