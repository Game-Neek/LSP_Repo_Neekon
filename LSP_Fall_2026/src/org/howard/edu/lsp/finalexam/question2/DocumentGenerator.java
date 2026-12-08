package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract creator class in the Factory Method pattern.
 * Subclasses implement {@link #createDocument()} to supply specific document types,
 * while this base class coordinates generation and updates the shared {@link DocumentRegistry}.
 */
public abstract class DocumentGenerator {

    private final DocumentRegistry registry;

    /**
     * Constructs a {@code DocumentGenerator} connected to the shared {@link DocumentRegistry}.
     */
    protected DocumentGenerator() {
        this.registry = DocumentRegistry.getInstance();
    }

    /**
     * Factory method that subclasses override to instantiate a specific {@link Document}.
     *
     * @return a new {@link Document} instance
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document, then records the generation in the shared registry.
     * If document creation or generation fails, the registry count is not incremented.
     *
     * @return the generated document message
     * @throws IllegalStateException if {@link #createDocument()} returns {@code null}
     */
    public String generate() {
        Document document = createDocument();
        if (document == null) {
            throw new IllegalStateException("Document creation failed");
        }
        String result = document.generate();
        registry.recordDocument();
        return result;
    }

    /**
     * Returns the application-wide count of generated documents from the shared registry.
     *
     * @return the total number of generated documents
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}