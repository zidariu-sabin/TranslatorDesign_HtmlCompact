// Generated from /home/linux/Personal/Facultate/an4/TranslatorDesign/Projects/IntelliJ_Antlr_parser/src/test_interpreter.g4 by ANTLR 4.13.2
package test_interpreter;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link test_interpreterParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface test_interpreterVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link test_interpreterParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(test_interpreterParser.ExpressionContext ctx);
}