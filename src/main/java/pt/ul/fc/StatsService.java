package pt.ul.fc;

import java.util.List;

import org.springframework.stereotype.Service;

import liquidjava.specification.Refinement;

@Service
public class StatsService {
    private static final List<MatchResult> SAMPLE_RESULTS = List.of(
            new MatchResult(2, 0),
            new MatchResult(1, 1),
            new MatchResult(0, 1),
            new MatchResult(3, 2));

    public TeamStats getSampleStats() {
        return calculate(SAMPLE_RESULTS);
    }

    TeamStats calculate(List<MatchResult> results) {
        @Refinement("_ >= 0")
        int wins = 0;
        @Refinement("_ >= 0")
        int draws = 0;
        @Refinement("_ >= 0")
        int losses = 0;

        for (MatchResult result : results) {
            if (result.goalsFor() > result.goalsAgainst()) {
                wins++;
            } else if (result.goalsFor() == result.goalsAgainst()) {
                draws++;
            } else {
                losses++;
            }
        }

        int points = calculatePoints(wins, draws);
        return new TeamStats(wins, draws, losses, points);
    }

    @Refinement("_ == 3 * wins + draws")
    private static int calculatePoints(@Refinement("_ >= 0") int wins, @Refinement("_ >= 0") int draws) {
        return 3 * wins + draws;
    }

    record MatchResult(int goalsFor, int goalsAgainst) {
    }
}
