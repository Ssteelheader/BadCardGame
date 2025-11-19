public class test {
    public static void main(String[] args){
        Game play = new Game("standard");
        Field field = new Field();
        Deck hand = new Deck<>();




        hand.push(Card.JESUS);
        hand.push(Card.IZTOZ);
        hand.push(Card.FREYA);
        hand.push(Card.CHAD_GENERIC);
        field.add(hand.pop());
        field.add(hand.pop());
        field.add(hand.pop());
        field.add(hand.pop());

        System.out.println(field.toString());
    }
}

