package ru.netology.springBootDemo.model;

import ru.netology.springBootDemo.model.SystemProfile;

public class DevProfile implements SystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is dev";
    }
}
