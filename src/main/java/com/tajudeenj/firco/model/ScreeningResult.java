package com.tajudeenj.firco.model;

public class ScreeningResult {
    private String requestId;
    private String screenedName;
    private String status;       // CLEAR, REVIEW, BLOCKED, PEP_ALERT
    private String matchType;    // NO_MATCH, EXACT_MATCH, FUZZY_MATCH, PEP_MATCH
    private int riskScore;       // 0–100
    private String message;
    private String matchedEntry;
    private String timestamp;

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    public String getScreenedName() { return screenedName; }
    public void setScreenedName(String screenedName) { this.screenedName = screenedName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMatchType() { return matchType; }
    public void setMatchType(String matchType) { this.matchType = matchType; }
    public int getRiskScore() { return riskScore; }
    public void setRiskScore(int riskScore) { this.riskScore = riskScore; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getMatchedEntry() { return matchedEntry; }
    public void setMatchedEntry(String matchedEntry) { this.matchedEntry = matchedEntry; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
