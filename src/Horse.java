public class Horse extends ChessPiece {

    public Horse(String color) {
        super(color);
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        int rangeForward = Math.abs(line - toLine);
        int rangeSide = Math.abs(column - toColumn);
        if((rangeForward == 1 && rangeSide == 2) || (rangeForward == 2 && rangeSide == 1)) {//Если траектория как у коня -
            if( (chessBoard.figureAt(toLine, toColumn)) != null)   { // На клетке, куда ходит кто-то есть?
                if(chessBoard.figureAt(toLine, toColumn).getColor().equals(color)) { //если не пустая, проверяем какого цвета
                    return false;//если цвет такой же, то не ходим
                }
                else {
                    check = false;
                    return true;
                }//если цвет другой - ходим
            }
            else {
                check = false;
                return true;//если клетка пустая - ходим
            }
        }
        return false;//по сути недостижимо
    }

    @Override
    public String getSymbol() {
        return "H";
    }
}
