
package com.example.modul6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TodoProgressFragment extends Fragment {

    public TodoProgressFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_todo_progress, container, false);

        TextView tvTotal = view.findViewById(R.id.tvTotal);
        TextView tvDone = view.findViewById(R.id.tvDone);
        TextView tvLeft = view.findViewById(R.id.tvLeft);

        int total = TodoRepository.totalCount();
        int done = TodoRepository.doneCount();
        int left = total - done;

        tvTotal.setText(String.valueOf(total));
        tvDone.setText(String.valueOf(done));
        tvLeft.setText(String.valueOf(left));

        view.findViewById(R.id.btnGoList).setOnClickListener(v ->
                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.todo_fragment_container, new TodoListFragment())
                        .addToBackStack(null)
                        .commit()
        );

        return view;
    }
}
