package com.example.app_task_idat.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.Usuario;
import com.example.app_task_idat.data.repository.AuthRepository;
import com.google.firebase.auth.FirebaseUser;

public class LoginViewModel extends ViewModel {
    public AuthRepository authRepository;

    public LoginViewModel() {
        authRepository = new AuthRepository();
    }

    public LiveData<FirebaseUser> getUser() {
        return authRepository.userMutableLiveData;
    }

    public LiveData<String> getError() {
        return authRepository.errorMutableLiveData;
    }

    public void loginWithGoogle(String idToken) {
        authRepository.firebaseAuthWithGoogle(idToken);
    }

    public LiveData<Usuario> getUsuarioBackend() {
        return authRepository.usuarioBackend;
    }

    public void login(String email, String password) {
        authRepository.loginWithEmailAndPassword(email, password);
    }

}