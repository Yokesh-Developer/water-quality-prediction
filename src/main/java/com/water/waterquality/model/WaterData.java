package com.water.waterquality.model;

import jakarta.persistence.*;

@Entity
public class WaterData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private float ph;
    private float turbidity;
    private float temperature;
    private float tds;
    private String quality;

    public Long getId() { return id; }

    public float getPh() { return ph; }
    public void setPh(float ph) { this.ph = ph; }

    public float getTurbidity() { return turbidity; }
    public void setTurbidity(float turbidity) { this.turbidity = turbidity; }

    public float getTemperature() { return temperature; }
    public void setTemperature(float temperature) { this.temperature = temperature; }

    public float getTds() { return tds; }
    public void setTds(float tds) { this.tds = tds; }

    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }
}