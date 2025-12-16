package HtmlCompact_PortedGrammar.VisitorPatternTree;

import HtmlCompact_PortedGrammar.HtmlCompact_lexer;
import HtmlCompact_PortedGrammar.HtmlCompact_parser;
import HtmlCompact_PortedGrammar.HtmlCompact_parserBaseVisitor;
import HtmlCompact_PortedGrammar.TreeBuild.TreeNode;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ParseTreeVisitor extends HtmlCompact_parserBaseVisitor<TreeNode> {

    private HtmlCompact_parser parser;

    public ParseTreeVisitor(HtmlCompact_parser parser) {
        this.parser = parser;
    }

    @Override
    public TreeNode visitChildren(RuleNode node) {
        if (node instanceof ParserRuleContext) {
            ParserRuleContext context = (ParserRuleContext) node;
            String ruleName = parser.getRuleNames()[context.getRuleIndex()];
            TreeNode treeNode = new TreeNode(ruleName);

            // Visit all children and add them to this node
            for (int i = 0; i < node.getChildCount(); i++) {
                ParseTree child = node.getChild(i);
                TreeNode childNode = child.accept(this);
                if (childNode != null) {
                    treeNode.addChild(childNode);
                }
            }

            return treeNode;
        }
        return null;
    }

    @Override
    public TreeNode visitTerminal(TerminalNode node) {
        String tokenName = HtmlCompact_lexer.VOCABULARY.getSymbolicName(node.getSymbol().getType());
        if (tokenName == null) {
            tokenName = node.getText();
        }

        String text = node.getText();
        // Format terminal nodes to show token name and text
        return new TreeNode(tokenName + ": \"" + text + "\"");
    }

    @Override
    public TreeNode visitErrorNode(ErrorNode node) {
        return new TreeNode("ERROR: \"" + node.getText() + "\"");
    }
}