package com.example.app_task_idat.ui.task;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.app_task_idat.R;
import com.example.app_task_idat.databinding.FragmentAddTaskButtonBinding;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
public class AddTaskButtonFragment extends BottomSheetDialogFragment {

    private AddTaskButtonViewModel mViewModel;
    private FragmentAddTaskButtonBinding binding;

    private String fechaSeleccionada = null;
    private boolean calendarioVisible = false;

    public static AddTaskButtonFragment newInstance() {
        return new AddTaskButtonFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentAddTaskButtonBinding.inflate(inflater, container, false);

        setupCalendar();
        setupListeners();


        binding.btnSave.setOnClickListener(e ->{

            if (fechaSeleccionada!=null)
            {
                Toast.makeText(getContext(), fechaSeleccionada, Toast.LENGTH_SHORT).show();

            }
            Toast.makeText(getContext(), "Seleciona una fecha", Toast.LENGTH_SHORT).show();


        });



        return binding.getRoot();
    }

    private void setupListeners() {
        // Mostrar / Ocultar calendario
       binding.btnMostrarCalendario.setOnClickListener(v -> toggleCalendar());
        binding.cardFechaSeleccionada.setOnClickListener(v -> toggleCalendar());
    }

    private void setupCalendar() {

        // Fecha mínima: mañana
        Calendar manana = Calendar.getInstance();
        manana.add(Calendar.DAY_OF_MONTH, 1);
        manana.set(Calendar.HOUR_OF_DAY, 0);
        manana.set(Calendar.MINUTE, 0);
        manana.set(Calendar.SECOND, 0);
        manana.set(Calendar.MILLISECOND, 0);

        // Bloquear días anteriores
        binding.calendarView.setMinDate(manana.getTimeInMillis());

        // Mostrar mañana como fecha inicial
        binding.calendarView.setDate(manana.getTimeInMillis(), false, true);

        // Listener del calendario
        binding.calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {

            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, dayOfMonth);


            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            String fechaFormateada = dateFormat.format(calendar.getTime());
            fechaSeleccionada = fechaFormateada;
            binding.tvFechaSeleccionada.setText(fechaFormateada);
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
