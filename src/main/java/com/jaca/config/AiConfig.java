package com.jaca.config;

import com.jaca.service.MySqlChatMemoryStore;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    // Pass MySqlChatMemoryStore into the sliding-window builder so every session ID loads
    // from and writes back to MySQL instead of JVM RAM:
    @Bean
    public ChatMemoryProvider chatMemoryProvider(MySqlChatMemoryStore store) {
        return key -> MessageWindowChatMemory.builder()
                .id(key)
                .maxMessages(10)
                .chatMemoryStore(store)
                .build();
    }
}
