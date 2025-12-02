import html_compact_lexical_analyzer.lexical_analyzer;
import html_compact_lexical_analyzer.syntactic_rules;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.gui.Trees;




public class Main {
    public static void main(String[] args) {
        lexical_analyzer lexer = new lexical_analyzer(CharStreams.fromString(
                "<div>test </div>"
        ));

        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();

        System.out.println("=== TOKENS ===");
        for (Token token : tokens.getTokens()) {
            String name = lexical_analyzer.VOCABULARY.getSymbolicName(token.getType());
            System.out.printf("%-20s '%s'%n", name, token.getText());
        }

//        lexer.reset();
//        tokens = new CommonTokenStream(lexer);

        lexer.reset();
        tokens = new CommonTokenStream(lexer);

        // === Option 2: Parse (SYNTACTIC ANALYSIS) ===
        syntactic_rules parser = new syntactic_rules(tokens);

        // Start parsing at the top rule (htmlElement, or define an htmlDocument if needed)
        ParseTree tree = parser.htmlDocument();

        System.out.println("\n=== PARSE TREE ===");
        System.out.println(tree.toStringTree(parser));
//        Trees.inspect(tree, parser);

    }
}
