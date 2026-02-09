import javax.swing.*;
import java.awt.*;

public class MyApplet extends JFrame {

    public MyApplet() {
        setTitle("Name & College Display");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawString("Name: Vanshika Sharma", 50, 80);
        g.drawString("College: IIPS, DAVV Indore", 50, 100);
    }

    public static void main(String[] args) {
        MyApplet frame = new MyApplet();
        frame.setVisible(true);
    }
}
