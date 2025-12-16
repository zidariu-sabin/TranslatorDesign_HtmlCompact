package HtmlCompact_PortedGrammar.TreeBuild;

import HtmlCompact_PortedGrammar.HtmlCompact_lexer;
import HtmlCompact_PortedGrammar.HtmlCompact_parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

public class ParseTreeBuilder {
    private HtmlCompact_parser parser;

    public ParseTreeBuilder(HtmlCompact_parser parser) {
        this.parser = parser;
    }

    public TreeNode buildTree(ParseTree tree) {
        if (tree instanceof TerminalNode) {
            TerminalNode terminal = (TerminalNode) tree;
            String tokenName = HtmlCompact_lexer.VOCABULARY.getSymbolicName(terminal.getSymbol().getType());
            if (tokenName == null) {
                tokenName = terminal.getText();
            }
            return new TreeNode(tokenName + ": \"" + terminal.getText() + "\"");
        } else if (tree instanceof ParserRuleContext) {
            ParserRuleContext context = (ParserRuleContext) tree;
            String ruleName = parser.getRuleNames()[context.getRuleIndex()];
            TreeNode node = new TreeNode(ruleName);

            for (int i = 0; i < tree.getChildCount(); i++) {
                ParseTree child = tree.getChild(i);
                TreeNode childNode = buildTree(child);
                if (childNode != null) {
                    node.addChild(childNode);
                }
            }
            return node;
        }
        return null;
    }
}
