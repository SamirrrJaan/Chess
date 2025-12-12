public class King extends ChessPiece {
    public King(String color) {
        super(color);
    }

    @Override
    public boolean canMoveToPosition(ChessBoard chessBoard, int line, int column, int toLine, int toColumn) {
        int rangeForward = Math.abs(line - toLine);
        int rangeSide = Math.abs(column - toColumn);

        //Рокировка белых
        if(
                ( line == 0 && column == 4 && check && color.equals("White") ) && //Если белый король стоит на начальном месте E1 и не ходил
                (
                    (   (toLine == 0 && toColumn == 2) && //и он ходит на C1
                        chessBoard.figureAt(0,0).getSymbol().equals("R") &&//на A1 стоит ладья
                        chessBoard.figureAt(0,0).getCheck() &&//она не ходила
                        chessBoard.figureAt(0,0).getColor().equals("White") &&//и её цвет белый
                        (       //И на B1, C1 и D1 никого нет
                                chessBoard.figureAt(0,1) == null &&
                                chessBoard.figureAt(0,2) == null &&
                                chessBoard.figureAt(0,3) == null
                        )
                    )
                    ||//или
                    (   (toLine == 0 && toColumn == 6) && //он ходит на G1
                        chessBoard.figureAt(0,7).getSymbol().equals("R") &&//на H1 стоит ладья
                        chessBoard.figureAt(0,7).getCheck() &&//она не ходила
                        chessBoard.figureAt(0,7).getColor().equals("White") &&//и её цвет белый
                            (       //И на F1 и G1 никого нет
                                chessBoard.figureAt(0,5) == null &&
                                chessBoard.figureAt(0,6) == null
                            )
                    )
                )
        ) {
            if(toColumn == 2) {
                chessBoard.castling("A1");
            }
            else {
                chessBoard.castling("H1");
            }
            check = false;
            return true;
        }

        //Рокировка чёрных
        if(
                ( line == 7 && column == 4 && check && color.equals("Black") ) && //Если чёрный король стоит на начальном месте E8 и не ходил
                (
                    (   (toLine == 7 && toColumn == 2) && //и он ходит на C8
                        chessBoard.figureAt(7,0).getSymbol().equals("R") &&//на A8 стоит ладья
                        chessBoard.figureAt(7,0).getCheck() &&//она не ходила
                        chessBoard.figureAt(7,0).getColor().equals("Black") &&//и её цвет чёрный
                        (       //И на B8, C8 и D8 никого нет
                            chessBoard.figureAt(7,1) == null &&
                            chessBoard.figureAt(7,2) == null &&
                            chessBoard.figureAt(7,3) == null
                        )
                    )
                    ||//или
                    (   (toLine == 7 && toColumn == 6) && //он ходит на G8
                        chessBoard.figureAt(7,7).getSymbol().equals("R") &&//на H8 стоит ладья
                        chessBoard.figureAt(7,7).getCheck() &&//она не ходила
                        chessBoard.figureAt(7,7).getColor().equals("Black") &&//и её цвет чёрный
                        (       //И на F8 и G8 никого нет
                            chessBoard.figureAt(7,5) == null &&
                            chessBoard.figureAt(7,6) == null
                        )
                    )
                )
        ) {
            if(toColumn == 2) {
                chessBoard.castling("A8");
            }
            else {
                chessBoard.castling("H8");
            }
            check = false;
            return true;
        }




        //Обычный ход
        if(
            rangeForward < 2 && rangeSide < 2 && //Если не слишком далеко уходит и
            (
                chessBoard.figureAt(toLine, toColumn) == null || //Если куда ходим пусто
                !( chessBoard.figureAt(toLine, toColumn).getColor().equals(color) ) //или там враг
            )
        ) {
            check = false;
            return true;
        }
        else return false;
    }

    @Override
    public String getSymbol() {
        return "K";
    }
}
