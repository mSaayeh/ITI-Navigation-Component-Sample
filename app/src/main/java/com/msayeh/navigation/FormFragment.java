package com.msayeh.navigation;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FormFragment extends Fragment {

    private EditText usernameEt;
    private EditText passwordEt;
    private RadioGroup genderRg;
    private CheckBox javaCb;
    private CheckBox cppCb;
    private CheckBox cSharpCb;
    private Button enterBtn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initViews(view);

        NavController controller = Navigation.findNavController(view);

        enterBtn.setOnClickListener(view1 -> {
            Log.d("asd --> ", "gender: " + genderRg.getCheckedRadioButtonId());
            Gender selectedGender = Gender.fromId(genderRg.getCheckedRadioButtonId());
            List<Language> preferredLanguages = getPreferredLanguages();

            Person person = new Person(usernameEt.getText().toString(), selectedGender, preferredLanguages);
            controller.navigate(FormFragmentDirections.actionFormFragmentToResultFragment(person));
        });
    }

    List<Language> getPreferredLanguages() {
        List<Language> preferredLanguages = new ArrayList<>();
        if (javaCb.isChecked()) preferredLanguages.add(Language.JAVA);
        if (cppCb.isChecked()) preferredLanguages.add(Language.CPP);
        if (cSharpCb.isChecked()) preferredLanguages.add(Language.C_SHARP);
        return preferredLanguages;
    }

    void initViews(View view) {
        usernameEt = view.findViewById(R.id.et_username);
        passwordEt = view.findViewById(R.id.et_password);
        genderRg = view.findViewById(R.id.rg_gender);
        javaCb = view.findViewById(R.id.cb_java);
        cppCb = view.findViewById(R.id.cb_cpp);
        cSharpCb = view.findViewById(R.id.cb_csharp);
        enterBtn = view.findViewById(R.id.btn_enter);
    }
}