package utils;

public class DataFactory {

    public static String createPostPayload() {
        return """
            {
              "title": "Post de teste",
              "body": "Conteúdo do post",
              "userId": 1
            }
        """;
    }
}
