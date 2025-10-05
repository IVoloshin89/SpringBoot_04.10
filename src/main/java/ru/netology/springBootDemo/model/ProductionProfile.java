package ru.netology.springBootDemo.model;

import ru.netology.springBootDemo.model.SystemProfile;

public class ProductionProfile implements SystemProfile {
    @Override
    public String getProfile() {
        return "Current profile is production";
    }
}
