import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean go = true;
        Scanner s = new Scanner(System.in);
        String move = "";
        System.out.println("Commands: " + "\n" +
                "RESET - restarts the game(use it after someone won)" + "\n" +
                "STOP - to stop the game(and program)" + "\n" +
                "to make a move just write it like this:" + "\n" +
                "A2A4 - 'A2' - which figure you want to move, 'A4' - where do you want to move it.");
        ChessBoard test = new ChessBoard();
        test.reset();
        test.printBoard();

        while(go) {
            if(test.getNowPlayer() == null) {
                System.out.println("The game was ended, use RESET to restart the game or use STOP to stop it.");
            }
            else {
                System.out.println("Now turn: " + test.getNowPlayer());
            }
            move = s.next();
            if(move.equals("STOP")) {
                System.out.println("The game was stopped.");
                go = false;
            }
            if(move.equals("RESET")) {
                System.out.println("The game was restarted");
                test.reset();
                test.printBoard();
            }
            else {
                switch (test.moveToPosition(move)) {
                    case "ok" : {
                        System.out.println("The figure was moved");
                        break;
                    }
                    case "error" : {
                        System.out.println("Something went wrong, please try again");
                        break;
                    }
                    case "white" : {
                        System.out.println("The whites won!");
                        break;
                    }
                    case "black" : {
                        System.out.println("The blacks won!");
                        break;
                    }
                }
                test.printBoard();
            }
        }
    }
}
