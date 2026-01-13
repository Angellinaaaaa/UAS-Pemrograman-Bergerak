
package com.example.modul6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class TodoHomeFragment extends Fragment {

    public TodoHomeFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_todo_home, container, false);

        MaterialCardView cardList = view.findViewById(R.id.cardList);
        MaterialCardView cardAdd = view.findViewById(R.id.cardAdd);
        MaterialCardView cardProgress = view.findViewById(R.id.cardProgress);

        cardList.setOnClickListener(v -> open(new TodoListFragment()));
        cardAdd.setOnClickListener(v -> open(new TodoAddFragment()));
        cardProgress.setOnClickListener(v -> open(new TodoProgressFragment()));

        return view;
    }

    private void open(Fragment fragment) {
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.todo_fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
