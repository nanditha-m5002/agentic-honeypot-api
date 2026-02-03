package com.agentic.honeypot.service;

import com.agentic.honeypot.model.AnalysisResult;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnalysisService {
    public AnalysisResult analyze(String message) {
        AnalysisResult r = new AnalysisResult();
        message = message.toLowerCase();
        List<String> ind = new ArrayList<>();

        if (message.contains("won") || message.contains("prize")) {
            r.setScamType("Lottery Scam");
            r.setIntent("Financial Fraud");
            r.setRiskLevel("High");
            r.setConfidence(0.9);
            ind.add("Fake reward claim");
        } else {
            r.setScamType("Unknown");
            r.setIntent("Unknown");
            r.setRiskLevel("Low");
            r.setConfidence(0.4);
        }

        if (message.contains("http") || message.contains("click")) {
            ind.add("Suspicious link");
        }

        r.setIndicators(ind);
        r.setSummary("Message analyzed for scam patterns.");
        return r;
    }
}