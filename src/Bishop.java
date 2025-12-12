public class Bishop extends ChessPiece {
    public Bishop(String color) {
        super(color);
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        int modLine, modColumn;
        if (toLine - line > 0) {
            modLine = 1;
        } else modLine = -1;
        if (toColumn - column > 0) {
            modColumn = 1;
        } else modColumn = -1;

        int rangeForward = Math.abs(line - toLine);
        int rangeSide = Math.abs(column - toColumn);
        if (rangeForward == rangeSide) { // по диагонали
            if (chessBoard.figureAt(toLine, toColumn) == null) { //если клетка, на которую ходим - пустая, то
                for (int i = 1; i < rangeForward; i++) {//Проверяем есть ли на пути другие фигуры
                    if (chessBoard.figureAt(line + modLine * i, column + modColumn * i) != null) {
                        return false;// если есть - не ходим
                    }
                }
                check = false;
                return true;//если нет - ходим
            } else if (chessBoard.figureAt(toLine, toColumn).getColor().equals(color)) { //Если на клетке фигура того же цвета
                return false;//не ходим
            }
            else
            {
                for (int i = 1; i < rangeForward; i++) {//Проверяем есть ли на пути другие фигуры
                    if (chessBoard.figureAt(line + modLine * i, column + modColumn * i) != null) {
                        return false;// если есть - не ходим
                    }
                }
                check = false;
                return true;//если нет - ходим

            }
        }
        return false;
    }

    @Override
    public String getSymbol() {
        return "B";
    }
}
