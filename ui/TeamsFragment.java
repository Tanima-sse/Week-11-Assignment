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
import com.example.week11.data.TeamDataProvider;
import com.example.week11.iterator.TeamIterator;
import com.example.week11.model.Team;
import com.example.week11.repository.TeamRepository;

import java.util.ArrayList;
import java.util.List;

public class TeamsFragment extends Fragment {

    public TeamsFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerTeams);
        EditText etLeagueFilter = view.findViewById(R.id.etLeagueFilter);
        Button btnFilterTeams = view.findViewById(R.id.btnFilterTeams);
        Button btnSortTeams = view.findViewById(R.id.btnSortTeams);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        TeamDataProvider teamDataProvider = new TeamDataProvider();
        TeamRepository teamRepository = new TeamRepository();

        TeamIterator iterator = new TeamIterator(teamDataProvider.getTeams());
        while (iterator.hasNext()) {
            teamRepository.add(iterator.next());
        }

        TeamAdapter teamAdapter = new TeamAdapter(teamRepository.getAll());
        recyclerView.setAdapter(teamAdapter);

        btnFilterTeams.setOnClickListener(v -> {
            String league = etLeagueFilter.getText().toString().trim();

            List<Team> filteredList;
            if (TextUtils.isEmpty(league)) {
                filteredList = new ArrayList<>(teamRepository.getAll());
            } else {
                filteredList = new ArrayList<>(teamRepository.filterByLeague(league));
            }

            TeamAdapter newAdapter = new TeamAdapter(filteredList);
            recyclerView.setAdapter(newAdapter);
        });

        btnSortTeams.setOnClickListener(v -> {
            List<Team> sortedList = new ArrayList<>(teamRepository.getAll());
            sortedList.sort((t1, t2) -> t1.getName().compareToIgnoreCase(t2.getName()));
            TeamAdapter newAdapter = new TeamAdapter(sortedList);
            recyclerView.setAdapter(newAdapter);
        });

        return view;
    }
}