public final class Json {
    private final StringBuilder sb = new StringBuilder(128).append('{');
    private boolean first = true;
    private Json() {
    }
    public static Json obj() {
        return new Json();
    }
    public Json put(String key, String value) {
        key(key);
        if (value == null) {
            sb.append("null");
        } else {
            quote(value);
        }
        return this;
    }
    public Json put(String key, long value) {
        key(key);
        sb.append(value);
        return this;
    }
    public Json put(String key, double value) {
        key(key);
        if (Double.isFinite(value)) {
            sb.append(value);
        } else {
            sb.append("null");
        }
        return this;
    }
    public Json putRaw(String key, String json) {
        key(key);
        sb.append(json);
        return this;
    }
    public String end() {
        return sb.append('}').toString();
    }
    private void key(String key) {
        if (!first) {
            sb.append(',');
        }
        first = false;
        quote(key);
        sb.append(':');
    }
    private void quote(String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        sb.append('"');
    }
}