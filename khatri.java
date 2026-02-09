
import javax.swing.*;
import java.awt.*;

public class khatri extends JFrame {

    public Program1() {
        setTitle("Display Info");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.drawString("Name: Vanshika Sharma", 50, 80);
        g.drawString("College: IIPS, DAVV Indore", 50, 100);
    }

    public static void main(String[] args) {
        new Program1().setVisible(true);
    }
}
