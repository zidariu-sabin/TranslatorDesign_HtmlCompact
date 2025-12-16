// Generated from /home/linux/Personal/Facultate/an4/TranslatorDesign/Projects/IntelliJ_Antlr_parser/src/HtmlCompact_PortedGrammar/HtmlCompact_parser.g4 by ANTLR 4.13.2
package HtmlCompact_PortedGrammar;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HtmlCompact_parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HtmlCompact_parserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#html_document}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml_document(HtmlCompact_parser.Html_documentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#html_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml_tag(HtmlCompact_parser.Html_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#html_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml_content(HtmlCompact_parser.Html_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#head_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHead_tag(HtmlCompact_parser.Head_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#head_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHead_content(HtmlCompact_parser.Head_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#title_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTitle_tag(HtmlCompact_parser.Title_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#style_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyle_tag(HtmlCompact_parser.Style_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#body_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody_tag(HtmlCompact_parser.Body_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#body_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody_content(HtmlCompact_parser.Body_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#heading}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeading(HtmlCompact_parser.HeadingContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h1_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH1_tag(HtmlCompact_parser.H1_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h2_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH2_tag(HtmlCompact_parser.H2_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h3_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH3_tag(HtmlCompact_parser.H3_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h4_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH4_tag(HtmlCompact_parser.H4_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h5_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH5_tag(HtmlCompact_parser.H5_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#h6_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitH6_tag(HtmlCompact_parser.H6_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText(HtmlCompact_parser.TextContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#text_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText_content(HtmlCompact_parser.Text_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#a_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitA_tag(HtmlCompact_parser.A_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#a_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitA_content(HtmlCompact_parser.A_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#address_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress_tag(HtmlCompact_parser.Address_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#address_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddress_content(HtmlCompact_parser.Address_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#applet_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitApplet_tag(HtmlCompact_parser.Applet_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#applet_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitApplet_content(HtmlCompact_parser.Applet_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#basefont_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBasefont_tag(HtmlCompact_parser.Basefont_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#physical_style}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPhysical_style(HtmlCompact_parser.Physical_styleContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#b_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitB_tag(HtmlCompact_parser.B_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#big_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBig_tag(HtmlCompact_parser.Big_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#blink_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlink_tag(HtmlCompact_parser.Blink_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#font_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFont_tag(HtmlCompact_parser.Font_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#i_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitI_tag(HtmlCompact_parser.I_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#s_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitS_tag(HtmlCompact_parser.S_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#small_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSmall_tag(HtmlCompact_parser.Small_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#span_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpan_tag(HtmlCompact_parser.Span_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#strike_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStrike_tag(HtmlCompact_parser.Strike_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#sub_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSub_tag(HtmlCompact_parser.Sub_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#sup_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSup_tag(HtmlCompact_parser.Sup_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#tt_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTt_tag(HtmlCompact_parser.Tt_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#u_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitU_tag(HtmlCompact_parser.U_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#content_style}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContent_style(HtmlCompact_parser.Content_styleContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#cite_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCite_tag(HtmlCompact_parser.Cite_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#code_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCode_tag(HtmlCompact_parser.Code_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dfn_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDfn_tag(HtmlCompact_parser.Dfn_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#em_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEm_tag(HtmlCompact_parser.Em_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#kbd_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKbd_tag(HtmlCompact_parser.Kbd_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#samp_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSamp_tag(HtmlCompact_parser.Samp_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#strong_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStrong_tag(HtmlCompact_parser.Strong_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#var_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar_tag(HtmlCompact_parser.Var_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(HtmlCompact_parser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#block_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock_content(HtmlCompact_parser.Block_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#blockquote_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockquote_tag(HtmlCompact_parser.Blockquote_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#center_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCenter_tag(HtmlCompact_parser.Center_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#div_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDiv_tag(HtmlCompact_parser.Div_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#p_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitP_tag(HtmlCompact_parser.P_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#nobr_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNobr_tag(HtmlCompact_parser.Nobr_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dl_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDl_tag(HtmlCompact_parser.Dl_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dl_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDl_content(HtmlCompact_parser.Dl_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dt_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDt_tag(HtmlCompact_parser.Dt_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dd_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDd_tag(HtmlCompact_parser.Dd_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#dir_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDir_tag(HtmlCompact_parser.Dir_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#menu_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMenu_tag(HtmlCompact_parser.Menu_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#ol_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOl_tag(HtmlCompact_parser.Ol_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#ul_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUl_tag(HtmlCompact_parser.Ul_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#li_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLi_tag(HtmlCompact_parser.Li_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#flow}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlow(HtmlCompact_parser.FlowContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#flow_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlow_content(HtmlCompact_parser.Flow_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#pre_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPre_tag(HtmlCompact_parser.Pre_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#pre_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPre_content(HtmlCompact_parser.Pre_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#listing_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListing_tag(HtmlCompact_parser.Listing_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#xmp_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitXmp_tag(HtmlCompact_parser.Xmp_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#literal_text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral_text(HtmlCompact_parser.Literal_textContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#style_text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyle_text(HtmlCompact_parser.Style_textContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#multicol_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulticol_tag(HtmlCompact_parser.Multicol_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#form_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForm_tag(HtmlCompact_parser.Form_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#form_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForm_content(HtmlCompact_parser.Form_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#select_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelect_tag(HtmlCompact_parser.Select_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#option_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOption_tag(HtmlCompact_parser.Option_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#textarea_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextarea_tag(HtmlCompact_parser.Textarea_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#plain_text}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlain_text(HtmlCompact_parser.Plain_textContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#table_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTable_tag(HtmlCompact_parser.Table_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#caption_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaption_tag(HtmlCompact_parser.Caption_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#colgroup_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColgroup_tag(HtmlCompact_parser.Colgroup_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#colgroup_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColgroup_content(HtmlCompact_parser.Colgroup_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#table_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTable_content(HtmlCompact_parser.Table_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#thead_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThead_tag(HtmlCompact_parser.Thead_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#tbody_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTbody_tag(HtmlCompact_parser.Tbody_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#tfoot_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTfoot_tag(HtmlCompact_parser.Tfoot_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#tr_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTr_tag(HtmlCompact_parser.Tr_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#table_cell}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTable_cell(HtmlCompact_parser.Table_cellContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#td_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTd_tag(HtmlCompact_parser.Td_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#th_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTh_tag(HtmlCompact_parser.Th_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#layer_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLayer_tag(HtmlCompact_parser.Layer_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#ilayer_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIlayer_tag(HtmlCompact_parser.Ilayer_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#map_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMap_tag(HtmlCompact_parser.Map_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#map_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMap_content(HtmlCompact_parser.Map_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#marquee_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMarquee_tag(HtmlCompact_parser.Marquee_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#object_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject_tag(HtmlCompact_parser.Object_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#object_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject_content(HtmlCompact_parser.Object_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#script_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScript_tag(HtmlCompact_parser.Script_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#server_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServer_tag(HtmlCompact_parser.Server_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#noembed_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNoembed_tag(HtmlCompact_parser.Noembed_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#noframes_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNoframes_tag(HtmlCompact_parser.Noframes_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#noscript_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNoscript_tag(HtmlCompact_parser.Noscript_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#frameset_tag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFrameset_tag(HtmlCompact_parser.Frameset_tagContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#frameset_content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFrameset_content(HtmlCompact_parser.Frameset_contentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HtmlCompact_parser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttribute(HtmlCompact_parser.HtmlAttributeContext ctx);
}