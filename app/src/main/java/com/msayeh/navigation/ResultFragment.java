package com.msayeh.navigation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ResultFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_result, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Person person = ResultFragmentArgs.fromBundle(getArguments()).getPerson();
        String result = getString(R.string.result_message, person.getName(), person.getGender().getName(), person.getPreferredLanguagesString());
        TextView resultTv = view.findViewById(R.id.tv_result);
        resultTv.setText(result);
    }
}