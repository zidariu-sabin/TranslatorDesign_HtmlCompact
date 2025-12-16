package HtmlCompact_PortedGrammar.AST;

/**
 * Represents text content
 */
class TextNode extends ASTNode {
    private String text;

    public TextNode(String text) {
        this.text = text.trim();
    }

    public String getText() {
        return text;
    }

    public boolean isEmpty() {
        return text.isEmpty();
    }

    @Override
    public String getNodeType() {
        return "Text";
    }

    @Override
    public String toString() {
        return "Text: \"" + text + "\"";
    }
}
