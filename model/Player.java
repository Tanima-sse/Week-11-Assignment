package com.example.week11.model;

public class Player implements SoccerEntity {

    private final String name;
    private final String position;
    private final String team;

    public Player(String name, String position, String team) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be empty");
        }

        this.name = name.trim();
        this.position = position.trim();
        this.team = team.trim();
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    @Override
    public String toString() {
        return name + " - " + position + " - " + team;
    }
}