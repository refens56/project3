
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 800;
    private final Timer timer;
    private final Player player = new Player(600, 380);
    private final List<Enemy> enemies = new ArrayList<>(List.of(new Enemy(200, 150, 10, 2.0, "wolf_0.png"),
            new Enemy(400, 200, 8, 1.0, "gnome_0.png"),
            new Enemy(300, 350, 20, 0.7, "bear_0.png"),
            new Enemy(500, 100, 10, 2.0, "wolf_0.png")));

    private final KeyInput keyInput = new KeyInput();
    private GameState gameState = GameState.MENU;
    private final MainMenu mainMenu = new MainMenu();


    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(40, 90, 50));
        timer = new Timer(16, event -> tick());
        addKeyListener(keyInput);
        addKeyListener(new MenuKeyInput(mainMenu, this));
        MenuMouseInput mouseInput = new MenuMouseInput(mainMenu, this);
        addMouseListener(mouseInput);
        addMouseMotionListener(mouseInput);
        setFocusable(true);
    }

    public boolean isInMenu() {
        return gameState == GameState.MENU;
    }

    public void openMenu() {
        gameState = GameState.MENU;
    }

    public void chooseMenuItem() {
        if (mainMenu.getSelectIndex() == MainMenu.PLAY) {
            gameState = GameState.PLAYING;
        } else {
            System.exit(0);
        }
    }

    public void start() {
        timer.start();
        requestFocusInWindow();
    }


    private void tick() {
        if (gameState == GameState.MENU) {
            mainMenu.update();
        } else {
            update();
        }
        repaint();
    }

    private void update() {
        player.move(keyInput.getDirectionX(), keyInput.getDirectionY());
        player.updateTimers();
        if (player.isDead()) {
            System.out.println("Игрок погиб");
        }
        for (Enemy enemy : enemies) {
            enemy.chase(player);
            enemy.keepDistance(enemies);
            if (player.getBounds().intersects(enemy.getBounds())) {
                player.takeDamage(1);
            }

        }

    }


    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
        if (gameState == GameState.MENU) {
            mainMenu.draw(graphics2D);
            return;
        }
        player.draw(graphics);
        for (Enemy enemy : enemies) {
            enemy.draw(graphics);
        }
        graphics.setColor(Color.WHITE);
        graphics.drawString("HP: " + player.getHp(), 20, 30);
    }
}
