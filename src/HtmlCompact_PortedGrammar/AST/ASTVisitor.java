package HtmlCompact_PortedGrammar.AST;

public interface ASTVisitor<T> {
    T visit(HtmlDocumentNode node);
    T visit(HtmlElementNode node);
    T visit(TextNode node);
    T visit(CommentNode node);
}
