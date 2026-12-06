

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public static final int WIDTH=1280;
    public static final int HEIGHT=800;
    private final Timer timer1;
    private final Player player1=new Player(600,380);
    private final Enemy[] enemies = {
            new Enemy(200, 150,10),
            new Enemy(400, 200,10),
            new Enemy(300, 350,10),
            new Enemy(500, 100,10)
    };
    private final KeyInput keyInput=new KeyInput();
    public GamePanel(){
        setPreferredSize(new Dimension(WIDTH,HEIGHT));
        setBackground(new Color(40,90,50));
        timer1=new Timer(16,event -> tick());
        addKeyListener(keyInput);
        setFocusable(true);
    }

    public void start(){
        timer1.start();
    }

    private void tick(){
        update();
        repaint();
    }

    private void update() {
        player1.move(keyInput.getDirectionX(),keyInput.getDirectionY());
        if (player1.isDead()) {
            System.out.println("Игрок погиб");
        }
        for (Enemy enemy : enemies) {
            if (player1.getBounds().intersects(enemy.getBounds())){
                player1.takeDamage(1);
            }
        }

    }

    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        player1.draw(graphics);
        for (Enemy enemy : enemies) {
            enemy.draw(graphics);
        }
        graphics.setColor(Color.WHITE);
        graphics.drawString("HP: " + player1.getHp(), 20, 30);
    }
}
