// arranges deck using a stack
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class Deck {

    private Stack<Card> cards;

    public Deck() {

        ArrayList<Card> newDeck = new ArrayList<>();
        // add four of each card to the deck 2 through 10
        for (int i = 2; i <= 10; i++) {
            for (int j = 0; j < 4; j++) {
                newDeck.add(new NumberCard(String.valueOf(i), i));
            }
        }
    
        // add four of each face card to the deck
        for (int i = 0; i < 4; i++) {
            newDeck.add(new FaceCard("Jack"));
            newDeck.add(new FaceCard("Queen"));
            newDeck.add(new FaceCard("King"));
        }
    
        // add four aces to the deck
        for (int i = 0; i < 4; i++) {
            newDeck.add(new AceCard());
        }

        Collections.shuffle(newDeck);
        cards = new Stack<>();
        cards.addAll(newDeck);
    }

    public Card dealCard() {
        return cards.pop();
    }
    public boolean hasCards() {
        return !cards.isEmpty();
    }
}