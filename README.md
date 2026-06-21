# Pharmacy Document Assistant

A lightweight Spring Boot service that answers questions about uploaded pharmacy/drug reference documents using Google's Gemini API. Upload a PDF, ask questions, get answers grounded only in that document's content.

## How It Works

1. **Upload** — a PDF is uploaded via `/documents/upload`. Apache PDFBox extracts the raw text, which is stored in memory keyed by filename.
2. **Chunk** — when a question comes in, the stored document text is split into overlapping chunks (1000 characters, 200 character overlap) to avoid losing context at chunk boundaries.
3. **Ask** — all chunks are assembled into a single prompt with clear chunk boundaries, sent to Gemini (`gemini-2.5-flash`), with instructions to answer only from the provided content and explicitly say so if the answer isn't in the document.

## Tech Stack

- Java 21, Spring Boot
- Apache PDFBox — PDF text extraction
- Google Gemini API (`google-genai` SDK) — question answering
- Lombok

## API

**Upload a document**
```
POST /documents/upload
Content-Type: multipart/form-data
file: <your-file.pdf>
```
Returns the stored document name to use in subsequent queries.

**Ask a question**
```
POST /chat/ask
Content-Type: application/json

{
  "documentName": "DrugGuide_Demo.pdf",
  "question": "What are the common side effects of Metformin?"
}
```

## Setup

1. Get a Gemini API key from [Google AI Studio](https://aistudio.google.com/apikey)
2. Create `src/main/resources/application-local.yaml`:
   ```yaml
   gemini:
     api:
       key: YOUR_API_KEY_HERE
   ```
3. Run with the `local` profile active (`-Dspring.profiles.active=local`)

## Known Limitations

This is a prototype, not a production RAG system:

- **No embeddings or vector retrieval.** All chunks are sent to the model on every request rather than retrieving only the relevant ones. This works for short documents (a few pages) but won't scale to large documents or multi-document search.
- **In-memory storage only.** Uploaded documents are stored in a `ConcurrentHashMap` and lost on application restart — no database persistence.
- **Single document per query.** There's no cross-document search; each question is scoped to one previously uploaded document by exact filename.

## Natural Next Steps

- Add embedding-based chunk retrieval (e.g. pgvector, Pinecone, or an in-memory vector store) to select only relevant chunks instead of sending all of them
- Persist documents and their chunks to a database
- Support querying across multiple documents in a single request
