import java.awt.*;

public class MainMenu {
    public static final int PLAY = 0;
    public static final int EXIT = 1;
    public static final int BUTTON_WIDTH = 320;
    public static final int BUTTON_HEIGHT = 64;
    public static final int BUTTON_GAP = 90;
    public static final int FIRST_BUTTON_Y = 380;
    private final String[] items = {"PLAY", "EXIT"};
    private int animationTime = 0;
    private int selectedIndex = 0;
    private final DrawCenteredText textDrawer;

    public MainMenu(DrawCenteredText textDrawer){
        this.textDrawer=textDrawer;
    }

    public void update() {
        animationTime++;
    }

    public void moveUp() {

        selectedIndex = (selectedIndex - 1 + items.length) % items.length;
    }
    public void setPause(boolean paused){
        items[PLAY]=paused? "Продолжить":"Играть";
        selectedIndex=PLAY;
    }

    public void moveDown() {
        selectedIndex = (selectedIndex + 1) % items.length;
    }

    public int getSelectIndex() {
        return selectedIndex;
    }

    public boolean selectAt(Point mousePoint) {
        for (int index = 0; index < items.length; index++) {
            if (getButtonBounds(index).contains(mousePoint)) {
                selectedIndex = index;
                return true;
            }
        }
        return false;
    }

    public Rectangle getButtonBounds(int index) {
        int buttonX = (GamePanel.WIDTH - BUTTON_WIDTH) / 2;
        int buttonY = FIRST_BUTTON_Y + index * BUTTON_GAP;
        return new Rectangle(buttonX, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);
    }

    public void draw(Graphics2D graphics) {
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        drawBackground(graphics);
        drawStars(graphics);
        drawTitle(graphics);
        for (int index = 0; index < items.length; index++) {
            drawButton(graphics, index);
        }
        drawHint(graphics);
    }

    private void drawBackground(Graphics2D graphics) {
        Color topColor = new Color(20, 20, 60);
        Color bottomColor = new Color(20, 70, 40);
        graphics.setPaint(new GradientPaint(0, 0, topColor, 0, GamePanel.HEIGHT, bottomColor));
        graphics.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);
    }

    private void drawStars(Graphics2D graphics) {
        for (int index = 0; index < 70; index++) {
            int starX = (index * 197) % GamePanel.WIDTH;
            int starY = (index * 113) % (GamePanel.HEIGHT / 2);
            double blink = Math.sin(animationTime * 0.05 + index);
            int alpha = (int) (155 + 100 * blink);
            graphics.setColor(new Color(255, 255, 220, alpha));
            graphics.fillOval(starX, starY, 3, 3);
        }
    }

    private void drawTitle(Graphics2D graphics) {
        graphics.setFont(new Font("Serif", Font.BOLD, 72));
        int titleY = 230 + (int) (Math.sin(animationTime * 0.04) * 8);
        String title = "Волшебник и принцесса";
        graphics.setColor(new Color(0, 0, 0, 160));
        textDrawer.drawCenteredText(graphics, title, GamePanel.WIDTH / 2 + 4, titleY + 4);
        graphics.setColor(new Color(255, 215, 90));
        textDrawer.drawCenteredText(graphics, title, GamePanel.WIDTH / 2, titleY);
    }

    private void drawButton(Graphics2D graphics, int index) {
        Rectangle bounds = getButtonBounds(index);
        boolean selected = index == selectedIndex;
        Color fillColor = selected ? new Color(255, 200, 60) : new Color(0, 0, 0, 140);
        Color textColor = selected ? new Color(40, 25, 10) : Color.WHITE;
        graphics.setColor(fillColor);
        graphics.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 24, 24);
        graphics.setColor(new Color(255, 230, 150));
        graphics.setStroke(new BasicStroke(3));
        graphics.drawRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 24, 24);
        graphics.setFont(new Font("SansSerif", Font.BOLD, 30));
        graphics.setColor(textColor);
        int textY = bounds.y + bounds.height / 2 + 10;
        int textX = bounds.x + bounds.width / 2;
        textDrawer.drawCenteredText(graphics, items[index],textX , textY);
    }

    private void drawHint(Graphics2D graphics) {
        graphics.setFont(new Font("SansSerif", Font.PLAIN, 18));
        graphics.setColor(new Color(255, 255, 255, 170));
        String hint = "W/S - выбор, Enter - подтвердить, Esc - в меню из игры";
        textDrawer.drawCenteredText(graphics, hint, GamePanel.WIDTH / 2, GamePanel.HEIGHT - 40);
    }


}
