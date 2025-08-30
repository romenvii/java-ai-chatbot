package com.fastandfurious.reindeer.client;

import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.hilla.BrowserCallable;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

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
        Sinks.Many<String> sink = Sinks.many().unicast().onBackpressureBuffer();

        assistant.chat(chatId, userMessage)
                 .onNext(sink::tryEmitNext)
                 .onComplete(e -> sink.tryEmitComplete())
                 .onError(sink::tryEmitError)
                 .start();

        return sink.asFlux();
    }
    
}
