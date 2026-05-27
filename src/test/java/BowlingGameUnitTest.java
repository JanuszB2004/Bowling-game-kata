import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import pl.janusz.badelski.Game;

class BowlingGameUnitTest {
    private Game game;

    @BeforeEach
    void setUp() { // Tworzenie nowej gry przed każdym z testów
        game = new Game();
    }

    @Test
    void gutterGame(){ // Wszystkie rzuty trafiły do rynny
        for (int i = 0; i < 20; i ++){
            game.roll(0);
        }
        assertEquals(0, game.score());
    }

    @Test
    void openGame(){ // Suma punktów w jednej rundzie jest mniejsza od 10 (Nie występuje Spare i Strike)
        for (int i = 0; i < 10; i++) {
            game.roll(3);
            game.roll(4);
        }

        assertEquals(70, game.score());
    }

    @Test
    void strikeGame(){ // Obsługa strike
        game.roll(10);
        game.roll(2);
        game.roll(4);

        assertEquals(22, game.score());
    }

    @Test
    void spareGame(){ // Obsługa spare
        game.roll(5);
        game.roll(5);
        game.roll(2);
        game.roll(4);

        assertEquals(18, game.score());
    }

    @Test
    void perfectGame() {
        for (int i = 0; i < 12; i++) {
            game.roll(10);
        }

        assertEquals(300, game.score());
    }

    @Test
    void doubleStrikeGame() {
        game.roll(10); // Strike
        game.roll(10); // Strike
        game.roll(4);
        game.roll(2);
        for (int i = 0; i < 14; i++) game.roll(0); // Reszta rynny

        assertEquals(46, game.score());
    }

    @Test
    void sumExceedsTenException() {
        game.roll(6);
        assertThrows(IllegalArgumentException.class, () -> {
            game.roll(7);
        });
    }

    @Test
    void halfOfTheGame() {
        game.roll(4);
        game.roll(3);
        game.roll(5);
        game.roll(2);

        assertEquals(14, game.score());
    }

    @Test
    void spareInLastFrameWithBonus() {
        for (int i = 0; i < 18; i++) game.roll(0);

        game.roll(4);
        game.roll(6); // Spare
        game.roll(5); // Rzut bonusowy

        assertEquals(15, game.score());

        // Sprawdzam, czy próba czwartego rzutu w dziesiątej rundzie rzuci błąd
        assertThrows(IllegalStateException.class, () -> game.roll(2));
    }
}

