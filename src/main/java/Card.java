public class Card {
    private final Rank rank;
    private final Suit suit;

    public Card(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    // returns the char
    public char getSymbol () {
        return suit.getSymbol();
    }

    public int getCardValue() {
        return switch (rank) {
            case ACE -> 11;
            case JACK, KING, QUEEN, TEN -> 10;
            case NINE -> 9;
            case EIGHT -> 8;
            case SEVEN -> 7;
            case SIX -> 6;
            case FIVE -> 5;
            case FOUR -> 4;
            case THREE -> 3;
            case TWO -> 2;
        };
    }

    @Override
    public String toString() {
        return getCardValue() + "" + getSymbol();
    }
}
