// =====================================================
// REST SERVER — Java built-in HTTP server
// No external libraries! Uses com.sun.net.httpserver
// Runs on http://localhost:8080
// =====================================================

import com.sun.net.httpserver.*;

import java.io.*;
import java.net.*;
import java.util.*;

public class RestServer {

    private static Hospital hospital = Hospital.getInstance();

    // ── Start the server ─────────────────────────────────────────────
    public static void start() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Register all API endpoints
        server.createContext("/api/dashboard",      RestServer::handleDashboard);
        server.createContext("/api/patients",       RestServer::handlePatients);
        server.createContext("/api/doctors",        RestServer::handleDoctors);
        server.createContext("/api/nurses",         RestServer::handleNurses);
        server.createContext("/api/appointments",   RestServer::handleAppointments);
        server.createContext("/api/records",        RestServer::handleRecords);
        server.createContext("/api/bills",          RestServer::handleBills);
        server.createContext("/api/ai/symptoms",    RestServer::handleSymptoms);
        server.createContext("/api/ai/risk",        RestServer::handleRisk);

        // Serve frontend files
        server.createContext("/", RestServer::handleFrontend);

        server.setExecutor(null);
        server.start();
        System.out.println("Server started at http://localhost:8080");
        System.out.println("Open your browser and go to http://localhost:8080");
    }

    // ════════════════════════════════════════════════════════════════
    //  DASHBOARD
    // ════════════════════════════════════════════════════════════════
    static void handleDashboard(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("GET")) { send(ex, 405, "{}"); return; }

        String json = JsonBuilder.object(
            "patients",     String.valueOf(hospital.getPatientCount()),
            "doctors",      String.valueOf(hospital.getDoctorCount()),
            "nurses",       String.valueOf(hospital.getNurseCount()),
            "appointments", String.valueOf(hospital.getAppointmentCount()),
            "records",      String.valueOf(hospital.getRecordCount()),
            "bills",        String.valueOf(hospital.getBillCount())
        );
        send(ex, 200, json);
    }

    // ════════════════════════════════════════════════════════════════
    //  PATIENTS
    // ════════════════════════════════════════════════════════════════
    static void handlePatients(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();

        if (method.equals("GET")) {
            List<Patient> list = hospital.getAllPatients();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                Patient p = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",         p.getId(),
                    "name",       p.getName(),
                    "age",        String.valueOf(p.getAge()),
                    "phone",      p.getPhone(),
                    "bloodGroup", p.getBloodGroup(),
                    "disease",    p.getDisease(),
                    "bill",       String.valueOf(p.getBillAmount())
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (method.equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id         = hospital.newPatientId();
            String name       = data.getOrDefault("name",       "Unknown");
            int    age        = parseInt(data.getOrDefault("age", "0"));
            String phone      = data.getOrDefault("phone",      "N/A");
            String bloodGroup = data.getOrDefault("bloodGroup", "N/A");

            Patient p = new Patient(id, name, age, phone, bloodGroup);
            if (data.containsKey("disease")) p.setDisease(data.get("disease"));
            hospital.addPatient(p);
            send(ex, 200, JsonBuilder.success("Patient added with ID: " + id));

        } else {
            send(ex, 405, JsonBuilder.error("Method not allowed"));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  DOCTORS
    // ════════════════════════════════════════════════════════════════
    static void handleDoctors(HttpExchange ex) throws IOException {
        String method = ex.getRequestMethod();

        if (method.equals("GET")) {
            List<Doctor> list = hospital.getAllDoctors();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                Doctor d = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",             d.getStaffId(),
                    "name",           d.getName(),
                    "age",            String.valueOf(d.getAge()),
                    "phone",          d.getPhone(),
                    "department",     d.getDepartment(),
                    "specialization", d.getSpecialization(),
                    "fee",            String.valueOf(d.getConsultationFee()),
                    "available",      String.valueOf(d.isAvailable())
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (method.equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id   = hospital.newDoctorId();
            String name = data.getOrDefault("name",           "Unknown");
            int    age  = parseInt(data.getOrDefault("age",   "30"));
            String phone= data.getOrDefault("phone",          "N/A");
            String dept = data.getOrDefault("department",     "General");
            double sal  = parseDouble(data.getOrDefault("salary","100000"));
            String spec = data.getOrDefault("specialization", "General");
            double fee  = parseDouble(data.getOrDefault("fee","1000"));

            Doctor d = new Doctor(id, name, age, phone, dept, sal, spec, fee);
            hospital.addDoctor(d);
            send(ex, 200, JsonBuilder.success("Doctor added with ID: " + id));

        } else {
            send(ex, 405, JsonBuilder.error("Method not allowed"));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  NURSES
    // ════════════════════════════════════════════════════════════════
    static void handleNurses(HttpExchange ex) throws IOException {
        if (ex.getRequestMethod().equals("GET")) {
            List<Nurse> list = hospital.getAllNurses();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                Nurse n = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",    n.getStaffId(),
                    "name",  n.getName(),
                    "ward",  n.getWard(),
                    "shift", n.getShift(),
                    "phone", n.getPhone()
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (ex.getRequestMethod().equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id    = hospital.newNurseId();
            String name  = data.getOrDefault("name",  "Unknown");
            int    age   = parseInt(data.getOrDefault("age","25"));
            String phone = data.getOrDefault("phone", "N/A");
            String dept  = data.getOrDefault("department","General");
            double sal   = parseDouble(data.getOrDefault("salary","60000"));
            String ward  = data.getOrDefault("ward",  "Ward A");
            String shift = data.getOrDefault("shift", "MORNING");
            Nurse n = new Nurse(id, name, age, phone, dept, sal, ward, shift);
            hospital.addNurse(n);
            send(ex, 200, JsonBuilder.success("Nurse added with ID: " + id));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  APPOINTMENTS
    // ════════════════════════════════════════════════════════════════
    static void handleAppointments(HttpExchange ex) throws IOException {
        if (ex.getRequestMethod().equals("GET")) {
            List<Appointment> list = hospital.getAllAppointments();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                Appointment a = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",          a.getAppointmentId(),
                    "patientName", a.getPatientName(),
                    "doctorName",  a.getDoctorName(),
                    "date",        a.getDate(),
                    "status",      a.getStatus()
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (ex.getRequestMethod().equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id     = hospital.newAppointmentId();
            String pName  = data.getOrDefault("patientName","Unknown");
            String dName  = data.getOrDefault("doctorName", "Unknown");
            String date   = data.getOrDefault("date",       "TBD");
            String time   = data.getOrDefault("time",       "TBD");
            String reason = data.getOrDefault("reason",     "Checkup");
            Appointment a = new Appointment(id, pName, dName, date, time, reason);
            a.confirm();
            hospital.addAppointment(a);
            send(ex, 200, JsonBuilder.success("Appointment booked: " + id));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  MEDICAL RECORDS
    // ════════════════════════════════════════════════════════════════
    static void handleRecords(HttpExchange ex) throws IOException {
        if (ex.getRequestMethod().equals("GET")) {
            List<MedicalRecord> list = hospital.getAllRecords();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                MedicalRecord r = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",           r.getRecordId(),
                    "patientName",  r.getPatientName(),
                    "diagnosis",    r.getDiagnosis()
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (ex.getRequestMethod().equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id    = hospital.newRecordId();
            String pName = data.getOrDefault("patientName",  "Unknown");
            String dName = data.getOrDefault("doctorName",   "Unknown");
            String diag  = data.getOrDefault("diagnosis",    "N/A");
            String pres  = data.getOrDefault("prescription", "N/A");
            String date  = data.getOrDefault("date",         "Today");
            MedicalRecord r = new MedicalRecord(id, pName, dName, diag, pres, date);
            hospital.addRecord(r);
            send(ex, 200, JsonBuilder.success("Record added: " + id));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  BILLS
    // ════════════════════════════════════════════════════════════════
    static void handleBills(HttpExchange ex) throws IOException {
        if (ex.getRequestMethod().equals("GET")) {
            List<Bill> list = hospital.getAllBills();
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(",");
                Bill b = list.get(i);
                sb.append(JsonBuilder.object(
                    "id",          b.getBillId(),
                    "patientName", b.getPatientName(),
                    "total",       String.valueOf(b.getTotal()),
                    "paid",        String.valueOf(b.isPaid())
                ));
            }
            sb.append("]");
            send(ex, 200, sb.toString());

        } else if (ex.getRequestMethod().equals("POST")) {
            String body = readBody(ex);
            Map<String, String> data = parseJson(body);
            String id    = hospital.newBillId();
            String pName = data.getOrDefault("patientName",  "Unknown");
            double cFee  = parseDouble(data.getOrDefault("consultationFee","0"));
            double mCost = parseDouble(data.getOrDefault("medicineCost","0"));
            double other = parseDouble(data.getOrDefault("otherCharges","0"));
            Bill b = new Bill(id, pName, cFee);
            b.setMedicineCost(mCost);
            b.setOtherCharges(other);
            hospital.addBill(b);
            send(ex, 200, JsonBuilder.success("Bill created: " + id));
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  AI ENDPOINTS
    // ════════════════════════════════════════════════════════════════
    static void handleSymptoms(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) { send(ex, 405, "{}"); return; }
        String body = readBody(ex);
        Map<String, String> data = parseJson(body);
        String symptoms = data.getOrDefault("symptoms", "");
        if (symptoms.isEmpty()) { send(ex, 400, JsonBuilder.error("No symptoms provided")); return; }
        String result = AIEngine.checkSymptoms(symptoms);
        send(ex, 200, result);
    }

    static void handleRisk(HttpExchange ex) throws IOException {
        if (!ex.getRequestMethod().equals("POST")) { send(ex, 405, "{}"); return; }
        String body = readBody(ex);
        Map<String, String> data = parseJson(body);
        String name       = data.getOrDefault("name",       "Patient");
        int    age        = parseInt(data.getOrDefault("age","0"));
        String bloodGroup = data.getOrDefault("bloodGroup", "O+");
        String disease    = data.getOrDefault("disease",    "None");
        String result = AIEngine.assessRisk(name, age, bloodGroup, disease);
        send(ex, 200, result);
    }

    // ════════════════════════════════════════════════════════════════
    //  SERVE FRONTEND FILES
    // ════════════════════════════════════════════════════════════════
    static void handleFrontend(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/") || path.equals("/index.html")) {
            File file = new File("frontend/index.html");
            if (file.exists()) {
                byte[] bytes = readFile(file);
                ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
                ex.sendResponseHeaders(200, bytes.length);
                ex.getResponseBody().write(bytes);
                ex.getResponseBody().close();
            } else {
                String msg = "<h2>Put frontend/index.html in project folder</h2>";
                send(ex, 200, msg);
            }
        } else {
            send(ex, 404, "Not found");
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  HELPERS
    // ════════════════════════════════════════════════════════════════
    private static void send(HttpExchange ex, int code, String body) throws IOException {
        ex.getResponseHeaders().set("Content-Type",                 "application/json");
        ex.getResponseHeaders().set("Access-Control-Allow-Origin",  "*");
        ex.getResponseHeaders().set("Access-Control-Allow-Methods", "GET,POST,OPTIONS");
        ex.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        if (ex.getRequestMethod().equals("OPTIONS")) { ex.sendResponseHeaders(200, -1); return; }
        byte[] bytes = body.getBytes("UTF-8");
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.getResponseBody().close();
    }

    private static String readBody(HttpExchange ex) throws IOException {
        return new String(ex.getRequestBody().readAllBytes(), "UTF-8");
    }

    private static byte[] readFile(File file) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        byte[] data = fis.readAllBytes();
        fis.close();
        return data;
    }

    // Very simple JSON parser — handles {"key":"value","key2":"value2"}
    private static Map<String, String> parseJson(String json) {
        Map<String, String> map = new HashMap<>();
        if (json == null || json.isEmpty()) return map;
        json = json.trim().replaceAll("^\\{|\\}$", "");
        String[] pairs = json.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (String pair : pairs) {
            String[] kv = pair.split(":", 2);
            if (kv.length == 2) {
                String key = kv[0].trim().replaceAll("\"", "");
                String val = kv[1].trim().replaceAll("^\"|\"$", "");
                map.put(key, val);
            }
        }
        return map;
    }

    private static int    parseInt(String s)    { try { return Integer.parseInt(s.trim());    } catch (Exception e) { return 0;   } }
    private static double parseDouble(String s) { try { return Double.parseDouble(s.trim());  } catch (Exception e) { return 0.0; } }
}
