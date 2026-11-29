// child class of Card and implements Value interface
public class AceCard extends Card implements Value {

    public AceCard() {
        super("Ace", 11);
    }
    // override method
    @Override
    public int getValue() {
        return 11;
    }
}