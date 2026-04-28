import java.applet.Applet;
import javax.swing.*;

public class SquaresWrapper {
    public static void main(String[] args) {
        String mode = args.length > 0 ? args[0] : "classical";

        Applet applet;
        String title;
        if (mode.equals("pool")) {
            applet = new SquaresPool();
            title = "Squares - Pool (ScheduledThreadPoolExecutor)";
        } else {
            applet = new SquaresClassical();
            title = "Squares - Classical (Thread)";
        }

        JFrame frame = new JFrame(title);
        frame.add(applet);
        frame.setSize(820, 640);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        applet.init();
        applet.start();
    }
}
