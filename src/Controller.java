public class Controller {
    private MSBoard model;
    private final MSView view;
    private boolean gameOver;
    private int rows;
    private int cols;
    private double difficulty;

    public Controller(MSBoard model, MSView view, int rows, int cols, double difficulty) {
        this.model = model;
        this.view = view;
        this.rows = rows;
        this.cols = cols;
        this.difficulty = difficulty;
        this.gameOver = false;

        view.setController(this);
        view.resetBoard(rows, cols, model.getMineCount());
    }

    public void onReveal(int row, int col) {
        if (gameOver || model.isRevealed(row, col) || model.isFlagged(row, col)) {
            return;
        }

        view.startTimer();
        try {
            model.reveal(row, col);
        } catch (GameOverException exception) {
            gameOver = true;
            revealAll(false);
            view.stopTimer();
            view.setGameStatus("Game over - you hit a mine");
            return;
        }

        if (model.isWon()) {
            gameOver = true;
            revealAll(true);
            view.stopTimer();
            view.setGameStatus("You cleared the board!");
            return;
        }

        showRevealedCells();
    }

    public void onFlag(int row, int col) {
        if (gameOver || model.isRevealed(row, col)) {
            return;
        }
        boolean flagged = model.toggleFlag(row, col);
        view.setFlag(row, col, flagged);
        view.updateMineCount(model.getMineCount() - model.getFlagCount());
    }

    public void newGameForDifficulty(int level) {
        switch (level) {
            case 1:
                newGame(16, 16, main.E_DENSITY);
                break;
            case 2:
                newGame(16, 30, main.I_DENSITY);
                break;
            default:
                newGame(9, 9, main.B_DENSITY);
                break;
        }
    }

    public void restartGame() {
        newGame(rows, cols, difficulty);
    }

    private void newGame(int rows, int cols, double difficulty) {
        this.rows = rows;
        this.cols = cols;
        this.difficulty = difficulty;
        this.model = new MSBoard(rows, cols, difficulty);
        this.gameOver = false;
        view.resetBoard(rows, cols, model.getMineCount());
        view.setGameStatus("Find all the mines");
    }

    private void revealAll(boolean won) {
        for (int row = 0; row < model.getRows(); row++) {
            for (int col = 0; col < model.getCols(); col++) {
                if (model.isMine(row, col)) {
                    if (won) {
                        view.setFlag(row, col, true);
                    } else if (model.isFlagged(row, col)) {
                        view.showFlag(row, col);
                    } else if (model.isRevealed(row, col)) {
                        view.showExplodedMine(row, col);
                    } else {
                        view.showMine(row, col);
                    }
                } else if (model.isFlagged(row, col)) {
                    view.showBadFlag(row, col);
                } else {
                    view.showNumber(row, col, model.getAdjacentMineCount(row, col));
                }
            }
        }
        view.updateMineCount(won ? 0 : model.getMineCount() - model.getFlagCount());
    }

    private void showRevealedCells() {
        for (int row = 0; row < model.getRows(); row++) {
            for (int col = 0; col < model.getCols(); col++) {
                if (model.isRevealed(row, col)) {
                    view.showNumber(row, col, model.getAdjacentMineCount(row, col));
                }
            }
        }
    }
}
