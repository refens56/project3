
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 800;
    private final Timer timer;
    private Player player = new Player(600, 380);
    private List<Enemy> enemies = new ArrayList<>(List.of(new Enemy(200, 150, 10, 2.0, "wolf_0.png"),
            new Enemy(400, 200, 8, 1.0, "gnome_0.png"),
            new Enemy(300, 350, 20, 0.7, "bear_0.png"),
            new Enemy(500, 100, 10, 2.0, "wolf_0.png")));

    private final KeyInput keyInput = new KeyInput();
    private GameState gameState = GameState.MENU;
    private final MainMenu mainMenu = new MainMenu();
    private DrawCenteredText textDrawer = new DrawCenteredText();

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
        startNewGame(),
    }

    private void startNewGame(new ArrayList<>()) {

    }

    public boolean isInMenu() {
        return gameState == GameState.MENU;
    }

    public boolean isGameOver() {
        return gameState == GameState.GAME_OVER;
    }

    public void openMenu() {
        gameState = GameState.MENU;
    }

    public void chooseMenuItem() {
        if (mainMenu.getSelectIndex() == MainMenu.PLAY) {
            gameState = GameState.PLAYING;
        }

         else {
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
        }
        else {
            if (gameState != GameState.GAME_OVER) {
                update();
            }
        }
        repaint();
    }

    private void update() {
        player.move(keyInput.getDirectionX(), keyInput.getDirectionY());
        player.updateTimers();
        if (player.isDead()) {
            gameState = GameState.GAME_OVER;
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
        if (gameState == GameState.GAME_OVER) {
            // полупрозрачная чёрная плёнка на весь экран

            graphics.setColor(new Color(0, 0, 0, 180));
            graphics.fillRect(0, 0, getWidth(), getHeight());

            graphics.setColor(Color.WHITE);
            graphics.setFont(new Font("Serif", Font.BOLD, 64));
            textDrawer.drawCenteredText(graphics, "Игра окончена", 300);

            // и маленькая подсказка ниже: "Enter - в меню"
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
