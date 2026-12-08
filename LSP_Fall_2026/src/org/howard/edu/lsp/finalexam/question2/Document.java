package org.howard.edu.lsp.finalexam.question2;

/**
 * Product interface representing a document that can be generated.
 */
public interface Document {

    /**
     * Generates the document and returns its confirmation message.
     *
     * @return the document generation message
     */
    String generate();
}