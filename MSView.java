import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MSView extends JPanel {
    private Controller controller;
    private MSLabel[][] squares;
    private JLabel flagCount; // explore other possible options
    //private MSListener msListener;

    public MSView(int rows, int cols){

    }

    public void showNumber(int row, int col, int number){

    }

    public void showMine(int row, int col){

    }

    public void showFlag(int row, int col){

    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    private class MousePlay implements MouseListener {

        @Override
        public void mouseClicked(MouseEvent e) {
            System.out.println("Click");
        }

        @Override
        public void mousePressed(MouseEvent e) { // hold
            System.out.println("Pressed");
        }

        @Override
        public void mouseReleased(MouseEvent e) { // delayed release
            System.out.println("Released");
        }

        @Override
        public void mouseEntered(MouseEvent e) { // hovering
            System.out.println("Entered");
        }

        @Override
        public void mouseExited(MouseEvent e) { // left hover
            
        }
    }
}
