import java.util.ArrayList;

public class Players {

    private String name;
    private double cash;
    private ArrayList<Card> hand;
    private boolean stayed;
    private boolean busted;

    // Overloaded constructor for Players class
    public Players(String name) {
        this.name = name;
        this.cash = 100.0;
        this.hand = new ArrayList<>();
    }
    // Overloaded constructor for Players class
    public Players(String name, double cash) {
        this.name = name;
        this.cash = cash;
        this.hand = new ArrayList<>();
    }
    public String getName() {
        return name;
    }
    public double getCash() {
        return cash;
    }
    public void addCash(double amount) {
        cash += amount;
    }
    public void subtractCash(double amount) {
        cash -= amount;
    }
    public void addCard(Card card) {
        hand.add(card);
    }
    public ArrayList<Card> getHand() {
        return hand;
    }
    public int getHandTotal() {
        int total = 0;
        int aceCount = 0;

        for (Card card : hand) {
            total += card.getValue();
            if (card instanceof AceCard) {
                aceCount++;
            }
        }
        // if ace busts ace = 1
        while (total > 21 && aceCount > 0) {
            total -= 10; // Convert ace from 11 to 1
            aceCount--;
        }
        return total;
    }
    public boolean hasStayed() {
        return stayed;
    }
    public boolean isBusted() {
        return busted;
    }
    public void stay() {
        stayed = true;
    }
    public void bust() {
        busted = true;
    }
    public void resetHand() {
        hand.clear();
        stayed = false;
        busted = false;
    }
}