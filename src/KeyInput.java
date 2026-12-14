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
        int directionX=0;
        if (leftPressed) directionX-=1;
        if (rightPressed) directionX+=1;
        return directionX;
    }
    public int getDirectionY(){
        int directionY=0;
        if (downPressed) directionY+=1;
        if (upPressed) directionY-=1;
        return directionY;
    }

}
