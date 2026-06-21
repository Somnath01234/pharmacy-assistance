package com.pharmacy.assistance.components;

import lombok.Data;

@Data
public class ChatRequest {
    private String documentName;
    private String question;
}