public class MSCell {
    private boolean mine;
    private boolean flagged;
    private boolean revealed;
    private int adjacentMines;

    public boolean isMine() {
        return mine;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public int getAdjacentMines() {
        return adjacentMines;
    }

    public void setAsMine() {
        mine = true;
    }

    public boolean toggleFlag() {
        flagged = !flagged;
        return flagged;
    }

    void reveal() {
        revealed = true;
        flagged = false;
    }

    void setAdjacentMines(int adjacentMines) {
        this.adjacentMines = adjacentMines;
    }
}
