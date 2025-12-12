package com.cct.bmi_webservice;

public class BMIResult {

    private double bmi;
    private String category;
    private String unitSystem;

    public BMIResult(double bmi, String category, String unitSystem) {
        this.bmi = bmi;
        this.category = category;
        this.unitSystem = unitSystem;
    }

    // Getters
    public double getBmi() {
        return bmi;
    }

    public String getCategory() {
        return category;
    }

    public String getUnitSystem() {
        return unitSystem;
    }
}
