import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CardTest {
    @Test
    @DisplayName("Store correct card value")
    void getCardValue () {
        Card card = new Card(Rank.EIGHT, Suit.CLUBS);

        int cardValue = card.getCardValue();

        assertEquals(8, cardValue);
    }

    @Test
    @DisplayName("Jack, Queen, King should return 10")
    void getCardValueForCourtCard() {
        assertEquals(10, new Card(Rank.JACK, Suit.CLUBS).getCardValue());
        assertEquals(10, new Card(Rank.QUEEN, Suit.CLUBS).getCardValue());
        assertEquals(10, new Card(Rank.KING, Suit.CLUBS).getCardValue());
    }

    @Test
    @DisplayName("to string is human-readable")
    void printCard () {
        Card card = new Card(Rank.EIGHT, Suit.CLUBS);
        String result = card.toString();
        assertEquals("8♣", result);
    }
}
