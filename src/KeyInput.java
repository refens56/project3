import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter {
    private boolean upPressed,leftPressed,downPressed,rightPressed;
    @Override
    public void keyPressed(KeyEvent event){
        setKey(event.getKeyCode(),true);

    }
    @Override
    public void keyReleased(KeyEvent event){
        setKey(event.getKeyCode(),false);

    }

    private void setKey(int keyCode, boolean pressed) {
        if (keyCode==KeyEvent.VK_W) upPressed=pressed;
        if (keyCode==KeyEvent.VK_A) leftPressed=pressed;
        if (keyCode==KeyEvent.VK_D) rightPressed=pressed;
        if (keyCode==KeyEvent.VK_S) downPressed=pressed;

    }
    public int getDirectionX(){
        int dir1=0;
        if (leftPressed) dir1-=1;
        if (rightPressed) dir1+=1;
        return dir1;
    }
    public int getDirectionY(){
        int dir2=0;
        if (downPressed) dir2+=1;
        if (upPressed) dir2-=1;
        return dir2;
    }

}
