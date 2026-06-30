package dev.langchain4j.model.dify;

import com.tencent.supersonic.common.util.AESEncryptionUtil;
import com.tencent.supersonic.common.util.DifyClient;
import com.tencent.supersonic.common.util.DifyResult;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import lombok.Builder;
import lombok.Setter;

import java.util.List;

import static dev.langchain4j.internal.Utils.getOrDefault;
import static dev.langchain4j.internal.Utils.isNullOrEmpty;
import static dev.langchain4j.internal.ValidationUtils.ensureNotEmpty;

public class DifyAiChatModel implements ChatModel {

    private static final String CONTENT_TYPE_JSON = "application/json";

    private final String baseUrl;
    private final String apiKey;

    private final DifyClient difyClient;
    private final Integer maxRetries;
    private final Integer maxToken;

    private final String appName;
    private final Double temperature;
    private final Long timeOut;

    @Setter
    private String userName;

    @Builder
    public DifyAiChatModel(String baseUrl, String apiKey, Integer maxRetries, Integer maxToken,
            String modelName, Double temperature, Long timeOut) {
        this.baseUrl = baseUrl;
        this.maxRetries = getOrDefault(maxRetries, 3);
        this.maxToken = getOrDefault(maxToken, 512);
        try {
            this.apiKey = AESEncryptionUtil.aesDecryptECB(apiKey);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.appName = modelName;
        this.temperature = temperature;
        this.timeOut = timeOut;
        this.difyClient = new DifyClient(this.baseUrl, this.apiKey);
    }

    @Override
    public ChatResponse chat(ChatRequest chatRequest) {
        List<ChatMessage> messages = chatRequest.messages();
        ensureNotEmpty(messages, "messages");
        DifyResult difyResult =
                this.difyClient.generate(messages.get(0).toString(), this.getUserName());
        System.out.println(difyResult.toString());
        AiMessage aiMessage = AiMessage.from(difyResult.getAnswer());
        return ChatResponse.builder().aiMessage(aiMessage).build();
    }

    public String getUserName() {
        return null == userName ? "admin" : userName;
    }

}
