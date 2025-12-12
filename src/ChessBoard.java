import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ChessBoard {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_WHITE_BG = "\u001B[48;5;246m";
    public static final String ANSI_BLACK_BG = "\u001B[48;5;239m";
    public static final String ANSI_MOVED_TO_BG = "\u001B[48;5;033m";
    public static final String ANSI_MOVED_FROM_BG = "\u001B[48;5;026m";
    public static final String ANSI_WHITE_TEXT = "\u001B[38;5;255m";
    public static final String ANSI_BLACK_TEXT = "\u001B[38;5;232m";

    private boolean someoneWon;
    private ChessPiece[][] board = new ChessPiece[8][8];
    private String nowPlayer;
    private int lastMovedFromI = 10;
    private int lastMovedFromJ;
    private int lastMovedToI;
    private int lastMovedToJ;


    /*
    [ ][A][B][C][D][E][F][G][H][ ]
    [1]                        [ ]WHITES
    [2]                        [ ]
    [3]                        [ ]
    [4]                        [ ]
    [5]                        [ ]
    [6]                        [ ]
    [7]                        [ ]
    [8]                        [ ]BLACKS
    [ ][ ][ ][ ][ ][ ][ ][ ][ ][ ]
       [R][H][B][Q][K][B][H][R]
    [ ][0][1][2][3][4][5][6][7][ ] -> i
    [0]                        [ ]
    [1]                        [ ]
    [2]                        [ ]
    [3]                        [ ]
    [4]                        [ ]
    [5]                        [ ]
    [6]                        [ ]
    [7]                        [ ]
    [ ][ ][ ][ ][ ][ ][ ][ ][ ][ ]
     |
     j


    */

    public ChessBoard() {
        nowPlayer = "White";
        reset();
    }

    public String moveToPosition(String position) {
        if(position.length() != 4) {
            return "error";
        }
        Pattern p = Pattern.compile("[A-H][1-8][A-H][1-8]");
        Matcher m = p.matcher(position);
        if(!m.find()) {
            return "error";
        }
        if(someoneWon) {
            return "error";
        }
        return moveToPosition(getLine(position.substring(0,2)), getColumn(position.substring(0,2)), getLine(position.substring(2,4)), getColumn(position.substring(2,4)));
    }

    public String moveToPosition(int line, int column, int toLine, int toColumn) {
        if(someoneWon) {
            return "error";
        }
        if (
                toLine <= board.length && toColumn <= board.length &&//ход совершается не за пределы доски
                (toLine != line || toColumn != column) &&//не на месте
                board[line][column] != null && //ходит не пустая клетка
                board[line][column].getColor().equals(nowPlayer) && //ходит правильный игрок
                board[line][column].canMoveToPosition(this, line, column, toLine, toColumn) //фигура может совершить ход
        ) {
            board[toLine][toColumn] = board[line][column];
            board[line][column] = null;
            if(nowPlayer.equals("White")) {
                nowPlayer = "Black";
            }
            else {
                nowPlayer = "White";
            }
            switch (whoIsWon()) {
                case "nobody": {
                    lastMovedFromI = line;
                    lastMovedFromJ = column;
                    lastMovedToI = toLine;
                    lastMovedToJ = toColumn;
                    return "ok";
                }
                case "white": {
                    lastMovedFromI = line;
                    lastMovedFromJ = column;
                    lastMovedToI = toLine;
                    lastMovedToJ = toColumn;
                    someoneWon = true;
                    return "white";
                }
                case "black": {
                    lastMovedFromI = line;
                    lastMovedFromJ = column;
                    lastMovedToI = toLine;
                    lastMovedToJ = toColumn;
                    someoneWon = true;
                    return "black";
                }
            }
        }
        return "error";
    }

    public void castling(String rookPos) {
        switch(rookPos) {
            case "A1": {
                board[0][3] = board[0][0];
                board[0][3].setCheck(false);
                board[0][0] = null;
                break;
            }
            case "H1": {
                board[0][5] = board[0][7];
                board[0][5].setCheck(false);
                board[0][7] = null;
                break;
            }
            case "A8": {
                board[7][3] = board[7][0];
                board[7][3].setCheck(false);
                board[7][0] = null;
                break;
            }
            case "H8": {
                board[7][5] = board[7][7];
                board[7][5].setCheck(false);
                board[7][7] = null;
                break;
            }
        }
    }

    public void setFigureAt(ChessPiece figure, String position) {
        board[getLine(position)][getColumn(position)] = figure;
    }

    public int getLine(String position) {
        return Integer.parseInt(position.substring(1,2)) - 1;
    }

    public int getColumn(String position) {
        return position.charAt(0) - 65;
    }

    public ChessPiece figureAt(int line, int column) {
        return board[line][column];
    }

    public String getNowPlayer() {
        if(someoneWon) {
            return null;
        } else {
            return nowPlayer;
        }
    }

    public void printBoard() {
        String bgColor = "";
        System.out.println(" A  B  C  D  E  F  G  H  ");
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if((i+j)%2 == 0) {
                    bgColor = ANSI_BLACK_BG;
                }
                else {
                    bgColor = ANSI_WHITE_BG;
                }
                if(lastMovedFromI != 10) {
                    if (i == lastMovedFromI && j == lastMovedFromJ) {
                        bgColor = ANSI_MOVED_FROM_BG;
                    } else if (i == lastMovedToI && j == lastMovedToJ) {
                        bgColor = ANSI_MOVED_TO_BG;
                    }
                }
                if(board[i][j] != null) {
                    if(board[i][j].getColor().equals("White")) {
                        System.out.print(bgColor + ANSI_WHITE_TEXT + " " + board[i][j].getSymbol()  + " " + ANSI_RESET + ANSI_RESET);
                    }
                    else {
                        System.out.print(bgColor + ANSI_BLACK_TEXT + " " + board[i][j].getSymbol()  + " " + ANSI_RESET + ANSI_RESET);
                    }

                }
                else {
                    System.out.print(bgColor + "   " + ANSI_RESET);
                }
            }
            System.out.println(" " + (i+1));
        }
    }

    public void reset() {
        lastMovedFromI = 10;
        nowPlayer = "White";
        someoneWon = false;
        board[0][0] = new Rook("White");   board[1][0] = new Pawn("White"); board[6][0] = new Pawn("Black"); board[7][0] = new Rook("Black");
        board[0][1] = new Horse("White");  board[1][1] = new Pawn("White"); board[6][1] = new Pawn("Black"); board[7][1] = new Horse("Black");
        board[0][2] = new Bishop("White"); board[1][2] = new Pawn("White"); board[6][2] = new Pawn("Black"); board[7][2] = new Bishop("Black");
        board[0][3] = new Queen("White");  board[1][3] = new Pawn("White"); board[6][3] = new Pawn("Black"); board[7][3] = new Queen("Black");
        board[0][4] = new King("White");   board[1][4] = new Pawn("White"); board[6][4] = new Pawn("Black"); board[7][4] = new King("Black");
        board[0][5] = new Bishop("White"); board[1][5] = new Pawn("White"); board[6][5] = new Pawn("Black"); board[7][5] = new Bishop("Black");
        board[0][6] = new Horse("White");  board[1][6] = new Pawn("White"); board[6][6] = new Pawn("Black"); board[7][6] = new Horse("Black");
        board[0][7] = new Rook("White");   board[1][7] = new Pawn("White"); board[6][7] = new Pawn("Black"); board[7][7] = new Rook("Black");
        for(int i = 3; i < 6; i++) {
            for(int j = 0; j < 8; j++) {
                board[i][j] = null;
            }
        }
    }

    public String whoIsWon() {
        boolean white = false;
        boolean black = false;
        for(int i = 0; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if(board[i][j] != null) {
                    if (board[i][j].getSymbol().equals("K") && board[i][j].getColor().equals("White")) {
                        white = true;
                    }
                    if (board[i][j].getSymbol().equals("K") && board[i][j].getColor().equals("Black")) {
                        black = true;
                    }
                }
            }
        }
        if(white && black) {
            return "nobody";
        } else if(white) {
            return "white";
        } else return "black";

    }

    public boolean checkPos(String pos) {
        return true;
    }

}
