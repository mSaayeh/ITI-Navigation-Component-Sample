package com.msayeh.navigation;

import java.io.Serializable;
import java.util.List;

public class Person implements Serializable {
    private String name;
    private Gender gender;
    private List<Language> preferredLanguages;

    public Person(String name, Gender gender, List<Language> preferredLanguages) {
        this.name = name;
        this.gender = gender;
        this.preferredLanguages = preferredLanguages;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public List<Language> getPreferredLanguages() {
        return preferredLanguages;
    }

    public String getPreferredLanguagesString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < preferredLanguages.size(); i++) {
            builder.append(preferredLanguages.get(i).getName());
            if (i == preferredLanguages.size() - 1) break;
            if (i < preferredLanguages.size() - 2) {
                builder.append(", ");
            } else {
                builder.append(", and ");
            }
        }
        return builder.toString();
    }
}
