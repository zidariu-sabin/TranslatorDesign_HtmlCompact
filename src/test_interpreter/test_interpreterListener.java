// Generated from /home/linux/Personal/Facultate/an4/TranslatorDesign/Projects/IntelliJ_Antlr_parser/src/test_interpreter.g4 by ANTLR 4.13.2
package test_interpreter;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link test_interpreterParser}.
 */
public interface test_interpreterListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link test_interpreterParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(test_interpreterParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link test_interpreterParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(test_interpreterParser.ExpressionContext ctx);
}