import java.awt.*;
import java.awt.geom.*;

public class SquareScreen extends Canvas {

    private Image offscreenImage;
    private Graphics2D offscreenGraphics;
    private final Rectangle2D.Double squareRect;

    public SquareScreen(int width, int height) {
        setSize(width, height);
        squareRect = new Rectangle2D.Double();
    }

    public void setGraphics() {
        offscreenImage = createImage(getWidth(), getHeight());
        offscreenGraphics = (Graphics2D) offscreenImage.getGraphics();
        offscreenGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
    }

    public synchronized void drawSquare(double x, double y, double xInc, double yInc, int side, Color color) {
        offscreenGraphics.setColor(Color.WHITE);
        squareRect.setFrame(x - 1, y - 1, side + 2, side + 2);
        offscreenGraphics.fill(squareRect);

        offscreenGraphics.setColor(color);
        squareRect.setFrame(x + xInc, y + yInc, side, side);
        offscreenGraphics.fill(squareRect);

        repaint();
    }

    @Override
    public void paint(Graphics g) {
        update(g);
    }

    @Override
    public void update(Graphics g) {
        g.drawImage(offscreenImage, 0, 0, this);
    }
}
