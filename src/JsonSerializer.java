import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.*;

public class JsonSerializer {

    public static String toJson(Object obj) {
        if (obj == null) return "null";

        Class<?> clazz = obj.getClass();
        List<String> pairs = new ArrayList<>();

        for (Field f : clazz.getDeclaredFields()) {
            JsonField ann = f.getAnnotation(JsonField.class);
            if (ann == null) continue;

            String jsonName = ann.name();
            boolean wasAccessible = f.canAccess(obj);
            try {
                if (!wasAccessible) f.setAccessible(true);
                Object value = f.get(obj);
                pairs.add("\"" + escape(jsonName) + "\":" + valueToJson(value));
            } catch (IllegalAccessException e) {
            } finally {
                if (!wasAccessible) f.setAccessible(false);
            }
        }

        return "{" + String.join(", ", pairs) + "}";
    }

    // преобразуем значения к JSON
    private static String valueToJson(Object v) {
        if (v == null) return "null";

        if (v instanceof String) return quote((String) v);
        if (v instanceof Character) return quote(String.valueOf(v));
        if (v instanceof Number || v instanceof Boolean) return String.valueOf(v);
        if (v instanceof Enum<?>) return quote(((Enum<?>) v).name());

        Class<?> c = v.getClass();
        if (c.isArray()) {
            int len = Array.getLength(v);
            List<String> items = new ArrayList<>(len);
            for (int i = 0; i < len; i++) items.add(valueToJson(Array.get(v, i)));
            return "[" + String.join(", ", items) + "]";
        }

        if (v instanceof Iterable<?>) {
            List<String> items = new ArrayList<>();
            for (Object item : (Iterable<?>) v) items.add(valueToJson(item));
            return "[" + String.join(", ", items) + "]";
        }

        return quote(v.toString());
    }

    private static String quote(String s) {
        return "\"" + escape(s) + "\"";
    }

    private static String escape(String s) {
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (char ch : s.toCharArray()) {
            switch (ch) {
                case '\"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b");  break;
                case '\f': sb.append("\\f");  break;
                case '\n': sb.append("\\n");  break;
                case '\r': sb.append("\\r");  break;
                case '\t': sb.append("\\t");  break;
                default:
                    if (ch < 0x20) sb.append(String.format("\\u%04x", (int) ch));
                    else sb.append(ch);
            }
        }
        return sb.toString();
    }
}
