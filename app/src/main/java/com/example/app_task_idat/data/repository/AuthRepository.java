package com.example.app_task_idat.data.repository;

import androidx.lifecycle.MutableLiveData;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;

public class AuthRepository {

    private FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();

    public MutableLiveData<FirebaseUser> userMutableLiveData = new MutableLiveData<>();
    public MutableLiveData<String> errorMutableLiveData = new MutableLiveData<>();

    public void firebaseAuthWithGoogle(String idToken) {

        firebaseAuth.signInWithCredential(GoogleAuthProvider.getCredential(idToken, null))
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        userMutableLiveData.setValue(firebaseAuth.getCurrentUser());
                    } else {
                        errorMutableLiveData.setValue(task.getException().getMessage());
                    }
                });
    }
}
