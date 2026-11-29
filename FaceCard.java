// child class of Card and implements Value interface
public class FaceCard extends Card implements Value {

    public FaceCard(String rank) {
        super(rank, 10);
    }
    // override method
    @Override
    public int getValue() {
        return 10;
    }
}