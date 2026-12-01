import javax.swing.SwingUtilities;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MousePlay extends MouseAdapter {
    private final Controller controller;
    private final MSLabel square;

    public MousePlay(Controller controller, MSLabel square) {
        this.controller = controller;
        this.square = square;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (SwingUtilities.isRightMouseButton(event)) {
            controller.onFlag(square.getRow(), square.getCol());
        } else if (SwingUtilities.isLeftMouseButton(event)) {
            controller.onReveal(square.getRow(), square.getCol());
        }
    }
}
