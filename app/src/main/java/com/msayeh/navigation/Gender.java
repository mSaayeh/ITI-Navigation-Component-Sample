package com.msayeh.navigation;

import androidx.annotation.IdRes;

public enum Gender {
    MALE("Male", R.id.rb_male), FEMALE("Female", R.id.rb_female);

    private final String name;
    @IdRes
    private final int radioButtonId;

    Gender(String name, @IdRes int radioButtonId) {
        this.name = name;
        this.radioButtonId = radioButtonId;
    }

    static Gender fromId(@IdRes int selectedId) {
        if (selectedId == MALE.radioButtonId) return MALE;
        else if (selectedId == FEMALE.radioButtonId) return FEMALE;
        return null;
    }

    public String getName() {
        return name;
    }
}
