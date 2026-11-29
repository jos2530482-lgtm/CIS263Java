// Parent class for NumberCard, FaceCard, and AceCard classes
public class Card {

    private String rank;
    private int value;

    public Card(String rank, int value) {
        this.rank = rank;
        this.value = value;
    }
    public String getRank() {
        return rank;
    }
    public int getValue() {
        return value;
    }
    
}