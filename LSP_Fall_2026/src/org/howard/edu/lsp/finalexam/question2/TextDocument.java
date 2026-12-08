package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete {@link Document} implementation for Text documents.
 */
public class TextDocument implements Document {

    /**
     * Generates a Text document.
     *
     * @return the Text generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}