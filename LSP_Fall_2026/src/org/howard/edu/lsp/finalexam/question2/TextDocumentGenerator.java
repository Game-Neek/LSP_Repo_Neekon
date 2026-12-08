package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator that produces {@link TextDocument} instances.
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Constructs a {@code TextDocumentGenerator}.
     */
    public TextDocumentGenerator() {
        super();
    }

    /**
     * Creates a new {@link TextDocument}.
     *
     * @return a new {@link TextDocument} instance
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}