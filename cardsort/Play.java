import java.util.Scanner;

public class Play {
    private static final boolean TRUE = true;

    public static void main(String[] args){
        Scanner userIn = new Scanner(System.in);
        String cmd;
        Game game;

        // User inputs deck they wish to play with
        System.out.println("Input a deck: ");
        String deck = userIn.nextLine();
        game = new Game(deck.toLowerCase());

        System.out.println(game.toString());
        // Infinite loop where the game is played until quit
        while (TRUE){
        }
    }
}
