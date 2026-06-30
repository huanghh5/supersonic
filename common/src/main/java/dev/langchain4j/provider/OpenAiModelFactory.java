package dev.langchain4j.provider;

import com.tencent.supersonic.common.pojo.ChatModelConfig;
import com.tencent.supersonic.common.pojo.EmbeddingModelConfig;
import dev.langchain4j.http.client.jdk.JdkHttpClientBuilder;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;

import java.net.http.HttpClient;
import java.time.Duration;

@Service
public class OpenAiModelFactory implements ModelFactory, InitializingBean {

    public static final String PROVIDER = "OPEN_AI";
    public static final String DEFAULT_BASE_URL = "https://api.openai.com/v1";
    public static final String DEFAULT_MODEL_NAME = "gpt-4o-mini";
    public static final String DEFAULT_EMBEDDING_MODEL_NAME = "text-embedding-ada-002";
    public static final String DEFAULT_API_VERSION = "2024-02-01";

    private JdkHttpClientBuilder createHttpClientBuilder(ChatModelConfig modelConfig) {
        HttpClient.Builder httpClientBuilder =
                HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1)
                        .connectTimeout(Duration.ofSeconds(modelConfig.getTimeOut()));
        return new JdkHttpClientBuilder().httpClientBuilder(httpClientBuilder);
    }

    @Override
    public ChatModel createChatModel(ChatModelConfig modelConfig) {
        OpenAiChatModel.OpenAiChatModelBuilder builder =
                OpenAiChatModel.builder().httpClientBuilder(createHttpClientBuilder(modelConfig))
                        .baseUrl(modelConfig.getBaseUrl()).modelName(modelConfig.getModelName())
                        .apiKey(modelConfig.keyDecrypt()).temperature(modelConfig.getTemperature())
                        .topP(modelConfig.getTopP()).maxRetries(modelConfig.getMaxRetries())
                        .timeout(Duration.ofSeconds(modelConfig.getTimeOut()))
                        .logRequests(modelConfig.getLogRequests())
                        .logResponses(modelConfig.getLogResponses());
        if (modelConfig.getJsonFormat() != null && modelConfig.getJsonFormat()) {
            builder.responseFormat(modelConfig.getJsonFormatType());
        }
        return builder.build();
    }

    @Override
    public StreamingChatModel createChatStreamingModel(ChatModelConfig modelConfig) {
        return OpenAiStreamingChatModel.builder()
                .httpClientBuilder(createHttpClientBuilder(modelConfig))
                .baseUrl(modelConfig.getBaseUrl()).modelName(modelConfig.getModelName())
                .apiKey(modelConfig.keyDecrypt()).temperature(modelConfig.getTemperature())
                .topP(modelConfig.getTopP()).timeout(Duration.ofSeconds(modelConfig.getTimeOut()))
                .logRequests(modelConfig.getLogRequests())
                .logResponses(modelConfig.getLogResponses()).build();
    }

    @Override
    public EmbeddingModel createEmbeddingModel(EmbeddingModelConfig embeddingModel) {
        return OpenAiEmbeddingModel.builder().baseUrl(embeddingModel.getBaseUrl())
                .apiKey(embeddingModel.getApiKey()).modelName(embeddingModel.getModelName())
                .maxRetries(embeddingModel.getMaxRetries())
                .logRequests(embeddingModel.getLogRequests())
                .logResponses(embeddingModel.getLogResponses()).build();
    }

    @Override
    public void afterPropertiesSet() {
        ModelProvider.add(PROVIDER, this);
    }
}
