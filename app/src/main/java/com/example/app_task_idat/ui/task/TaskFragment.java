package com.example.app_task_idat.ui.task;

import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.Tarea;
import com.example.app_task_idat.databinding.FragmentTaskBinding;
import com.example.app_task_idat.ui.adapter.TareaAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class TaskFragment extends Fragment {

    private FragmentTaskBinding binding;
    private TaskViewModel mViewModel;
    private TareaAdapter adapter;
    private List<Tarea> todasLasTareas = new ArrayList<>();

    public static TaskFragment newInstance() {
        return new TaskFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentTaskBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(this).get(TaskViewModel.class);

        setupRecyclerView();
        setupFiltroSpinner();
        observeViewModel();
        setupFragmentResultListener();

        binding.floatingActionButton.setOnClickListener(v -> {
            AddTaskButtonFragment bottomSheet = new AddTaskButtonFragment();
            bottomSheet.show(getChildFragmentManager(), "BottomSheetAgregarTarea");
        });

        String usuarioId = FirebaseAuth.getInstance().getUid();
        if (usuarioId != null) {
            mViewModel.cargarTareas(usuarioId);
        }
    }

    private void setupFiltroSpinner() {
        String[] opciones = {"Todas", "Completadas", "Pendientes"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                opciones
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerFiltro.setAdapter(adapter);

        binding.spinnerFiltro.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filtrarTareas(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void filtrarTareas(int filtro) {
        List<Tarea> tareasFiltradas;

        switch (filtro) {
            case 0: // Todas
                tareasFiltradas = new ArrayList<>(todasLasTareas);
                break;

            case 1: // Completadas
                tareasFiltradas = new ArrayList<>();
                for (Tarea tarea : todasLasTareas) {
                    if (tarea.getCompletada() != null && tarea.getCompletada()) {
                        tareasFiltradas.add(tarea);
                    }
                }
                break;

            case 2: // Pendientes
                tareasFiltradas = new ArrayList<>();
                for (Tarea tarea : todasLasTareas) {
                    if (tarea.getCompletada() == null || !tarea.getCompletada()) {
                        tareasFiltradas.add(tarea);
                    }
                }
                break;

            default:
                tareasFiltradas = new ArrayList<>(todasLasTareas);
                break;
        }

        adapter.setTareas(tareasFiltradas);

        if (tareasFiltradas.isEmpty()) {
            binding.recyclerViewTareas.setVisibility(View.GONE);
        } else {
            binding.recyclerViewTareas.setVisibility(View.VISIBLE);
        }
    }

    private void setupFragmentResultListener() {
        getChildFragmentManager().setFragmentResultListener("requestKey", this,
                (requestKey, result) -> {
                    boolean tareaAgregada = result.getBoolean("tarea_agregada");
                    if (tareaAgregada) {
                        String usuarioId = FirebaseAuth.getInstance().getUid();
                        mViewModel.cargarTareas(usuarioId);
                    }
                }
        );
    }

    private void setupRecyclerView() {
        adapter = new TareaAdapter(
                getContext(),

                new TareaAdapter.OnTareaClickListener() {
                    @Override
                    public void onTareaClick(Tarea tarea) {
                        Toast.makeText(getContext(), "Tarea: " + tarea.getTitulo(), Toast.LENGTH_SHORT).show();
                    }
                },
                new TareaAdapter.OnCompleteClickListener() {
                    @Override
                    public void onCompleteClick(Tarea tarea) {
                        mostrarDialogoCompletar(tarea);
                    }
                }
        );

        binding.recyclerViewTareas.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewTareas.setAdapter(adapter);
    }

    private void mostrarDialogoCompletar(Tarea tarea) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Completar Tarea")
                .setMessage("¿Marcar como completada la tarea \"" + tarea.getTitulo() + "\"?")
                .setPositiveButton("Sí, completar", (dialog, which) -> {
                    completarTarea(tarea);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void completarTarea(Tarea tarea) {
        if (tarea.getId() == null) {
            Toast.makeText(getContext(), "Error: Tarea sin ID", Toast.LENGTH_SHORT).show();
            return;
        }


        mViewModel.completarTarea(tarea.getId());
    }

    private void observeViewModel() {

        mViewModel.tareas.observe(getViewLifecycleOwner(), tareas -> {
            if (tareas != null) {
                todasLasTareas = new ArrayList<>(tareas);
                int filtroActual = binding.spinnerFiltro.getSelectedItemPosition();
                filtrarTareas(filtroActual);
            } else {
                todasLasTareas = new ArrayList<>();
                binding.recyclerViewTareas.setVisibility(View.GONE);
            }
        });


        mViewModel.error.observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_LONG).show();
            }
        });


        mViewModel.tareaCompletada.observe(getViewLifecycleOwner(), tareaCompletada -> {
            if (tareaCompletada != null) {


                // Recargar las tareas
                String usuarioId = FirebaseAuth.getInstance().getUid();
                if (usuarioId != null) {
                    mViewModel.cargarTareas(usuarioId);
                }
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}