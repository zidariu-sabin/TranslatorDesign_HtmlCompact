package HtmlCompact_PortedGrammar.AST;

/**
 * Represents an HTML Document
 */
public class HtmlDocumentNode extends ASTNode {
    private HtmlElementNode rootElement;

    public HtmlDocumentNode(HtmlElementNode root) {
        this.rootElement = root;
        addChild(root);
    }

    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getNodeType() {
        return "HtmlDocument";
    }

    @Override
    public String toString() {
        return "HtmlDocument";
    }
}

