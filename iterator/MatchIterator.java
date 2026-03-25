package com.example.week11.iterator;

import com.example.week11.model.Match;

import java.util.Iterator;
import java.util.List;

public class MatchIterator implements Iterator<Match> {

    private final List<Match> matches;
    private int position = 0;

    public MatchIterator(List<Match> matches) {
        this.matches = matches;
    }

    @Override
    public boolean hasNext() {
        return position < matches.size();
    }

    @Override
    public Match next() {
        return matches.get(position++);
    }
}