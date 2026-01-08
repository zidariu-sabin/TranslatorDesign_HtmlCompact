package HtmlCompact_PortedGrammar.AST;

/**
 * Represents text content
 */
public class TextNode extends ASTNode {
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

    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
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
