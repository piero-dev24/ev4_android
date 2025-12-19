package com.example.app_task_idat.ui.categorias;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app_task_idat.R;
import com.example.app_task_idat.data.model.Categoria;
import com.example.app_task_idat.data.model.Usuario;
import com.example.app_task_idat.ui.adapter.CategoriaAdapter;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
public class CategoriasFragment extends Fragment {

    private CategoriasViewModel mViewModel;


    // Views
    private TextInputEditText etNombre;
    private MaterialButton btnGuardar;
    private RecyclerView rvCategorias;
    private TextView tvTotalCategorias;
    private LinearLayout layoutEmptyState;
    private ProgressBar progressBar;


    private CategoriaAdapter adapter;


    private String usuarioId;

    public static CategoriasFragment newInstance() {
        return new CategoriasFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_categorias, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        mViewModel = new ViewModelProvider(this).get(CategoriasViewModel.class);


        usuarioId = FirebaseAuth.getInstance().getUid();
        if (usuarioId == null) {
            Toast.makeText(getContext(), "Usuario no autenticado", Toast.LENGTH_SHORT).show();
            return;
        }


        initViews(view);


        setupListeners();

        observeViewModel();


        mViewModel.cargarCategorias(usuarioId);
    }

    private void initViews(View view) {


        etNombre = view.findViewById(R.id.etNombreCategoria);
        btnGuardar = view.findViewById(R.id.btnGuardarCategoria);
        rvCategorias = view.findViewById(R.id.rvCategorias);
        tvTotalCategorias = view.findViewById(R.id.tvTotalCategorias);
        layoutEmptyState = view.findViewById(R.id.layoutEmptyState);
        progressBar = view.findViewById(R.id.progressBar);

        rvCategorias.setLayoutManager(new LinearLayoutManager(getContext()));


        adapter = new CategoriaAdapter(
                getContext(),

                categoria -> {

                    Toast.makeText(getContext(), "Categoría: " + categoria.getNombre(), Toast.LENGTH_SHORT).show();
                }
        );

        rvCategorias.setAdapter(adapter);
    }

    private void setupListeners() {
        // Listener para guardar categoría
        btnGuardar.setOnClickListener(v -> guardarCategoria());
    }


    private void guardarCategoria() {
        String nombre = etNombre.getText().toString().trim();


        if (nombre.isEmpty()) {
            etNombre.setError("El nombre es obligatorio");
            etNombre.requestFocus();
            return;
        }


        progressBar.setVisibility(View.VISIBLE);
        btnGuardar.setEnabled(false);


        Usuario usuario = new Usuario();
        usuario.setId(usuarioId);

        Categoria nuevaCategoria = new Categoria();
        nuevaCategoria.setNombre(nombre);
        nuevaCategoria.setUsuario(usuario);


        mViewModel.crearCategoria(nuevaCategoria);


        etNombre.setText("");
    }


    private void observeViewModel() {

        mViewModel.categorias.observe(getViewLifecycleOwner(), categorias -> {
            progressBar.setVisibility(View.GONE);
            btnGuardar.setEnabled(true);

            if (categorias != null && !categorias.isEmpty()) {
                // Mostrar lista
                adapter.setCategorias(categorias);
                rvCategorias.setVisibility(View.VISIBLE);
                layoutEmptyState.setVisibility(View.GONE);
                tvTotalCategorias.setText(categorias.size() + " categorías");
            } else {
                // Mostrar empty state
                rvCategorias.setVisibility(View.GONE);
                layoutEmptyState.setVisibility(View.VISIBLE);
                tvTotalCategorias.setText("0 categorías");
            }
        });


        mViewModel.error.observe(getViewLifecycleOwner(), error -> {
            progressBar.setVisibility(View.GONE);
            btnGuardar.setEnabled(true);

            if (error != null) {
                Toast.makeText(getContext(), "Error: " + error, Toast.LENGTH_LONG).show();
            }
        });


        mViewModel.categoriaCreada.observe(getViewLifecycleOwner(), categoria -> {
            if (categoria != null) {
                Toast.makeText(getContext(), "Categoría creada exitosamente", Toast.LENGTH_SHORT).show();

                mViewModel.cargarCategorias(usuarioId);
            }
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}