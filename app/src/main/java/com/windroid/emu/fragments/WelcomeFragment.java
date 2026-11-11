package com.windroid.emu.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class WelcomeFragment extends Fragment {
    private int fragment;

    public WelcomeFragment() {
    }

    public WelcomeFragment(int fragment) {
        this.fragment = fragment;
        Bundle args = new Bundle();
        args.putInt("fragment_layout", fragment);
        setArguments(args);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            fragment = getArguments().getInt("fragment_layout", fragment);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (fragment == 0 && getArguments() != null) {
            fragment = getArguments().getInt("fragment_layout", 0);
        }
        return inflater.inflate(fragment, container, false);
    }
}
