package HtmlCompact_PortedGrammar;

import HtmlCompact_PortedGrammar.AST.ASTBuilderVisitor;
import HtmlCompact_PortedGrammar.AST.ASTNode;
import HtmlCompact_PortedGrammar.Analyze.SemanticAnalyzerVisitor;
import HtmlCompact_PortedGrammar.VisitorPatternTree.ParseTreeVisitor;
import HtmlCompact_PortedGrammar.TreeBuild.TreeNode;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            HtmlCompact_lexer lexer = new HtmlCompact_lexer(
                    CharStreams.fromPath(Paths.get("src/HtmlCompact_PortedGrammar/input.txt"))
            );
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();

            System.out.println("=== TOKENS ===");
            for (Token token : tokens.getTokens()) {
                String name = HtmlCompact_lexer.VOCABULARY.getSymbolicName(token.getType());
                System.out.printf("%-20s '%s'%n", name, token.getText());
            }

            // Reset lexer and create new token stream for parsing
            lexer.reset();
            tokens = new CommonTokenStream(lexer);

//            HtmlCompact_parser parser = new HtmlCompact_parser(tokens);

//            ParseTree tree = parser.html_document();
//
//            System.out.println("\n=== PARSE TREE (ANTLR default) ===");
//            System.out.println(tree.toStringTree(parser));

//            System.out.println("\n=== PARSE TREE (Custom Format) ===");
//            ParseTreeBuilder treeBuilder = new ParseTreeBuilder(parser);
//            TreeNode root = treeBuilder.buildTree(tree);
//            if (root != null) {
//                root.printNode();
//            }

            // === SYNTACTIC ANALYSIS ===
            HtmlCompact_parser parser = new HtmlCompact_parser(tokens);
            ParseTree parseTree = parser.html_document();

            System.out.println("\n" + "=".repeat(60));
            System.out.println("=== PARSE TREE (Complete) ===");
            System.out.println("=".repeat(60));
            ParseTreeVisitor parseTreeVisitor = new ParseTreeVisitor(parser);
            TreeNode root = parseTree.accept(parseTreeVisitor);
            if (root != null) {
                root.printNode();
            }

            // === ABSTRACT SYNTAX TREE (AST) ===
            System.out.println("\n" + "=".repeat(60));
            System.out.println("=== ABSTRACT SYNTAX TREE (AST) ===");
            System.out.println("=".repeat(60));
            ASTBuilderVisitor astBuilder = new ASTBuilderVisitor();
            ASTNode ast = parseTree.accept(astBuilder);
            if (ast != null) {
                ast.printAST();

                // === SEMANTIC ANALYSIS ===
                System.out.println("\n" + "=".repeat(60));
                System.out.println("=== SEMANTIC ANALYSIS ===");
                System.out.println("=".repeat(60));
                SemanticAnalyzerVisitor semanticAnalyzer = new SemanticAnalyzerVisitor();
                ast.accept(semanticAnalyzer);
                semanticAnalyzer.printErrors();

                // === SYMBOL TABLE ===
                System.out.println("\n" + "=".repeat(60));
                System.out.println("=== SYMBOL TABLE ===");
                System.out.println("=".repeat(60));
                System.out.println(semanticAnalyzer.getSymbolTable());

            } else {
                System.out.println("Failed to generate AST");
            }

            System.out.println("\n" + "=".repeat(60));
            System.out.println("Compilation completed successfully!");
            System.out.println("=".repeat(60));
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}