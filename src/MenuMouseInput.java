
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class MenuMouseInput extends MouseAdapter {
    private final MainMenu mainMenu;
    private final GamePanel gamePanel;

    public MenuMouseInput(MainMenu mainMenu, GamePanel gamePanel) {
        this.mainMenu = mainMenu;
        this.gamePanel = gamePanel;
    }


    @Override
    public void mouseMoved(MouseEvent event) {
        if(gamePanel.isInMenu()){
            mainMenu.selectAt(event.getPoint());
        }
    }
    @Override
    public void mouseClicked(MouseEvent event){
        if(gamePanel.isInMenu() && mainMenu.selectAt(event.getPoint())){
            gamePanel.chooseMenuItem();
        }
    }

    }
