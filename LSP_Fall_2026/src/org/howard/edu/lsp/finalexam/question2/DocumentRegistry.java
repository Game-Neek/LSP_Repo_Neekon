package org.howard.edu.lsp.finalexam.question2;

/**
 * Singleton registry that tracks the total number of documents generated
 * across the entire application.
 */
public class DocumentRegistry {

    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private int documentCount = 0;

    /**
     * Private constructor prevents external instantiation.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the single application-wide {@code DocumentRegistry} instance.
     *
     * @return the shared {@code DocumentRegistry} instance
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Increments the shared count of generated documents by one.
     */
    public void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the total number of documents recorded across the application.
     *
     * @return the application-wide document count
     */
    public int getDocumentCount() {
        return documentCount;
    }
}