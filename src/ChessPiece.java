public abstract class ChessPiece {
    protected String color;
    protected boolean check;

    public ChessPiece(String color) {
        this.color = color;
        check = true;
    }

    public String getColor() {
        return color;
    }

    public boolean getCheck() {
        return check;
    }

    public void setCheck(boolean check) {
        this.check = check;
    }

    public abstract boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn);

    public abstract String getSymbol();


}
