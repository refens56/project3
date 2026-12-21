import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MenuKeyInput extends KeyAdapter {
    private final MainMenu mainMenu;
    private final GamePanel gamePanel;

    public MenuKeyInput(MainMenu mainMenu, GamePanel gamePanel) {
        this.mainMenu = mainMenu;
        this.gamePanel = gamePanel;
    }


    @Override
    public void keyPressed(KeyEvent event) {
        int keyCode= event.getKeyCode();
        if (gamePanel.isGameOver()) return;
        if (!gamePanel.isInMenu()){
            if (keyCode==KeyEvent.VK_ESCAPE ) gamePanel.openMenu();
            return;}
        if (keyCode==KeyEvent.VK_W || keyCode==KeyEvent.VK_UP) mainMenu.moveUp();
        if (keyCode==KeyEvent.VK_S || keyCode==KeyEvent.VK_DOWN) mainMenu.moveDown();
        if (keyCode==KeyEvent.VK_ENTER || keyCode==KeyEvent.VK_SPACE) gamePanel.chooseMenuItem();
    }

    @Override
    public void keyReleased(KeyEvent event) {
        if (event.getKeyCode() !=KeyEvent.VK_ENTER) return;
        if (gamePanel.isGameOver()){
            gamePanel.returnToMenuAfterDefeat();

        }
        else if (gamePanel.isInMenu()){
            gamePanel.chooseMenuItem();
        }

    }


}
