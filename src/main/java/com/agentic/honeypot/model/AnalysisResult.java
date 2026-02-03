package com.agentic.honeypot.model;

import java.util.List;

public class AnalysisResult {
    private String scamType;
    private String intent;
    private List<String> indicators;
    private String riskLevel;
    private double confidence;
    private String summary;

    public String getScamType() { return scamType; }
    public void setScamType(String scamType) { this.scamType = scamType; }
    public String getIntent() { return intent; }
    public void setIntent(String intent) { this.intent = intent; }
    public List<String> getIndicators() { return indicators; }
    public void setIndicators(List<String> indicators) { this.indicators = indicators; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public double getConfidence() { return confidence; }
    public void setConfidence(double confidence) { this.confidence = confidence; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}