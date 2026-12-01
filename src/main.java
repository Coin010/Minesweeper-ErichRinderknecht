import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class main {
    private static final int ROWS = 9;
    private static final int COLS = 9;
    private static final double BEGINNER_DENSITY = 0.12;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MSView view = new MSView(ROWS, COLS);
            MSBoard board = new MSBoard(ROWS, COLS, BEGINNER_DENSITY);
            new Controller(board, view, ROWS, COLS, BEGINNER_DENSITY);

            JFrame frame = new JFrame("Minesweeper");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(view);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
