parser grammar HtmlCompact_parser;

options {
    tokenVocab = HtmlCompact_lexer;
}

html_document
    : html_tag EOF
    ;

html_tag
    : TAG_HTML_OPEN htmlAttribute* TAG_CLOSE html_content TAG_HTML_CLOSE
    ;

html_content
    : head_tag body_tag
    | head_tag frameset_tag
    ;

head_tag
    : TAG_HEAD_OPEN htmlAttribute* TAG_CLOSE head_content* TAG_HEAD_CLOSE
    ;

head_content
    : TAG_ISINDEX htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_LINK htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_META htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | script_tag
    | style_tag
    | title_tag
    ;

title_tag
    : TAG_TITLE_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_TITLE_CLOSE
    ;

style_tag
    : TAG_STYLE_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_STYLE_CLOSE
    ;

body_tag
    : TAG_BODY_OPEN htmlAttribute* TAG_CLOSE body_content* TAG_BODY_CLOSE
    ;

body_content
    : TAG_HR htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | applet_tag
    | address_tag
    | block
    | heading
    | layer_tag
    | map_tag
    | marquee_tag
    | text
    ;

heading
    : h1_tag
    | h2_tag
    | h3_tag
    | h4_tag
    | h5_tag
    | h6_tag
    ;

h1_tag
    : TAG_H1_OPEN htmlAttribute* TAG_CLOSE text TAG_H1_CLOSE
    ;

h2_tag
    : TAG_H2_OPEN htmlAttribute* TAG_CLOSE text TAG_H2_CLOSE
    ;

h3_tag
    : TAG_H3_OPEN htmlAttribute* TAG_CLOSE text TAG_H3_CLOSE
    ;

h4_tag
    : TAG_H4_OPEN htmlAttribute* TAG_CLOSE text TAG_H4_CLOSE
    ;

h5_tag
    : TAG_H5_OPEN htmlAttribute* TAG_CLOSE text TAG_H5_CLOSE
    ;

h6_tag
    : TAG_H6_OPEN htmlAttribute* TAG_CLOSE text TAG_H6_CLOSE
    ;

text
    : text_content+
    ;

text_content
    : TAG_BR htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_IMG htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_SPACER htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_WBR htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | a_tag
    | applet_tag
    | basefont_tag
    | ilayer_tag
    | map_tag
    | object_tag
    | physical_style
    | script_tag
    | server_tag
    | content_style
    | HTML_TEXT
    | WS
    ;

a_tag
    : TAG_A_OPEN htmlAttribute* TAG_CLOSE a_content* text TAG_A_CLOSE
    ;

a_content
    : heading
    | text
    ;

address_tag
    : TAG_ADDRESS_OPEN htmlAttribute* TAG_CLOSE address_content* TAG_ADDRESS_CLOSE
    ;

address_content
    : p_tag
    | text
    ;

applet_tag
    : TAG_APPLET_OPEN htmlAttribute* TAG_CLOSE applet_content TAG_APPLET_CLOSE
    ;

applet_content
    : body_content*
    ;

basefont_tag
    : TAG_BASEFONT htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE) body_content
    ;

physical_style
    : b_tag
    | big_tag
    | blink_tag
    | font_tag
    | i_tag
    | s_tag
    | small_tag
    | span_tag
    | strike_tag
    | sub_tag
    | sup_tag
    | tt_tag
    | u_tag
    ;

b_tag
    : TAG_B_OPEN htmlAttribute* TAG_CLOSE text TAG_B_CLOSE
    ;

big_tag
    : TAG_BIG_OPEN htmlAttribute* TAG_CLOSE text TAG_BIG_CLOSE
    ;

blink_tag
    : TAG_BLINK_OPEN htmlAttribute* TAG_CLOSE text TAG_BLINK_CLOSE
    ;

font_tag
    : TAG_FONT_OPEN htmlAttribute* TAG_CLOSE style_text TAG_FONT_CLOSE
    ;

i_tag
    : TAG_I_OPEN htmlAttribute* TAG_CLOSE text TAG_I_CLOSE
    ;

s_tag
    : TAG_S_OPEN htmlAttribute* TAG_CLOSE text TAG_S_CLOSE
    ;

small_tag
    : TAG_SMALL_OPEN htmlAttribute* TAG_CLOSE text TAG_SMALL_CLOSE
    ;

span_tag
    : TAG_SPAN_OPEN htmlAttribute* TAG_CLOSE text TAG_SPAN_CLOSE
    ;

strike_tag
    : TAG_STRIKE_OPEN htmlAttribute* TAG_CLOSE text TAG_STRIKE_CLOSE
    ;

sub_tag
    : TAG_SUB_OPEN htmlAttribute* TAG_CLOSE text TAG_SUB_CLOSE
    ;

sup_tag
    : TAG_SUP_OPEN htmlAttribute* TAG_CLOSE text TAG_SUP_CLOSE
    ;

tt_tag
    : TAG_TT_OPEN htmlAttribute* TAG_CLOSE text TAG_TT_CLOSE
    ;

u_tag
    : TAG_U_OPEN htmlAttribute* TAG_CLOSE text TAG_U_CLOSE
    ;

content_style
    : cite_tag
    | code_tag
    | dfn_tag
    | em_tag
    | kbd_tag
    | samp_tag
    | strong_tag
    | var_tag
    ;

cite_tag
    : TAG_CITE_OPEN htmlAttribute* TAG_CLOSE text TAG_CITE_CLOSE
    ;

code_tag
    : TAG_CODE_OPEN htmlAttribute* TAG_CLOSE text TAG_CODE_CLOSE
    ;

dfn_tag
    : TAG_DFN_OPEN htmlAttribute* TAG_CLOSE text TAG_DFN_CLOSE
    ;

em_tag
    : TAG_EM_OPEN htmlAttribute* TAG_CLOSE text TAG_EM_CLOSE
    ;

kbd_tag
    : TAG_KBD_OPEN htmlAttribute* TAG_CLOSE text TAG_KBD_CLOSE
    ;

samp_tag
    : TAG_SAMP_OPEN htmlAttribute* TAG_CLOSE text TAG_SAMP_CLOSE
    ;

strong_tag
    : TAG_STRONG_OPEN htmlAttribute* TAG_CLOSE text TAG_STRONG_CLOSE
    ;

var_tag
    : TAG_VAR_OPEN htmlAttribute* TAG_CLOSE text TAG_VAR_CLOSE
    ;

block
    : block_content+
    ;

block_content
    : TAG_INPUT htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | basefont_tag
    | blockquote_tag
    | center_tag
    | dir_tag
    | div_tag
    | dl_tag
    | form_tag
    | listing_tag
    | menu_tag
    | multicol_tag
    | nobr_tag
    | ol_tag
    | p_tag
    | pre_tag
    | table_tag
    | ul_tag
    | xmp_tag
    ;

blockquote_tag
    : TAG_BLOCKQUOTE_OPEN htmlAttribute* TAG_CLOSE body_content TAG_BLOCKQUOTE_CLOSE
    ;

center_tag
    : TAG_CENTER_OPEN htmlAttribute* TAG_CLOSE body_content TAG_CENTER_CLOSE
    ;

div_tag
    : TAG_DIV_OPEN htmlAttribute* TAG_CLOSE body_content TAG_DIV_CLOSE
    ;

p_tag
    : TAG_P_OPEN htmlAttribute* TAG_CLOSE text TAG_P_CLOSE
    ;

nobr_tag
    : TAG_NOBR_OPEN htmlAttribute* TAG_CLOSE text TAG_NOBR_CLOSE
    ;

dl_tag
    : TAG_DL_OPEN htmlAttribute* TAG_CLOSE dl_content+ TAG_DL_CLOSE
    ;

dl_content
    : dt_tag dd_tag
    ;

dt_tag
    : TAG_DT_OPEN htmlAttribute* TAG_CLOSE text TAG_DT_CLOSE
    ;

dd_tag
    : TAG_DD_OPEN htmlAttribute* TAG_CLOSE flow TAG_DD_CLOSE
    ;

dir_tag
    : TAG_DIR_OPEN htmlAttribute* TAG_CLOSE li_tag+ TAG_DIR_CLOSE
    ;

menu_tag
    : TAG_MENU_OPEN htmlAttribute* TAG_CLOSE li_tag* TAG_MENU_CLOSE
    ;

ol_tag
    : TAG_OL_OPEN htmlAttribute* TAG_CLOSE li_tag+ TAG_OL_CLOSE
    ;

ul_tag
    : TAG_UL_OPEN htmlAttribute* TAG_CLOSE li_tag+ TAG_UL_CLOSE
    ;

li_tag
    : TAG_LI_OPEN htmlAttribute* TAG_CLOSE flow TAG_LI_CLOSE
    ;

flow
    : flow_content+
    ;

flow_content
    : block
    | text
    ;

pre_tag
    : TAG_PRE_OPEN htmlAttribute* TAG_CLOSE pre_content* TAG_PRE_CLOSE
    ;

pre_content
    : TAG_HR htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_BR htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | a_tag
    | style_text
    ;

listing_tag
    : TAG_LISTING_OPEN htmlAttribute* TAG_CLOSE literal_text TAG_LISTING_CLOSE
    ;

xmp_tag
    : TAG_XMP_OPEN htmlAttribute* TAG_CLOSE literal_text TAG_XMP_CLOSE
    ;

literal_text
    : HTML_TEXT?
    ;

style_text
    : (physical_style | content_style | HTML_TEXT | WS)+
    ;

multicol_tag
    : TAG_MULTICOL_OPEN htmlAttribute* TAG_CLOSE body_content TAG_MULTICOL_CLOSE
    ;

form_tag
    : TAG_FORM_OPEN htmlAttribute* TAG_CLOSE form_content* TAG_FORM_CLOSE
    ;

form_content
    : TAG_INPUT htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | TAG_ISINDEX htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | body_content
    | select_tag
    | textarea_tag
    ;

select_tag
    : TAG_SELECT_OPEN htmlAttribute* TAG_CLOSE option_tag* TAG_SELECT_CLOSE
    ;

option_tag
    : TAG_OPTION_OPEN htmlAttribute* TAG_CLOSE plain_text TAG_OPTION_CLOSE
    ;

textarea_tag
    : TAG_TEXTAREA_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_TEXTAREA_CLOSE
    ;

plain_text
    : HTML_TEXT?
    ;

table_tag
    : TAG_TABLE_OPEN htmlAttribute* TAG_CLOSE caption_tag? colgroup_tag* table_content* TAG_TABLE_CLOSE
    ;

caption_tag
    : TAG_CAPTION_OPEN htmlAttribute* TAG_CLOSE body_content TAG_CAPTION_CLOSE
    ;

colgroup_tag
    : TAG_COLGROUP_OPEN htmlAttribute* TAG_CLOSE colgroup_content TAG_COLGROUP_CLOSE
    ;

colgroup_content
    : (TAG_COL htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE))*
    ;

table_content
    : TAG_COL htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | thead_tag
    | tbody_tag
    | tfoot_tag
    | tr_tag
    ;

thead_tag
    : TAG_THEAD_OPEN htmlAttribute* TAG_CLOSE tr_tag* TAG_THEAD_CLOSE
    ;

tbody_tag
    : TAG_TBODY_OPEN htmlAttribute* TAG_CLOSE tr_tag* TAG_TBODY_CLOSE
    ;

tfoot_tag
    : TAG_TFOOT_OPEN htmlAttribute* TAG_CLOSE tr_tag* TAG_TFOOT_CLOSE
    ;

tr_tag
    : TAG_TR_OPEN htmlAttribute* TAG_CLOSE table_cell* TAG_TR_CLOSE
    ;

table_cell
    : td_tag
    | th_tag
    ;

td_tag
    : TAG_TD_OPEN htmlAttribute* TAG_CLOSE body_content TAG_TD_CLOSE
    ;

th_tag
    : TAG_TH_OPEN htmlAttribute* TAG_CLOSE body_content TAG_TH_CLOSE
    ;

layer_tag
    : TAG_LAYER_OPEN htmlAttribute* TAG_CLOSE body_content TAG_LAYER_CLOSE
    ;

ilayer_tag
    : TAG_ILAYER_OPEN htmlAttribute* TAG_CLOSE body_content TAG_ILAYER_CLOSE
    ;

map_tag
    : TAG_MAP_OPEN htmlAttribute* TAG_CLOSE map_content TAG_MAP_CLOSE
    ;

map_content
    : (TAG_PARAM htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE))*
    ;

marquee_tag
    : TAG_MARQUEE_OPEN htmlAttribute* TAG_CLOSE style_text TAG_MARQUEE_CLOSE
    ;

object_tag
    : TAG_OBJECT_OPEN htmlAttribute* TAG_CLOSE object_content TAG_OBJECT_CLOSE
    ;

object_content
    : (TAG_PARAM htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE))* body_content
    ;

script_tag
    : TAG_SCRIPT_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_SCRIPT_CLOSE
    ;

server_tag
    : TAG_SERVER_OPEN htmlAttribute* TAG_CLOSE plain_text TAG_SERVER_CLOSE
    ;

noembed_tag
    : TAG_NOEMBED_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_NOEMBED_CLOSE
    ;

noframes_tag
    : TAG_NOFRAMES_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_NOFRAMES_CLOSE
    ;

noscript_tag
    : TAG_NOSCRIPT_OPEN htmlAttribute* TAG_CLOSE HTML_TEXT? TAG_NOSCRIPT_CLOSE
    ;

frameset_tag
    : TAG_FRAMESET_OPEN htmlAttribute* TAG_CLOSE frameset_content* TAG_FRAMESET_CLOSE
    ;

frameset_content
    : TAG_FRAME htmlAttribute* (TAG_CLOSE | TAG_SLASH_CLOSE)
    | noframes_tag
    ;

htmlAttribute
    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?
    ;