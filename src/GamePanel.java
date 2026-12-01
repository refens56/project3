import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public static final int WIDTH=1280;
    public static final int HEIGHT=800;
    private final Timer timer1;
    private final Player player1=new Player(600,380);
    private final KeyInput keyInput=new KeyInput();
    public GamePanel(){
        setPreferredSize(new Dimension(WIDTH,HEIGHT));
        setBackground(new Color(40,90,50));
        timer1=new Timer(16,e -> tick());
        addKeyListener(keyInput);
        setFocusable(true);
    }

    public void start(){
        timer1.start();
    }

    public void tick(){
        update();
        repaint();
    }

    private void update() {
        player1.move(keyInput.getDirectionX(),keyInput.getDirectionY());

    }

    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        player1.draw(graphics);

    }
}
