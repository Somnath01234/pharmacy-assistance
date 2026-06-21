package com.pharmacy.assistance.components;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DocumentStore
{
    private final Map<String, String> docs = new ConcurrentHashMap<>();

    public void saveDoc(String name, String text)
    {
        docs.put(name, text);
    }

    public String getDoc(String name)
    {
        return docs.get(name);
    }

    public void removeDoc(String name)
    {
        docs.remove(name);
    }
}
