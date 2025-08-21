package com.fastandfurious.reindeer.client;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.hilla.BrowserCallable;
// import com.fastandfurious.reindeer.langchain4j.LangChain4jAssistant;
import reactor.core.publisher.Flux;
import java.time.*;
import com.fastandfurious.reindeer.service.Assistant;

@BrowserCallable
@AnonymousAllowed
public class AssistantService {

    private final Assistant assistant;

    public AssistantService(Assistant assistant) {
        this.assistant = assistant;
    }

    public Flux<String> chat(String chatId, String userMessage) {
        return Flux.fromArray(new String[]{"Hello there. My brain is not yet hooked up. Sorry about that."})
        .map(word -> word + " ").delayElements(Duration.ofMillis(100));
    }
    
}
