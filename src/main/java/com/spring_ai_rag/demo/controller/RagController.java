package com.spring_ai_rag.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring_ai_rag.demo.service.KnowledgeService;
import com.spring_ai_rag.demo.service.RagService;

@RestController
@RequestMapping("/rag")
public class RagController {

	private final KnowledgeService knowledgeService;
	private final RagService ragService;

	public RagController(KnowledgeService knowledgeService, RagService ragService) {

		this.knowledgeService = knowledgeService;
		this.ragService = ragService;

	}

	@GetMapping("/load")
	public String load() {

		knowledgeService.loadKnowledge();
		return "Knowledge loaded";

	}

	@GetMapping("/ask")
	public String ask(@RequestParam("q") String q) {

		return ragService.ask(q);

	}

}