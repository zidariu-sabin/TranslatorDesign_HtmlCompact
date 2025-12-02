// Generated from /home/linux/Personal/Facultate/an4/TranslatorDesign/Projects/IntelliJ_Antlr_parser/src/html_compact_lexical_analyzer/syntactic_rules.g4 by ANTLR 4.13.2
package html_compact_lexical_analyzer;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link syntactic_rules}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface syntactic_rulesVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlDocument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlDocument(syntactic_rules.HtmlDocumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(syntactic_rules.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContent(syntactic_rules.HtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlChardata}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlChardata(syntactic_rules.HtmlChardataContext ctx);
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttribute(syntactic_rules.HtmlAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link syntactic_rules#htmlComment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlComment(syntactic_rules.HtmlCommentContext ctx);
}