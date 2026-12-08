package ch.diethelm.backend;

import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.repository.GameRepository;
import ch.diethelm.backend.service.GameService;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BugHuntRegressionTest {
    @Autowired private GameRepository repository;
    @Autowired private GameService service;
    @Autowired private Validator validator;

    @Test
    void delete_removesExistingGame() {
        Game saved = repository.saveAndFlush(game("Delete regression", LocalDate.of(2000, 1, 1)));

        service.deleteGame(saved.getId());
        repository.flush();

        assertFalse(repository.existsById(saved.getId()), "DELETE muss den Datensatz entfernen");
    }

    @Test
    void search_ignoresCase() {
        Game saved = repository.saveAndFlush(game("UniqueBuGHuntTitle", LocalDate.of(2000, 1, 1)));

        var matches = service.searchByTitle("uniquebughunttitle");

        assertEquals(1, matches.size(), "Suche muss Gross-/Kleinschreibung ignorieren");
        assertEquals(saved.getId(), matches.getFirst().getId());
    }

    @Test
    void releaseDate_acceptsTodayButRejectsTomorrow() {
        LocalDate today = LocalDate.now();

        assertTrue(validator.validate(game("Today", today)).isEmpty(), "Heute ist ein gültiges Release-Datum");
        assertFalse(validator.validate(game("Tomorrow", today.plusDays(1))).isEmpty(), "Zukunft bleibt ungültig");
    }

    private Game game(String title, LocalDate date) {
        return Game.builder().title(title).releaseDate(date).build();
    }
}
