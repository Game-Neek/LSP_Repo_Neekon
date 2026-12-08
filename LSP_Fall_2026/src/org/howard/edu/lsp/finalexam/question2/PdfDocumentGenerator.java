package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete creator that produces {@link PdfDocument} instances.
 */
public class PdfDocumentGenerator extends DocumentGenerator {

    /**
     * Constructs a {@code PdfDocumentGenerator}.
     */
    public PdfDocumentGenerator() {
        super();
    }

    /**
     * Creates a new {@link PdfDocument}.
     *
     * @return a new {@link PdfDocument} instance
     */
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}