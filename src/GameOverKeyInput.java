import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameOverKeyInput extends KeyAdapter {
    private final MainMenu mainMenu;
    private final GamePanel gamePanel;

    public GameOverKeyInput(MainMenu mainMenu, GamePanel gamePanel) {
        this.mainMenu = mainMenu;
        this.gamePanel = gamePanel;
    }


    @Override
    public void keyPressed(KeyEvent event) {
        int keyCode = event.getKeyCode();
        if (gamePanel.isGameOver()) {
            if (keyCode == KeyEvent.VK_ENTER) gamePanel.openMenu();
            return;
        }


    }

}

}
