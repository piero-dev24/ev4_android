package com.example.app_task_idat.data.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.app_task_idat.data.model.Usuario;
import com.example.app_task_idat.data.remote.ApiService;
import com.example.app_task_idat.data.remote.RetrofitClient;
import com.example.app_task_idat.data.remote.UsuarioService;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.auth.UserProfileChangeRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {

    private FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
    private UsuarioService apiService = RetrofitClient.getClient().create(UsuarioService.class);

    public MutableLiveData<FirebaseUser> userMutableLiveData = new MutableLiveData<>();
    public MutableLiveData<String> errorMutableLiveData = new MutableLiveData<>();
    public MutableLiveData<Usuario> usuarioBackend = new MutableLiveData<>();

    public void firebaseAuthWithGoogle(String idToken) {

        firebaseAuth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null))
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        errorMutableLiveData.setValue(task.getException().getMessage());
                        return;
                    }

                    // 1. Usuario autenticado en Firebase
                    FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                    userMutableLiveData.setValue(firebaseUser);

                    Usuario usuario = new Usuario();
                    usuario.setId(firebaseAuth.getUid());
                    usuario.setEmail(firebaseUser.getEmail());
                    usuario.setNombre(firebaseUser.getDisplayName());
                    usuario.setPassword(null);


                    apiService.crearUsuario(usuario).enqueue(new Callback<Usuario>() {


                        @Override
                        public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                            if (response.isSuccessful()) {
                                usuarioBackend.setValue(response.body());
                            } else {
                                errorMutableLiveData.setValue("Backend error: " + response.message());
                            }
                        }

                        @Override
                        public void onFailure(Call<Usuario> call, Throwable t) {
                            errorMutableLiveData.setValue("Conexión falló: " + t.getMessage());
                        }
                    });




                });
    }

    public void registerWithEmailAndPassword(String email,String password, String nombre) {

        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        errorMutableLiveData.setValue(task.getException().getMessage());
                        return;
                    }

                    // Usuario registrado en Firebase
                    FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                    userMutableLiveData.setValue(firebaseUser);

                    // Actualizar perfil de Firebase con el nombre
                    UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder()
                            .setDisplayName(nombre)
                            .build();

                    firebaseUser.updateProfile(profileUpdates)
                            .addOnCompleteListener(profileTask -> {
                                // Crear usuario en backend
                                Usuario newusuario = new Usuario();
                                newusuario.setId(firebaseUser.getUid());
                                newusuario.setEmail(firebaseUser.getEmail());
                                newusuario.setNombre(nombre);
                                newusuario.setPassword(password);

                                apiService.crearUsuario(newusuario).enqueue(new Callback<Usuario>() {
                                    @Override
                                    public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                                        if (response.isSuccessful()) {
                                            usuarioBackend.setValue(response.body());
                                        } else {
                                            errorMutableLiveData.setValue("Backend error: " + response.message());
                                        }
                                    }

                                    @Override
                                    public void onFailure(Call<Usuario> call, Throwable t) {
                                        errorMutableLiveData.setValue("Conexión falló: " + t.getMessage());
                                    }
                                });
                            });
                });
    }

    public void loginWithEmailAndPassword(String email, String password) {

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        errorMutableLiveData.setValue(task.getException().getMessage());
                        return;
                    }

                    // Usuario autenticado en Firebase
                    FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                    userMutableLiveData.setValue(firebaseUser);
                });
    }
}
