import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards;

    public Deck() {
        this.cards = new ArrayList<>();
        initializeDeck();
    }

    private void initializeDeck () {
        for (Suit suit: Suit.values()) {
            for (Rank rank: Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    public void shuffleCards () {
        Collections.shuffle(cards);
    }

    public Card dealCard () {
        if (cards.isEmpty()) {
            throw new IllegalStateException("Deck is Empty");
        }

        return cards.removeFirst();
    }

    public int getSize() {
        return  cards.size();
    }

    public void resetDeck () {
        cards.clear();
        initializeDeck();
    }
}
