import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Image;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Font;
import java.net.URL;

public class MSLabel extends JLabel {
    public static final int TILE_SIZE = 32;
    private static final int MAX_ADJACENT_MINES = 8;
    private static final Color COVERED_BACKGROUND = new Color(192, 192, 192);
    private static final Color[] NUMBER_BACKGROUNDS = {
            new Color(238, 238, 238),
            new Color(217, 234, 247),
            new Color(223, 240, 216),
            new Color(250, 219, 216),
            new Color(232, 218, 239),
            new Color(253, 235, 208),
            new Color(214, 234, 248),
            new Color(229, 231, 233),
            new Color(245, 183, 177)
    };

    private static final Icon COVERED_ICON = loadIcon("Blank.png");
    private static final Icon FLAG_ICON = loadIcon("Flag.png");
    private static final Icon BAD_FLAG_ICON = loadIcon("BadFlag.png");
    private static final Icon BOMB_ICON = loadIcon("Bomb.png");
    private static final Icon EXPLODE_ICON = loadIcon("Explode.png");
    private final int row;
    private final int col;

    public MSLabel(int row, int col) {
        this.row = row;
        this.col = col;
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        setOpaque(true);
        setBorder(BorderFactory.createEmptyBorder());
        Dimension tileSize = new Dimension(TILE_SIZE, TILE_SIZE);
        setMinimumSize(tileSize);
        setPreferredSize(tileSize);
        setMaximumSize(tileSize);
        setSize(tileSize);
        showCovered();
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void showNumber(int number) {
        if (number < 0 || number > MAX_ADJACENT_MINES) {
            throw new IllegalArgumentException("Number must be between 0 and 8.");
        }
        setIcon(null);
        setText(number == 0 ? null : Integer.toString(number));
        setBackground(NUMBER_BACKGROUNDS[number]);
        setForeground(Color.BLACK);
        setFont(getFont().deriveFont(Font.BOLD, 16f));
        setToolTipText(number == 0 ? "Empty cell" : number + " adjacent mine(s)");
    }

    public void showMine() {
        showIcon(BOMB_ICON);
        setToolTipText("Mine");
    }

    public void showExplodedMine() {
        showIcon(EXPLODE_ICON);
        setToolTipText("Mine that ended the game");
    }

    public void showFlag() {
        showIcon(FLAG_ICON);
        setToolTipText("Flagged");
    }

    public void showBadFlag() {
        showIcon(BAD_FLAG_ICON);
        setToolTipText("Incorrect flag");
    }

    public void showCovered() {
        showIcon(COVERED_ICON);
        setToolTipText("Covered cell");
    }

    private void showIcon(Icon icon) {
        setText(null);
        setIcon(icon);
        setBackground(COVERED_BACKGROUND);
        setForeground(Color.BLACK);
        setFont(getFont().deriveFont(Font.PLAIN, 12f));
    }

    private static Icon loadIcon(String filename) {
        URL resource = MSLabel.class.getResource("/" + filename);
        if (resource == null) {
            throw new IllegalStateException("Missing Minesweeper icon resource: " + filename);
        }
        Image image = new ImageIcon(resource).getImage()
                .getScaledInstance(TILE_SIZE, TILE_SIZE, Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }
}
