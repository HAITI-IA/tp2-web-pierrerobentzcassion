package ht.fds.mbds.pierrerobentzcassion.tp2.llm;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.model.output.TokenUsage;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.Result;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable {
    private final Assistant assistant;
    private final ChatMemory chatMemory;

    @Inject
    private TokenAccumulator tokenAccumulator;

    public LlmClient() {
        String apiKey = System.getenv("GEMINI_KEY");

        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash")
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();


    }

    public void setSystemRole(String role) {
        chatMemory.clear();                  // vider la mémoire pour repartir d'un contexte propre
        chatMemory.add(SystemMessage.from(role));  // ajouter le rôle pour qu'il soit pris en compte
    }

    public String envoyerMessage(String question) {
        Result<String> result = assistant.chat(question);
        TokenUsage usage = result.tokenUsage();
        if (usage != null && usage.totalTokenCount() != null) {
            tokenAccumulator.add(usage.totalTokenCount());
        }
        return result.content();
    }


}