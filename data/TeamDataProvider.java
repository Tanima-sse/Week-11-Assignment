package com.example.week11.data;

import com.example.week11.model.Team;
import java.util.List;

public class TeamDataProvider extends DataProvider<Team> {

    public TeamDataProvider() {
        addItem(new Team("Barcelona", "Spain", "La Liga"));
        addItem(new Team("Real Madrid", "Spain", "La Liga"));
        addItem(new Team("Manchester City", "England", "Premier League"));
        addItem(new Team("Liverpool", "England", "Premier League"));
        addItem(new Team("Bayern Munich", "Germany", "Bundesliga"));
    }

    public List<Team> getTeams() {
        return getItems();
    }
}