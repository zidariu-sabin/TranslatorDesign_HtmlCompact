package HtmlCompact_PortedGrammar.AST;

/**
 * Represents an HTML attribute
 */
public class AttributeNode {
    private String name;
    private String value;

    public AttributeNode(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name + "=\"" + value + "\"";
    }
}
