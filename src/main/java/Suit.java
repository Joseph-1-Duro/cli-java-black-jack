public enum Suit {
    SPADES('♠'),
    DIAMONDS('♦'),
    CLUBS('♣'),
    HEARTS('♥');

    private final char suit;

    Suit (char suit) {
        this.suit = suit;
    }

    public char getSymbol() {
        return suit;
    }
}
