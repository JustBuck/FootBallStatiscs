package pt.ul.fc;

import java.util.List;

import org.springframework.stereotype.Service;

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
        int wins = 0;
        int draws = 0;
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

        return new TeamStats(wins, draws, losses, wins * 3 + draws);
    }

    record MatchResult(int goalsFor, int goalsAgainst) {
    }
}
