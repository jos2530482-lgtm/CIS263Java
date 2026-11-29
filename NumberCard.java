// child class of Card and implements Value interface
public class NumberCard extends Card implements Value {

    public NumberCard(String rank, int value) {
        super(rank, value);
    }
    // override method
    @Override
    public int getValue() {
        return super.getValue();
    }
}