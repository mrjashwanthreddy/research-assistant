package com.research.assistant.service;

import com.research.assistant.dto.ResearchRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ResearchService {

    private final ChatClient chatClient;

    public ResearchService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String processContent(ResearchRequest researchRequest) {
        // Build the prompt
        String prompt = buildPrompt(researchRequest);

        // Query the AI model using Spring AI ChatClient
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    private String buildPrompt(ResearchRequest researchRequest) {
        StringBuilder prompt = new StringBuilder();
        switch (researchRequest.getOperation()) {
            case "summarize":
                prompt.append("Provide a clear and concise summary of the following text in a few sentences\n\n");
                break;
            case "suggest":
                prompt.append(
                        "Based on the following content: suggest related topics and further reading. Format the response with clear headings and bullet points:\n\n");
                break;
            default:
                throw new IllegalArgumentException(" Unknown operation: " + researchRequest.getOperation());
        }
        return prompt.append(researchRequest.getContent()).toString();
    }

}
