package com.fastandfurious.reindeer.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.TokenWindowChatMemory;
import dev.langchain4j.model.Tokenizer;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

@Configuration
public class LangChain4jConfig {
    @Bean
    ChatMemoryProvider chatMemoryProvider(Tokenizer tokenizer) {
        return chatId -> TokenWindowChatMemory.withMaxTokens(1000, tokenizer);
    }

    @Bean
    EmbeddingStore<TextSegment> embeddingStore() { // Embedding turns string into vectors
        return new InMemoryEmbeddingStore<>();
    }

    @Bean
    ApplicationRunner ingestDocs(
        EmbeddingModel embeddingModel,
        EmbeddingStore<TextSegment> embeddingStore,
        Tokenizer tokenizer,
        @Value("classpath:terms-of-service.txt") Resource termsOfService
    ) {
        return args -> {
            var doc = FileSystemDocumentLoader.loadDocument(termsOfService.getFile().toPath());

            var ingestor = EmbeddingStoreIngestor.builder() // Recursive splitter splits splits text to fit into 50 tokens
                .documentSplitter(DocumentSplitters.recursive(50, 0, tokenizer))
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();

            ingestor.ingest(doc);
        };
    }

    @Bean
    ContentRetriever contentRetriever(
        EmbeddingModel embeddingModel,
        EmbeddingStore<TextSegment> embeddingStore
    ) {
        return EmbeddingStoreContentRetriever.builder() //User asks question, question turns into vector through embedding model, vector searches store 
            .embeddingModel(embeddingModel)
            .embeddingStore(embeddingStore)
            .maxResults(2)
            .minScore(0.0)
            .build();
    }
}
