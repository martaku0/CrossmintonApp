package com.example.crossmintonapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;

public class AddFragment extends Fragment {

    private Spinner sportSpinner;
    private ImageView photoImageView;
    private Button selectPhotoButton, submitButton;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add, container, false);

        sportSpinner = view.findViewById(R.id.sportSpinner);
        photoImageView = view.findViewById(R.id.photoImageView);
        selectPhotoButton = view.findViewById(R.id.selectPhotoButton);
        submitButton = view.findViewById(R.id.submitButton);

        String[] sports = {"Crossminton", "Tennis", "Badminton", "Football", "Volleyball"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_item, sports);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sportSpinner.setAdapter(adapter);

        // TODO: dodaj listener do selectPhotoButton (wybór zdjęcia)
        // TODO: dodaj listener do submitButton (zapis danych)

        return view;
    }
}