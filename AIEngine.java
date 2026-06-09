

import java.io.*;
import java.net.*;
import java.util.*;

public class AIEngine {

    // ── OpenRouter Config ────────────────────────────────────────────
    private static final String API_URL   = "https://openrouter.ai/api/v1/chat/completions";
    private static final String MODEL     = "meta-llama/llama-3.1-8b-instruct:free";
    private static String       API_KEY   = loadApiKey();

    // ── Load API key from .env file ──────────────────────────────────
    private static String loadApiKey() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(".env"));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("OPENROUTER_API_KEY=")) {
                    reader.close();
                    return line.substring("OPENROUTER_API_KEY=".length()).trim();
                }
            }
            reader.close();
        } catch (Exception ignored) {}
        return "";
    }

    // ════════════════════════════════════════════════════════════════
    //  SYMPTOM CHECKER
    // ════════════════════════════════════════════════════════════════
    public static String checkSymptoms(String symptoms) {
        // Try real AI first
        if (!API_KEY.isEmpty() && !API_KEY.equals("your_openrouter_api_key_here")) {
            String aiResult = callOpenRouter(buildSymptomPrompt(symptoms));
            if (aiResult != null && !aiResult.startsWith("ERROR")) {
                return JsonBuilder.object(
                    "mode",    "AI",
                    "result",  aiResult,
                    "source",  "OpenRouter (Llama 3.1)"
                );
            }
        }
        // Fallback to rule-based
        return ruleBasedSymptomCheck(symptoms);
    }

    // ── Rule-based symptom checker ────────────────────────────────────
    private static String ruleBasedSymptomCheck(String input) {
        String s = input.toLowerCase();
        List<String> diseases   = new ArrayList<>();
        List<String> specialist = new ArrayList<>();
        List<String> tips       = new ArrayList<>();
        String urgency          = "LOW";

        // ── Fever rules ──
        if (s.contains("fever") || s.contains("bukhar")) {
            if (s.contains("rash") || s.contains("spots"))     { diseases.add("Dengue Fever");     specialist.add("General Physician"); urgency = "HIGH"; }
            if (s.contains("chills") || s.contains("shivering")){ diseases.add("Malaria");          specialist.add("General Physician"); urgency = "HIGH"; }
            if (s.contains("cough") || s.contains("cold"))      { diseases.add("Flu / COVID-19");   specialist.add("General Physician"); urgency = "MEDIUM"; }
            else                                                 { diseases.add("Viral Fever");      specialist.add("General Physician"); urgency = "MEDIUM"; }
            tips.add("Drink plenty of water and rest");
            tips.add("Take Paracetamol for fever above 38C");
        }

        // ── Chest / Heart rules ──
        if (s.contains("chest pain") || s.contains("seene mein dard")) {
            diseases.add("Possible Cardiac Issue"); specialist.add("Cardiologist"); urgency = "EMERGENCY";
            tips.add("Go to emergency room IMMEDIATELY");
        }
        if (s.contains("palpitation") || s.contains("heart beat") || s.contains("dil ki dharkan")) {
            diseases.add("Arrhythmia / Anxiety"); specialist.add("Cardiologist"); urgency = "HIGH";
            tips.add("Avoid caffeine and stress");
        }

        // ── Head rules ──
        if (s.contains("headache") || s.contains("sir dard")) {
            if (s.contains("vision") || s.contains("eye"))      { diseases.add("Migraine");             specialist.add("Neurologist"); urgency = "MEDIUM"; }
            else if (s.contains("neck") || s.contains("stiff")) { diseases.add("Meningitis (possible)");specialist.add("Neurologist"); urgency = "HIGH"; }
            else                                                 { diseases.add("Tension Headache");     specialist.add("General Physician"); }
            tips.add("Rest in a quiet dark room");
            tips.add("Stay hydrated");
        }

        // ── Stomach rules ──
        if (s.contains("stomach") || s.contains("pet dard") || s.contains("nausea") || s.contains("vomit")) {
            if (s.contains("blood") || s.contains("khoon"))     { diseases.add("GI Bleeding");           specialist.add("Gastroenterologist"); urgency = "EMERGENCY"; }
            else if (s.contains("diarrhea") || s.contains("loose")){ diseases.add("Gastroenteritis");    specialist.add("General Physician");   urgency = "MEDIUM"; }
            else                                                 { diseases.add("Indigestion / Acidity"); specialist.add("Gastroenterologist"); }
            tips.add("Avoid spicy and oily food");
            tips.add("Drink oral rehydration solution (ORS)");
        }

        // ── Breathing rules ──
        if (s.contains("breathing") || s.contains("shortness") || s.contains("sans") || s.contains("cough")) {
            if (s.contains("wheezing") || s.contains("asthma")) { diseases.add("Asthma");   specialist.add("Pulmonologist"); urgency = "HIGH"; }
            else if (s.contains("persistent") || s.contains("blood")){ diseases.add("Pneumonia / TB"); specialist.add("Pulmonologist"); urgency = "HIGH"; }
            else                                                 { diseases.add("Bronchitis / Respiratory Infection"); specialist.add("Pulmonologist"); urgency = "MEDIUM"; }
            tips.add("Avoid smoke and dust");
            tips.add("Use steam inhalation for relief");
        }

        // ── Joint / Bone rules ──
        if (s.contains("joint") || s.contains("bone") || s.contains("hadi") || s.contains("knee") || s.contains("back pain")) {
            if (s.contains("swollen") || s.contains("warm"))    { diseases.add("Arthritis");     specialist.add("Orthopedist"); urgency = "MEDIUM"; }
            else                                                 { diseases.add("Musculoskeletal Pain"); specialist.add("Orthopedist"); }
            tips.add("Apply ice for swelling, heat for stiffness");
            tips.add("Avoid heavy lifting");
        }

        // ── Skin rules ──
        if (s.contains("rash") || s.contains("skin") || s.contains("itching") || s.contains("khujli")) {
            if (s.contains("spreading") || s.contains("blisters")){ diseases.add("Chickenpox / Herpes"); specialist.add("Dermatologist"); urgency = "HIGH"; }
            else                                                   { diseases.add("Allergic Reaction / Eczema"); specialist.add("Dermatologist"); urgency = "MEDIUM"; }
            tips.add("Do not scratch the affected area");
            tips.add("Apply calamine lotion for relief");
        }

        // ── Diabetes signals ──
        if (s.contains("thirst") || s.contains("frequent urination") || s.contains("fatigue") || s.contains("tired")) {
            diseases.add("Possible Diabetes / Anaemia"); specialist.add("Endocrinologist"); urgency = "MEDIUM";
            tips.add("Get a blood sugar test done");
            tips.add("Reduce sugar intake");
        }

        // Default if nothing matched
        if (diseases.isEmpty()) {
            diseases.add("Condition unclear — needs examination");
            specialist.add("General Physician");
            tips.add("Please describe symptoms in more detail");
            tips.add("Visit a doctor for proper diagnosis");
        }

        // Build result JSON
        String diseaseList   = "\"" + String.join(" | ", diseases)   + "\"";
        String specialistStr = "\"" + String.join(", ", specialist)  + "\"";
        String tipsList      = "\"" + String.join(" | ", tips)       + "\"";

        return JsonBuilder.object(
            "mode",       "offline",
            "urgency",    urgency,
            "diseases",   diseaseList.replace("\"",""),
            "specialist", specialistStr.replace("\"",""),
            "tips",       tipsList.replace("\"",""),
            "source",     "Rule-based Engine"
        );
    }

    // ════════════════════════════════════════════════════════════════
    //  PATIENT RISK ASSESSMENT
    // ════════════════════════════════════════════════════════════════
    public static String assessRisk(String name, int age, String bloodGroup, String disease) {
        List<String> risks   = new ArrayList<>();
        List<String> actions = new ArrayList<>();
        String level = "LOW";

        // ── Age-based risks ──
        if (age >= 60) {
            risks.add("Senior patient (age " + age + ") — higher risk for complications");
            actions.add("Schedule regular checkups every 3 months");
            actions.add("Monitor blood pressure and blood sugar regularly");
            level = "HIGH";
        } else if (age >= 40) {
            risks.add("Middle-aged — increased risk for lifestyle diseases");
            actions.add("Annual health screening recommended");
            level = "MEDIUM";
        }
        if (age < 12) {
            risks.add("Pediatric patient — requires child-specific dosage");
            actions.add("Consult Pediatrician for all medications");
            level = "MEDIUM";
        }

        // ── Blood group based ──
        String bg = bloodGroup.toUpperCase();
        if (bg.equals("O-")) {
            risks.add("Blood group O- (Universal donor — rare type)");
            actions.add("Maintain blood supply records carefully");
            actions.add("Emergency transfusions may be difficult");
        }
        if (bg.equals("AB+") || bg.equals("AB-")) {
            risks.add("Blood group " + bg + " — may have higher cardiac risk tendency");
            actions.add("Monitor cardiovascular health");
        }

        // ── Disease-based risks ──
        String d = disease.toLowerCase();
        if (d.contains("diabetes") || d.contains("sugar")) {
            risks.add("Diabetic patient — risk of kidney, eye, nerve damage");
            actions.add("Check HbA1c every 3 months");
            actions.add("Daily foot inspection required");
            actions.add("Strict diet control essential");
            level = "HIGH";
        }
        if (d.contains("blood pressure") || d.contains("hypertension") || d.contains("bp")) {
            risks.add("Hypertensive — increased stroke and heart attack risk");
            actions.add("Monitor BP daily");
            actions.add("Low-sodium diet recommended");
            level = "HIGH";
        }
        if (d.contains("heart") || d.contains("cardiac")) {
            risks.add("Cardiac condition — needs continuous monitoring");
            actions.add("Keep emergency medication available");
            actions.add("Avoid strenuous physical activity");
            level = "EMERGENCY";
        }
        if (d.contains("asthma")) {
            risks.add("Asthma patient — risk of acute attacks");
            actions.add("Always carry inhaler");
            actions.add("Avoid cold air and dust");
            level = level.equals("LOW") ? "MEDIUM" : level;
        }
        if (d.contains("cancer")) {
            risks.add("Cancer patient — immune system may be compromised");
            actions.add("Infection prevention is critical");
            actions.add("Coordinate with oncologist for all treatments");
            level = "HIGH";
        }

        // ── Age + Disease combo risks ──
        if (age >= 50 && (d.contains("diabetes") || d.contains("blood pressure"))) {
            risks.add("Age + chronic disease combination — very high risk");
            actions.add("Immediate specialist referral recommended");
            level = "EMERGENCY";
        }

        if (risks.isEmpty()) {
            risks.add("No major risk factors detected");
            actions.add("Maintain healthy lifestyle");
            actions.add("Annual health checkup recommended");
        }

        String riskStr   = String.join(" | ", risks);
        String actionStr = String.join(" | ", actions);

        return JsonBuilder.object(
            "patient",  name,
            "age",      String.valueOf(age),
            "level",    level,
            "risks",    riskStr,
            "actions",  actionStr
        );
    }

    // ════════════════════════════════════════════════════════════════
    //  OPENROUTER API CALL
    // ════════════════════════════════════════════════════════════════
    private static String buildSymptomPrompt(String symptoms) {
        return "A patient has these symptoms: " + symptoms + ". "
             + "In 3-4 lines, list: 1) Possible conditions 2) Which doctor to see 3) One immediate tip. "
             + "Be concise and clear. Add disclaimer to consult a real doctor.";
    }

    private static String callOpenRouter(String userMessage) {
        try {
            String body = "{"
                + "\"model\":\"" + MODEL + "\","
                + "\"max_tokens\":300,"
                + "\"messages\":[{\"role\":\"system\",\"content\":\"You are a helpful hospital assistant.\"},"
                + "{\"role\":\"user\",\"content\":\"" + userMessage.replace("\"", "'") + "\"}]"
                + "}";

            URL url = URI.create(API_URL).toURL();
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type",  "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
            conn.setRequestProperty("HTTP-Referer",  "https://paf-iast.edu.pk");
            conn.setDoOutput(true);
            conn.setConnectTimeout(8000);
            conn.setReadTimeout(15000);

            // Send request
            OutputStream os = conn.getOutputStream();
            os.write(body.getBytes("UTF-8"));
            os.close();

            // Read response
            int code = conn.getResponseCode();
            if (code != 200) return "ERROR: " + code;

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) response.append(line);
            br.close();

            // Parse content from JSON (simple extraction)
            String resp = response.toString();
            int start = resp.indexOf("\"content\":\"") + 11;
            int end   = resp.indexOf("\"}", start);
            if (start > 10 && end > start) {
                return resp.substring(start, end)
                           .replace("\\n", " ")
                           .replace("\\\"", "'");
            }
            return "ERROR: Could not parse response";

        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}
