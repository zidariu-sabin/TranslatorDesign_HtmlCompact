package HtmlCompact_PortedGrammar.AST;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents an HTML Element (like <div>, <p>, etc.)
 */
public class HtmlElementNode extends ASTNode {
    private String tagName;
    private Map<String, String> attributes = new HashMap<>();

    public HtmlElementNode(String tagName) {
        this.tagName = tagName;
    }

    public void addAttribute(String name, String value) {
        attributes.put(name, value);
    }

    public String getTagName() {
        return tagName;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getNodeType() {
        return "Element";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Element: <").append(tagName).append(">");

        if (!attributes.isEmpty()) {
            sb.append(" Attributes:[");
            boolean first = true;
            for (Map.Entry<String, String> attr : attributes.entrySet()) {
                if (!first) sb.append(", ");
                sb.append(attr.getKey()).append("=\"").append(attr.getValue()).append("\"");
                first = false;
            }
            sb.append("]");
        }

        return sb.toString();
    }
}
