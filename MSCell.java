public class MSCell {

    private boolean isMine;
    private boolean isFlagged;



    public MSCell(){
        isFlagged = false;
    }

    public boolean isMine(){
        return isMine;
    }
    public boolean isFlagged(){
        return isFlagged;
    }

    public void setAsMine() {
        isMine = true;
    }

    public boolean toggleFlag() {
        return !isFlagged;
    }
}
