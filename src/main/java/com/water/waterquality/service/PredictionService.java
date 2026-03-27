package com.water.waterquality.service;

import org.springframework.stereotype.Service;

@Service
public class PredictionService {

    public String predict(float ph, float turbidity, float tds) {

        if(ph >= 6.5 && ph <= 8.5 && turbidity < 5 && tds < 300)
            return "Good";

        else if(ph >= 6 && ph <= 9)
            return "Moderate";

        else
            return "Poor";
    }
}
