
package com.example.modul6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.Iterator;

public class TodoListFragment extends Fragment {

    public TodoListFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_todo_list, container, false);

        RecyclerView rv = view.findViewById(R.id.rvTodo);
        TextView tvEmpty = view.findViewById(R.id.tvEmpty);
        TextView tvInfo = view.findViewById(R.id.tvInfo);

        MaterialButton btnAddQuick = view.findViewById(R.id.btnAddQuick);
        MaterialButton btnDeleteDone = view.findViewById(R.id.btnDeleteDone);
        MaterialButton btnClearAll = view.findViewById(R.id.btnClearAll);
        MaterialButton btnRefresh = view.findViewById(R.id.btnRefresh);

        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        TodoAdapter adapter = new TodoAdapter(TodoRepository.getItems(), this::updateInfo);
        rv.setAdapter(adapter);

        Runnable refresh = () -> {
            adapter.notifyDataSetChanged();
            boolean empty = TodoRepository.getItems().isEmpty();
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            rv.setVisibility(empty ? View.GONE : View.VISIBLE);
            updateInfo();
        };

        btnAddQuick.setOnClickListener(v -> requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.todo_fragment_container, new TodoAddFragment())
                .addToBackStack(null)
                .commit());

        btnDeleteDone.setOnClickListener(v -> {
            Iterator<TodoItem> it = TodoRepository.getItems().iterator();
            while (it.hasNext()) {
                if (it.next().done) it.remove();
            }
            refresh.run();
        });

        btnClearAll.setOnClickListener(v -> {
            TodoRepository.clearAll();
            refresh.run();
        });

        btnRefresh.setOnClickListener(v -> refresh.run());

        refresh.run();
        return view;
    }

    private void updateInfo() {
        // This method is called from adapter toggle too, but UI references are in onCreateView.
        // We'll compute and update through view lookup each time safely.
        View root = getView();
        if (root == null) return;
        TextView tvInfo = root.findViewById(R.id.tvInfo);
        int total = TodoRepository.totalCount();
        int done = TodoRepository.doneCount();
        int left = total - done;
        tvInfo.setText("Total: " + total + " | Selesai: " + done + " | Sisa: " + left);
    }
}
