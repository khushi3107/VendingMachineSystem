package CommonEnum;

public enum Coin {
    ONE_RUPEE(1),
    TWO_RUPEES(2),
    FIVE_RUPEES(5);

    int value;
    Coin(int value) {
        this.value = value;
    }

    public int getValue(){
        return this.value;
    }
}
