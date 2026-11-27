package com.example.barberbitton.screens.landing;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.barberbitton.R;
import com.example.barberbitton.core.BaseFragment;
import com.example.barberbitton.screens.login.LoginFragment;
import com.example.barberbitton.screens.register.RegisterFragment;
import com.example.barberbitton.screens.splash.SplashViewModel;

public class LandingFragment extends BaseFragment<LandingViewModel> {
    Button btntologin,btnToRegister;


    public static LandingFragment newInstance() {
        return new LandingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel=getViewModel(LandingViewModel.class);
        btntologin=view.findViewById(R.id.btn_landing_to_login);
        btnToRegister=view.findViewById(R.id.btn_landing_to_register);


        btntologin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(LoginFragment.newInstance(),true);

            }
        });

        btnToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(RegisterFragment.newInstance(), true);

            }
        });
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

    @Override
    protected boolean shouldShowBackButton() {
        return false;
    }
}