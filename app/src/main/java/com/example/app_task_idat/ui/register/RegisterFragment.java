package com.example.app_task_idat.ui.register;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.app_task_idat.R;
import com.example.app_task_idat.databinding.FragmentRegisterBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class RegisterFragment extends Fragment {
    private FragmentRegisterBinding binding;

    private RegisterViewModel mViewModel;

    public static RegisterFragment newInstance() {
        return new RegisterFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(this).get(RegisterViewModel.class);

        binding.btnRegisterSignUp.setOnClickListener(e -> {
            validateForm();
        });

    }

    private boolean validateNombre() {
        String nombre = binding.txtRegisterNombre.getEditText().getText().toString().trim();

        if (nombre.trim().isEmpty()) {
            binding.txtRegisterNombre.setError("Ingrese un nombre");
            return false;
        }

        binding.txtRegisterNombre.setError(null);
        return true;
    }


    private boolean validateEmail() {
        String email = binding.txtRegisterEmal.getEditText().getText().toString().trim();

        if (email.trim().isEmpty()) {
            binding.txtRegisterEmal.setError("Ingrese un email");
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.txtRegisterEmal.setError("Formato de email inválido");
            return false;
        }

        binding.txtRegisterEmal.setError(null);
        return true;
    }
    private boolean validatePassword() {
        String pass = binding.txtRegisterPassword.getEditText().getText().toString().trim();

        if (pass.trim().isEmpty()) {
            binding.txtRegisterPassword.setError("Ingrese una contraseña");
            return false;
        }

        if (pass.length() < 6) {
            binding.txtRegisterPassword.setError("Debe tener mínimo 6 caracteres");
            return false;
        }

        binding.txtRegisterPassword.setError(null);
        return true;
    }
    private boolean validateRepitePassword() {
        String pass = binding.txtRegisterPassword.getEditText().getText().toString().trim();
        String repite = binding.txtRegisterRepitePassword.getEditText().getText().toString().trim();

        if (repite.trim().isEmpty()) {
            binding.txtRegisterRepitePassword.setError("Repita su contraseña");
            return false;
        }

        if (!pass.equals(repite)) {
            binding.txtRegisterRepitePassword.setError("Las contraseñas no coinciden");
            return false;
        }

        binding.txtRegisterRepitePassword.setError(null);
        return true;
    }

    private void validateForm() {
        boolean nombreOk = validateNombre();
        boolean emailOk = validateEmail();
        boolean passOk = validatePassword();
        boolean repiteOk = validateRepitePassword();

        if (nombreOk && emailOk && passOk && repiteOk) {
            new MaterialAlertDialogBuilder(getContext())
                    .setTitle("Registro exitoso")
                    .setMessage("Tu cuenta ha sido creada correctamente.")
                    .setIcon(R.drawable.register_success_icon)
                    .setPositiveButton("OK", (dialog, which) -> {
                        NavHostFragment.findNavController(this)
                                .navigate(R.id.action_registerFragment_to_loginFragment);
                    })
                    .setCancelable(false)
                    .show();
        }
    }
}