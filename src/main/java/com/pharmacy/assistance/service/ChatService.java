package com.pharmacy.assistance.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.pharmacy.assistance.components.ChatRequest;
import com.pharmacy.assistance.components.DocumentStore;
import com.pharmacy.assistance.components.TextChunker;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RequiredArgsConstructor
@Service
public class ChatService
{
    public static final String GEMINI_2_5_FLASH = "gemini-2.5-flash";
    public static final String PROMPT = """
            You are a pharmacy assistant.

            Answer only using the document chunks below.
            The document has been split into chunks - use information across all chunks as needed.

            Document chunks:
            %s

            Question:
            %s

            If information is unavailable,
            say:
            I could not find this information
            in the document.
            """;

    private final TextChunker textChunker;
    private final DocumentStore documentStore;
    private final Client geminiClient;

    public String ask(ChatRequest request) {
        String document = documentStore.getDoc(request.getDocumentName());

        if (document == null) {
            return "Document not found. Please upload it first.";
        }

        List<String> chunks = textChunker.chunk(document);
        String chunkedContext = IntStream.range(0, chunks.size())
                .mapToObj(i -> "--- Chunk " + (i + 1) + " ---\n" + chunks.get(i) + "\n\n")
                .collect(Collectors.joining());

        GenerateContentResponse response = geminiClient.models.generateContent(
                GEMINI_2_5_FLASH,
                PROMPT.formatted(chunkedContext, request.getQuestion()),
                null
        );
        return response.text();
    }

}
