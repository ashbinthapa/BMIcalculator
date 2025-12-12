package com.cct.bmi_webservice;

import org.springframework.stereotype.Service;

@Service
public class BMIService {

    // Method to calculate BMI based on the unit system (metric or imperial)
    public double calculateBMI(double weight, double height, String unitSystem) {
        if ("imperial".equalsIgnoreCase(unitSystem)) {
            // Imperial (lbs/inches): BMI = (weight / height^2) * 703
            return (weight / (height * height)) * 703;
        } else {
            // Metric (kg/m^2): BMI = weight / height^2
            return weight / (height * height);
        }
    }

    // Method to determine BMI category
    public String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            return "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
