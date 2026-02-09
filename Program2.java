import javax.swing.*;
import java.awt.*;

public class Program2 extends JFrame {

    String msg = "";

    public Program2() {
        setTitle("Lifecycle Demo");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        init();
        start();
    }

    public void init() {
        msg += "init() called ";
    }

    public void start() {
        msg += "| start() called ";
    }

    public void stop() {
        msg += "| stop() called ";
    }

    public void destroy() {
        msg += "| destroy() called ";
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.drawString(msg, 50, 100);
    }

    public static void main(String[] args) {
        Program2 p = new Program2();
        p.setVisible(true);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            p.stop();
            p.destroy();
        }));
    }
}


