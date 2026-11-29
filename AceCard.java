// child class of Card and implements Value interface
public class AceCard extends Card implements Value {

    public AceCard() {
        super("Ace", 11);
    }
    // overrides method getValue() method inherited from Card.java
    @Override
    public int getValue() {
        return 11;
    }
}