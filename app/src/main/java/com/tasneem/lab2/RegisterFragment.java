package com.tasneem.lab2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import java.util.ArrayList;

public class RegisterFragment extends Fragment {
    private Button button;
    private EditText editTextUsername;
    private EditText editTextPasswords;
    private RadioGroup radioGroup;
    private CheckBox checkBoxJava;
    private CheckBox checkBoxC;
    private CheckBox checkBoxC_;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        button = view.findViewById(R.id.button);
        editTextUsername = view.findViewById(R.id.editTextUsername);
        editTextPasswords = view.findViewById(R.id.editTextPassword);
        radioGroup = view.findViewById(R.id.radioGroupGender);
        checkBoxJava = view.findViewById(R.id.checkBoxJava);
        checkBoxC = view.findViewById(R.id.checkBoxC);
        checkBoxC_ = view.findViewById(R.id.checkBoxC_);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = editTextUsername.getText().toString();
                String password = editTextPasswords.getText().toString();
                int selectedId = radioGroup.getCheckedRadioButtonId();

                String gender = (selectedId == R.id.radioButtonMale) ? "Male" : "Female";

                ArrayList<String> languagesList = new ArrayList<>();
                if (checkBoxC.isChecked()) languagesList.add("C");
                if (checkBoxC_.isChecked()) languagesList.add("C++");
                if (checkBoxJava.isChecked()) languagesList.add("Java");
                String[] languages = languagesList.toArray(new String[0]);

                User user = new User(username, password, gender, languages);

                RegisterFragmentDirections.ActionRegisterToDetailsFragment2 action =
                        RegisterFragmentDirections.actionRegisterToDetailsFragment2(user);

                Navigation.findNavController(view).navigate(action);
            }
        });

    }
}