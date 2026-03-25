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
import com.example.week11.data.MatchDataProvider;
import com.example.week11.iterator.MatchIterator;
import com.example.week11.model.Match;
import com.example.week11.repository.MatchRepository;

import java.util.ArrayList;
import java.util.List;

public class MatchesFragment extends Fragment {

    public MatchesFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerMatches);
        EditText etTeamFilterMatches = view.findViewById(R.id.etTeamFilterMatches);
        Button btnFilterMatches = view.findViewById(R.id.btnFilterMatches);
        Button btnSortMatches = view.findViewById(R.id.btnSortMatches);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        MatchDataProvider matchDataProvider = new MatchDataProvider();
        MatchRepository matchRepository = new MatchRepository();

        MatchIterator iterator = new MatchIterator(matchDataProvider.getMatches());
        while (iterator.hasNext()) {
            matchRepository.add(iterator.next());
        }

        MatchAdapter matchAdapter = new MatchAdapter(matchRepository.getAll());
        recyclerView.setAdapter(matchAdapter);

        btnFilterMatches.setOnClickListener(v -> {
            String team = etTeamFilterMatches.getText().toString().trim();

            List<Match> filteredList;
            if (TextUtils.isEmpty(team)) {
                filteredList = new ArrayList<>(matchRepository.getAll());
            } else {
                filteredList = new ArrayList<>(matchRepository.filterByTeam(team));
            }

            MatchAdapter newAdapter = new MatchAdapter(filteredList);
            recyclerView.setAdapter(newAdapter);
        });

        btnSortMatches.setOnClickListener(v -> {
            List<Match> sortedList = new ArrayList<>(matchRepository.getAll());
            sortedList.sort((m1, m2) -> m1.getName().compareToIgnoreCase(m2.getName()));
            MatchAdapter newAdapter = new MatchAdapter(sortedList);
            recyclerView.setAdapter(newAdapter);
        });

        return view;
    }
}