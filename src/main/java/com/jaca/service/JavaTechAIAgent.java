package com.jaca.service;

import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        chatModel = "ollamaChatModel"
)
public interface JavaTechAIAgent {
    String chat(String message);
}
