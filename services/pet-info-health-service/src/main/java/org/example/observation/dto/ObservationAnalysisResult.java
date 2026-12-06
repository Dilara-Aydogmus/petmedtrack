package org.example.observation.dto;

import org.example.observation.ObservationRiskLevel;

public class ObservationAnalysisResult {
    private ObservationRiskLevel riskLevel;
    private double confidence;

    public ObservationAnalysisResult(){
    }

    public ObservationRiskLevel getRiskLevel(){
        return riskLevel;
    }

    public void setRiskLevel(ObservationRiskLevel riskLevel){
        this.riskLevel = riskLevel;
    }

    public double getConfidence(){
        return confidence;
    }

    public void setConfidence(double confidence){
        this.confidence = confidence;
    }
}
