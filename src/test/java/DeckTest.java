import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import  static  org.junit.jupiter.api.Assertions.*;

public class DeckTest {
    private Deck deck;

    @BeforeEach
    void setDeck() {
        deck = new Deck(); // fresh deck before each test;
    }

    @Test
    @DisplayName("Deck size is 52")
    void deckSize52() {
        assertEquals(52, deck.getSize());
    }

    @Test
    @DisplayName("Draw should not return consecutive duplicate card")
    void drawNotConsecutive() {
        Card firstCard = deck.dealCard();
        Card secondCard = deck.dealCard();

        assertNotEquals(firstCard, secondCard);
    }

    @Test
    @DisplayName("After drawing all cards, deck is empty")
    void drawAllCards () {
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }

        assertEquals(0, deck.getSize());
    }
}
