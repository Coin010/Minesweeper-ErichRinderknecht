import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Window;

public class MSView extends JPanel {
    private static final int TILE_GAP = 10;

    private Controller controller;
    private MSLabel[][] squares;
    private final JLabel flagCount = new JLabel("Mines: 0");
    private final JLabel elapsedTime = new JLabel("Time: 00:00");
    private final JLabel gameStatus = new JLabel("Find all the mines");
    private final JComboBox<String> difficultySelector =
            new JComboBox<>(new String[]{"Beginner", "Intermediate", "Expert"});
    private final JPanel boardPanel = new JPanel();
    private final JScrollPane boardScrollPane = new JScrollPane(boardPanel);
    private final Timer timer;
    private int secondsElapsed;

    public MSView(int rows, int cols) {
        setLayout(new BorderLayout(8, 8));
        setBackground(new Color(245, 247, 249));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 5));
        toolbar.setBackground(getBackground());
        JButton newGameButton = new JButton("New game");
        newGameButton.addActionListener(event -> {
            if (controller != null) {
                controller.restartGame();
            }
        });
        difficultySelector.addActionListener(event -> {
            if (controller != null) {
                controller.newGameForDifficulty(difficultySelector.getSelectedIndex());
            }
        });
        toolbar.add(flagCount);
        toolbar.add(elapsedTime);
        toolbar.add(new JLabel("Difficulty:"));
        toolbar.add(difficultySelector);
        toolbar.add(newGameButton);
        add(toolbar, BorderLayout.NORTH);

        gameStatus.setHorizontalAlignment(JLabel.CENTER);
        gameStatus.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        add(gameStatus, BorderLayout.SOUTH);

        boardPanel.setBackground(Color.black);
        boardScrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(boardScrollPane, BorderLayout.CENTER);

        timer = new Timer(1000, event -> {
            secondsElapsed++;
            updateElapsedTime();
        });
        resetBoard(rows, cols, 0);
    }

    public void resetBoard(int rows, int cols, int mineCount) {
        stopTimer();
        secondsElapsed = 0;
        updateElapsedTime();
        updateMineCount(mineCount);
        gameStatus.setText("Find all the mines");
        squares = new MSLabel[rows][cols];
        boardPanel.removeAll();
        boardPanel.setLayout(new BoxLayout(boardPanel, BoxLayout.Y_AXIS));
        int boardWidth = cols * MSLabel.TILE_SIZE + (cols - 1) * TILE_GAP;
        int boardHeight = rows * MSLabel.TILE_SIZE + (rows - 1) * TILE_GAP;
        boardPanel.setPreferredSize(new Dimension(boardWidth, boardHeight));

        for (int row = 0; row < rows; row++) {
            JPanel rowPanel = new JPanel();
            rowPanel.setLayout(new BoxLayout(rowPanel, BoxLayout.X_AXIS));
            rowPanel.setOpaque(false);
            for (int col = 0; col < cols; col++) {
                if (col > 0) {
                    rowPanel.add(Box.createHorizontalStrut(TILE_GAP));
                }
                MSLabel square = new MSLabel(row, col);
                if (controller != null) {
                    square.addMouseListener(new MousePlay(controller, square));
                }
                squares[row][col] = square;
                rowPanel.add(square);
            }
            boardPanel.add(rowPanel);
            if (row < rows - 1) {
                boardPanel.add(Box.createVerticalStrut(TILE_GAP));
            }
        }

        int width = Math.min(boardWidth, 720);
        int height = Math.min(boardHeight, 620);
        boardScrollPane.setPreferredSize(new Dimension(width, height));
        boardPanel.revalidate();
        boardPanel.repaint();
        revalidate();
        repaint();
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.pack();
        }
    }

    public void showNumber(int row, int col, int number) {
        squares[row][col].showNumber(number);
    }

    public void showMine(int row, int col) {
        squares[row][col].showMine();
    }

    public void showExplodedMine(int row, int col) {
        squares[row][col].showExplodedMine();
    }

    public void showBadFlag(int row, int col) {
        squares[row][col].showBadFlag();
    }

    public void showFlag(int row, int col) {
        setFlag(row, col, true);
    }

    public void setFlag(int row, int col, boolean flagged) {
        if (flagged) {
            squares[row][col].showFlag();
        } else {
            squares[row][col].showCovered();
        }
    }

    public void updateMineCount(int remaining) {
        flagCount.setText("Mines: " + remaining);
    }

    public void setGameStatus(String status) {
        gameStatus.setText(status);
    }

    public void startTimer() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    public void stopTimer() {
        timer.stop();
    }

    public void setController(Controller controller) {
        this.controller = controller;
    }

    private void updateElapsedTime() {
        elapsedTime.setText(String.format("Time: %02d:%02d",
                secondsElapsed / 60, secondsElapsed % 60));
    }
}
