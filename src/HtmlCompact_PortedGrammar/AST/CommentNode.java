package HtmlCompact_PortedGrammar.AST;

/**
 * Represents a comment (optional - include if you want comments in AST)
 */
class CommentNode extends ASTNode {
    private String comment;

    public CommentNode(String comment) {
        this.comment = comment;
    }

    public String getComment() {
        return comment;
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
