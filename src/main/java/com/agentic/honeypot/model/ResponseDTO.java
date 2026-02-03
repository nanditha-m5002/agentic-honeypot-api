package com.agentic.honeypot.model;

public class ResponseDTO {
    private String status;
    private AnalysisResult analysis;

    public ResponseDTO(String status, AnalysisResult analysis) {
        this.status = status;
        this.analysis = analysis;
    }

    public String getStatus() { return status; }
    public AnalysisResult getAnalysis() { return analysis; }
}