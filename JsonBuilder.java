// =====================================================
// JSON BUILDER — No external libraries needed!
// Java's built-in String tools only
// =====================================================
// This class helps us send data to the frontend as JSON
// Example output: {"name":"Ali","age":25}

public class JsonBuilder {

    // Build a simple JSON object from key-value pairs
    // Usage: JsonBuilder.object("name","Ali", "age","25")
    public static String object(String... keyValues) {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < keyValues.length - 1; i += 2) {
            if (i > 0) sb.append(",");
            String key = keyValues[i];
            String val = keyValues[i + 1];
            sb.append("\"").append(escape(key)).append("\":");
            // If value looks like a number or boolean, don't add quotes
            if (isRaw(val)) sb.append(val);
            else            sb.append("\"").append(escape(val)).append("\"");
        }
        sb.append("}");
        return sb.toString();
    }

    // Wrap multiple JSON objects in an array
    // Usage: JsonBuilder.array(obj1, obj2, obj3)
    public static String array(String... items) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < items.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(items[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    // Build a success response
    public static String success(String message) {
        return object("status", "ok", "message", message);
    }

    // Build an error response
    public static String error(String message) {
        return object("status", "error", "message", message);
    }

    // Escape special characters so JSON doesn't break
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    // Check if value should be written without quotes (numbers, booleans, arrays, objects)
    private static boolean isRaw(String val) {
        if (val == null) return false;
        if (val.equals("true") || val.equals("false") || val.equals("null")) return true;
        if (val.startsWith("{") || val.startsWith("[")) return true;
        try { Double.parseDouble(val); return true; } catch (Exception e) { return false; }
    }
}
