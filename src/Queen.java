public class Queen extends ChessPiece {
    public Queen(String color) {
        super(color);
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        //Королева ходит или как ладья, или как слон
        //Ладья
        int rangeForward = Math.abs(line - toLine);
        int rangeSide = Math.abs(column - toColumn);
        int modLine, modColumn;//модификаторы для направления проверки
        if (toLine - line > 0) {
            modLine = 1;
        } else modLine = -1;
        if (toColumn - column > 0) {
            modColumn = 1;
        } else modColumn = -1;

        if( (rangeForward == 0 && rangeSide != 0) || (rangeForward != 0 && rangeSide == 0) ) {//если по линии или столбцу
            if(
                    chessBoard.figureAt(toLine, toColumn) == null || //Если куда ходим пусто
                            !( chessBoard.figureAt(toLine, toColumn).getColor().equals(color) )//или там враг
            ) {
                for (int i = 1; i < rangeForward; i++) {//Проверяем есть ли на пути другие фигуры, если ход по линии.
                    // Если ход по столбцу, то не пройдёт
                    if (chessBoard.figureAt(line + modLine * i, column) != null) {
                        return false;// если есть - не ходим
                    }
                }
                //Поэтому отдельно проверяем по столбцу
                for (int i = 1; i < rangeSide; i++) {
                    if (chessBoard.figureAt(line, column + modColumn * i) != null) {
                        return false;// если есть - не ходим
                    }
                }
                //Если проверки пройдены, то ходим.
                check = false;
                return true;
            }
            else return false;
        }
        //Слон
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
        return "Q";
    }
}
