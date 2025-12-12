package com.cct.bmi_webservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bmi")  // Base path for all BMI-related endpoints
public class BMIController {

    private final BMIService bmiService;

    // Constructor to inject BMIService
    public BMIController(BMIService bmiService) {
        this.bmiService = bmiService;
    }

    // Mapping for BMI calculation endpoint
    @GetMapping("/calculate")
    public BMIResult calculateBMI(@RequestParam double weight,
                                  @RequestParam double height,
                                  @RequestParam String unitSystem) {

        // Calculate BMI using BMIService
        double bmi = bmiService.calculateBMI(weight, height, unitSystem);

        // Determine BMI category
        String category = bmiService.getBMICategory(bmi);

        // Return the result as a BMIResult object
        return new BMIResult(bmi, category, unitSystem);
    }
}
