// child class of Card and implements Value interface
public class FaceCard extends Card implements Value {

    public FaceCard(String rank) {
        super(rank, 10);
    }
    // overrides method getValue() method inherited from Card.java
    @Override
    public int getValue() {
        return 10;
    }
}