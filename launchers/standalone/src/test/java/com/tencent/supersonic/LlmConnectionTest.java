import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;

import java.time.Duration;

public class LlmConnectionTest {

    @Test
    public void testConnection() {
        try {
            ChatModel model = OpenAiChatModel.builder().baseUrl("https://api.deepseek.com")
                    .apiKey("sk-9343a4166cef4ff7bedab67588e945aa").modelName("deepseek-v4-pro")
                    .temperature(0.0).timeout(Duration.ofSeconds(30)).build();
            String response = model.chat("hi");
            System.out.println("SUCCESS: " + response);
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();
        }
    }
}
