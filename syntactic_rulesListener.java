// Generated from /home/linux/Personal/Facultate/an4/TranslatorDesign/Projects/IntelliJ_Antlr_parser/src/html_compact_lexical_analyzer/syntactic_rules.g4 by ANTLR 4.13.2
package html_compact_lexical_analyzer;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link syntactic_rules}.
 */
public interface syntactic_rulesListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlDocument}.
	 * @param ctx the parse tree
	 */
	void enterHtmlDocument(syntactic_rules.HtmlDocumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlDocument}.
	 * @param ctx the parse tree
	 */
	void exitHtmlDocument(syntactic_rules.HtmlDocumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(syntactic_rules.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(syntactic_rules.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContent(syntactic_rules.HtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContent(syntactic_rules.HtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void enterHtmlChardata(syntactic_rules.HtmlChardataContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void exitHtmlChardata(syntactic_rules.HtmlChardataContext ctx);
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterHtmlAttribute(syntactic_rules.HtmlAttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitHtmlAttribute(syntactic_rules.HtmlAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link syntactic_rules#htmlComment}.
	 * @param ctx the parse tree
	 */
	void enterHtmlComment(syntactic_rules.HtmlCommentContext ctx);
	/**
	 * Exit a parse tree produced by {@link syntactic_rules#htmlComment}.
	 * @param ctx the parse tree
	 */
	void exitHtmlComment(syntactic_rules.HtmlCommentContext ctx);
}