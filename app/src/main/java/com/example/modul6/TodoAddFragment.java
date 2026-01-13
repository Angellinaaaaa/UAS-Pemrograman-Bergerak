
package com.example.modul6;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;

public class TodoAddFragment extends Fragment {

    public TodoAddFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_todo_add, container, false);

        TextInputEditText etTitle = view.findViewById(R.id.etTitle);
        TextInputEditText etNote = view.findViewById(R.id.etNote);
        Button btnSave = view.findViewById(R.id.btnSave);
        Button btnReset = view.findViewById(R.id.btnReset);

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
            String note = etNote.getText() != null ? etNote.getText().toString().trim() : "";

            if (TextUtils.isEmpty(title)) {
                etTitle.setError("Judul wajib");
                etTitle.requestFocus();
                return;
            }

            TodoRepository.add(new TodoItem(title, note));
            Toast.makeText(requireContext(), "Tugas ditambahkan", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
        });

        btnReset.setOnClickListener(v -> {
            etTitle.setText("");
            etNote.setText("");
            etTitle.requestFocus();
        });

        return view;
    }
}
