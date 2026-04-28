import java.applet.Applet;
import java.awt.*;
import static java.lang.Math.*;

public class SquaresClassical extends Applet {

    private static final int N = 300;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private SquareScreen screen;

    @Override
    public void init() {
        resize(WIDTH, HEIGHT);
        screen = new SquareScreen(getWidth(), getHeight());
        add(screen);
    }

    @Override
    public void start() {
        screen.setGraphics();
        for (int i = 0; i < N; i++) {
            new SquareClassical(new Color((int) (random() * Integer.decode("0xFFFFFF"))), screen).start();
        }
    }
}

class SquareClassical extends Thread {

    private double x, y, xInc, yInc;
    private final int side, width, height;
    private final Color color;
    private final SquareScreen screen;

    public SquareClassical(Color color, SquareScreen screen) {
        double angle = random() * 2 * PI;
        side = 10;
        width = screen.getWidth();
        height = screen.getHeight();
        x = random() * (width - side);
        y = random() * (height - side);
        xInc = 3. * cos(angle);
        yInc = 3. * sin(angle);
        this.color = color;
        this.screen = screen;
    }

    @Override
    public void run() {
        while (true) {
            screen.drawSquare(x, y, xInc, yInc, side, color);

            x += xInc;
            y += yInc;

            if (x <= 0 || x + side >= width) {
                xInc = -xInc;
            }
            if (y <= 0 || y + side >= height) {
                yInc = -yInc;
            }

            try {
                sleep(30);
            } catch (InterruptedException ie) {}
        }
    }
}
