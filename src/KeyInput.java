import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class KeyInput extends KeyAdapter {
    private final Set<Integer> pressedKeys = new HashSet<>();

    @Override
    public void keyPressed(KeyEvent event) {
        pressedKeys.add(event.getKeyCode());

    }

    @Override
    public void keyReleased(KeyEvent event) {
        pressedKeys.remove(event.getKeyCode());

    }

    public int getDirectionX() {
        return axis(KeyEvent.VK_D,KeyEvent.VK_A);
    }

    public int getDirectionY() {
        return axis(KeyEvent.VK_S,KeyEvent.VK_W);
    }

    private int axis(int positiveKey,int negativeKey) {
        int positive=pressedKeys.contains(positiveKey)? 1:0;
        int negative=pressedKeys.contains(negativeKey)? 1:0;
        return positive-negative;
    }
    public void clear(){
        pressedKeys.clear();
    }
    public Projectile.Direction getShotDirection(){
        if (pressedKeys.contains(KeyEvent.VK_UP)) return Projectile.Direction.UP;
        if (pressedKeys.contains(KeyEvent.VK_DOWN)) return Projectile.Direction.DOWN;
        if (pressedKeys.contains(KeyEvent.VK_LEFT)) return Projectile.Direction.LEFT;
        if (pressedKeys.contains(KeyEvent.VK_RIGHT)) return Projectile.Direction.RIGHT;
        return null;
    }
}
