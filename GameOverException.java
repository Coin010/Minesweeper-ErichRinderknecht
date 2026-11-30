public class GameOverException extends Exception {
    private String WIN;
    private String LOSE;
    public GameOverException(String message) {
        super(message);
    }
}
