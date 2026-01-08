package HtmlCompact_PortedGrammar.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Base class for all AST nodes
 */
public abstract class ASTNode {
    protected List<ASTNode> children = new ArrayList<>();

    public void addChild(ASTNode child) {
        if (child != null) {
            children.add(child);
        }
    }

    public List<ASTNode> getChildren() {
        return children;
    }

    public abstract String getNodeType();

    public abstract <T> T accept(ASTVisitor<T> visitor);

    public void printAST() {
        printAST(0);
    }

    protected void printAST(int level) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < level; i++) {
            indent.append("  ");
        }

        System.out.println(indent + toString());

        for (ASTNode child : children) {
            child.printAST(level + 1);
        }
    }

    @Override
    public abstract String toString();
}


