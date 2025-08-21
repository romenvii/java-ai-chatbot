package com.fastandfurious.reindeer.service;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.TokenStream;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.MemoryId;

@AiService
public interface Assistant {
    TokenStream chat(@MemoryId String chatId, @UserMessage String userMessage);
}
