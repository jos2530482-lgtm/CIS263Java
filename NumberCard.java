// child class of Card and implements Value interface
public class NumberCard extends Card implements Value {

    public NumberCard(String rank, int value) {
        super(rank, value);
    }
    // overrides method getValue() method inherited from Card.java
    @Override
    public int getValue() {
        return super.getValue();
    }
}