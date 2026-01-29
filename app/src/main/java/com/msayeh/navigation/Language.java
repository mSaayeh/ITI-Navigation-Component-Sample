package com.msayeh.navigation;

import androidx.annotation.IdRes;

public enum Language {
    JAVA("Java", R.id.cb_java), CPP("C++", R.id.cb_cpp), C_SHARP("C#", R.id.cb_csharp);

    private final String name;
    @IdRes
    private final int checkboxId;
    Language(String name, @IdRes int checkboxId) {
        this.name = name;
        this.checkboxId = checkboxId;
    }

    public static Language fromId(@IdRes int checkboxId) {
        if (checkboxId == JAVA.checkboxId) return JAVA;
        else if (checkboxId == CPP.checkboxId) return CPP;
        else if (checkboxId == C_SHARP.checkboxId) return C_SHARP;
        return null;
    }

    public String getName() {
        return name;
    }
}
