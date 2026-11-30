import javax.swing.*;

public class main {
    static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Event Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MousePanel panel = new MousePanel();
        frame.add(panel);

        frame.pack(); // Sizes the frame to fit panel's preferred size
        frame.setLocationRelativeTo(null); // Centers on screen
        frame.setVisible(true);


    }
}
