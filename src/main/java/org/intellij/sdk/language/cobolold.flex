package org.intellij.sdk.language;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import org.intellij.sdk.language.psi.CobolTypes;
import com.intellij.psi.TokenType;

%%

%class CobolLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}



cobol_word = [A-Za-z0-9]+ ([\-]+ [A-Za-z0-9]+)*
//alphabetic_user_defined_word = ([0-9]+ [\-]*)* [0-9]* [A-Za-z] [A-Za-z0-9]* ([\-]+ [A-Za-z0-9]+)*

integer = [0]* [1-9] [0-9]*
level_number =
 ( [0]? [1-9]
 | [1-4] [0-9]
 | "66"
 | "77"
 | "88" )
hexdigits = [0-9A-Fa-f]+
nonnumeric =
 ( [\"] (~[\"] | [\"] [\"])* [\"]
 | [\'] (~[\'] | [\'] [\'])* [\']
 | [Xx] [\"] {hexdigits} [\"]
 | [Xx] [\'] {hexdigits} [\'] )
numeric = [\+\-]? ([0-9]* [\.] [0-9]+ | [0-9]+)
currency = ~[0-9ABCDPRSVXZa-z\*\+\-\/\,\.\;\(\)\=\'\"\ \n]
picchar =( [ABEGPSVXZabegpsvxz90\+\-\*\$]| "CR"| "DB" )
repeat = "(" [0-9]+ ")"
punctuation = [\/\,\.\:]
picture_string = {currency}? ({picchar}+ {repeat}?)+ ({punctuation} ({picchar}+ {repeat}?)+)*


priority_number = [0-9] [0-9]
quoted_pseudo_text = "==" ~[\=]* "=="
system_name = {cobol_word}

zero = [0]+

CRLF=\r\n | \r | \n
WHITE_SPACE=[\ \n\t\f]


%state YYINITIAL

%%
<YYINITIAL> {WHITE_SPACE}+                              {  return TokenType.WHITE_SPACE; }
<YYINITIAL> {CRLF}+                              {  return TokenType.WHITE_SPACE; }
<YYINITIAL> "."                              {  return CobolTypes.DOT; }

<YYINITIAL> {level_number}                           {  return CobolTypes.LEVEL_NUMBER; }
<YYINITIAL> {integer}                           {  return CobolTypes.INTEGER; }
//<YYINITIAL> {alphabetic_user_defined_word}                           {  return CobolTypes.ALPHABETIC_USER_DEFINED_WORD; }
<YYINITIAL> {picture_string}                           {  return CobolTypes.PICTURE_STRING; }
<YYINITIAL> {cobol_word}                           {  return CobolTypes.COBOL_WORD; }
<YYINITIAL> {nonnumeric}                           {  return CobolTypes.NONNUMERIC; }
<YYINITIAL> {numeric}                           {return CobolTypes.NUMERIC; }
<YYINITIAL> {priority_number}                           {  return CobolTypes.PRIORITY_NUMBER; }
<YYINITIAL> {quoted_pseudo_text}                           {  return CobolTypes.QUOTED_PSEUDO_TEXT; }
<YYINITIAL> {zero}                           {  return CobolTypes.ZERO; }

//({CRLF}|{WHITE_SPACE})+                                     { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }
//<YYINITIAL> "<br/>"+                              { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }
//<YYINITIAL> {CRLF}({CRLF}|{WHITE_SPACE})+               { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }

