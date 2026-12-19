import java.awt.*;

public class DrawCenteredText {

    public void drawCenteredText(Graphics2D graphics, String text, int centerX, int baselineY) {
        FontMetrics metrics = graphics.getFontMetrics();
        int textWidth = metrics.stringWidth(text);
        graphics.drawString(text, centerX - textWidth / 2, baselineY);
    }


}
