import javax.management.remote.JMXPrincipal;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MousePanel extends JPanel {
    private ArrayList<Dot> dots = new ArrayList<>();

    public MousePanel() {
        setPreferredSize(new Dimension(500,600));
        dots.add(new Dot(new Point(20,20)));
        addMouseListener(new MousePlay());
        setVisible(true);
    }
    private class MousePlay extends MouseAdapter{
        @Override
        public void mouseClicked(MouseEvent e){
            dots.add(new Dot(e.getPoint()));
            repaint();
        }

    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        //d.paintComponent(g);
        for(Dot d: dots){
            d.paintComponent(g);
        }
    }

}
