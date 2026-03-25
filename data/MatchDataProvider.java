package com.example.week11.data;

import com.example.week11.model.Match;
import java.util.List;

public class MatchDataProvider extends DataProvider<Match> {

    public MatchDataProvider() {
        addItem(new Match("Barcelona", "Real Madrid", "2-1"));
        addItem(new Match("Manchester City", "Liverpool", "3-2"));
        addItem(new Match("Bayern Munich", "Barcelona", "1-1"));
        addItem(new Match("Real Madrid", "Manchester City", "2-2"));
        addItem(new Match("Liverpool", "Bayern Munich", "0-1"));
    }

    public List<Match> getMatches() {
        return getItems();
    }
}