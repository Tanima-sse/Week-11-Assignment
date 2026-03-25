package com.example.week11.data;

import com.example.week11.model.Player;
import java.util.List;

public class PlayerDataProvider extends DataProvider<Player> {

    public PlayerDataProvider() {
        addItem(new Player("Robert Lewandowski", "Striker", "Barcelona"));
        addItem(new Player("Jude Bellingham", "Midfielder", "Real Madrid"));
        addItem(new Player("Erling Haaland", "Striker", "Manchester City"));
        addItem(new Player("Mohamed Salah", "Forward", "Liverpool"));
        addItem(new Player("Harry Kane", "Striker", "Bayern Munich"));
    }

    public List<Player> getPlayers() {
        return getItems();
    }
}