package com.example.app_task_idat.ui.profile;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.Intent;
import android.net.Uri;

import android.widget.Toast;
import com.example.app_task_idat.R;

import androidx.appcompat.app.AlertDialog;
import androidx.navigation.Navigation;


import com.example.app_task_idat.MainActivity;
import com.example.app_task_idat.databinding.FragmentProfileBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProfileFragment extends Fragment {

    private ProfileViewModel mViewModel;
    private FragmentProfileBinding binding;

    public static ProfileFragment newInstance() {
        return new ProfileFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mViewModel = new ViewModelProvider(this).get(ProfileViewModel.class);

        // Cargar datos del usuario
        cargarDatosUsuario();

        // Configurar botón de cerrar sesión
        setupLogoutButton();
        setupCategoriesNavigation();
    }

    private void cargarDatosUsuario() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser != null) {
            // Obtener datos del usuario
            String nombre = currentUser.getDisplayName();
            String email = currentUser.getEmail();
            String uid = currentUser.getUid();

            // Mostrar nombre (si no tiene displayName, usar parte del email)
            if (nombre != null && !nombre.isEmpty()) {
                binding.tvProfileName.setText(nombre);
                binding.tvFullName.setText(nombre);
            } else if (email != null) {
                String nombreDelEmail = email.split("@")[0];
                binding.tvProfileName.setText(nombreDelEmail);
                binding.tvFullName.setText(nombreDelEmail);
            } else {
                binding.tvProfileName.setText("Usuario");
                binding.tvFullName.setText("Usuario");
            }

            // Mostrar email
            if (email != null) {
                binding.tvProfileEmail.setText(email);
                binding.tvEmail.setText(email);
            }

            // Obtener y mostrar fecha de creación
            long creationTimestamp = currentUser.getMetadata().getCreationTimestamp();
            String fechaCreacion = formatearFecha(creationTimestamp);
            binding.tvCreationDate.setText(fechaCreacion);

            // Cargar foto de perfil si existe
            Uri photoUrl = currentUser.getPhotoUrl();
            if (photoUrl != null) {
                // Si usas Glide o Picasso:
                // Glide.with(this).load(photoUrl).into(binding.ivProfileImage);

                // O si usas otra librería de imágenes
            }
        } else {
            Toast.makeText(getContext(), "Usuario no autenticado", Toast.LENGTH_SHORT).show();
        }
    }

    private String formatearFecha(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd 'de' MMMM, yyyy", new Locale("es", "ES"));
        return sdf.format(new Date(timestamp));
    }

    private void setupLogoutButton() {
        binding.btnLogout.setOnClickListener(v -> {
            // Mostrar diálogo de confirmación
            new AlertDialog.Builder(requireContext())
                    .setTitle("Cerrar Sesión")
                    .setMessage("¿Estás seguro de que deseas cerrar sesión?")
                    .setPositiveButton("Sí, cerrar sesión", (dialog, which) -> {
                        cerrarSesion();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }
    private void setupCategoriesNavigation() {
        binding.cardCategories.setOnClickListener(v -> {
            try {
                // Navegar al fragment de categorías usando Navigation Component
                Navigation.findNavController(v).navigate(R.id.action_profileFragment_to_categoriesFragment);
            } catch (Exception e) {
                // Si hay algún error en la navegación, mostrar mensaje
                Toast.makeText(getContext(),
                        "Error al abrir Categorías",
                        Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });
    }
    private void cerrarSesion() {
        // Cerrar sesión en Firebase
        FirebaseAuth.getInstance().signOut();

        // Mostrar mensaje
        Toast.makeText(getContext(), "Sesión cerrada exitosamente", Toast.LENGTH_SHORT).show();

        // Navegar a la pantalla de login
        Intent intent = new Intent(getActivity(), MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);

        // Cerrar la actividad actual
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}