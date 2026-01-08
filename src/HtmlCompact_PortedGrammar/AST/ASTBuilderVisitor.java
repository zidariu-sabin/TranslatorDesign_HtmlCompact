package HtmlCompact_PortedGrammar.AST;

import HtmlCompact_PortedGrammar.HtmlCompact_parser;
import HtmlCompact_PortedGrammar.HtmlCompact_parserBaseVisitor;

/**
 * Visitor that builds an Abstract Syntax Tree (AST) from the parse tree.
 * The AST removes syntactic clutter and keeps only semantically meaningful nodes.
 */
public class ASTBuilderVisitor extends HtmlCompact_parserBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitHtml_document(HtmlCompact_parser.Html_documentContext ctx) {
        // Visit the html_tag to get the root element
        HtmlElementNode htmlElement = (HtmlElementNode) visit(ctx.html_tag());
        return new HtmlDocumentNode(htmlElement);
    }

    @Override
    public ASTNode visitHtml_tag(HtmlCompact_parser.Html_tagContext ctx) {
        HtmlElementNode htmlNode = new HtmlElementNode("html");

        // Extract attributes
        extractAttributes(ctx.htmlAttribute(), htmlNode);

        // Visit html_content (head and body)
        ASTNode content = visit(ctx.html_content());
        if (content != null) {
            for (ASTNode child : content.getChildren()) {
                htmlNode.addChild(child);
            }
        }

        return htmlNode;
    }

    @Override
    public ASTNode visitHtml_content(HtmlCompact_parser.Html_contentContext ctx) {
        // Create a temporary container for head and body
        ASTNode container = new ASTNode() {
            @Override
            public String getNodeType() { return "Container"; }
            @Override
            public String toString() { return "Container"; }
            @Override
            public <T> T accept(ASTVisitor<T> visitor) {
                // This is a temporary node and should not be visited.
                return null;
            }
        };

        if (ctx.head_tag() != null) {
            ASTNode head = visit(ctx.head_tag());
            if (head != null) container.addChild(head);
        }

        if (ctx.body_tag() != null) {
            ASTNode body = visit(ctx.body_tag());
            if (body != null) container.addChild(body);
        }

        if (ctx.frameset_tag() != null) {
            ASTNode frameset = visit(ctx.frameset_tag());
            if (frameset != null) container.addChild(frameset);
        }

        return container;
    }

    @Override
    public ASTNode visitHead_tag(HtmlCompact_parser.Head_tagContext ctx) {
        HtmlElementNode headNode = new HtmlElementNode("head");
        extractAttributes(ctx.htmlAttribute(), headNode);

        // Visit all head content
        for (HtmlCompact_parser.Head_contentContext content : ctx.head_content()) {
            ASTNode child = visit(content);
            if (child != null) {
                headNode.addChild(child);
            }
        }

        return headNode;
    }

    @Override
    public ASTNode visitTitle_tag(HtmlCompact_parser.Title_tagContext ctx) {
        HtmlElementNode titleNode = new HtmlElementNode("title");
        extractAttributes(ctx.htmlAttribute(), titleNode);

        if (ctx.HTML_TEXT() != null) {
            String text = ctx.HTML_TEXT().getText();
            if (!text.trim().isEmpty()) {
                titleNode.addChild(new TextNode(text));
            }
        }

        return titleNode;
    }

    @Override
    public ASTNode visitBody_tag(HtmlCompact_parser.Body_tagContext ctx) {
        HtmlElementNode bodyNode = new HtmlElementNode("body");
        extractAttributes(ctx.htmlAttribute(), bodyNode);

        // Visit all body content
        for (HtmlCompact_parser.Body_contentContext content : ctx.body_content()) {
            ASTNode child = visit(content);
            if (child != null) {
                bodyNode.addChild(child);
            }
        }

        return bodyNode;
    }

    @Override
    public ASTNode visitDiv_tag(HtmlCompact_parser.Div_tagContext ctx) {
        HtmlElementNode divNode = new HtmlElementNode("div");
        extractAttributes(ctx.htmlAttribute(), divNode);

        ASTNode content = visit(ctx.body_content());
        if (content != null) {
            for (ASTNode child : content.getChildren()) {
                divNode.addChild(child);
            }
        }

        return divNode;
    }

    @Override
    public ASTNode visitP_tag(HtmlCompact_parser.P_tagContext ctx) {
        HtmlElementNode pNode = new HtmlElementNode("p");
        extractAttributes(ctx.htmlAttribute(), pNode);

        ASTNode textContent = visit(ctx.text());
        if (textContent != null) {
            for (ASTNode child : textContent.getChildren()) {
                pNode.addChild(child);
            }
        }

        return pNode;
    }

    @Override
    public ASTNode visitH1_tag(HtmlCompact_parser.H1_tagContext ctx) {
        return createHeadingNode("h1", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitH2_tag(HtmlCompact_parser.H2_tagContext ctx) {
        return createHeadingNode("h2", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitH3_tag(HtmlCompact_parser.H3_tagContext ctx) {
        return createHeadingNode("h3", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitH4_tag(HtmlCompact_parser.H4_tagContext ctx) {
        return createHeadingNode("h4", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitH5_tag(HtmlCompact_parser.H5_tagContext ctx) {
        return createHeadingNode("h5", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitH6_tag(HtmlCompact_parser.H6_tagContext ctx) {
        return createHeadingNode("h6", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitA_tag(HtmlCompact_parser.A_tagContext ctx) {
        HtmlElementNode aNode = new HtmlElementNode("a");
        extractAttributes(ctx.htmlAttribute(), aNode);

        ASTNode textContent = visit(ctx.text());
        if (textContent != null) {
            for (ASTNode child : textContent.getChildren()) {
                aNode.addChild(child);
            }
        }

        return aNode;
    }

    @Override
    public ASTNode visitSpan_tag(HtmlCompact_parser.Span_tagContext ctx) {
        HtmlElementNode spanNode = new HtmlElementNode("span");
        extractAttributes(ctx.htmlAttribute(), spanNode);

        ASTNode textContent = visit(ctx.text());
        if (textContent != null) {
            for (ASTNode child : textContent.getChildren()) {
                spanNode.addChild(child);
            }
        }

        return spanNode;
    }

    @Override
    public ASTNode visitText(HtmlCompact_parser.TextContext ctx) {
        // Container for text content
        ASTNode container = new ASTNode() {
            public <T> T accept(ASTVisitor<T> visitor) {
                // This node is just a container; visit its children.
                for (ASTNode child : children) {
                    child.accept(visitor);
                }
                return null;
            }
            @Override
            public String getNodeType() { return "TextContainer"; } // Already there, but for clarity
            @Override
            public String toString() { return "TextContainer"; }
        };

        for (HtmlCompact_parser.Text_contentContext content : ctx.text_content()) {
            ASTNode child = visit(content);
            if (child != null) {
                container.addChild(child);
            }
        }

        return container;
    }

    @Override
    public ASTNode visitText_content(HtmlCompact_parser.Text_contentContext ctx) {
        // Handle HTML_TEXT (actual text content)
        if (ctx.HTML_TEXT() != null) {
            String text = ctx.HTML_TEXT().getText().trim();
            if (!text.isEmpty()) {
                return new TextNode(text);
            }
            return null; // Skip empty text
        }

        // Handle other elements (br, img, nested tags, etc.)
        if (ctx.a_tag() != null) return visit(ctx.a_tag());
        if (ctx.physical_style() != null) return visit(ctx.physical_style());
        if (ctx.content_style() != null) return visit(ctx.content_style());
        if (ctx.script_tag() != null) return visit(ctx.script_tag());

        // For self-closing tags like <br>, <img>, create element nodes
        if (ctx.TAG_BR() != null) {
            HtmlElementNode br = new HtmlElementNode("br");
            extractAttributes(ctx.htmlAttribute(), br);
            return br;
        }

        if (ctx.TAG_IMG() != null) {
            HtmlElementNode img = new HtmlElementNode("img");
            extractAttributes(ctx.htmlAttribute(), img);
            return img;
        }

        return null;
    }

    @Override
    public ASTNode visitTable_tag(HtmlCompact_parser.Table_tagContext ctx) {
        HtmlElementNode tableNode = new HtmlElementNode("table");
        extractAttributes(ctx.htmlAttribute(), tableNode);

        // Visit caption, colgroups, and table content
        if (ctx.caption_tag() != null) {
            ASTNode caption = visit(ctx.caption_tag());
            if (caption != null) tableNode.addChild(caption);
        }

        for (HtmlCompact_parser.Table_contentContext content : ctx.table_content()) {
            ASTNode child = visit(content);
            if (child != null) tableNode.addChild(child);
        }

        return tableNode;
    }

    @Override
    public ASTNode visitTr_tag(HtmlCompact_parser.Tr_tagContext ctx) {
        HtmlElementNode trNode = new HtmlElementNode("tr");
        extractAttributes(ctx.htmlAttribute(), trNode);

        for (HtmlCompact_parser.Table_cellContext cell : ctx.table_cell()) {
            ASTNode cellNode = visit(cell);
            if (cellNode != null) trNode.addChild(cellNode);
        }

        return trNode;
    }

    @Override
    public ASTNode visitTd_tag(HtmlCompact_parser.Td_tagContext ctx) {
        HtmlElementNode tdNode = new HtmlElementNode("td");
        extractAttributes(ctx.htmlAttribute(), tdNode);

        ASTNode content = visit(ctx.body_content());
        if (content != null) {
            for (ASTNode child : content.getChildren()) {
                tdNode.addChild(child);
            }
        }

        return tdNode;
    }

    @Override
    public ASTNode visitTh_tag(HtmlCompact_parser.Th_tagContext ctx) {
        HtmlElementNode thNode = new HtmlElementNode("th");
        extractAttributes(ctx.htmlAttribute(), thNode);

        ASTNode content = visit(ctx.body_content());
        if (content != null) {
            for (ASTNode child : content.getChildren()) {
                thNode.addChild(child);
            }
        }

        return thNode;
    }

    @Override
    public ASTNode visitUl_tag(HtmlCompact_parser.Ul_tagContext ctx) {
        HtmlElementNode ulNode = new HtmlElementNode("ul");
        extractAttributes(ctx.htmlAttribute(), ulNode);

        for (HtmlCompact_parser.Li_tagContext li : ctx.li_tag()) {
            ASTNode liNode = visit(li);
            if (liNode != null) ulNode.addChild(liNode);
        }

        return ulNode;
    }

    @Override
    public ASTNode visitOl_tag(HtmlCompact_parser.Ol_tagContext ctx) {
        HtmlElementNode olNode = new HtmlElementNode("ol");
        extractAttributes(ctx.htmlAttribute(), olNode);

        for (HtmlCompact_parser.Li_tagContext li : ctx.li_tag()) {
            ASTNode liNode = visit(li);
            if (liNode != null) olNode.addChild(liNode);
        }

        return olNode;
    }

    @Override
    public ASTNode visitLi_tag(HtmlCompact_parser.Li_tagContext ctx) {
        HtmlElementNode liNode = new HtmlElementNode("li");
        extractAttributes(ctx.htmlAttribute(), liNode);

        ASTNode flow = visit(ctx.flow());
        if (flow != null) {
            for (ASTNode child : flow.getChildren()) {
                liNode.addChild(child);
            }
        }

        return liNode;
    }

    @Override
    public ASTNode visitB_tag(HtmlCompact_parser.B_tagContext ctx) {
        return createStyleNode("b", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitI_tag(HtmlCompact_parser.I_tagContext ctx) {
        return createStyleNode("i", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitStrong_tag(HtmlCompact_parser.Strong_tagContext ctx) {
        return createStyleNode("strong", ctx.htmlAttribute(), ctx.text());
    }

    @Override
    public ASTNode visitEm_tag(HtmlCompact_parser.Em_tagContext ctx) {
        return createStyleNode("em", ctx.htmlAttribute(), ctx.text());
    }

    // Helper method to create heading nodes
    private HtmlElementNode createHeadingNode(String tagName,
                                              java.util.List<HtmlCompact_parser.HtmlAttributeContext> attrs,
                                              HtmlCompact_parser.TextContext textCtx) {
        HtmlElementNode node = new HtmlElementNode(tagName);
        extractAttributes(attrs, node);

        ASTNode textContent = visit(textCtx);
        if (textContent != null) {
            for (ASTNode child : textContent.getChildren()) {
                node.addChild(child);
            }
        }

        return node;
    }

    // Helper method to create style nodes (b, i, strong, em, etc.)
    private HtmlElementNode createStyleNode(String tagName,
                                            java.util.List<HtmlCompact_parser.HtmlAttributeContext> attrs,
                                            HtmlCompact_parser.TextContext textCtx) {
        HtmlElementNode node = new HtmlElementNode(tagName);
        extractAttributes(attrs, node);

        ASTNode textContent = visit(textCtx);
        if (textContent != null) {
            for (ASTNode child : textContent.getChildren()) {
                node.addChild(child);
            }
        }

        return node;
    }

    // Helper method to extract attributes from parse tree
    private void extractAttributes(java.util.List<HtmlCompact_parser.HtmlAttributeContext> attrs,
                                   HtmlElementNode element) {
        if (attrs == null) return;

        for (HtmlCompact_parser.HtmlAttributeContext attr : attrs) {
            String attrName = attr.TAG_NAME().getText();
            String attrValue = "";

            if (attr.TAG_EQUALS() != null && attr.ATTVALUE_VALUE() != null) {
                attrValue = attr.ATTVALUE_VALUE().getText();
                // Remove quotes if present
                attrValue = attrValue.replaceAll("^\"|\"$|^'|'$", "").trim();
            }

            element.addAttribute(attrName, attrValue);
        }
    }

    @Override
    protected ASTNode aggregateResult(ASTNode aggregate, ASTNode nextResult) {
        if (aggregate == null) return nextResult;
        if (nextResult == null) return aggregate;

        ASTNode container;
        // If aggregate is already a container, just add to it.
        if (aggregate.toString().equals("Container") || aggregate.toString().equals("TextContainer")) {
            container = aggregate;
        } else {
            // otherwise, create a new container and add aggregate to it.
            container = new ASTNode() {
                @Override public String getNodeType() { return "Container"; }
                @Override public String toString() { return "Container"; }
                @Override public <T> T accept(ASTVisitor<T> visitor) {
                    // This node is just a container; visit its children.
                    for (ASTNode child : children) {
                        child.accept(visitor);
                    }
                    return null;
                }
            };
            container.addChild(aggregate);
        }

        // nextResult could also be a container
        if (nextResult.toString().equals("Container") || nextResult.toString().equals("TextContainer")) {
            for (ASTNode child : nextResult.getChildren()) {
                container.addChild(child);
            }
        } else {
            container.addChild(nextResult);
        }

        return container;
    }
}