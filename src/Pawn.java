public class Pawn extends ChessPiece {

    public Pawn(String color) {
        super(color);
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) { //Проверка не за границы ли в другом месте
        if(chessBoard.figureAt(line,column).getColor().equals("White") && (toLine - line) > 0 ) { //В правильную ли сторону идёт пешка
        }
        else if (chessBoard.figureAt(line,column).getColor().equals("Black") && (toLine - line) < 0) {
        }
        else { return false; }

        int rangeForward = Math.abs(line - toLine);
        int rangeSide = Math.abs(column - toColumn);
        if( rangeForward == 1 || rangeForward == 2) { //не слишком ли далеко, или не на месте
            if(( rangeSide == 1 && rangeForward == 1 ) || rangeSide == 0) {//вправо\влево только на 1(и вперед на 1) или 0
                switch (rangeForward) {
                    case 1: {
                        switch (rangeSide) {
                            case 0: {
                                if(chessBoard.figureAt(toLine, toColumn) == null ) {
                                    check = false;
                                    return true;
                                }
                                break;
                            }
                            case 1: {
                                if(chessBoard.figureAt(toLine, toColumn) != null && !(chessBoard.figureAt(toLine, toColumn).getColor().equals(color)) ) {
                                    check = false;
                                    return true;
                                }
                                break;
                            }
                        }
                        break;
                    }
                    case 2: {
                        if(chessBoard.figureAt(toLine, toColumn) == null && chessBoard.figureAt((line+toLine)/2, (toColumn)) == null && check) {
                            check = false;
                            return true;
                        }
                        break;
                    }

                }

            }

        }
        return false;
    }

    @Override
    public String getSymbol() {
        return "P";
    }
}
