package com.jaca.service;


import dev.langchain4j.service.spring.AiService;

@AiService
public interface JavaTechAIAgent {

    String chat(String message);
}