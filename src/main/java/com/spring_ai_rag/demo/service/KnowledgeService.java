package com.spring_ai_rag.demo.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeService {

	private final VectorStore vectorStore;

	public KnowledgeService(VectorStore vectorStore) {
		this.vectorStore = vectorStore;
	}

	public void loadKnowledge() {

		List<Document> docs = List.of(

				new Document("Spring Boot is a Java framework for building microservices."),

				new Document("RAG means Retrieval Augmented Generation."),

				new Document("Ollama allows running large language models locally."),

				new Document("Vector databases store embeddings for similarity search.")

		);

		vectorStore.add(docs);

	}

}