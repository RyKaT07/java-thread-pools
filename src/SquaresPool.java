import java.applet.Applet;
import java.awt.*;
import java.util.concurrent.*;
import static java.lang.Math.*;

public class SquaresPool extends Applet {

    private static final int N = 300;
    private static final int POOL_SIZE = 4;
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private ScheduledExecutorService executor;
    private SquareScreen screen;

    @Override
    public void init() {
        resize(WIDTH, HEIGHT);
        executor = new ScheduledThreadPoolExecutor(POOL_SIZE);
        screen = new SquareScreen(getWidth(), getHeight());
        add(screen);
    }

    @Override
    public void start() {
        screen.setGraphics();
        for (int i = 0; i < N; i++) {
            executor.scheduleWithFixedDelay(new SquareTask(
                    new Color((int) (random() * Integer.decode("0xFFFFFF"))), screen),
                    0, 30, TimeUnit.MILLISECONDS);
        }
    }

    @Override
    public void stop() {
        executor.shutdown();
    }
}

class SquareTask implements Runnable {

    private double x, y, xInc, yInc;
    private final int side, width, height;
    private final Color color;
    private final SquareScreen screen;

    public SquareTask(Color color, SquareScreen screen) {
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
        screen.drawSquare(x, y, xInc, yInc, side, color);

        x += xInc;
        y += yInc;

        if (x <= 0 || x + side >= width) {
            xInc = -xInc;
        }
        if (y <= 0 || y + side >= height) {
            yInc = -yInc;
        }
    }
}
