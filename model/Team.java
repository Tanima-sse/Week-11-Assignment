package com.example.week11.model;

public class Team implements SoccerEntity {

    private final String name;
    private final String country;
    private final String league;

    public Team(String name, String country, String league) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be empty");
        }

        this.name = name.trim();
        this.country = country.trim();
        this.league = league.trim();
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }

    @Override
    public String toString() {
        return name + " - " + country + " - " + league;
    }
}