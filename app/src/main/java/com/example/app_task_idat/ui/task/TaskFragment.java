package com.example.app_task_idat.ui.task;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.app_task_idat.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class TaskFragment extends Fragment {

    private TaskViewModel mViewModel;

    public static TaskFragment newInstance() {
        return new TaskFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // 1. Inflar la vista
        View view = inflater.inflate(R.layout.fragment_task, container, false);

        // 2. Referencias
        FloatingActionButton fab = view.findViewById(R.id.floatingActionButton);

        // 3. Eventos
        fab.setOnClickListener(v -> {
            AddTaskButtonFragment bottomSheet = new AddTaskButtonFragment();
            bottomSheet.show(getParentFragmentManager(), "BottomSheetAgregarTarea");
        });

        // 4. Retornar la vista inflada
        return view;
    }


}