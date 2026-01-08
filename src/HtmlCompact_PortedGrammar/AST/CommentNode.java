package HtmlCompact_PortedGrammar.AST;

/**
 * Represents a comment (optional - include if you want comments in AST)
 */
public class CommentNode extends ASTNode {
    private String comment;

    public CommentNode(String comment) {
        this.comment = comment;
    }

    public String getComment() {
        return comment;
    }

    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getNodeType() {
        return "Comment";
    }

    @Override
    public String toString() {
        return "Comment: <!-- " + comment + " -->";
    }
}
