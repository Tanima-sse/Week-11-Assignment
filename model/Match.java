package com.example.week11.model;

public class Match implements SoccerEntity {

    private final String homeTeam;
    private final String awayTeam;
    private final String score;

    public Match(String homeTeam, String awayTeam, String score) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty");
        }
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty");
        }
        if (score == null || score.trim().isEmpty()) {
            throw new IllegalArgumentException("Score cannot be empty");
        }

        this.homeTeam = homeTeam.trim();
        this.awayTeam = awayTeam.trim();
        this.score = score.trim();
    }

    @Override
    public String getId() {
        return (homeTeam + "_vs_" + awayTeam).toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    @Override
    public String toString() {
        return homeTeam + " vs " + awayTeam + " - " + score;
    }
}