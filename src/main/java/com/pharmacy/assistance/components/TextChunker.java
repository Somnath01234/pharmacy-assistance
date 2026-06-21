package com.pharmacy.assistance.components;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TextChunker {

    private static final int CHUNK_SIZE = 1000; // characters per chunk
    private static final int OVERLAP = 200;      // overlap to preserve context across boundaries

    public List<String> chunk(String text) {
        List<String> chunks = new ArrayList<>();
        int start = 0;

        while (start < text.length()) {
            int end = Math.min(start + CHUNK_SIZE, text.length());
            chunks.add(text.substring(start, end));

            if (end == text.length())
                break;
            start = end - OVERLAP; // step back to overlap
        }

        return chunks;
    }
}