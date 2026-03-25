package com.example.week11.iterator;

import com.example.week11.model.Player;
import java.util.Iterator;
import java.util.List;

public class PlayerIterator implements Iterator<Player> {

    private final List<Player> players;
    private int position = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }

    @Override
    public boolean hasNext() {
        return position < players.size();
    }

    @Override
    public Player next() {
        return players.get(position++);
    }
}