
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private static final long SHOT_INTERVAL_NANOS = 400_000_000L;
    public static final int WIDTH = 1280;
    public static final int HEIGHT = 800;

    private final Timer timer;
    private final LevelLoader levelLoader = new LevelLoader("/rooms/forest.txt");
    private final LevelLoader clearingLoader = new LevelLoader("/rooms/clearing.txt");
    private static final Rectangle EXIT=new Rectangle(WIDTH-80,320,80,80);
    private boolean inClearing;
    private final DrawCenteredText textDrawer = new DrawCenteredText();
    private final KeyInput keyInput = new KeyInput();
    private GameState gameState = GameState.MENU;
    private final MainMenu mainMenu = new MainMenu(textDrawer);
    private Player player;
    private List<Enemy> enemies;
    private long playedNanos;
    private long startedAt;
    private final List<Projectile> projectiles =new ArrayList<>();
    private long nextShotAt;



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
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                keyInput.clear();
            }
        });
        startNewGame();
    }

    private void startNewGame() {
        LevelLoader.Room room=levelLoader.createRoom();
        player=room.getPlayer();
        enemies=room.getEnemies();
        playedNanos = 0;
        projectiles.clear();
        nextShotAt=0;
        inClearing=false;
    }

    public boolean isInMenu() {
        return gameState == GameState.MENU;
    }

    public boolean isGameOver() {
        return gameState == GameState.GAME_OVER;
    }

    public void openMenu() {
        if (gameState != GameState.PLAYING) return;
        playedNanos += System.nanoTime() - startedAt;
        mainMenu.setPause(true);

        gameState = GameState.MENU;

    }

    public void returnToMenuAfterDefeat() {
        if (!isGameOver()) return;
        startNewGame();
        mainMenu.setPause(false);
        gameState = GameState.MENU;
    }

    public void chooseMenuItem() {
        if (mainMenu.getSelectIndex() == MainMenu.PLAY) {
            startedAt = System.nanoTime();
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
        } else if (gameState == GameState.PLAYING) {
            update();
        }
        repaint();
    }

    private void update() {
        player.move(keyInput.getDirectionX(), keyInput.getDirectionY());
        player.updateTimers();
        tryShoot();
        updateProjectiles();

        for (Enemy enemy : enemies) {
            enemy.chase(player);
            enemy.keepDistance(enemies);
            if (player.getBounds().intersects(enemy.getBounds())) {
                player.takeDamage(1);
            }
        }
        if (player.isDead()) {
            playedNanos += System.nanoTime() - startedAt;
            gameState = GameState.GAME_OVER;
            keyInput.clear();
        }
        if (!inClearing && enemies.isEmpty() && player.getBounds().intersects(EXIT)){
            enterClearing();
        }
    }

    private void enterClearing(){
        LevelLoader.Room room=clearingLoader.createRoom();
        Rectangle spawn= room.getPlayer().getBounds();
        player.teleport(spawn.x, spawn.y);
        enemies=room.getEnemies();
        projectiles.clear();
        inClearing=true;
    }

    private void updateProjectiles() {
        for (Projectile projectile:projectiles){
            projectile.move();
            for (Enemy enemy:enemies){
                if (projectile.hit(enemy)) break;
            }
        }
        projectiles.removeIf(projectile -> projectile.isSpent() || projectile.isOutSide(WIDTH,HEIGHT) );
        enemies.removeIf(Enemy::isDead);
    }

    private void tryShoot() {
        Projectile.Direction direction=keyInput.getShotDirection();
        long now=playedNanos+(System.nanoTime()-startedAt);
        if (direction==null || now<nextShotAt) return;
        Rectangle playerBounds=player.getBounds();
        projectiles.add(new Projectile(playerBounds.getCenterX(),playerBounds.getCenterY(),direction));
        nextShotAt=now+SHOT_INTERVAL_NANOS;
    }


    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
        if (gameState == GameState.MENU) {
            mainMenu.draw(graphics2D);
            return;
        }
        if (!inClearing){
            graphics2D.setColor(enemies.isEmpty()? Color.YELLOW:Color.DARK_GRAY);
            graphics2D.fill(EXIT);
        }
        player.draw(graphics2D);
        for (Enemy enemy : enemies) {
            enemy.draw(graphics2D);
        }

        for (Projectile projectile : projectiles) {
            projectile.draw(graphics2D);
        }

        graphics2D.setColor(Color.WHITE);
        graphics2D.drawString("HP: " + player.getHp(), 20, 30);
        if (gameState == GameState.PLAYING){
            long elapsed=playedNanos+(System.nanoTime()-startedAt);
            long seconds=elapsed/1000000000L;
            graphics2D.drawString("ВРЕМЯ: " + seconds+ " сек",20,55);
        }
        if (gameState == GameState.GAME_OVER) {
            graphics2D.setColor(new Color(0, 0, 0, 180));
            graphics2D.fillRect(0, 0, getWidth(), getHeight());
            graphics2D.setColor(Color.WHITE);
            int centerX=getWidth()/2;
            int centerY=getHeight()/2;
            graphics2D.setFont(new Font("Serif", Font.BOLD, 64));
            textDrawer.drawCenteredText(graphics2D, "Игра окончена", centerX, centerY);
            long seconds = playedNanos / 1_000_000_000L;
            graphics2D.setColor(Color.white);
            graphics2D.setFont(new Font("SansSerif", Font.BOLD, 24));
            textDrawer.drawCenteredText(graphics2D, "ВРЕМЯ: " + seconds + " сек", centerX, centerY+82);
            return;
        }

    }
}
