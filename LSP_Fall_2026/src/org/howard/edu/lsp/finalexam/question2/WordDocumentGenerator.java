package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator that produces {@link WordDocument} instances.
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Constructs a {@code WordDocumentGenerator}.
     */
    public WordDocumentGenerator() {
        super();
    }

    /**
     * Creates a new {@link WordDocument}.
     *
     * @return a new {@link WordDocument} instance
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}