import java.io.IOException;

/**
 * Handles the game
 */
public class Game{
    Deck deck;

    public Game (String deck){
        this.deck = new Deck<>();
        // Makes a deck given the choice of deck
        switch (deck){
            case "standard": // Same as default
                // Add 30 Chad Generic
                for (int n = 0; n < 30; n++){
                    this.deck.push(Card.CHAD_GENERIC);
                }
                // Add 10 Jackovire
                for (int n = 0; n < 10; n++){
                    this.deck.push(Card.JACKOVIRE);
                }
                // Add 9 Cyndreus
                for (int n = 9; n > 0; n--){
                    this.deck.push(Card.CYNDREUS);
                }
                // Add 1 Jesus
                this.deck.push(Card.JESUS);
                break;

            default: // Same as standard
                // Add 30 Chad Generic
                for (int n = 0; n < 30; n++){
                    this.deck.push(Card.CHAD_GENERIC);
                }
                // Add 10 Jackovire
                for (int n = 0; n < 10; n++){
                    this.deck.push(Card.JACKOVIRE);
                }
                // Add 9 Cyndreus
                for (int n = 9; n > 0; n--){
                    this.deck.push(Card.CYNDREUS);
                }
                // Add 1 Jesus
                this.deck.push(Card.JESUS);
                break;
        }
        this.deck.shuffle();
    }

    /**
     * Adds a card to the deck
     * @throws IOException
     */
    public void addCard(String in) throws IOException{
        Card card;
        switch (in){
            case "hunam":
                card = Card.HUNAM;
                break;

            case "iztoz":
                card = Card.IZTOZ;
                break;

            case "jackovire":
                card = Card.JACKOVIRE;
                break;

            case "chad_generic":
                card = Card.CHAD_GENERIC;
                break;
            
            case "jesus":
                card = Card.JESUS;
                break;

            case "cyndreus":
                card = Card.CYNDREUS;
                break;

            case "freya":
                card = Card.FREYA;
                break;

            default:
                throw new IOException();
        }
        deck.push(card);
    }

    /**
     * Calls the reverse function of Deck
     */
    public void reverseDeck(){
        deck.reverse();
    }

    /**
     * Prints the current status of the game
     * What cards exist in player's hand and what's in play
     * @return retVal
     */
    public String printStat(){
        String retVal = "";


        return retVal;
    }

    /**
     * Returns a String representation of the information active in the game
     */
    @Override
    public String toString (){
        String retStr = deck.toString();
        return retStr;
    }

    public String toStringShuffle() {
        String retStr = "";
        deck.shuffle();
        System.out.println("Testing Shuffle");
        for (int n = 0; n < 50; n++){
            if (deck.peek() != null){
                retStr += "CardType: " + deck.pop().getType() + "\n";
            } else {
                retStr += "THERE'S A NULL VALUE HERE!!!\n";
            }
        }
        return retStr;
    }
}