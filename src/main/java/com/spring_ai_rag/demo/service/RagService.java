package com.spring_ai_rag.demo.service;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class RagService {

	private final VectorStore vectorStore;
	private final ChatClient chatClient;

	public RagService(VectorStore vectorStore, ChatClient.Builder builder) {
		this.vectorStore = vectorStore;
		this.chatClient = builder.build();
	}

	public String ask(String question) {

	    List<Document> results = vectorStore.similaritySearch(question);

	    String context = results.stream()
	            .map(Document::getText)
	            .reduce("", (a, b) -> a + "\n" + b);

	    String prompt = String.format(
	            "Answer the question using this context:\n\n%s\n\nQuestion: %s",
	            context,
	            question
	    );

	    return chatClient.prompt(prompt).call().content();
	}

}