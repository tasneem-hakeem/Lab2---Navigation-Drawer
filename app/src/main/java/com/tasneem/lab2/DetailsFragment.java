package com.tasneem.lab2;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DetailsFragment extends Fragment {
    private TextView userDataTextView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        userDataTextView = view.findViewById(R.id.userDataTextView);

        User user;
        if (getArguments() != null) {

            user = DetailsFragmentArgs.fromBundle(getArguments()).getUser();
            StringBuilder userData = new StringBuilder("Username: " + user.getUsername() + "\n" +
                    "Gender: " + user.getGender() + "\n" +
                    "Languages: ");
            for (String language : user.getLanguages()) {
                userData.append(language).append("  ");
            }
            Log.d("DETAILS", "User = " + user.getUsername());

            userDataTextView.setText(userData.toString());
        }
    }
}