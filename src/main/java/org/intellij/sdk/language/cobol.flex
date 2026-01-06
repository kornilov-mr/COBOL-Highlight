package org.intellij.sdk.language;

import com.intellij.psi.tree.IElementType;
import j.M.GE;import org.intellij.sdk.language.psi.CobolTypes;
import com.intellij.psi.TokenType;

%%

%class CobolLexer
%implements FlexLexer
%unicode
%function advance
%type IElementType
%eof{  return;
%eof}
%{
  private boolean isWithIndent = false;

    public void setIsWithIndent(boolean value) {
      this.isWithIndent = value;
      System.out.println(isWithIndent);
    }
%}

cobol_word = [A-Za-z0-9]+ ([\-]+ [A-Za-z0-9]+)*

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

user_defined_word = {cobol_word}
system_name = {cobol_word}

priority_number = [0-9] [0-9]
quoted_pseudo_text = "==" ~[\=]* "=="
zero = [0]+

CRLF = '\r\n' | '\n' | '\r'
HORIZONTAL_SPACE = [ \t\f]+
WHITE_SPACE=[\ \n\t\f]

%state IGNORE_INDENT
%state IN_PICTURE
%state WAITING_FOR_PROGRAME_NAME
%state IN_SECTION
%state IN_PROCIGURE
%state GENERAL
%%
<GENERAL, IGNORE_INDENT, IN_PICTURE,IN_SECTION> {
    {HORIZONTAL_SPACE}+                     { return TokenType.WHITE_SPACE; }
    {WHITE_SPACE}                           { return TokenType.WHITE_SPACE; }
    {CRLF}                                  { return TokenType.WHITE_SPACE; }
    "."                                     { if(isWithIndent){
                                                    yybegin(IGNORE_INDENT);
                                                    }else{
                                                    yybegin(GENERAL);
                                                    }
                                                System.out.println("changed to IGNORE_INDENT");return CobolTypes.DOT; }

}
<WAITING_FOR_PROGRAME_NAME>{
    "."                                     { return CobolTypes.DOT; }
    {WHITE_SPACE}                           { return TokenType.WHITE_SPACE; }
    {user_defined_word}                     { yybegin(GENERAL); return CobolTypes.USER_DEFINED_WORD; }

}
<IGNORE_INDENT> {
    [0-9]{2}                                { yybegin(GENERAL);System.out.println("skipped indent, changed to YYINITIAL"); return TokenType.WHITE_SPACE; }
    [^]                                     { yypushback(1); yybegin(GENERAL); }
}
<IN_PROCIGURE>{
     "DIVISION" { return CobolTypes.DIVISION_KEYWORD; }
    "USING" { return CobolTypes.USING_KEYWORD; }
    "END-PERFORM" { return CobolTypes.END_PERFORM_KEYWORD; }
    "ACCEPT" { return CobolTypes.ACCEPT_KEYWORD; }
     "PERFORM" { return CobolTypes.PERFORM_KEYWORD; }
     "VARYING" { return CobolTypes.VARYING_KEYWORD; }
     "FROM" { return CobolTypes.FROM_KEYWORD; }
     "BY" { return CobolTypes.BY_KEYWORD; }
     "UNTIL" { return CobolTypes.UNTIL_KEYWORD; }
     "STOP" { return CobolTypes.STOP_KEYWORD; }
     "=" { return CobolTypes.EQUALS_KEYWORD; }
     "RUN" { return CobolTypes.RUN_KEYWORD; }
     "DISPLAY" { return CobolTypes.DISPLAY_KEYWORD; }
     "ALL" { return CobolTypes.ALL_KEYWORD; }
     "WITH" { return CobolTypes.WITH_KEYWORD; }
     "MOVE" { return CobolTypes.MOVE_KEYWORD; }
     "TEST" { return CobolTypes.TEST_KEYWORD; }
    "AFTER" { return CobolTypes.AFTER_KEYWORD; }
    "IF" { return CobolTypes.IF_KEYWORD; }
    "BEFORE" { return CobolTypes.BEFORE_KEYWORD; }
    "ELSE" { return CobolTypes.ELSE_KEYWORD; }
    ">=" { return CobolTypes.GREATER_THAN_OR_EQUAL_KEYWORD; }
    ">" { return CobolTypes.GREATER_THAN_KEYWORD; }
    "THEN" { return CobolTypes.THEN_KEYWORD; }
    "GREATER" { return CobolTypes.GREATER_KEYWORD; }
    "<" { return CobolTypes.LESS_THAN_KEYWORD; }
    "LESS" { return CobolTypes.LESS_KEYWORD; }
    "THAN" { return CobolTypes.THAN_KEYWORD; }
    "+" { return CobolTypes.PLUS_KEYWORD; }
    "-" { return CobolTypes.MINUS_KEYWORD; }
    "EQUAL" { return CobolTypes.EQUAL_KEYWORD; }
    "NOT" { return CobolTypes.NOT_KEYWORD; }
    "GOBACK" { return CobolTypes.GOBACK_KEYWORD; }
    "INITIALIZE" { return CobolTypes.INITIALIZE_KEYWORD; }
    "OPEN" { return CobolTypes.OPEN_KEYWORD; }
    "CLOSE" { return CobolTypes.CLOSE_KEYWORD; }
    "INPUT" { return CobolTypes.INPUT_KEYWORD; }
    "OUTPUT" { return CobolTypes.OUTPUT_KEYWORD; }
    "CALL" { return CobolTypes.CALL_KEYWORD; }
    "CONTINUE" { return CobolTypes.CONTINUE_KEYWORD; }
    "READ" { return CobolTypes.READ_KEYWORD; }
    "END-READ" { return CobolTypes.END_READ_KEYWORD; }
    "WRITE" { return CobolTypes.WRITE_KEYWORD; }
    "END-WRITE" { return CobolTypes.END_WRITE_KEYWORD; }
    "AT" { return CobolTypes.AT_KEYWORD; }
    "END" { return CobolTypes.END_KEYWORD; }
    "ADD" { return CobolTypes.ADD_KEYWORD; }
    "WHEN" { return CobolTypes.WHEN_KEYWORD; }
    "ALSO" { return CobolTypes.ALSO_KEYWORD; }
    "EVALUATE" { return CobolTypes.EVALUATE_KEYWORD; }
    "END-EVALUATE" { return CobolTypes.END_EVALUATE_KEYWORD; }
    "(" { return CobolTypes.LPAREN_KEYWORD; }
    ")" { return CobolTypes.RPAREN_KEYWORD; }
    ":" { return CobolTypes.COLON_KEYWORD; }
    "OF" { return CobolTypes.OF_KEYWORD; }
    "IN" { return CobolTypes.IN_KEYWORD; }
    "OTHER" { return CobolTypes.OTHER_KEYWORD; }
    "OR" { return CobolTypes.OR_KEYWORD; }
    "AND" { return CobolTypes.AND_KEYWORD; }
    "NEXT" { return CobolTypes.NEXT_KEYWORD; }
    "SENTENCE" { return CobolTypes.SENTENCE_KEYWORD; }
    "UNSTRING" { return CobolTypes.UNSTRING_KEYWORD; }
    "DELIMITED" { return CobolTypes.DELIMITED_KEYWORD; }
    "TO" { return CobolTypes.TO_KEYWORD; }
    "INTO" { return CobolTypes.INTO_KEYWORD; }
    "COMPUTE" { return CobolTypes.COMPUTE_KEYWORD; }
    "SUBTRACT" { return CobolTypes.SUBTRACT_KEYWORD; }
    "ALL" { return CobolTypes.ALL_KEYWORD; }
    "SPACE" { return CobolTypes.SPACE_KEYWORD; }
    "NULL" { return CobolTypes.NULL_KEYWORD; }
    "LOW-VALUE" { return CobolTypes.LOW_VALUE_KEYWORD; }
    "HIGH-VALUE" { return CobolTypes.HIGH_VALUE_KEYWORD; }
    "ZEROES" { return CobolTypes.ZEROES_KEYWORD; }
    "ZEROS" { return CobolTypes.ZEROS_KEYWORD; }
    "ZERO" { return CobolTypes.ZERO_KEYWORD; }
     "'"                                    {  return TokenType.WHITE_SPACE; }
     "."                                     { return CobolTypes.DOT; }
     ^[0-9]{2}                                {  return TokenType.WHITE_SPACE; }
     {HORIZONTAL_SPACE}+                     { return TokenType.WHITE_SPACE; }
     {WHITE_SPACE}                           { return TokenType.WHITE_SPACE; }
     {CRLF}                                  { return TokenType.WHITE_SPACE; }
     {numeric}                           {return CobolTypes.NUMERIC; }
     {user_defined_word}                     { return CobolTypes.USER_DEFINED_WORD; }

}
<IN_PICTURE>{
    {picture_string}                           { yybegin(IN_SECTION); System.out.println("change to IN SECTION"); return CobolTypes.PICTURE_STRING; }
}
<IN_SECTION>{
    "PICTURE"                                  { yybegin(IN_PICTURE); return CobolTypes.PICTURE_KEYWORD; }
    "PIC"                                      { yybegin(IN_PICTURE); System.out.println("change to IN PICTURE"); return CobolTypes.PIC_KEYWORD; }
    "VALUE"                                    { return CobolTypes.VALUE_KEYWORD; }
    {numeric}                           {return CobolTypes.NUMERIC; }
    {nonnumeric}                           {return CobolTypes.NONNUMERIC; }
    {user_defined_word}             {return CobolTypes.USER_DEFINED_WORD;}
}
<YYINITIAL>{
    ^[0-9]{2}                  {setIsWithIndent(true);yybegin(GENERAL);System.out.println("skipped first indent"); return TokenType.WHITE_SPACE;}
    [^]                        { yypushback(1); yybegin(GENERAL);System.out.println("To General"); }

}
<GENERAL>{
    "ALPHANUMERIC-EDITED" { return CobolTypes.ALPHANUMERIC_EDITED_KEYWORD; }
    "ALPHABETIC-LOWER" { return CobolTypes.ALPHABETIC_LOWER_KEYWORD; }
    "ALPHABETIC-UPPER" { return CobolTypes.ALPHABETIC_UPPER_KEYWORD; }
    "COMPUTATIONAL-1" { return CobolTypes.COMPUTATIONAL_1_KEYWORD; }
    "COMPUTATIONAL-2" { return CobolTypes.COMPUTATIONAL_2_KEYWORD; }
    "COMPUTATIONAL-3" { return CobolTypes.COMPUTATIONAL_3_KEYWORD; }
    "COMPUTATIONAL-4" { return CobolTypes.COMPUTATIONAL_4_KEYWORD; }
    "OBJECT-COMPUTER" { return CobolTypes.OBJECT_COMPUTER_KEYWORD; }
    "SOURCE-COMPUTER" { return CobolTypes.SOURCE_COMPUTER_KEYWORD; }
    "WORKING-STORAGE" { return CobolTypes.WORKING_STORAGE_KEYWORD; }
    "IDENTIFICATION" { return CobolTypes.IDENTIFICATION_KEYWORD; }
    "LINAGE-COUNTER" { return CobolTypes.LINAGE_COUNTER_KEYWORD; }
    "NUMERIC-EDITED" { return CobolTypes.NUMERIC_EDITED_KEYWORD; }
    "PACKED-DECIMAL" { return CobolTypes.PACKED_DECIMAL_KEYWORD; }
    "SORT-CORE-SIZE" { return CobolTypes.SORT_CORE_SIZE_KEYWORD; }
    "SORT-FILE-SIZE" { return CobolTypes.SORT_FILE_SIZE_KEYWORD; }
    "SORT-MODE-SIZE" { return CobolTypes.SORT_MODE_SIZE_KEYWORD; }
    "COMPUTATIONAL" { return CobolTypes.COMPUTATIONAL_KEYWORD; }
    "CONFIGURATION" { return CobolTypes.CONFIGURATION_KEYWORD; }
    "CORRESPONDING" { return CobolTypes.CORRESPONDING_KEYWORD; }
    "DATE-COMPILED" { return CobolTypes.DATE_COMPILED_KEYWORD; }
    "DECIMAL-POINT" { return CobolTypes.DECIMAL_POINT_KEYWORD; }
    "SEGMENT-LIMIT" { return CobolTypes.SEGMENT_LIMIT_KEYWORD; }
    "SPECIAL-NAMES" { return CobolTypes.SPECIAL_NAMES_KEYWORD; }
    "WHEN-COMPILED" { return CobolTypes.WHEN_COMPILED_KEYWORD; }
    "ALPHANUMERIC" { return CobolTypes.ALPHANUMERIC_KEYWORD; }
    "DATE-WRITTEN" { return CobolTypes.DATE_WRITTEN_KEYWORD; }
    "DECLARATIVES" { return CobolTypes.DECLARATIVES_KEYWORD; }
    "END-MULTIPLY" { return CobolTypes.END_MULTIPLY_KEYWORD; }
    "END-SUBTRACT" { return CobolTypes.END_SUBTRACT_KEYWORD; }
    "END-UNSTRING" { return CobolTypes.END_UNSTRING_KEYWORD; }
    "FILE-CONTROL" { return CobolTypes.FILE_CONTROL_KEYWORD; }
    "INPUT-OUTPUT" { return CobolTypes.INPUT_OUTPUT_KEYWORD; }
    "INSTALLATION" { return CobolTypes.INSTALLATION_KEYWORD; }
    "ORGANIZATION" { return CobolTypes.ORGANIZATION_KEYWORD; }
    "SORT-CONTROL" { return CobolTypes.SORT_CONTROL_KEYWORD; }
    "SORT-MESSAGE" { return CobolTypes.SORT_MESSAGE_KEYWORD; }
    "SYNCHRONIZED" { return CobolTypes.SYNCHRONIZED_KEYWORD; }
    "DAY-OF-WEEK" { return CobolTypes.DAY_OF_WEEK_KEYWORD; }
    "END-COMPUTE" { return CobolTypes.END_COMPUTE_KEYWORD; }
    "END-OF-PAGE" { return CobolTypes.END_OF_PAGE_KEYWORD; }
    "END-REWRITE" { return CobolTypes.END_REWRITE_KEYWORD; }
    "ENVIRONMENT" { return CobolTypes.ENVIRONMENT_KEYWORD; }
    "HIGH-VALUES" { return CobolTypes.HIGH_VALUES_KEYWORD; }
    "I-O-CONTROL" { return CobolTypes.I_O_CONTROL_KEYWORD; }
    "MORE-LABELS" { return CobolTypes.MORE_LABELS_KEYWORD; }
    "RETURN-CODE" { return CobolTypes.RETURN_CODE_KEYWORD; }
    "SORT-RETURN" { return CobolTypes.SORT_RETURN_KEYWORD; }
    "ALPHABETIC" { return CobolTypes.ALPHABETIC_KEYWORD; }
    "CHARACTERS" { return CobolTypes.CHARACTERS_KEYWORD; }
    "CONVERTING" { return CobolTypes.CONVERTING_KEYWORD; }
    "DEBUG-ITEM" { return CobolTypes.DEBUG_ITEM_KEYWORD; }
    "DESCENDING" { return CobolTypes.DESCENDING_KEYWORD; }
    "DUPLICATES" { return CobolTypes.DUPLICATES_KEYWORD; }
    "END-DELETE" { return CobolTypes.END_DELETE_KEYWORD; }
    "END-DIVIDE" { return CobolTypes.END_DIVIDE_KEYWORD; }
    "END-RETURN" { return CobolTypes.END_RETURN_KEYWORD; }
    "END-SEARCH" { return CobolTypes.END_SEARCH_KEYWORD; }
    "END-STRING" { return CobolTypes.END_STRING_KEYWORD; }
    "LOW-VALUES" { return CobolTypes.LOW_VALUES_KEYWORD; }
    "PROCEDURES" { yybegin(IN_PROCIGURE); return CobolTypes.PROCEDURES_KEYWORD; }
    "PROGRAM-ID" { yybegin(WAITING_FOR_PROGRAME_NAME); System.out.println("Change to waiting for name"); return CobolTypes.PROGRAM_ID_KEYWORD; }
    "SEQUENTIAL" { return CobolTypes.SEQUENTIAL_KEYWORD; }
    "SORT-MERGE" { return CobolTypes.SORT_MERGE_KEYWORD; }
    "STANDARD-1" { return CobolTypes.STANDARD_1_KEYWORD; }
    "STANDARD-2" { return CobolTypes.STANDARD_2_KEYWORD; }
    "WRITE-ONLY" { return CobolTypes.WRITE_ONLY_KEYWORD; }
    "ADVANCING" { return CobolTypes.ADVANCING_KEYWORD; }
    "ALTERNATE" { return CobolTypes.ALTERNATE_KEYWORD; }
    "ASCENDING" { return CobolTypes.ASCENDING_KEYWORD; }
    "BEGINNING" { return CobolTypes.BEGINNING_KEYWORD; }
    "CHARACTER" { return CobolTypes.CHARACTER_KEYWORD; }
    "COLLATING" { return CobolTypes.COLLATING_KEYWORD; }
    "DEBUGGING" { return CobolTypes.DEBUGGING_KEYWORD; }
    "DEGUGGING" { return CobolTypes.DEGUGGING_KEYWORD; }
    "DELIMITER" { return CobolTypes.DELIMITER_KEYWORD; }
    "DEPENDING" { return CobolTypes.DEPENDING_KEYWORD; }
    "DISPLAY-1" { return CobolTypes.DISPLAY_1_KEYWORD; }
    "END-START" { return CobolTypes.END_START_KEYWORD; }
    "EXCEPTION" { return CobolTypes.EXCEPTION_KEYWORD; }
    "JUSTIFIED" { return CobolTypes.JUSTIFIED_KEYWORD; }
    "PROCEDURE" {  yybegin(IN_PROCIGURE); return CobolTypes.PROCEDURE_KEYWORD; }
    "RECORDING" { return CobolTypes.RECORDING_KEYWORD; }
    "REDEFINES" { return CobolTypes.REDEFINES_KEYWORD; }
    "REFERENCE" { return CobolTypes.REFERENCE_KEYWORD; }
    "REMAINDER" { return CobolTypes.REMAINDER_KEYWORD; }
    "REPLACING" { return CobolTypes.REPLACING_KEYWORD; }
    "SHIFT-OUT" { return CobolTypes.SHIFT_OUT_KEYWORD; }
    "*CONTROL" { return CobolTypes.ASTERISK_CONTROL_KEYWORD; }
    "ALPHABET" { return CobolTypes.ALPHABET_KEYWORD; }
    "CODE-SET" { return CobolTypes.CODE_SET_KEYWORD; }
    "CONTAINS" { return CobolTypes.CONTAINS_KEYWORD; }
    "CURRENCY" { return CobolTypes.CURRENCY_KEYWORD; }
    "DIVISION" { return CobolTypes.DIVISION_KEYWORD; }
    "END-CALL" { return CobolTypes.END_CALL_KEYWORD; }
    "EXTERNAL" { return CobolTypes.EXTERNAL_KEYWORD; }
    "MULTIPLE" { return CobolTypes.MULTIPLE_KEYWORD; }
    "MULTIPLY" { return CobolTypes.MULTIPLY_KEYWORD; }
    "NEGATIVE" { return CobolTypes.NEGATIVE_KEYWORD; }
    "NOSOURCE" { return CobolTypes.NOSOURCE_KEYWORD; }
    "OPTIONAL" { return CobolTypes.OPTIONAL_KEYWORD; }
    "OVERFLOW" { return CobolTypes.OVERFLOW_KEYWORD; }
    "PASSWORD" { return CobolTypes.PASSWORD_KEYWORD; }
    "POSITION" { return CobolTypes.POSITION_KEYWORD; }
    "POSITIVE" { return CobolTypes.POSITIVE_KEYWORD; }
    "RELATIVE" { return CobolTypes.RELATIVE_KEYWORD; }
    "REVERSED" { return CobolTypes.REVERSED_KEYWORD; }
    "SECURITY" { return CobolTypes.SECURITY_KEYWORD; }
    "SEPARATE" { return CobolTypes.SEPARATE_KEYWORD; }
    "SEQUENCE" { return CobolTypes.SEQUENCE_KEYWORD; }
    "SHIFT-IN" { return CobolTypes.SHIFT_IN_KEYWORD; }
    "STANDARD" { return CobolTypes.STANDARD_KEYWORD; }
    "SUPPRESS" { return CobolTypes.SUPPRESS_KEYWORD; }
    "SYMBOLIC" { return CobolTypes.SYMBOLIC_KEYWORD; }
    "TALLYING" { return CobolTypes.TALLYING_KEYWORD; }
    "TRAILING" { return CobolTypes.TRAILING_KEYWORD; }
    "ADDRESS" { return CobolTypes.ADDRESS_KEYWORD; }
    "CONTENT" { return CobolTypes.CONTENT_KEYWORD; }
    "DYNAMIC" { return CobolTypes.DYNAMIC_KEYWORD; }
    "END-ADD" { return CobolTypes.END_ADD_KEYWORD; }
    "FOOTING" { return CobolTypes.FOOTING_KEYWORD; }
    "INDEXED" { return CobolTypes.INDEXED_KEYWORD; }
    "INITIAL" { return CobolTypes.INITIAL_KEYWORD; }
    "INSPECT" { return CobolTypes.INSPECT_KEYWORD; }
    "INVALID" { return CobolTypes.INVALID_KEYWORD; }
    "LEADING" { return CobolTypes.LEADING_KEYWORD; }
    "LINKAGE" { return CobolTypes.LINKAGE_KEYWORD; }
    "MODULES" { return CobolTypes.MODULES_KEYWORD; }
    "NUMERIC" { return CobolTypes.NUMERIC_KEYWORD; }
    "OMITTED" { return CobolTypes.OMITTED_KEYWORD; }
    "PADDING" { return CobolTypes.PADDING_KEYWORD; }
    "PICTURE" { yybegin(IN_PICTURE); return CobolTypes.PICTURE_KEYWORD; }
    "POINTER" { return CobolTypes.POINTER_KEYWORD; }
    "PROCEED" { return CobolTypes.PROCEED_KEYWORD; }
    "PROCESS" { return CobolTypes.PROCESS_KEYWORD; }
    "PROGRAM" { return CobolTypes.PROGRAM_KEYWORD; }
    "RECORDS" { return CobolTypes.RECORDS_KEYWORD; }
    "RELEASE" { return CobolTypes.RELEASE_KEYWORD; }
    "REMOVAL" { return CobolTypes.REMOVAL_KEYWORD; }
    "RENAMES" { return CobolTypes.RENAMES_KEYWORD; }
    "REPLACE" { return CobolTypes.REPLACE_KEYWORD; }
    "RESERVE" { return CobolTypes.RESERVE_KEYWORD; }
    "REWRITE" { return CobolTypes.REWRITE_KEYWORD; }
    "ROUNDED" { return CobolTypes.ROUNDED_KEYWORD; }
    "SECTION" { return CobolTypes.SECTION_KEYWORD; }
    "SERVICE" { return CobolTypes.SERVICE_KEYWORD; }
    "THROUGH" { return CobolTypes.THROUGH_KEYWORD; }
    "ACCESS" { return CobolTypes.ACCESS_KEYWORD; }
    "ASSIGN" { return CobolTypes.ASSIGN_KEYWORD; }
    "AUTHOR" { return CobolTypes.AUTHOR_KEYWORD; }
    "BINARY" { return CobolTypes.BINARY_KEYWORD; }
    "BOTTOM" { return CobolTypes.BOTTOM_KEYWORD; }
    "CANCEL" { return CobolTypes.CANCEL_KEYWORD; }
    "COMMON" { return CobolTypes.COMMON_KEYWORD; }
    "COMP-1" { return CobolTypes.COMP_1_KEYWORD; }
    "COMP-2" { return CobolTypes.COMP_2_KEYWORD; }
    "COMP-3" { return CobolTypes.COMP_3_KEYWORD; }
    "COMP-4" { return CobolTypes.COMP_4_KEYWORD; }
    "DELETE" { return CobolTypes.DELETE_KEYWORD; }
    "DIVIDE" { return CobolTypes.DIVIDE_KEYWORD; }
    "EBCDIC" { return CobolTypes.EBCDIC_KEYWORD; }
    "END-IF" { return CobolTypes.END_IF_KEYWORD; }
    "ENDING" { return CobolTypes.ENDING_KEYWORD; }
    "EXTEND" { return CobolTypes.EXTEND_KEYWORD; }
    "FILLER" { return CobolTypes.FILLER_KEYWORD; }
    "GIVING" { return CobolTypes.GIVING_KEYWORD; }
    "GLOBAL" { return CobolTypes.GLOBAL_KEYWORD; }
    "INSERT" { return CobolTypes.INSERT_KEYWORD; }
    "LENGTH" { return CobolTypes.LENGTH_KEYWORD; }
    "LINAGE" { return CobolTypes.LINAGE_KEYWORD; }
    "MEMORY" { return CobolTypes.MEMORY_KEYWORD; }
    "NATIVE" { return CobolTypes.NATIVE_KEYWORD; }
    "NOLIST" { return CobolTypes.NOLIST_KEYWORD; }
    "OCCURS" { return CobolTypes.OCCURS_KEYWORD; }
    "QUOTES" { return CobolTypes.QUOTES_KEYWORD; }
    "RANDOM" { return CobolTypes.RANDOM_KEYWORD; }
    "RECORD" { return CobolTypes.RECORD_KEYWORD; }
    "RELOAD" { return CobolTypes.RELOAD_KEYWORD; }
    "RETURN" { return CobolTypes.RETURN_KEYWORD; }
    "REWIND" { return CobolTypes.REWIND_KEYWORD; }
    "SEARCH" { return CobolTypes.SEARCH_KEYWORD; }
    "SELECT" { return CobolTypes.SELECT_KEYWORD; }
    "SOURCE" { return CobolTypes.SOURCE_KEYWORD; }
    "SPACES" { return CobolTypes.SPACES_KEYWORD; }
    "STATUS" { return CobolTypes.STATUS_KEYWORD; }
    "STRING" { return CobolTypes.STRING_KEYWORD; }
    "VALUES" { return CobolTypes.VALUES_KEYWORD; }
    "ALTER" { return CobolTypes.ALTER_KEYWORD; }
    "APPLY" { return CobolTypes.APPLY_KEYWORD; }
    "AREAS" { return CobolTypes.AREAS_KEYWORD; }
    "BASIS" { return CobolTypes.BASIS_KEYWORD; }
    "BLANK" { return CobolTypes.BLANK_KEYWORD; }
    "BLOCK" { return CobolTypes.BLOCK_KEYWORD; }
    "CLASS" { return CobolTypes.CLASS_KEYWORD; }
    "COMMA" { return CobolTypes.COMMA_KEYWORD; }
    "COUNT" { return CobolTypes.COUNT_KEYWORD; }
    "EJECT" { return CobolTypes.EJECT_KEYWORD; }
    "ENTER" { return CobolTypes.ENTER_KEYWORD; }
    "ENTRY" { return CobolTypes.ENTRY_KEYWORD; }
    "ERROR" { return CobolTypes.ERROR_KEYWORD; }
    "EVERY" { return CobolTypes.EVERY_KEYWORD; }
    "FALSE" { return CobolTypes.FALSE_KEYWORD; }
    "FIRST" { return CobolTypes.FIRST_KEYWORD; }
    "INDEX" { return CobolTypes.INDEX_KEYWORD; }
    "KANJI" { return CobolTypes.KANJI_KEYWORD; }
    "LABEL" { return CobolTypes.LABEL_KEYWORD; }
    "LINES" { return CobolTypes.LINES_KEYWORD; }
    "MERGE" { return CobolTypes.MERGE_KEYWORD; }
    "NOMAP" { return CobolTypes.NOMAP_KEYWORD; }
    "NULLS" { return CobolTypes.NULLS_KEYWORD; }
    "ORDER" { return CobolTypes.ORDER_KEYWORD; }
    "QUOTE" { return CobolTypes.QUOTE_KEYWORD; }
    "READY" { return CobolTypes.READY_KEYWORD; }
    "RERUN" { return CobolTypes.RERUN_KEYWORD; }
    "RESET" { return CobolTypes.RESET_KEYWORD; }
    "RIGHT" { return CobolTypes.RIGHT_KEYWORD; }
    "SKIP1" { return CobolTypes.SKIP1_KEYWORD; }
    "SKIP2" { return CobolTypes.SKIP2_KEYWORD; }
    "SKIP3" { return CobolTypes.SKIP3_KEYWORD; }
    "START" { return CobolTypes.START_KEYWORD; }
    "TALLY" { return CobolTypes.TALLY_KEYWORD; }
    "TIMES" { return CobolTypes.TIMES_KEYWORD; }
    "TITLE" { return CobolTypes.TITLE_KEYWORD; }
    "TRACE" { return CobolTypes.TRACE_KEYWORD; }
    "USAGE" { return CobolTypes.USAGE_KEYWORD; }
    "WORDS" { return CobolTypes.WORDS_KEYWORD; }
    "AREA" { return CobolTypes.AREA_KEYWORD; }
    "COMP" { return CobolTypes.COMP_KEYWORD; }
    "COPY" { return CobolTypes.COPY_KEYWORD; }
    "CORR" { return CobolTypes.CORR_KEYWORD; }
    "DATA" { return CobolTypes.DATA_KEYWORD; }
    "DATE" { return CobolTypes.DATE_KEYWORD; }
    "DBCS" { return CobolTypes.DBCS_KEYWORD; }
    "DOWN" { return CobolTypes.DOWN_KEYWORD; }
    "EGCS" { return CobolTypes.EGCS_KEYWORD; }
    "EXIT" { return CobolTypes.EXIT_KEYWORD; }
    "FILE" { return CobolTypes.FILE_KEYWORD; }
    "JUST" { return CobolTypes.JUST_KEYWORD; }
    "LEFT" { return CobolTypes.LEFT_KEYWORD; }
    "LINE" { return CobolTypes.LINE_KEYWORD; }
    "LIST" { return CobolTypes.LIST_KEYWORD; }
    "LOCK" { return CobolTypes.LOCK_KEYWORD; }
    "MODE" { return CobolTypes.MODE_KEYWORD; }
    "PAGE" { return CobolTypes.PAGE_KEYWORD; }
    "REEL" { return CobolTypes.REEL_KEYWORD; }
    "SAME" { return CobolTypes.SAME_KEYWORD; }
    "SIGN" { return CobolTypes.SIGN_KEYWORD; }
    "SIZE" { return CobolTypes.SIZE_KEYWORD; }
    "SORT" { return CobolTypes.SORT_KEYWORD; }
    "SYNC" { return CobolTypes.SYNC_KEYWORD; }
    "TAPE" { return CobolTypes.TAPE_KEYWORD; }
    "THRU" { return CobolTypes.THRU_KEYWORD; }
    "TIME" { return CobolTypes.TIME_KEYWORD; }
    "TRUE" { return CobolTypes.TRUE_KEYWORD; }
    "UNIT" { return CobolTypes.UNIT_KEYWORD; }
    "UPON" { return CobolTypes.UPON_KEYWORD; }
    "ANY" { return CobolTypes.ANY_KEYWORD; }
    "ARE" { return CobolTypes.ARE_KEYWORD; }
    "CBL" { return CobolTypes.CBL_KEYWORD; }
    "DAY" { return CobolTypes.DAY_KEYWORD; }
    "EOP" { return CobolTypes.EOP_KEYWORD; }
    "FOR" { return CobolTypes.FOR_KEYWORD; }
    "I-O" { return CobolTypes.I_O_KEYWORD; }
    "KEY" { return CobolTypes.KEY_KEYWORD; }
    "MAP" { return CobolTypes.MAP_KEYWORD; }
    "OFF" { return CobolTypes.OFF_KEYWORD; }
    "PIC" { yybegin(IN_PICTURE);return CobolTypes.PIC_KEYWORD; }
    "PIC" { return CobolTypes.PIC_KEYWORD; }
    "SET" { return CobolTypes.SET_KEYWORD; }
    "TOP" { return CobolTypes.TOP_KEYWORD; }
    "USE" { return CobolTypes.USE_KEYWORD; }
    "**" { return CobolTypes.DOUBLE_ASTERISK_KEYWORD; }
    "66" { return CobolTypes.LEVEL_66_KEYWORD; }
    "88" { return CobolTypes.LEVEL_88_KEYWORD; }
    "FD" { return CobolTypes.FD_KEYWORD; }
    "GO" { return CobolTypes.GO_KEYWORD; }
    "ID" { return CobolTypes.ID_KEYWORD; }
    "IS" { return CobolTypes.IS_KEYWORD; }
    "NO" { return CobolTypes.NO_KEYWORD; }
    "ON" { return CobolTypes.ON_KEYWORD; }
    "SD" { return CobolTypes.SD_KEYWORD; }
    "UP" { return CobolTypes.UP_KEYWORD; }
    "*" { return CobolTypes.ASTERISK_KEYWORD; }
    "/" { return CobolTypes.SLASH_KEYWORD; }
    "F" { return CobolTypes.MODE_F_KEYWORD; }
    "S" { return CobolTypes.MODE_S_KEYWORD; }
    "U" { return CobolTypes.MODE_U_KEYWORD; }
    "V" { return CobolTypes.MODE_V_KEYWORD; }

    {level_number}                           { yybegin(IN_SECTION); System.out.println("translating in Section state") ;return CobolTypes.LEVEL_NUMBER; }


    {cobol_word}                           {  return CobolTypes.COBOL_WORD; }
    {integer}                           {  return CobolTypes.INTEGER; }
    {nonnumeric}                           {  return CobolTypes.NONNUMERIC; }
    {numeric}                           {return CobolTypes.NUMERIC; }
    {priority_number}                           {  return CobolTypes.PRIORITY_NUMBER; }
    {quoted_pseudo_text}                           {  return CobolTypes.QUOTED_PSEUDO_TEXT; }
    {zero}                           {  return CobolTypes.ZERO; }

}


//({CRLF}|{WHITE_SPACE})+                                     { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }
//<YYINITIAL> "<br/>"+                              { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }
//<YYINITIAL> {CRLF}({CRLF}|{WHITE_SPACE})+               { yybegin(YYINITIAL); return TokenType.WHITE_SPACE; }

