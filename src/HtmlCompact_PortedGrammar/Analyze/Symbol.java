package HtmlCompact_PortedGrammar.Analyze;

import HtmlCompact_PortedGrammar.AST.ASTNode;

public class Symbol {
    public enum Category {
        ELEMENT_ID,
    }

    private String name;
    private Category category;
    private ASTNode node; 
    private int scopeLevel;

    public Symbol(String name, Category category, ASTNode node, int scopeLevel) {
        this.name = name;
        this.category = category;
        this.node = node;
        this.scopeLevel = scopeLevel;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public ASTNode getNode() {
        return node;
    }
    
    public int getScopeLevel() {
        return scopeLevel;
    }

    @Override
    public String toString() {
        return String.format("Symbol{name='%s', category=%s}", name, category);
    }
}
