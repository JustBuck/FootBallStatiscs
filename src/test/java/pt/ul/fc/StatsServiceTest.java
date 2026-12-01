package pt.ul.fc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import pt.ul.fc.StatsService.MatchResult;

class StatsServiceTest {
    private final StatsService statsService = new StatsService();

    @ParameterizedTest
    @CsvSource({
            "2, 0, 1, 0, 0, 3",
            "1, 1, 0, 1, 0, 1",
            "0, 2, 0, 0, 1, 0"
    })
    void calculatesStatsForOneMatch(int goalsFor, int goalsAgainst,
                                    int wins, int draws, int losses, int points) {
        var stats = statsService.calculate(List.of(new MatchResult(goalsFor, goalsAgainst)));

        assertEquals(new TeamStats(wins, draws, losses, points), stats);
    }

    @Test
    void aggregatesMixedResults() {
        var stats = statsService.calculate(List.of(
                new MatchResult(4, 1),
                new MatchResult(0, 0),
                new MatchResult(1, 2),
                new MatchResult(2, 0)));

        assertEquals(new TeamStats(2, 1, 1, 7), stats);
    }

    @Test
    void returnsZeroWhenThereAreNoResults() {
        assertEquals(new TeamStats(0, 0, 0, 0), statsService.calculate(List.of()));
    }
}
