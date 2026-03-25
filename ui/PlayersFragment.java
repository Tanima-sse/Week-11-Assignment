package com.example.week11.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.data.PlayerDataProvider;
import com.example.week11.iterator.PlayerIterator;
import com.example.week11.model.Player;
import com.example.week11.repository.PlayerRepository;

import java.util.ArrayList;
import java.util.List;

public class PlayersFragment extends Fragment {

    public PlayersFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_players, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerPlayers);
        EditText etTeamFilterPlayers = view.findViewById(R.id.etTeamFilterPlayers);
        Button btnFilterPlayers = view.findViewById(R.id.btnFilterPlayers);
        Button btnSortPlayers = view.findViewById(R.id.btnSortPlayers);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        PlayerDataProvider playerDataProvider = new PlayerDataProvider();
        PlayerRepository playerRepository = new PlayerRepository();

        PlayerIterator iterator = new PlayerIterator(playerDataProvider.getPlayers());
        while (iterator.hasNext()) {
            playerRepository.add(iterator.next());
        }

        PlayerAdapter playerAdapter = new PlayerAdapter(playerRepository.getAll());
        recyclerView.setAdapter(playerAdapter);

        btnFilterPlayers.setOnClickListener(v -> {
            String team = etTeamFilterPlayers.getText().toString().trim();

            List<Player> filteredList;
            if (TextUtils.isEmpty(team)) {
                filteredList = new ArrayList<>(playerRepository.getAll());
            } else {
                filteredList = new ArrayList<>(playerRepository.filterByTeam(team));
            }

            PlayerAdapter newAdapter = new PlayerAdapter(filteredList);
            recyclerView.setAdapter(newAdapter);
        });

        btnSortPlayers.setOnClickListener(v -> {
            List<Player> sortedList = new ArrayList<>(playerRepository.getAll());
            sortedList.sort((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()));
            PlayerAdapter newAdapter = new PlayerAdapter(sortedList);
            recyclerView.setAdapter(newAdapter);
        });

        return view;
    }
}