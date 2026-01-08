package HtmlCompact_PortedGrammar.Analyze;

import HtmlCompact_PortedGrammar.AST.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class SemanticAnalyzerVisitor implements ASTVisitor<Void> {

    private SymbolTable symbolTable = new SymbolTable();
    private List<String> errors = new ArrayList<>();

    public List<String> getErrors() {
        return errors;
    }

    public SymbolTable getSymbolTable() {
        return symbolTable;
    }

    @Override
    public Void visit(HtmlDocumentNode node) {
        // The document node is the root, start traversal from its children
        for (ASTNode child : node.getChildren()) {
            child.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(HtmlElementNode node) {
        // Debug print to trace traversal
        System.out.println("SemanticAnalyzer: Visiting <" + node.getTagName() + "> with attributes: " + node.getAttributes());

        Map<String, String> attributes = node.getAttributes();

        // Rule: Check for duplicate IDs
        if (attributes.containsKey("id")) {
            String id = attributes.get("id");
            if (symbolTable.lookup(id) != null) {
                errors.add("Error: Duplicate ID found: #" + id);
            } else {
                Symbol symbol = new Symbol(id, Symbol.Category.ELEMENT_ID, node, symbolTable.getCurrentScopeLevel());
                symbolTable.insert(symbol);
            }
        }

        // Rule: <img> tags should have an 'alt' attribute.
        if (node.getTagName().equalsIgnoreCase("img") && !attributes.containsKey("alt")) {
            errors.add("Warning: <img> tag is missing an 'alt' attribute.");
        }

        // Rule: Check for deprecated tags
        List<String> deprecatedTags = Arrays.asList("font", "center", "strike");
        if(deprecatedTags.contains(node.getTagName().toLowerCase())){
            errors.add("Warning: The <" + node.getTagName() + "> tag is deprecated in HTML 4.01.");
        }
        
        // Rule: Title tag should not be empty
        if(node.getTagName().equalsIgnoreCase("title")) {
            if(node.getChildren().isEmpty()) {
                errors.add("Warning: The <title> tag should not be empty.");
            } else {
                // Also check if the text node inside is empty
                boolean allEmpty = true;
                for (ASTNode child : node.getChildren()) {
                    if (child instanceof TextNode) {
                        if (!((TextNode) child).getText().trim().isEmpty()) {
                            allEmpty = false;
                            break;
                        }
                    } else {
                        // If there's a non-text child, we consider it not empty
                        allEmpty = false;
                        break;
                    }
                }
                if (allEmpty) {
                    errors.add("Warning: The <title> tag contains only whitespace or is empty.");
                }
            }
        }


        // Continue traversal to children
        for (ASTNode child : node.getChildren()) {
            child.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(TextNode node) {
        // Text nodes don't have symbols we need to check, so do nothing.
        return null;
    }

    @Override
    public Void visit(CommentNode node) {
        // Comments are ignored in semantic analysis.
        return null;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public void printErrors() {
        if (hasErrors()) {
            System.out.println("Semantic Errors/Warnings Found:");
            for (String error : errors) {
                System.out.println("- " + error);
            }
        } else {
            System.out.println("No semantic errors found.");
        }
    }
}
