package dev.ia;

import dev.langchain4j.service.SystemMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface TravelAgentAssistant {

    @SystemMessage("Você é um assistente de viagens especializado.")
    String chat(String message);
}
