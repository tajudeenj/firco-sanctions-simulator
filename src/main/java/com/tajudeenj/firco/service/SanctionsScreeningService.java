package com.tajudeenj.firco.service;

import com.tajudeenj.firco.model.ScreeningRequest;
import com.tajudeenj.firco.model.ScreeningResult;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SanctionsScreeningService {

    // Simulated OFAC / UN sanctions list
    private static final List<String> SANCTIONS_LIST = Arrays.asList(
        "JOHN DOE TERRORIST",
        "IRAN NUCLEAR CORP",
        "BLACKLISTED ENTITY LTD",
        "OFAC BLOCKED PERSON",
        "UN SANCTIONED PARTY"
    );

    private static final List<String> PEP_LIST = Arrays.asList(
        "POLITICALLY EXPOSED PERSON",
        "FOREIGN OFFICIAL NAME",
        "STATE OWNED ENTERPRISE"
    );

    /**
     * Screen a name or entity against sanctions and PEP lists.
     * Mirrors FIRCO Trust name screening logic.
     */
    public ScreeningResult screenName(ScreeningRequest request) {
        String name = request.getName().toUpperCase().trim();
        ScreeningResult result = new ScreeningResult();
        result.setRequestId(UUID.randomUUID().toString());
        result.setScreenedName(request.getName());
        result.setTimestamp(new Date().toString());

        // Exact match check
        if (SANCTIONS_LIST.contains(name)) {
            result.setStatus("BLOCKED");
            result.setMatchType("EXACT_MATCH");
            result.setRiskScore(100);
            result.setMessage("Entity found on OFAC/UN Sanctions list. Transaction blocked.");
            return result;
        }

        // Fuzzy/partial match check
        for (String sanctioned : SANCTIONS_LIST) {
            if (fuzzyMatch(name, sanctioned) > 0.7) {
                result.setStatus("REVIEW");
                result.setMatchType("FUZZY_MATCH");
                result.setRiskScore(75);
                result.setMessage("Possible match found. Manual review required.");
                result.setMatchedEntry(sanctioned);
                return result;
            }
        }

        // PEP check
        for (String pep : PEP_LIST) {
            if (name.contains(pep) || pep.contains(name)) {
                result.setStatus("PEP_ALERT");
                result.setMatchType("PEP_MATCH");
                result.setRiskScore(60);
                result.setMessage("Politically Exposed Person detected. Enhanced due diligence required.");
                return result;
            }
        }

        result.setStatus("CLEAR");
        result.setMatchType("NO_MATCH");
        result.setRiskScore(0);
        result.setMessage("No sanctions or PEP match found. Transaction may proceed.");
        return result;
    }

    /**
     * Screen a transaction (amount + counterparty).
     * Mirrors FIRCO Continuity transaction screening.
     */
    public ScreeningResult screenTransaction(ScreeningRequest request) {
        ScreeningResult nameResult = screenName(request);

        // Additional transaction-level checks
        if (request.getAmount() != null && request.getAmount() > 100000) {
            if (nameResult.getRiskScore() > 0) {
                nameResult.setRiskScore(Math.min(100, nameResult.getRiskScore() + 20));
                nameResult.setMessage(nameResult.getMessage() + " HIGH VALUE transaction flagged.");
            }
        }

        return nameResult;
    }

    private double fuzzyMatch(String s1, String s2) {
        // Simple word overlap ratio
        Set<String> words1 = new HashSet<>(Arrays.asList(s1.split(" ")));
        Set<String> words2 = new HashSet<>(Arrays.asList(s2.split(" ")));
        Set<String> intersection = new HashSet<>(words1);
        intersection.retainAll(words2);
        return (double) intersection.size() / Math.max(words1.size(), words2.size());
    }
}
