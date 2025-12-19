package com.example.app_task_idat.ui.register;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.app_task_idat.data.model.Usuario;
import com.example.app_task_idat.data.repository.AuthRepository;
import com.google.firebase.auth.FirebaseUser;

public class RegisterViewModel extends ViewModel {
    private AuthRepository authRepository;
    public RegisterViewModel() {
        authRepository = new AuthRepository();
        userLiveData = authRepository.userMutableLiveData;
        errorLiveData = authRepository.errorMutableLiveData;
        usuarioBackendLiveData = authRepository.usuarioBackend;
    }

    public MutableLiveData<FirebaseUser> userLiveData;
    public MutableLiveData<String> errorLiveData;
    public MutableLiveData<Usuario> usuarioBackendLiveData;

    public void register(String email,String password, String nombre) {
        authRepository.registerWithEmailAndPassword(email,password,nombre);
    }



}