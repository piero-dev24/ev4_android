package com.example.app_task_idat.ui.task;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ArrayAdapter;

import android.widget.Toast;

import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.model.Tarea;
import com.example.app_task_idat.data.model.Usuario;
import com.example.app_task_idat.databinding.FragmentAddTaskButtonBinding;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.auth.FirebaseAuth;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
public class AddTaskButtonFragment extends BottomSheetDialogFragment {

    private AddTaskButtonViewModel mViewModel;
    private TaskViewModel taskViewModel;
    private FragmentAddTaskButtonBinding binding;

    private String fechaSeleccionada = null;
    private boolean calendarioVisible = false;
    private List<Categoria> categorias = new ArrayList<>();

    public static AddTaskButtonFragment newInstance() {
        return new AddTaskButtonFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentAddTaskButtonBinding.inflate(inflater, container, false);


        mViewModel = new ViewModelProvider(this).get(AddTaskButtonViewModel.class);
        taskViewModel = new ViewModelProvider(requireParentFragment()).get(TaskViewModel.class);
        taskViewModel.resetearEstadoCreacion();

        String idUsuario = FirebaseAuth.getInstance().getCurrentUser().getUid();

        setupObservers();


        mViewModel.cargarCategorias(idUsuario);


        setupCalendar();
        setupListeners();

        return binding.getRoot();
    }

    private void setupObservers() {

        mViewModel.getCategorias().observe(getViewLifecycleOwner(), cats -> {
            if (cats != null && !cats.isEmpty()) {
                Log.d("CATEGORIAS_API", "Categorías recibidas: " + cats.size());
                categorias = cats;

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        getContext(),
                        android.R.layout.simple_spinner_item,
                        convertirCategorias(cats)
                );
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                binding.spinnerCategory.setAdapter(adapter);
            } else {
                Log.d("CATEGORIAS_API", "Lista de categorías vacía o nula");
            }
        });


        mViewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                Log.e("CATEGORIAS_ERROR", "Error: " + error);
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });


        taskViewModel.tareaCreada.observe(getViewLifecycleOwner(), tarea -> {
            if (tarea != null) {
                Toast.makeText(getContext(), "✅ Tarea creada exitosamente", Toast.LENGTH_SHORT).show();

                // Notificar al TaskFragment
                Bundle result = new Bundle();
                result.putBoolean("tarea_agregada", true);
                getParentFragmentManager().setFragmentResult("requestKey", result);

                dismiss();
            }
        });


        taskViewModel.error.observe(getViewLifecycleOwner(), error -> {
            if (error != null && error.contains("crear")) {
                Toast.makeText(getContext(), "Error al crear tarea: " + error, Toast.LENGTH_LONG).show();
            }
        });
    }

    private List<String> convertirCategorias(List<Categoria> lista) {
        List<String> nombres = new ArrayList<>();
        for (Categoria c : lista) {
            nombres.add(c.getNombre());
        }
        return nombres;
    }

    private void setupListeners() {

        binding.btnMostrarCalendario.setOnClickListener(v -> toggleCalendar());
        binding.cardFechaSeleccionada.setOnClickListener(v -> toggleCalendar());


        binding.btnCancel.setOnClickListener(v -> dismiss());

        binding.btnSave.setOnClickListener(v -> guardarTarea());
    }

    private void guardarTarea() {

        String titulo = binding.editTextTitle.getText().toString().trim();
        if (titulo.isEmpty()) {
            binding.titleInputLayout.setError("El título es obligatorio");
            return;
        }
        binding.titleInputLayout.setError(null);


        if (fechaSeleccionada == null) {
            Toast.makeText(getContext(), "⚠️ Selecciona una fecha de vencimiento", Toast.LENGTH_SHORT).show();
            return;
        }


        String descripcion = binding.editTextDescription.getText().toString().trim();


        String prioridad = "Media";
        if (binding.radioPriorityHigh.isChecked()) {
            prioridad = "Alta";
        } else if (binding.radioPriorityLow.isChecked()) {
            prioridad = "Baja";
        }


        int posicionCategoria = binding.spinnerCategory.getSelectedItemPosition();
        if (categorias.isEmpty()) {
            Toast.makeText(getContext(), "⚠️ No hay categorías disponibles", Toast.LENGTH_SHORT).show();
            return;
        }
        Categoria categoriaSeleccionada = categorias.get(posicionCategoria);


        String fechaParaBackend = convertirFecha(fechaSeleccionada);


        Tarea nuevaTarea = new Tarea();
        nuevaTarea.setTitulo(titulo);
        nuevaTarea.setDescripcion(descripcion + " [Prioridad: " + prioridad + "]");
        nuevaTarea.setFechaVencimiento(fechaParaBackend);
        nuevaTarea.setCompletada(false);
        nuevaTarea.setCategoria(categoriaSeleccionada);
        String usuarioId = FirebaseAuth.getInstance().getUid();
        Usuario usuario = new Usuario();
        usuario.setId(usuarioId);
        nuevaTarea.setUsuario(usuario);

        taskViewModel.crearTarea(nuevaTarea);
    }

    private String convertirFecha(String fechaDDMMYYYY) {
        try {

            SimpleDateFormat formatoEntrada = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            SimpleDateFormat formatoSalida = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            return formatoSalida.format(formatoEntrada.parse(fechaDDMMYYYY));
        } catch (Exception e) {
            Log.e("FECHA_ERROR", "Error al convertir fecha", e);
            return fechaDDMMYYYY;
        }
    }

    private void setupCalendar() {

        Calendar manana = Calendar.getInstance();
        manana.add(Calendar.DAY_OF_MONTH, 1);
        manana.set(Calendar.HOUR_OF_DAY, 0);
        manana.set(Calendar.MINUTE, 0);
        manana.set(Calendar.SECOND, 0);
        manana.set(Calendar.MILLISECOND, 0);


        binding.calendarView.setMinDate(manana.getTimeInMillis());


        binding.calendarView.setDate(manana.getTimeInMillis(), false, true);


        binding.calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, dayOfMonth);

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            String fechaFormateada = dateFormat.format(calendar.getTime());
            fechaSeleccionada = fechaFormateada;

            binding.tvFechaSeleccionada.setText("📅 " + fechaFormateada);
            binding.tvFechaSeleccionada.setTextColor(
                    getResources().getColor(android.R.color.black, null)
            );

            ocultarCalendario();
        });
    }

    private void toggleCalendar() {
        if (calendarioVisible) {
            ocultarCalendario();
        } else {
            mostrarCalendario();
        }
    }

    private void mostrarCalendario() {
        binding.cardCalendario.setVisibility(View.VISIBLE);
        calendarioVisible = true;

        RotateAnimation rotate = new RotateAnimation(
                0, 180,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        rotate.setDuration(200);
        rotate.setFillAfter(true);
        binding.btnMostrarCalendario.startAnimation(rotate);
    }

    private void ocultarCalendario() {
        binding.cardCalendario.setVisibility(View.GONE);
        calendarioVisible = false;

        RotateAnimation rotate = new RotateAnimation(
                180, 0,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        rotate.setDuration(200);
        rotate.setFillAfter(true);
        binding.btnMostrarCalendario.startAnimation(rotate);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}