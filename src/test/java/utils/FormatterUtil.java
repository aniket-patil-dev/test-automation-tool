package utils;

public class FormatterUtil {
    String JsonString;

    public FormatterUtil(String name, String email, int age) {
        JsonString = """
                {
                    "name": "%s",
                    "email": "%s",
                    "age": %d
                }
                """.formatted(name, email, age);
    }

    public String getFormattedJsonString() {
        return JsonString;
    }
}
