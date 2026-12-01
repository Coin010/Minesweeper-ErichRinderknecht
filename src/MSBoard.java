import java.util.ArrayDeque;
import java.util.Random;

public class MSBoard {
    private final int rows;
    private final int cols;
    private final int mineCount;
    private final MSCell[][] squares;
    private final Random random;
    private int numRevealed;
    private int numFlagged;
    private boolean minesPlaced;
    private boolean gameOver;

    public MSBoard(int rows, int cols, double difficulty) {
        if (rows < 1 || cols < 1 || (long) rows * cols < 2) {
            throw new IllegalArgumentException("The board must have at least two cells.");
        }
        if (!Double.isFinite(difficulty) || difficulty <= 0.0 || difficulty >= 1.0) {
            throw new IllegalArgumentException("Difficulty must be a mine density between 0 and 1.");
        }

        this.rows = rows;
        this.cols = cols;
        this.mineCount = Math.max(1, Math.min(rows * cols - 1,
                (int) Math.round(rows * (double) cols * difficulty)));
        this.squares = new MSCell[rows][cols];
        this.random = new Random();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                squares[row][col] = new MSCell();
            }
        }
    }

    public void reveal(int row, int col) throws GameOverException {
        checkCoordinates(row, col);
        if (gameOver || squares[row][col].isRevealed() || squares[row][col].isFlagged()) {
            return;
        }

        if (!minesPlaced) {
            placeMines(row, col);
        }

        MSCell selected = squares[row][col];
        selected.reveal();
        if (selected.isMine()) {
            gameOver = true;
            throw new GameOverException("You revealed a mine.");
        }

        numRevealed++;
        if (selected.getAdjacentMines() == 0) {
            revealNeighbors(row, col);
        }

        if (isWon()) {
            gameOver = true;
        }
    }

    public void setFlag(int row, int col) {
        toggleFlag(row, col);
    }

    public boolean toggleFlag(int row, int col) {
        checkCoordinates(row, col);
        MSCell cell = squares[row][col];
        if (gameOver || cell.isRevealed()) {
            return cell.isFlagged();
        }

        boolean flagged = cell.toggleFlag();
        numFlagged += flagged ? 1 : -1;
        return flagged;
    }

    private void placeMines(int safeRow, int safeCol) {
        int placed = 0;
        while (placed < mineCount) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);
            if ((row == safeRow && col == safeCol) || squares[row][col].isMine()) {
                continue;
            }
            squares[row][col].setAsMine();
            placed++;
        }

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (!squares[row][col].isMine()) {
                    squares[row][col].setAdjacentMines(countAdjacentMines(row, col));
                }
            }
        }
        minesPlaced = true;
    }

    private void revealNeighbors(int row, int col) {
        ArrayDeque<int[]> pending = new ArrayDeque<>();
        pending.add(new int[]{row, col});

        while (!pending.isEmpty()) {
            int[] current = pending.removeFirst();
            for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
                for (int colOffset = -1; colOffset <= 1; colOffset++) {
                    int nextRow = current[0] + rowOffset;
                    int nextCol = current[1] + colOffset;
                    if (!isInside(nextRow, nextCol)) {
                        continue;
                    }

                    MSCell neighbor = squares[nextRow][nextCol];
                    if (neighbor.isRevealed() || neighbor.isFlagged() || neighbor.isMine()) {
                        continue;
                    }
                    neighbor.reveal();
                    numRevealed++;
                    if (neighbor.getAdjacentMines() == 0) {
                        pending.addLast(new int[]{nextRow, nextCol});
                    }
                }
            }
        }
    }

    private int countAdjacentMines(int row, int col) {
        int count = 0;
        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {
            for (int colOffset = -1; colOffset <= 1; colOffset++) {
                int neighborRow = row + rowOffset;
                int neighborCol = col + colOffset;
                if ((rowOffset != 0 || colOffset != 0)
                        && isInside(neighborRow, neighborCol)
                        && squares[neighborRow][neighborCol].isMine()) {
                    count++;
                }
            }
        }
        return count;
    }

    private boolean isInside(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    private void checkCoordinates(int row, int col) {
        if (!isInside(row, col)) {
            throw new IndexOutOfBoundsException("Cell is outside the board: (" + row + ", " + col + ")");
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getMineCount() {
        return mineCount;
    }

    public int getFlagCount() {
        return numFlagged;
    }

    public int getAdjacentMineCount(int row, int col) {
        checkCoordinates(row, col);
        return squares[row][col].getAdjacentMines();
    }

    public boolean isMine(int row, int col) {
        checkCoordinates(row, col);
        return squares[row][col].isMine();
    }

    public boolean isFlagged(int row, int col) {
        checkCoordinates(row, col);
        return squares[row][col].isFlagged();
    }

    public boolean isRevealed(int row, int col) {
        checkCoordinates(row, col);
        return squares[row][col].isRevealed();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWon() {
        return numRevealed == rows * cols - mineCount;
    }
}
