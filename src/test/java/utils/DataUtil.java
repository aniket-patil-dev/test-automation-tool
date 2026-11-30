package utils;

public class DataUtil {
    public String createUserIndividualPositive() {
        return """
        {
            "name": "abc",
            "email": "abc@xyz.com",
            "age": 20
        }
        """;
    }

    public String createUserIndividualNegative() {
        return """
        {
            "name": "abc",
            "email": "",
            "age":
        }
        """;
    }

    public String updateIndividualPositive() {
        return """
               {
                "name": "sam"
               } 
                """;
    }

    public String updateCompletePositive() {
        return """
                {
                    "name": "harsh",
                    "email": "harsh@xyz.com",
                    "age": 25
                }
                """;
    }

    public String updateIndividualNegative() {
        return """
               {
                "name":
               } 
                """;
    }

    public String updateCompleteNegative() {
        return """
                {
                    "name": "harsh",
                    "email": "",
                    "age": 25
                }
                """;
    }
}
