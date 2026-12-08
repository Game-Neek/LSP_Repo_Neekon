package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete {@link Document} implementation for Word documents.
 */
public class WordDocument implements Document {

    /**
     * Generates a Word document.
     *
     * @return the Word generation message
     */
    @Override
    public String generate() {
        return "Generating Word document";
    }
}