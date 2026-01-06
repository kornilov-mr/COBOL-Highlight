// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.parser;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static org.intellij.sdk.language.psi.CobolTypes.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class CobolParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType t, PsiBuilder b) {
    parseLight(t, b);
    return b.getTreeBuilt();
  }

  public void parseLight(IElementType t, PsiBuilder b) {
    boolean r;
    b = adapt_builder_(t, b, this, null);
    Marker m = enter_section_(b, 0, _COLLAPSE_, null);
    r = parse_root_(t, b);
    exit_section_(b, 0, m, t, r, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType t, PsiBuilder b) {
    return parse_root_(t, b, 0);
  }

  static boolean parse_root_(IElementType t, PsiBuilder b, int l) {
    return cobol_source_program(b, l + 1);
  }

  /* ********************************************************** */
  // abbreviated-combined-relation-conditions_1| abbreviated-combined-relation-conditions_2| abbreviated-combined-relation-conditions_3
  public static boolean abbreviated_combined_relation_conditions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATED_COMBINED_RELATION_CONDITIONS, "<abbreviated combined relation conditions>");
    r = abbreviated_combined_relation_conditions_1(b, l + 1);
    if (!r) r = abbreviated_combined_relation_conditions_2(b, l + 1);
    if (!r) r = abbreviated_combined_relation_conditions_3(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // relation-condition
  // abbreviation-rest
  public static boolean abbreviated_combined_relation_conditions_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions_1")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATED_COMBINED_RELATION_CONDITIONS_1, "<abbreviated combined relation conditions 1>");
    r = relation_condition(b, l + 1);
    r = r && abbreviation_rest(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // arithmetic-expression relational-operator
  // LPAREN_KEYWORD [ NOT_KEYWORD ] arithmetic-expression abbreviation-rest RPAREN_KEYWORD
  public static boolean abbreviated_combined_relation_conditions_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions_2")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATED_COMBINED_RELATION_CONDITIONS_2, "<abbreviated combined relation conditions 2>");
    r = arithmetic_expression(b, l + 1);
    r = r && relational_operator(b, l + 1);
    r = r && consumeToken(b, LPAREN_KEYWORD);
    r = r && abbreviated_combined_relation_conditions_2_3(b, l + 1);
    r = r && arithmetic_expression(b, l + 1);
    r = r && abbreviation_rest(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ NOT_KEYWORD ]
  private static boolean abbreviated_combined_relation_conditions_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions_2_3")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // arithmetic-expression LPAREN_KEYWORD [ NOT_KEYWORD ] relational-operator arithmetic-expression abbreviation-rest RPAREN_KEYWORD
  public static boolean abbreviated_combined_relation_conditions_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions_3")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATED_COMBINED_RELATION_CONDITIONS_3, "<abbreviated combined relation conditions 3>");
    r = arithmetic_expression(b, l + 1);
    r = r && consumeToken(b, LPAREN_KEYWORD);
    r = r && abbreviated_combined_relation_conditions_3_2(b, l + 1);
    r = r && relational_operator(b, l + 1);
    r = r && arithmetic_expression(b, l + 1);
    r = r && abbreviation_rest(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ NOT_KEYWORD ]
  private static boolean abbreviated_combined_relation_conditions_3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviated_combined_relation_conditions_3_2")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // arithmetic-expression | LPAREN_KEYWORD arithmetic-expression abbreviation-rest RPAREN_KEYWORD
  public static boolean abbreviation_leaf(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_leaf")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATION_LEAF, "<abbreviation leaf>");
    r = arithmetic_expression(b, l + 1);
    if (!r) r = abbreviation_leaf_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // LPAREN_KEYWORD arithmetic-expression abbreviation-rest RPAREN_KEYWORD
  private static boolean abbreviation_leaf_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_leaf_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && arithmetic_expression(b, l + 1);
    r = r && abbreviation_rest(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // { ( AND_KEYWORD | OR_KEYWORD ) [ NOT_KEYWORD ] [ relational-operator ] abbreviation-leaf }+
  public static boolean abbreviation_rest(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_rest")) return false;
    if (!nextTokenIs(b, "<abbreviation rest>", AND_KEYWORD, OR_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ABBREVIATION_REST, "<abbreviation rest>");
    r = abbreviation_rest_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!abbreviation_rest_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "abbreviation_rest", c)) break;
    }
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ( AND_KEYWORD | OR_KEYWORD ) [ NOT_KEYWORD ] [ relational-operator ] abbreviation-leaf
  private static boolean abbreviation_rest_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_rest_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = abbreviation_rest_0_0(b, l + 1);
    r = r && abbreviation_rest_0_1(b, l + 1);
    r = r && abbreviation_rest_0_2(b, l + 1);
    r = r && abbreviation_leaf(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // AND_KEYWORD | OR_KEYWORD
  private static boolean abbreviation_rest_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_rest_0_0")) return false;
    boolean r;
    r = consumeToken(b, AND_KEYWORD);
    if (!r) r = consumeToken(b, OR_KEYWORD);
    return r;
  }

  // [ NOT_KEYWORD ]
  private static boolean abbreviation_rest_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_rest_0_1")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  // [ relational-operator ]
  private static boolean abbreviation_rest_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "abbreviation_rest_0_2")) return false;
    relational_operator(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // accept-statement_1|accept-statement_2
  public static boolean accept_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement")) return false;
    if (!nextTokenIs(b, ACCEPT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = accept_statement_1(b, l + 1);
    if (!r) r = accept_statement_2(b, l + 1);
    exit_section_(b, m, ACCEPT_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // ACCEPT_KEYWORD identifier [ FROM_KEYWORD ( mnemonic-name | environment-name ) ]
  public static boolean accept_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_1")) return false;
    if (!nextTokenIs(b, ACCEPT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ACCEPT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && accept_statement_1_2(b, l + 1);
    exit_section_(b, m, ACCEPT_STATEMENT_1, r);
    return r;
  }

  // [ FROM_KEYWORD ( mnemonic-name | environment-name ) ]
  private static boolean accept_statement_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_1_2")) return false;
    accept_statement_1_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD ( mnemonic-name | environment-name )
  private static boolean accept_statement_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && accept_statement_1_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // mnemonic-name | environment-name
  private static boolean accept_statement_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_1_2_0_1")) return false;
    boolean r;
    r = mnemonic_name(b, l + 1);
    if (!r) r = environment_name(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // ACCEPT_KEYWORD identifier FROM_KEYWORD ( DATE_KEYWORD | DAY_KEYWORD | DAY_OF_WEEK_KEYWORD | TIME_KEYWORD )
  public static boolean accept_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_2")) return false;
    if (!nextTokenIs(b, ACCEPT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ACCEPT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && accept_statement_2_3(b, l + 1);
    exit_section_(b, m, ACCEPT_STATEMENT_2, r);
    return r;
  }

  // DATE_KEYWORD | DAY_KEYWORD | DAY_OF_WEEK_KEYWORD | TIME_KEYWORD
  private static boolean accept_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "accept_statement_2_3")) return false;
    boolean r;
    r = consumeToken(b, DATE_KEYWORD);
    if (!r) r = consumeToken(b, DAY_KEYWORD);
    if (!r) r = consumeToken(b, DAY_OF_WEEK_KEYWORD);
    if (!r) r = consumeToken(b, TIME_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // add-statement_1| add-statement_2 | add-statement_3
  public static boolean add_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement")) return false;
    if (!nextTokenIs(b, ADD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_1(b, l + 1);
    if (!r) r = add_statement_2(b, l + 1);
    if (!r) r = add_statement_3(b, l + 1);
    exit_section_(b, m, ADD_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // ADD_KEYWORD { ( identifier | literal ) }+ TO_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_ADD_KEYWORD ]
  public static boolean add_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1")) return false;
    if (!nextTokenIs(b, ADD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ADD_KEYWORD);
    r = r && add_statement_1_1(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && add_statement_1_3(b, l + 1);
    r = r && add_statement_1_4(b, l + 1);
    r = r && add_statement_1_5(b, l + 1);
    r = r && add_statement_1_6(b, l + 1);
    exit_section_(b, m, ADD_STATEMENT_1, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean add_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!add_statement_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "add_statement_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean add_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean add_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_1_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!add_statement_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "add_statement_1_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean add_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && add_statement_1_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean add_statement_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_3_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_4")) return false;
    add_statement_1_4_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_1_4_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_1_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_4_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_5")) return false;
    add_statement_1_5_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && add_statement_1_5_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_1_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_5_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_ADD_KEYWORD ]
  private static boolean add_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_1_6")) return false;
    consumeToken(b, END_ADD_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ADD_KEYWORD { ( identifier | literal ) }+ [ TO_KEYWORD ] ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_ADD_KEYWORD ]
  public static boolean add_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2")) return false;
    if (!nextTokenIs(b, ADD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ADD_KEYWORD);
    r = r && add_statement_2_1(b, l + 1);
    r = r && add_statement_2_2(b, l + 1);
    r = r && add_statement_2_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && add_statement_2_5(b, l + 1);
    r = r && add_statement_2_6(b, l + 1);
    r = r && add_statement_2_7(b, l + 1);
    r = r && add_statement_2_8(b, l + 1);
    exit_section_(b, m, ADD_STATEMENT_2, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean add_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_2_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!add_statement_2_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "add_statement_2_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean add_statement_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean add_statement_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_2")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // identifier | literal
  private static boolean add_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean add_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_2_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!add_statement_2_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "add_statement_2_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean add_statement_2_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && add_statement_2_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean add_statement_2_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_5_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_6")) return false;
    add_statement_2_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_2_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_2_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_7")) return false;
    add_statement_2_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_2_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && add_statement_2_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_2_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_ADD_KEYWORD ]
  private static boolean add_statement_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_2_8")) return false;
    consumeToken(b, END_ADD_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ADD_KEYWORD ( CORRESPONDING_KEYWORD | CORR_KEYWORD ) identifier TO_KEYWORD identifier
  // [ ROUNDED_KEYWORD ] [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_ADD_KEYWORD ]
  public static boolean add_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3")) return false;
    if (!nextTokenIs(b, ADD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ADD_KEYWORD);
    r = r && add_statement_3_1(b, l + 1);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && add_statement_3_5(b, l + 1);
    r = r && add_statement_3_6(b, l + 1);
    r = r && add_statement_3_7(b, l + 1);
    r = r && add_statement_3_8(b, l + 1);
    exit_section_(b, m, ADD_STATEMENT_3, r);
    return r;
  }

  // CORRESPONDING_KEYWORD | CORR_KEYWORD
  private static boolean add_statement_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_1")) return false;
    boolean r;
    r = consumeToken(b, CORRESPONDING_KEYWORD);
    if (!r) r = consumeToken(b, CORR_KEYWORD);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean add_statement_3_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_5")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_3_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_6")) return false;
    add_statement_3_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_3_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = add_statement_3_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_3_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean add_statement_3_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_7")) return false;
    add_statement_3_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean add_statement_3_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && add_statement_3_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean add_statement_3_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_ADD_KEYWORD ]
  private static boolean add_statement_3_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "add_statement_3_8")) return false;
    consumeToken(b, END_ADD_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ALPHABET_KEYWORD alphabet-name [ IS_KEYWORD ] ( STANDARD_1_KEYWORD | STANDARD_2_KEYWORD | NATIVE_KEYWORD | EBCDIC_KEYWORD | { literal [ ( ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+ ) ] }+ )
  public static boolean alphabet_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause")) return false;
    if (!nextTokenIs(b, ALPHABET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALPHABET_KEYWORD);
    r = r && alphabet_name(b, l + 1);
    r = r && alphabet_clause_2(b, l + 1);
    r = r && alphabet_clause_3(b, l + 1);
    exit_section_(b, m, ALPHABET_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean alphabet_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // STANDARD_1_KEYWORD | STANDARD_2_KEYWORD | NATIVE_KEYWORD | EBCDIC_KEYWORD | { literal [ ( ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+ ) ] }+
  private static boolean alphabet_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, STANDARD_1_KEYWORD);
    if (!r) r = consumeToken(b, STANDARD_2_KEYWORD);
    if (!r) r = consumeToken(b, NATIVE_KEYWORD);
    if (!r) r = consumeToken(b, EBCDIC_KEYWORD);
    if (!r) r = alphabet_clause_3_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { literal [ ( ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+ ) ] }+
  private static boolean alphabet_clause_3_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alphabet_clause_3_4_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!alphabet_clause_3_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "alphabet_clause_3_4", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // literal [ ( ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+ ) ]
  private static boolean alphabet_clause_3_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = literal(b, l + 1);
    r = r && alphabet_clause_3_4_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+ ) ]
  private static boolean alphabet_clause_3_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1")) return false;
    alphabet_clause_3_4_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) literal | { ALSO_KEYWORD literal }+
  private static boolean alphabet_clause_3_4_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alphabet_clause_3_4_0_1_0_0(b, l + 1);
    if (!r) r = alphabet_clause_3_4_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) literal
  private static boolean alphabet_clause_3_4_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alphabet_clause_3_4_0_1_0_0_0(b, l + 1);
    r = r && literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean alphabet_clause_3_4_0_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1_0_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // { ALSO_KEYWORD literal }+
  private static boolean alphabet_clause_3_4_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alphabet_clause_3_4_0_1_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!alphabet_clause_3_4_0_1_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "alphabet_clause_3_4_0_1_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ALSO_KEYWORD literal
  private static boolean alphabet_clause_3_4_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_clause_3_4_0_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALSO_KEYWORD);
    r = r && literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean alphabet_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alphabet_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, ALPHABET_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // ALTER_KEYWORD
  // { procedure-name TO_KEYWORD [ PROCEED_KEYWORD TO_KEYWORD ] procedure-name }+
  public static boolean alter_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alter_statement")) return false;
    if (!nextTokenIs(b, ALTER_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALTER_KEYWORD);
    r = r && alter_statement_1(b, l + 1);
    exit_section_(b, m, ALTER_STATEMENT, r);
    return r;
  }

  // { procedure-name TO_KEYWORD [ PROCEED_KEYWORD TO_KEYWORD ] procedure-name }+
  private static boolean alter_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alter_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alter_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!alter_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "alter_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name TO_KEYWORD [ PROCEED_KEYWORD TO_KEYWORD ] procedure-name
  private static boolean alter_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alter_statement_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && alter_statement_1_0_2(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ PROCEED_KEYWORD TO_KEYWORD ]
  private static boolean alter_statement_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alter_statement_1_0_2")) return false;
    parseTokens(b, 0, PROCEED_KEYWORD, TO_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // paragraph-name DOT GO_KEYWORD [ TO_KEYWORD ] DOT
  public static boolean altered_goto(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "altered_goto")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = paragraph_name(b, l + 1);
    r = r && consumeTokens(b, 0, DOT, GO_KEYWORD);
    r = r && altered_goto_3(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, ALTERED_GOTO, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean altered_goto_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "altered_goto_3")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ALTERNATE_KEYWORD [ RECORD_KEYWORD ] [ KEY_KEYWORD ] [ IS_KEYWORD ] qualified-data-name
  // [ password-clause ] [ [ WITH_KEYWORD ] DUPLICATES_KEYWORD ]
  public static boolean alternate_record_key_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause")) return false;
    if (!nextTokenIs(b, ALTERNATE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALTERNATE_KEYWORD);
    r = r && alternate_record_key_clause_1(b, l + 1);
    r = r && alternate_record_key_clause_2(b, l + 1);
    r = r && alternate_record_key_clause_3(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    r = r && alternate_record_key_clause_5(b, l + 1);
    r = r && alternate_record_key_clause_6(b, l + 1);
    exit_section_(b, m, ALTERNATE_RECORD_KEY_CLAUSE, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean alternate_record_key_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_1")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ KEY_KEYWORD ]
  private static boolean alternate_record_key_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean alternate_record_key_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_3")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ password-clause ]
  private static boolean alternate_record_key_clause_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_5")) return false;
    password_clause(b, l + 1);
    return true;
  }

  // [ [ WITH_KEYWORD ] DUPLICATES_KEYWORD ]
  private static boolean alternate_record_key_clause_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_6")) return false;
    alternate_record_key_clause_6_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] DUPLICATES_KEYWORD
  private static boolean alternate_record_key_clause_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alternate_record_key_clause_6_0_0(b, l + 1);
    r = r && consumeToken(b, DUPLICATES_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean alternate_record_key_clause_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "alternate_record_key_clause_6_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // times-div { ( PLUS_KEYWORD | MINUS_KEYWORD ) times-div }*
  public static boolean arithmetic_expression(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "arithmetic_expression")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ARITHMETIC_EXPRESSION, "<arithmetic expression>");
    r = times_div(b, l + 1);
    r = r && arithmetic_expression_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { ( PLUS_KEYWORD | MINUS_KEYWORD ) times-div }*
  private static boolean arithmetic_expression_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "arithmetic_expression_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!arithmetic_expression_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "arithmetic_expression_1", c)) break;
    }
    return true;
  }

  // ( PLUS_KEYWORD | MINUS_KEYWORD ) times-div
  private static boolean arithmetic_expression_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "arithmetic_expression_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = arithmetic_expression_1_0_0(b, l + 1);
    r = r && times_div(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // PLUS_KEYWORD | MINUS_KEYWORD
  private static boolean arithmetic_expression_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "arithmetic_expression_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, PLUS_KEYWORD);
    if (!r) r = consumeToken(b, MINUS_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // ASSIGN_KEYWORD [ TO_KEYWORD ] { ( assignment-name | literal ) }+
  public static boolean assign_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "assign_clause")) return false;
    if (!nextTokenIs(b, ASSIGN_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ASSIGN_KEYWORD);
    r = r && assign_clause_1(b, l + 1);
    r = r && assign_clause_2(b, l + 1);
    exit_section_(b, m, ASSIGN_CLAUSE, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean assign_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "assign_clause_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // { ( assignment-name | literal ) }+
  private static boolean assign_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "assign_clause_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = assign_clause_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!assign_clause_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "assign_clause_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // assignment-name | literal
  private static boolean assign_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "assign_clause_2_0")) return false;
    boolean r;
    r = assignment_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // SYSTEM_NAME
  public static boolean assignment_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "assignment_name")) return false;
    if (!nextTokenIs(b, SYSTEM_NAME)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYSTEM_NAME);
    exit_section_(b, m, ASSIGNMENT_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // identifier | literal | LPAREN_KEYWORD arithmetic-expression RPAREN_KEYWORD
  public static boolean basis(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, BASIS, "<basis>");
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = basis_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // LPAREN_KEYWORD arithmetic-expression RPAREN_KEYWORD
  private static boolean basis_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && arithmetic_expression(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // program-name
  public static boolean basis_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = program_name(b, l + 1);
    exit_section_(b, m, BASIS_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // [ SEQUENCE-NUMBER ] BASIS_KEYWORD ( basis-name | literal )
  public static boolean basis_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis_statement")) return false;
    if (!nextTokenIs(b, "<basis statement>", BASIS_KEYWORD, SEQUENCE_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, BASIS_STATEMENT, "<basis statement>");
    r = basis_statement_0(b, l + 1);
    r = r && consumeToken(b, BASIS_KEYWORD);
    r = r && basis_statement_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ SEQUENCE-NUMBER ]
  private static boolean basis_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis_statement_0")) return false;
    consumeToken(b, SEQUENCE_NUMBER);
    return true;
  }

  // basis-name | literal
  private static boolean basis_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "basis_statement_2")) return false;
    boolean r;
    r = basis_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // ( BEFORE_KEYWORD | AFTER_KEYWORD ) [ INITIAL_KEYWORD ] ( identifier | literal )
  public static boolean before_after_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "before_after_phrase")) return false;
    if (!nextTokenIs(b, "<before after phrase>", AFTER_KEYWORD, BEFORE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, BEFORE_AFTER_PHRASE, "<before after phrase>");
    r = before_after_phrase_0(b, l + 1);
    r = r && before_after_phrase_1(b, l + 1);
    r = r && before_after_phrase_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // BEFORE_KEYWORD | AFTER_KEYWORD
  private static boolean before_after_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "before_after_phrase_0")) return false;
    boolean r;
    r = consumeToken(b, BEFORE_KEYWORD);
    if (!r) r = consumeToken(b, AFTER_KEYWORD);
    return r;
  }

  // [ INITIAL_KEYWORD ]
  private static boolean before_after_phrase_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "before_after_phrase_1")) return false;
    consumeToken(b, INITIAL_KEYWORD);
    return true;
  }

  // identifier | literal
  private static boolean before_after_phrase_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "before_after_phrase_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // BLANK_KEYWORD [ WHEN_KEYWORD ] ( ZERO_KEYWORD | ZEROS_KEYWORD | ZEROES_KEYWORD )
  public static boolean blank_when_zero_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "blank_when_zero_clause")) return false;
    if (!nextTokenIs(b, BLANK_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, BLANK_KEYWORD);
    r = r && blank_when_zero_clause_1(b, l + 1);
    r = r && blank_when_zero_clause_2(b, l + 1);
    exit_section_(b, m, BLANK_WHEN_ZERO_CLAUSE, r);
    return r;
  }

  // [ WHEN_KEYWORD ]
  private static boolean blank_when_zero_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "blank_when_zero_clause_1")) return false;
    consumeToken(b, WHEN_KEYWORD);
    return true;
  }

  // ZERO_KEYWORD | ZEROS_KEYWORD | ZEROES_KEYWORD
  private static boolean blank_when_zero_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "blank_when_zero_clause_2")) return false;
    boolean r;
    r = consumeToken(b, ZERO_KEYWORD);
    if (!r) r = consumeToken(b, ZEROS_KEYWORD);
    if (!r) r = consumeToken(b, ZEROES_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // BLOCK_KEYWORD [ CONTAINS_KEYWORD ] [ ( integer | zero ) TO_KEYWORD ] ( integer | zero ) [ ( CHARACTERS_KEYWORD | RECORDS_KEYWORD ) ]
  public static boolean block_contains_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause")) return false;
    if (!nextTokenIs(b, BLOCK_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, BLOCK_KEYWORD);
    r = r && block_contains_clause_1(b, l + 1);
    r = r && block_contains_clause_2(b, l + 1);
    r = r && block_contains_clause_3(b, l + 1);
    r = r && block_contains_clause_4(b, l + 1);
    exit_section_(b, m, BLOCK_CONTAINS_CLAUSE, r);
    return r;
  }

  // [ CONTAINS_KEYWORD ]
  private static boolean block_contains_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_1")) return false;
    consumeToken(b, CONTAINS_KEYWORD);
    return true;
  }

  // [ ( integer | zero ) TO_KEYWORD ]
  private static boolean block_contains_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_2")) return false;
    block_contains_clause_2_0(b, l + 1);
    return true;
  }

  // ( integer | zero ) TO_KEYWORD
  private static boolean block_contains_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = block_contains_clause_2_0_0(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // integer | zero
  private static boolean block_contains_clause_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // integer | zero
  private static boolean block_contains_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_3")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // [ ( CHARACTERS_KEYWORD | RECORDS_KEYWORD ) ]
  private static boolean block_contains_clause_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_4")) return false;
    block_contains_clause_4_0(b, l + 1);
    return true;
  }

  // CHARACTERS_KEYWORD | RECORDS_KEYWORD
  private static boolean block_contains_clause_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "block_contains_clause_4_0")) return false;
    boolean r;
    r = consumeToken(b, CHARACTERS_KEYWORD);
    if (!r) r = consumeToken(b, RECORDS_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // call-statement_1|call-statement_2
  public static boolean call_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement")) return false;
    if (!nextTokenIs(b, CALL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1(b, l + 1);
    if (!r) r = call_statement_2(b, l + 1);
    exit_section_(b, m, CALL_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // CALL_KEYWORD ( identifier | literal )
  // [ USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+ ]
  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ] [ END_CALL_KEYWORD ]
  public static boolean call_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1")) return false;
    if (!nextTokenIs(b, CALL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CALL_KEYWORD);
    r = r && call_statement_1_1(b, l + 1);
    r = r && call_statement_1_2(b, l + 1);
    r = r && call_statement_1_3(b, l + 1);
    r = r && call_statement_1_4(b, l + 1);
    exit_section_(b, m, CALL_STATEMENT_1, r);
    return r;
  }

  // identifier | literal
  private static boolean call_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+ ]
  private static boolean call_statement_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2")) return false;
    call_statement_1_2_0(b, l + 1);
    return true;
  }

  // USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+
  private static boolean call_statement_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && call_statement_1_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+
  private static boolean call_statement_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_1_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_1_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_1_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_0(b, l + 1);
    if (!r) r = call_statement_1_2_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+
  private static boolean call_statement_1_2_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_0_0(b, l + 1);
    r = r && call_statement_1_2_0_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ]
  private static boolean call_statement_1_2_0_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_0")) return false;
    call_statement_1_2_0_1_0_0_0_0(b, l + 1);
    return true;
  }

  // [ BY_KEYWORD ] REFERENCE_KEYWORD
  private static boolean call_statement_1_2_0_1_0_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_0_0_0_0(b, l + 1);
    r = r && consumeToken(b, REFERENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean call_statement_1_2_0_1_0_0_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_0_0_0")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+
  private static boolean call_statement_1_2_0_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_1_2_0_1_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_1_2_0_1_0_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name
  private static boolean call_statement_1_2_0_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    if (!r) r = call_statement_1_2_0_1_0_0_1_0_1(b, l + 1);
    if (!r) r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean call_statement_1_2_0_1_0_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_1_2_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_1_0(b, l + 1);
    r = r && consumeToken(b, CONTENT_KEYWORD);
    r = r && call_statement_1_2_0_1_0_1_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean call_statement_1_2_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_0")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_1_2_0_1_0_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_1_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_1_2_0_1_0_1_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_1_2_0_1_0_1_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal
  private static boolean call_statement_1_2_0_1_0_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_1_2_0_0(b, l + 1);
    if (!r) r = call_statement_1_2_0_1_0_1_2_0_1(b, l + 1);
    if (!r) r = literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ] identifier
  private static boolean call_statement_1_2_0_1_0_1_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_2_0_1_0_1_2_0_0_0(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ]
  private static boolean call_statement_1_2_0_1_0_1_2_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_2_0_0_0")) return false;
    parseTokens(b, 0, LENGTH_KEYWORD, OF_KEYWORD);
    return true;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean call_statement_1_2_0_1_0_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_2_0_1_0_1_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  private static boolean call_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_3")) return false;
    call_statement_1_3_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list
  private static boolean call_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_1_3_0_0(b, l + 1);
    r = r && consumeToken(b, OVERFLOW_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean call_statement_1_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_3_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_CALL_KEYWORD ]
  private static boolean call_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_1_4")) return false;
    consumeToken(b, END_CALL_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // CALL_KEYWORD ( identifier | literal )
  // [ USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+ ]
  // [ [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list ] [ END_CALL_KEYWORD ]
  public static boolean call_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2")) return false;
    if (!nextTokenIs(b, CALL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CALL_KEYWORD);
    r = r && call_statement_2_1(b, l + 1);
    r = r && call_statement_2_2(b, l + 1);
    r = r && call_statement_2_3(b, l + 1);
    r = r && call_statement_2_4(b, l + 1);
    r = r && call_statement_2_5(b, l + 1);
    exit_section_(b, m, CALL_STATEMENT_2, r);
    return r;
  }

  // identifier | literal
  private static boolean call_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+ ]
  private static boolean call_statement_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2")) return false;
    call_statement_2_2_0(b, l + 1);
    return true;
  }

  // USING_KEYWORD { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+
  private static boolean call_statement_2_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && call_statement_2_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+ ) }+
  private static boolean call_statement_2_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_2_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_2_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+ | [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_2_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_0(b, l + 1);
    if (!r) r = call_statement_2_2_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ] { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+
  private static boolean call_statement_2_2_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_0_0(b, l + 1);
    r = r && call_statement_2_2_0_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ BY_KEYWORD ] REFERENCE_KEYWORD ]
  private static boolean call_statement_2_2_0_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_0")) return false;
    call_statement_2_2_0_1_0_0_0_0(b, l + 1);
    return true;
  }

  // [ BY_KEYWORD ] REFERENCE_KEYWORD
  private static boolean call_statement_2_2_0_1_0_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_0_0_0_0(b, l + 1);
    r = r && consumeToken(b, REFERENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean call_statement_2_2_0_1_0_0_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_0_0_0")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name ) }+
  private static boolean call_statement_2_2_0_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_2_2_0_1_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_2_2_0_1_0_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | file-name
  private static boolean call_statement_2_2_0_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    if (!r) r = call_statement_2_2_0_1_0_0_1_0_1(b, l + 1);
    if (!r) r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean call_statement_2_2_0_1_0_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ] CONTENT_KEYWORD { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_2_2_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_1_0(b, l + 1);
    r = r && consumeToken(b, CONTENT_KEYWORD);
    r = r && call_statement_2_2_0_1_0_1_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean call_statement_2_2_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_0")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { ( [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal ) }+
  private static boolean call_statement_2_2_0_1_0_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_1_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!call_statement_2_2_0_1_0_1_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "call_statement_2_2_0_1_0_1_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ] identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | literal
  private static boolean call_statement_2_2_0_1_0_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_1_2_0_0(b, l + 1);
    if (!r) r = call_statement_2_2_0_1_0_1_2_0_1(b, l + 1);
    if (!r) r = literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ] identifier
  private static boolean call_statement_2_2_0_1_0_1_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_2_0_1_0_1_2_0_0_0(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LENGTH_KEYWORD OF_KEYWORD ]
  private static boolean call_statement_2_2_0_1_0_1_2_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_2_0_0_0")) return false;
    parseTokens(b, 0, LENGTH_KEYWORD, OF_KEYWORD);
    return true;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean call_statement_2_2_0_1_0_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_2_0_1_0_1_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list ]
  private static boolean call_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_3")) return false;
    call_statement_2_3_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list
  private static boolean call_statement_2_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = call_statement_2_3_0_0(b, l + 1);
    r = r && consumeToken(b, EXCEPTION_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean call_statement_2_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_3_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list ]
  private static boolean call_statement_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_4")) return false;
    call_statement_2_4_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] EXCEPTION_KEYWORD statement-list
  private static boolean call_statement_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && call_statement_2_4_0_1(b, l + 1);
    r = r && consumeToken(b, EXCEPTION_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean call_statement_2_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_4_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_CALL_KEYWORD ]
  private static boolean call_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "call_statement_2_5")) return false;
    consumeToken(b, END_CALL_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // CANCEL_KEYWORD { ( identifier | literal ) }+
  public static boolean cancel_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cancel_statement")) return false;
    if (!nextTokenIs(b, CANCEL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CANCEL_KEYWORD);
    r = r && cancel_statement_1(b, l + 1);
    exit_section_(b, m, CANCEL_STATEMENT, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean cancel_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cancel_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cancel_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!cancel_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "cancel_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean cancel_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cancel_statement_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // ( CBL_KEYWORD | PROCESS_KEYWORD ) [ OPTION_LIST ]
  public static boolean cbl_process_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cbl_process_statement")) return false;
    if (!nextTokenIs(b, "<cbl process statement>", CBL_KEYWORD, PROCESS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CBL_PROCESS_STATEMENT, "<cbl process statement>");
    r = cbl_process_statement_0(b, l + 1);
    r = r && cbl_process_statement_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // CBL_KEYWORD | PROCESS_KEYWORD
  private static boolean cbl_process_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cbl_process_statement_0")) return false;
    boolean r;
    r = consumeToken(b, CBL_KEYWORD);
    if (!r) r = consumeToken(b, PROCESS_KEYWORD);
    return r;
  }

  // [ OPTION_LIST ]
  private static boolean cbl_process_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cbl_process_statement_1")) return false;
    consumeToken(b, OPTION_LIST);
    return true;
  }

  /* ********************************************************** */
  // CLASS_KEYWORD class-name [ IS_KEYWORD ] { literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ] }+
  public static boolean class_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause")) return false;
    if (!nextTokenIs(b, CLASS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CLASS_KEYWORD);
    r = r && class_name(b, l + 1);
    r = r && class_clause_2(b, l + 1);
    r = r && class_clause_3(b, l + 1);
    exit_section_(b, m, CLASS_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean class_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // { literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ] }+
  private static boolean class_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = class_clause_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!class_clause_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "class_clause_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ]
  private static boolean class_clause_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = literal(b, l + 1);
    r = r && class_clause_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ]
  private static boolean class_clause_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_3_0_1")) return false;
    class_clause_3_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) literal
  private static boolean class_clause_3_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_3_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = class_clause_3_0_1_0_0(b, l + 1);
    r = r && literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean class_clause_3_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_clause_3_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // identifier [ IS_KEYWORD ] [ NOT_KEYWORD ] ( NUMERIC_KEYWORD | ALPHABETIC_KEYWORD | ALPHABETIC_LOWER_KEYWORD | ALPHABETIC_UPPER_KEYWORD | class-name | DBCS_KEYWORD | KANJI_KEYWORD )
  public static boolean class_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CLASS_CONDITION, "<class condition>");
    r = identifier(b, l + 1);
    r = r && class_condition_1(b, l + 1);
    r = r && class_condition_2(b, l + 1);
    r = r && class_condition_3(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean class_condition_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_condition_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD ]
  private static boolean class_condition_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_condition_2")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  // NUMERIC_KEYWORD | ALPHABETIC_KEYWORD | ALPHABETIC_LOWER_KEYWORD | ALPHABETIC_UPPER_KEYWORD | class-name | DBCS_KEYWORD | KANJI_KEYWORD
  private static boolean class_condition_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_condition_3")) return false;
    boolean r;
    r = consumeToken(b, NUMERIC_KEYWORD);
    if (!r) r = consumeToken(b, ALPHABETIC_KEYWORD);
    if (!r) r = consumeToken(b, ALPHABETIC_LOWER_KEYWORD);
    if (!r) r = consumeToken(b, ALPHABETIC_UPPER_KEYWORD);
    if (!r) r = class_name(b, l + 1);
    if (!r) r = consumeToken(b, DBCS_KEYWORD);
    if (!r) r = consumeToken(b, KANJI_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean class_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "class_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, CLASS_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // close-statement_1| close-statement_2
  public static boolean close_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement")) return false;
    if (!nextTokenIs(b, CLOSE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1(b, l + 1);
    if (!r) r = close_statement_2(b, l + 1);
    exit_section_(b, m, CLOSE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // CLOSE_KEYWORD
  // { file-name [ ( ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] | [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD ) ) ] }+
  public static boolean close_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1")) return false;
    if (!nextTokenIs(b, CLOSE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CLOSE_KEYWORD);
    r = r && close_statement_1_1(b, l + 1);
    exit_section_(b, m, CLOSE_STATEMENT_1, r);
    return r;
  }

  // { file-name [ ( ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] | [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD ) ) ] }+
  private static boolean close_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!close_statement_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "close_statement_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // file-name [ ( ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] | [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD ) ) ]
  private static boolean close_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    r = r && close_statement_1_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] | [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD ) ) ]
  private static boolean close_statement_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1")) return false;
    close_statement_1_1_0_1_0(b, l + 1);
    return true;
  }

  // ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] | [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD )
  private static boolean close_statement_1_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_0(b, l + 1);
    if (!r) r = close_statement_1_1_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( REEL_KEYWORD | UNIT_KEYWORD ) [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ]
  private static boolean close_statement_1_1_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_0_0(b, l + 1);
    r = r && close_statement_1_1_0_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // REEL_KEYWORD | UNIT_KEYWORD
  private static boolean close_statement_1_1_0_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_0")) return false;
    boolean r;
    r = consumeToken(b, REEL_KEYWORD);
    if (!r) r = consumeToken(b, UNIT_KEYWORD);
    return r;
  }

  // [ ( [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ]
  private static boolean close_statement_1_1_0_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1")) return false;
    close_statement_1_1_0_1_0_0_1_0(b, l + 1);
    return true;
  }

  // [ FOR_KEYWORD ] REMOVAL_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD
  private static boolean close_statement_1_1_0_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_0_1_0_0(b, l + 1);
    if (!r) r = close_statement_1_1_0_1_0_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ FOR_KEYWORD ] REMOVAL_KEYWORD
  private static boolean close_statement_1_1_0_1_0_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_0_1_0_0_0(b, l + 1);
    r = r && consumeToken(b, REMOVAL_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ FOR_KEYWORD ]
  private static boolean close_statement_1_1_0_1_0_0_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1_0_0_0")) return false;
    consumeToken(b, FOR_KEYWORD);
    return true;
  }

  // [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD
  private static boolean close_statement_1_1_0_1_0_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_0_1_0_1_0(b, l + 1);
    r = r && consumeTokens(b, 0, NO_KEYWORD, REWIND_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean close_statement_1_1_0_1_0_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_0_1_0_1_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // [ WITH_KEYWORD ] ( NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD )
  private static boolean close_statement_1_1_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_1_1_0_1_0_1_0(b, l + 1);
    r = r && close_statement_1_1_0_1_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean close_statement_1_1_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_1_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // NO_KEYWORD REWIND_KEYWORD | LOCK_KEYWORD
  private static boolean close_statement_1_1_0_1_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_1_1_0_1_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = parseTokens(b, 0, NO_KEYWORD, REWIND_KEYWORD);
    if (!r) r = consumeToken(b, LOCK_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // CLOSE_KEYWORD { file-name [ [ WITH_KEYWORD ] LOCK_KEYWORD ] }+
  public static boolean close_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2")) return false;
    if (!nextTokenIs(b, CLOSE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CLOSE_KEYWORD);
    r = r && close_statement_2_1(b, l + 1);
    exit_section_(b, m, CLOSE_STATEMENT_2, r);
    return r;
  }

  // { file-name [ [ WITH_KEYWORD ] LOCK_KEYWORD ] }+
  private static boolean close_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_2_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!close_statement_2_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "close_statement_2_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // file-name [ [ WITH_KEYWORD ] LOCK_KEYWORD ]
  private static boolean close_statement_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    r = r && close_statement_2_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ WITH_KEYWORD ] LOCK_KEYWORD ]
  private static boolean close_statement_2_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2_1_0_1")) return false;
    close_statement_2_1_0_1_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] LOCK_KEYWORD
  private static boolean close_statement_2_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = close_statement_2_1_0_1_0_0(b, l + 1);
    r = r && consumeToken(b, LOCK_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean close_statement_2_1_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "close_statement_2_1_0_1_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ( IDENTIFICATION_KEYWORD | ID_KEYWORD ) DIVISION_KEYWORD DOT program-id-cobol-source-program
  // [ identification-division-content ]
  // [ ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content ]
  // [ DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content ]
  // [ procedure-division ]
  // [ { nested-cobol-source-program }* END_KEYWORD PROGRAM_KEYWORD program-name DOT ]
  static boolean cobol_source_program(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program")) return false;
    if (!nextTokenIs(b, "", IDENTIFICATION_KEYWORD, ID_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cobol_source_program_0(b, l + 1);
    r = r && consumeTokens(b, 0, DIVISION_KEYWORD, DOT);
    r = r && program_id_cobol_source_program(b, l + 1);
    r = r && cobol_source_program_4(b, l + 1);
    r = r && cobol_source_program_5(b, l + 1);
    r = r && cobol_source_program_6(b, l + 1);
    r = r && cobol_source_program_7(b, l + 1);
    r = r && cobol_source_program_8(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IDENTIFICATION_KEYWORD | ID_KEYWORD
  private static boolean cobol_source_program_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_0")) return false;
    boolean r;
    r = consumeToken(b, IDENTIFICATION_KEYWORD);
    if (!r) r = consumeToken(b, ID_KEYWORD);
    return r;
  }

  // [ identification-division-content ]
  private static boolean cobol_source_program_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_4")) return false;
    identification_division_content(b, l + 1);
    return true;
  }

  // [ ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content ]
  private static boolean cobol_source_program_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_5")) return false;
    cobol_source_program_5_0(b, l + 1);
    return true;
  }

  // ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content
  private static boolean cobol_source_program_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ENVIRONMENT_KEYWORD, DIVISION_KEYWORD, DOT);
    r = r && environment_division_content(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content ]
  private static boolean cobol_source_program_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_6")) return false;
    cobol_source_program_6_0(b, l + 1);
    return true;
  }

  // DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content
  private static boolean cobol_source_program_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, DATA_KEYWORD, DIVISION_KEYWORD, DOT);
    r = r && data_division_content(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ procedure-division ]
  private static boolean cobol_source_program_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_7")) return false;
    procedure_division(b, l + 1);
    return true;
  }

  // [ { nested-cobol-source-program }* END_KEYWORD PROGRAM_KEYWORD program-name DOT ]
  private static boolean cobol_source_program_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_8")) return false;
    cobol_source_program_8_0(b, l + 1);
    return true;
  }

  // { nested-cobol-source-program }* END_KEYWORD PROGRAM_KEYWORD program-name DOT
  private static boolean cobol_source_program_8_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_8_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = cobol_source_program_8_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, END_KEYWORD, PROGRAM_KEYWORD);
    r = r && program_name(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // { nested-cobol-source-program }*
  private static boolean cobol_source_program_8_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_8_0_0")) return false;
    while (true) {
      int c = current_position_(b);
      if (!cobol_source_program_8_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "cobol_source_program_8_0_0", c)) break;
    }
    return true;
  }

  // { nested-cobol-source-program }
  private static boolean cobol_source_program_8_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "cobol_source_program_8_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = nested_cobol_source_program(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // CODE_SET_KEYWORD [ IS_KEYWORD ] alphabet-name
  public static boolean code_set_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "code_set_clause")) return false;
    if (!nextTokenIs(b, CODE_SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CODE_SET_KEYWORD);
    r = r && code_set_clause_1(b, l + 1);
    r = r && alphabet_name(b, l + 1);
    exit_section_(b, m, CODE_SET_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean code_set_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "code_set_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // simple-condition
  // | negated-simple-conditions
  // | abbreviated-combined-relation-conditions
  public static boolean combinable_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "combinable_condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, COMBINABLE_CONDITION, "<combinable condition>");
    r = simple_condition(b, l + 1);
    if (!r) r = negated_simple_conditions(b, l + 1);
    if (!r) r = abbreviated_combined_relation_conditions(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // combinable-condition { ( AND_KEYWORD | OR_KEYWORD ) combinable-condition }+
  public static boolean combined_conditions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "combined_conditions")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, COMBINED_CONDITIONS, "<combined conditions>");
    r = combinable_condition(b, l + 1);
    r = r && combined_conditions_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { ( AND_KEYWORD | OR_KEYWORD ) combinable-condition }+
  private static boolean combined_conditions_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "combined_conditions_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = combined_conditions_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!combined_conditions_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "combined_conditions_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( AND_KEYWORD | OR_KEYWORD ) combinable-condition
  private static boolean combined_conditions_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "combined_conditions_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = combined_conditions_1_0_0(b, l + 1);
    r = r && combinable_condition(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // AND_KEYWORD | OR_KEYWORD
  private static boolean combined_conditions_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "combined_conditions_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, AND_KEYWORD);
    if (!r) r = consumeToken(b, OR_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // basis-statement
  // | cbl-process-statement
  // | control-cbl-statement
  // | copy-statement
  // | delete-compiler-directing-statement
  // | eject-statement
  // | enter-statement
  // | insert-statement
  // | ready-or-reset-trace-statement
  // | replace-statement
  // | replace-statement
  // | service-label-statement
  // | service-reload-statement
  // | skip1-2-3-statement
  // | title-statement
  // | use-statement
  public static boolean compiler_directing_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compiler_directing_statement")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, COMPILER_DIRECTING_STATEMENT, "<compiler directing statement>");
    r = basis_statement(b, l + 1);
    if (!r) r = cbl_process_statement(b, l + 1);
    if (!r) r = control_cbl_statement(b, l + 1);
    if (!r) r = copy_statement(b, l + 1);
    if (!r) r = delete_compiler_directing_statement(b, l + 1);
    if (!r) r = eject_statement(b, l + 1);
    if (!r) r = enter_statement(b, l + 1);
    if (!r) r = insert_statement(b, l + 1);
    if (!r) r = ready_or_reset_trace_statement(b, l + 1);
    if (!r) r = replace_statement(b, l + 1);
    if (!r) r = replace_statement(b, l + 1);
    if (!r) r = service_label_statement(b, l + 1);
    if (!r) r = service_reload_statement(b, l + 1);
    if (!r) r = skip1_2_3_statement(b, l + 1);
    if (!r) r = title_statement(b, l + 1);
    if (!r) r = use_statement(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // COMPUTE_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+ ( EQUALS_KEYWORD | EQUAL_KEYWORD )
  // arithmetic-expression
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_COMPUTE_KEYWORD ]
  public static boolean compute_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement")) return false;
    if (!nextTokenIs(b, COMPUTE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, COMPUTE_KEYWORD);
    r = r && compute_statement_1(b, l + 1);
    r = r && compute_statement_2(b, l + 1);
    r = r && arithmetic_expression(b, l + 1);
    r = r && compute_statement_4(b, l + 1);
    r = r && compute_statement_5(b, l + 1);
    r = r && compute_statement_6(b, l + 1);
    exit_section_(b, m, COMPUTE_STATEMENT, r);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean compute_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = compute_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!compute_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "compute_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean compute_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && compute_statement_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean compute_statement_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_1_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // EQUALS_KEYWORD | EQUAL_KEYWORD
  private static boolean compute_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_2")) return false;
    boolean r;
    r = consumeToken(b, EQUALS_KEYWORD);
    if (!r) r = consumeToken(b, EQUAL_KEYWORD);
    return r;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean compute_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_4")) return false;
    compute_statement_4_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean compute_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = compute_statement_4_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean compute_statement_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_4_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean compute_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_5")) return false;
    compute_statement_5_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean compute_statement_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && compute_statement_5_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean compute_statement_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_5_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_COMPUTE_KEYWORD ]
  private static boolean compute_statement_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "compute_statement_6")) return false;
    consumeToken(b, END_COMPUTE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // SYSTEM_NAME
  public static boolean computer_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "computer_name")) return false;
    if (!nextTokenIs(b, SYSTEM_NAME)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYSTEM_NAME);
    exit_section_(b, m, COMPUTER_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // combinable-condition
  // | combined-conditions
  public static boolean condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CONDITION, "<condition>");
    r = combinable_condition(b, l + 1);
    if (!r) r = combined_conditions(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean condition_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, CONDITION_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // condition-name-reference
  public static boolean condition_name_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_condition")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference(b, l + 1);
    exit_section_(b, m, CONDITION_NAME_CONDITION, r);
    return r;
  }

  /* ********************************************************** */
  // (condition-name { ( IN_KEYWORD | OF_KEYWORD ) data-name }*
  // [ ( IN_KEYWORD | OF_KEYWORD ) file-name ] { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*)|
  // (condition-name { ( IN_KEYWORD | OF_KEYWORD ) mnemonic-name }*)
  public static boolean condition_name_reference(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference_0(b, l + 1);
    if (!r) r = condition_name_reference_1(b, l + 1);
    exit_section_(b, m, CONDITION_NAME_REFERENCE, r);
    return r;
  }

  // condition-name { ( IN_KEYWORD | OF_KEYWORD ) data-name }*
  // [ ( IN_KEYWORD | OF_KEYWORD ) file-name ] { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*
  private static boolean condition_name_reference_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name(b, l + 1);
    r = r && condition_name_reference_0_1(b, l + 1);
    r = r && condition_name_reference_0_2(b, l + 1);
    r = r && condition_name_reference_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( IN_KEYWORD | OF_KEYWORD ) data-name }*
  private static boolean condition_name_reference_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!condition_name_reference_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "condition_name_reference_0_1", c)) break;
    }
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) data-name
  private static boolean condition_name_reference_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference_0_1_0_0(b, l + 1);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean condition_name_reference_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  // [ ( IN_KEYWORD | OF_KEYWORD ) file-name ]
  private static boolean condition_name_reference_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_2")) return false;
    condition_name_reference_0_2_0(b, l + 1);
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) file-name
  private static boolean condition_name_reference_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference_0_2_0_0(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean condition_name_reference_0_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  // { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*
  private static boolean condition_name_reference_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!condition_name_reference_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "condition_name_reference_0_3", c)) break;
    }
    return true;
  }

  // LPAREN_KEYWORD subscript RPAREN_KEYWORD
  private static boolean condition_name_reference_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && subscript(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // condition-name { ( IN_KEYWORD | OF_KEYWORD ) mnemonic-name }*
  private static boolean condition_name_reference_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name(b, l + 1);
    r = r && condition_name_reference_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( IN_KEYWORD | OF_KEYWORD ) mnemonic-name }*
  private static boolean condition_name_reference_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_1_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!condition_name_reference_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "condition_name_reference_1_1", c)) break;
    }
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) mnemonic-name
  private static boolean condition_name_reference_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference_1_1_0_0(b, l + 1);
    r = r && mnemonic_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean condition_name_reference_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_name_reference_1_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // ( VALUE_KEYWORD [ IS_KEYWORD ] | VALUES_KEYWORD [ ARE_KEYWORD ] ) { literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ] }+
  public static boolean condition_value_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause")) return false;
    if (!nextTokenIs(b, "<condition value clause>", VALUES_KEYWORD, VALUE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CONDITION_VALUE_CLAUSE, "<condition value clause>");
    r = condition_value_clause_0(b, l + 1);
    r = r && condition_value_clause_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // VALUE_KEYWORD [ IS_KEYWORD ] | VALUES_KEYWORD [ ARE_KEYWORD ]
  private static boolean condition_value_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_value_clause_0_0(b, l + 1);
    if (!r) r = condition_value_clause_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // VALUE_KEYWORD [ IS_KEYWORD ]
  private static boolean condition_value_clause_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, VALUE_KEYWORD);
    r = r && condition_value_clause_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean condition_value_clause_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // VALUES_KEYWORD [ ARE_KEYWORD ]
  private static boolean condition_value_clause_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, VALUES_KEYWORD);
    r = r && condition_value_clause_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ARE_KEYWORD ]
  private static boolean condition_value_clause_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_0_1_1")) return false;
    consumeToken(b, ARE_KEYWORD);
    return true;
  }

  // { literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ] }+
  private static boolean condition_value_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_value_clause_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!condition_value_clause_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "condition_value_clause_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // literal [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ]
  private static boolean condition_value_clause_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = literal(b, l + 1);
    r = r && condition_value_clause_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) literal ]
  private static boolean condition_value_clause_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_1_0_1")) return false;
    condition_value_clause_1_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) literal
  private static boolean condition_value_clause_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_value_clause_1_0_1_0_0(b, l + 1);
    r = r && literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean condition_value_clause_1_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "condition_value_clause_1_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // CONFIGURATION_KEYWORD SECTION_KEYWORD DOT configuration-section-paragraphs
  public static boolean configuration_section(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "configuration_section")) return false;
    if (!nextTokenIs(b, CONFIGURATION_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, CONFIGURATION_KEYWORD, SECTION_KEYWORD, DOT);
    r = r && configuration_section_paragraphs(b, l + 1);
    exit_section_(b, m, CONFIGURATION_SECTION, r);
    return r;
  }

  /* ********************************************************** */
  // [ source-computer-paragraph ] [ object-computer-paragraph ]
  // [ special-names-paragraph ]
  public static boolean configuration_section_paragraphs(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "configuration_section_paragraphs")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CONFIGURATION_SECTION_PARAGRAPHS, "<configuration section paragraphs>");
    r = configuration_section_paragraphs_0(b, l + 1);
    r = r && configuration_section_paragraphs_1(b, l + 1);
    r = r && configuration_section_paragraphs_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ source-computer-paragraph ]
  private static boolean configuration_section_paragraphs_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "configuration_section_paragraphs_0")) return false;
    source_computer_paragraph(b, l + 1);
    return true;
  }

  // [ object-computer-paragraph ]
  private static boolean configuration_section_paragraphs_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "configuration_section_paragraphs_1")) return false;
    object_computer_paragraph(b, l + 1);
    return true;
  }

  // [ special-names-paragraph ]
  private static boolean configuration_section_paragraphs_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "configuration_section_paragraphs_2")) return false;
    special_names_paragraph(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // CONTINUE_KEYWORD
  public static boolean continue_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "continue_statement")) return false;
    if (!nextTokenIs(b, CONTINUE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CONTINUE_KEYWORD);
    exit_section_(b, m, CONTINUE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // ( ASTERISK_CONTROL_KEYWORD | ASTERISK_CBL ) { ( SOURCE_KEYWORD | NOSOURCE_KEYWORD | LIST_KEYWORD | NOLIST_KEYWORD | MAP_KEYWORD | NOMAP_KEYWORD ) }+ [ DOT ]
  public static boolean control_cbl_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "control_cbl_statement")) return false;
    if (!nextTokenIs(b, "<control cbl statement>", ASTERISK_CBL, ASTERISK_CONTROL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, CONTROL_CBL_STATEMENT, "<control cbl statement>");
    r = control_cbl_statement_0(b, l + 1);
    r = r && control_cbl_statement_1(b, l + 1);
    r = r && control_cbl_statement_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ASTERISK_CONTROL_KEYWORD | ASTERISK_CBL
  private static boolean control_cbl_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "control_cbl_statement_0")) return false;
    boolean r;
    r = consumeToken(b, ASTERISK_CONTROL_KEYWORD);
    if (!r) r = consumeToken(b, ASTERISK_CBL);
    return r;
  }

  // { ( SOURCE_KEYWORD | NOSOURCE_KEYWORD | LIST_KEYWORD | NOLIST_KEYWORD | MAP_KEYWORD | NOMAP_KEYWORD ) }+
  private static boolean control_cbl_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "control_cbl_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = control_cbl_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!control_cbl_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "control_cbl_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // SOURCE_KEYWORD | NOSOURCE_KEYWORD | LIST_KEYWORD | NOLIST_KEYWORD | MAP_KEYWORD | NOMAP_KEYWORD
  private static boolean control_cbl_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "control_cbl_statement_1_0")) return false;
    boolean r;
    r = consumeToken(b, SOURCE_KEYWORD);
    if (!r) r = consumeToken(b, NOSOURCE_KEYWORD);
    if (!r) r = consumeToken(b, LIST_KEYWORD);
    if (!r) r = consumeToken(b, NOLIST_KEYWORD);
    if (!r) r = consumeToken(b, MAP_KEYWORD);
    if (!r) r = consumeToken(b, NOMAP_KEYWORD);
    return r;
  }

  // [ DOT ]
  private static boolean control_cbl_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "control_cbl_statement_2")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // QUOTED_PSEUDO_TEXT | identifier | literal | COBOL_WORD
  public static boolean copy_operand(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_operand")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, COPY_OPERAND, "<copy operand>");
    r = consumeToken(b, QUOTED_PSEUDO_TEXT);
    if (!r) r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = consumeToken(b, COBOL_WORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // COPY_KEYWORD ( text-name | literal ) [ ( OF_KEYWORD | IN_KEYWORD ) ( library-name | literal ) ]
  // [ SUPPRESS_KEYWORD ]
  // [ REPLACING_KEYWORD { copy-operand BY_KEYWORD copy-operand }+ ] DOT
  public static boolean copy_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement")) return false;
    if (!nextTokenIs(b, COPY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, COPY_KEYWORD);
    r = r && copy_statement_1(b, l + 1);
    r = r && copy_statement_2(b, l + 1);
    r = r && copy_statement_3(b, l + 1);
    r = r && copy_statement_4(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, COPY_STATEMENT, r);
    return r;
  }

  // text-name | literal
  private static boolean copy_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_1")) return false;
    boolean r;
    r = text_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ ( OF_KEYWORD | IN_KEYWORD ) ( library-name | literal ) ]
  private static boolean copy_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_2")) return false;
    copy_statement_2_0(b, l + 1);
    return true;
  }

  // ( OF_KEYWORD | IN_KEYWORD ) ( library-name | literal )
  private static boolean copy_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = copy_statement_2_0_0(b, l + 1);
    r = r && copy_statement_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OF_KEYWORD | IN_KEYWORD
  private static boolean copy_statement_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, OF_KEYWORD);
    if (!r) r = consumeToken(b, IN_KEYWORD);
    return r;
  }

  // library-name | literal
  private static boolean copy_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_2_0_1")) return false;
    boolean r;
    r = library_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ SUPPRESS_KEYWORD ]
  private static boolean copy_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_3")) return false;
    consumeToken(b, SUPPRESS_KEYWORD);
    return true;
  }

  // [ REPLACING_KEYWORD { copy-operand BY_KEYWORD copy-operand }+ ]
  private static boolean copy_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_4")) return false;
    copy_statement_4_0(b, l + 1);
    return true;
  }

  // REPLACING_KEYWORD { copy-operand BY_KEYWORD copy-operand }+
  private static boolean copy_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REPLACING_KEYWORD);
    r = r && copy_statement_4_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { copy-operand BY_KEYWORD copy-operand }+
  private static boolean copy_statement_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_4_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = copy_statement_4_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!copy_statement_4_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "copy_statement_4_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // copy-operand BY_KEYWORD copy-operand
  private static boolean copy_statement_4_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "copy_statement_4_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = copy_operand(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && copy_operand(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // CURRENCY_KEYWORD [ SIGN_KEYWORD ] [ IS_KEYWORD ] literal
  public static boolean currency_sign_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "currency_sign_clause")) return false;
    if (!nextTokenIs(b, CURRENCY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CURRENCY_KEYWORD);
    r = r && currency_sign_clause_1(b, l + 1);
    r = r && currency_sign_clause_2(b, l + 1);
    r = r && literal(b, l + 1);
    exit_section_(b, m, CURRENCY_SIGN_CLAUSE, r);
    return r;
  }

  // [ SIGN_KEYWORD ]
  private static boolean currency_sign_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "currency_sign_clause_1")) return false;
    consumeToken(b, SIGN_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean currency_sign_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "currency_sign_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // LEVEL_NUMBER [ ( data-name | FILLER_KEYWORD ) ] data-description-entry-clauses DOT
  public static boolean data_description_entry(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_description_entry")) return false;
    if (!nextTokenIs(b, LEVEL_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LEVEL_NUMBER);
    r = r && data_description_entry_1(b, l + 1);
    r = r && data_description_entry_clauses(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, DATA_DESCRIPTION_ENTRY, r);
    return r;
  }

  // [ ( data-name | FILLER_KEYWORD ) ]
  private static boolean data_description_entry_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_description_entry_1")) return false;
    data_description_entry_1_0(b, l + 1);
    return true;
  }

  // data-name | FILLER_KEYWORD
  private static boolean data_description_entry_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_description_entry_1_0")) return false;
    boolean r;
    r = data_name(b, l + 1);
    if (!r) r = consumeToken(b, FILLER_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // data-description-entry-clauses_added*
  public static boolean data_description_entry_clauses(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_description_entry_clauses")) return false;
    Marker m = enter_section_(b, l, _NONE_, DATA_DESCRIPTION_ENTRY_CLAUSES, "<data description entry clauses>");
    while (true) {
      int c = current_position_(b);
      if (!data_description_entry_clauses_added(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_description_entry_clauses", c)) break;
    }
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // redefines-clause
  //                                          |  blank-when-zero-clause
  //                                          |  external-clause
  //                                          |  global-clause
  //                                          |  justified-clause
  //                                          |  occurs-clause
  //                                          |  picture-clause
  //                                          |  sign-clause
  //                                          |  synchronized-clause
  //                                          |  usage-clause
  //                                          |  data-value-clause
  public static boolean data_description_entry_clauses_added(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_description_entry_clauses_added")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DATA_DESCRIPTION_ENTRY_CLAUSES_ADDED, "<data description entry clauses added>");
    r = redefines_clause(b, l + 1);
    if (!r) r = blank_when_zero_clause(b, l + 1);
    if (!r) r = external_clause(b, l + 1);
    if (!r) r = global_clause(b, l + 1);
    if (!r) r = justified_clause(b, l + 1);
    if (!r) r = occurs_clause(b, l + 1);
    if (!r) r = picture_clause(b, l + 1);
    if (!r) r = sign_clause(b, l + 1);
    if (!r) r = synchronized_clause(b, l + 1);
    if (!r) r = usage_clause(b, l + 1);
    if (!r) r = data_value_clause(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // [ FILE_KEYWORD SECTION_KEYWORD DOT { file-and-sort-description-entry { record-description-entry }+ }* ]
  // [ WORKING_STORAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }* ]
  // [ LINKAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }* ]
  public static boolean data_division_content(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DATA_DIVISION_CONTENT, "<data division content>");
    r = data_division_content_0(b, l + 1);
    r = r && data_division_content_1(b, l + 1);
    r = r && data_division_content_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ FILE_KEYWORD SECTION_KEYWORD DOT { file-and-sort-description-entry { record-description-entry }+ }* ]
  private static boolean data_division_content_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0")) return false;
    data_division_content_0_0(b, l + 1);
    return true;
  }

  // FILE_KEYWORD SECTION_KEYWORD DOT { file-and-sort-description-entry { record-description-entry }+ }*
  private static boolean data_division_content_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, FILE_KEYWORD, SECTION_KEYWORD, DOT);
    r = r && data_division_content_0_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-and-sort-description-entry { record-description-entry }+ }*
  private static boolean data_division_content_0_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!data_division_content_0_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_division_content_0_0_3", c)) break;
    }
    return true;
  }

  // file-and-sort-description-entry { record-description-entry }+
  private static boolean data_division_content_0_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_and_sort_description_entry(b, l + 1);
    r = r && data_division_content_0_0_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { record-description-entry }+
  private static boolean data_division_content_0_0_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0_0_3_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_division_content_0_0_3_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!data_division_content_0_0_3_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_division_content_0_0_3_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { record-description-entry }
  private static boolean data_division_content_0_0_3_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_0_0_3_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_description_entry(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WORKING_STORAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }* ]
  private static boolean data_division_content_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_1")) return false;
    data_division_content_1_0(b, l + 1);
    return true;
  }

  // WORKING_STORAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }*
  private static boolean data_division_content_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, WORKING_STORAGE_KEYWORD, SECTION_KEYWORD, DOT);
    r = r && data_division_content_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( record-description-entry | data-item-description-entry ) }*
  private static boolean data_division_content_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_1_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!data_division_content_1_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_division_content_1_0_3", c)) break;
    }
    return true;
  }

  // record-description-entry | data-item-description-entry
  private static boolean data_division_content_1_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_1_0_3_0")) return false;
    boolean r;
    r = record_description_entry(b, l + 1);
    if (!r) r = data_item_description_entry(b, l + 1);
    return r;
  }

  // [ LINKAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }* ]
  private static boolean data_division_content_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_2")) return false;
    data_division_content_2_0(b, l + 1);
    return true;
  }

  // LINKAGE_KEYWORD SECTION_KEYWORD DOT { ( record-description-entry | data-item-description-entry ) }*
  private static boolean data_division_content_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, LINKAGE_KEYWORD, SECTION_KEYWORD, DOT);
    r = r && data_division_content_2_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( record-description-entry | data-item-description-entry ) }*
  private static boolean data_division_content_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_2_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!data_division_content_2_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_division_content_2_0_3", c)) break;
    }
    return true;
  }

  // record-description-entry | data-item-description-entry
  private static boolean data_division_content_2_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_division_content_2_0_3_0")) return false;
    boolean r;
    r = record_description_entry(b, l + 1);
    if (!r) r = data_item_description_entry(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data-description-entry
  public static boolean data_item_description_entry(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_item_description_entry")) return false;
    if (!nextTokenIs(b, LEVEL_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_description_entry(b, l + 1);
    exit_section_(b, m, DATA_ITEM_DESCRIPTION_ENTRY, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean data_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, DATA_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // DATA_KEYWORD ( RECORD_KEYWORD [ IS_KEYWORD ] | RECORDS_KEYWORD [ ARE_KEYWORD ] ) { data-name }+
  public static boolean data_records_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause")) return false;
    if (!nextTokenIs(b, DATA_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DATA_KEYWORD);
    r = r && data_records_clause_1(b, l + 1);
    r = r && data_records_clause_2(b, l + 1);
    exit_section_(b, m, DATA_RECORDS_CLAUSE, r);
    return r;
  }

  // RECORD_KEYWORD [ IS_KEYWORD ] | RECORDS_KEYWORD [ ARE_KEYWORD ]
  private static boolean data_records_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_records_clause_1_0(b, l + 1);
    if (!r) r = data_records_clause_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // RECORD_KEYWORD [ IS_KEYWORD ]
  private static boolean data_records_clause_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORD_KEYWORD);
    r = r && data_records_clause_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean data_records_clause_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_1_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // RECORDS_KEYWORD [ ARE_KEYWORD ]
  private static boolean data_records_clause_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORDS_KEYWORD);
    r = r && data_records_clause_1_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ARE_KEYWORD ]
  private static boolean data_records_clause_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_1_1_1")) return false;
    consumeToken(b, ARE_KEYWORD);
    return true;
  }

  // { data-name }+
  private static boolean data_records_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_records_clause_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!data_records_clause_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "data_records_clause_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }
  private static boolean data_records_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_records_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // VALUE_KEYWORD [ IS_KEYWORD ] literal
  public static boolean data_value_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_value_clause")) return false;
    if (!nextTokenIs(b, VALUE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, VALUE_KEYWORD);
    r = r && data_value_clause_1(b, l + 1);
    r = r && literal(b, l + 1);
    exit_section_(b, m, DATA_VALUE_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean data_value_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "data_value_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DECIMAL_POINT_KEYWORD [ IS_KEYWORD ] COMMA_KEYWORD
  public static boolean decimal_point_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "decimal_point_clause")) return false;
    if (!nextTokenIs(b, DECIMAL_POINT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DECIMAL_POINT_KEYWORD);
    r = r && decimal_point_clause_1(b, l + 1);
    r = r && consumeToken(b, COMMA_KEYWORD);
    exit_section_(b, m, DECIMAL_POINT_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean decimal_point_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "decimal_point_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // [ SEQUENCE-NUMBER ] DELETE_KEYWORD SEQUENCE-NUMBER_FIELD
  public static boolean delete_compiler_directing_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_compiler_directing_statement")) return false;
    if (!nextTokenIs(b, "<delete compiler directing statement>", DELETE_KEYWORD, SEQUENCE_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, DELETE_COMPILER_DIRECTING_STATEMENT, "<delete compiler directing statement>");
    r = delete_compiler_directing_statement_0(b, l + 1);
    r = r && consumeTokens(b, 0, DELETE_KEYWORD, SEQUENCE_NUMBER_FIELD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ SEQUENCE-NUMBER ]
  private static boolean delete_compiler_directing_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_compiler_directing_statement_0")) return false;
    consumeToken(b, SEQUENCE_NUMBER);
    return true;
  }

  /* ********************************************************** */
  // DELETE_KEYWORD file-name [ RECORD_KEYWORD ]
  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ END_DELETE_KEYWORD ]
  public static boolean delete_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement")) return false;
    if (!nextTokenIs(b, DELETE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DELETE_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && delete_statement_2(b, l + 1);
    r = r && delete_statement_3(b, l + 1);
    r = r && delete_statement_4(b, l + 1);
    r = r && delete_statement_5(b, l + 1);
    exit_section_(b, m, DELETE_STATEMENT, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean delete_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_2")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean delete_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_3")) return false;
    delete_statement_3_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean delete_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && delete_statement_3_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean delete_statement_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_3_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean delete_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_4")) return false;
    delete_statement_4_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean delete_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && delete_statement_4_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean delete_statement_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_4_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_DELETE_KEYWORD ]
  private static boolean delete_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "delete_statement_5")) return false;
    consumeToken(b, END_DELETE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DISPLAY_KEYWORD { ( identifier | literal ) }+
  // [ UPON_KEYWORD ( mnemonic-name | environment-name ) ]
  // [ [ WITH_KEYWORD ] NO_KEYWORD ADVANCING_KEYWORD ]
  public static boolean display_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement")) return false;
    if (!nextTokenIs(b, DISPLAY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DISPLAY_KEYWORD);
    r = r && display_statement_1(b, l + 1);
    r = r && display_statement_2(b, l + 1);
    r = r && display_statement_3(b, l + 1);
    exit_section_(b, m, DISPLAY_STATEMENT, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean display_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = display_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!display_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "display_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean display_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ UPON_KEYWORD ( mnemonic-name | environment-name ) ]
  private static boolean display_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_2")) return false;
    display_statement_2_0(b, l + 1);
    return true;
  }

  // UPON_KEYWORD ( mnemonic-name | environment-name )
  private static boolean display_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, UPON_KEYWORD);
    r = r && display_statement_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // mnemonic-name | environment-name
  private static boolean display_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_2_0_1")) return false;
    boolean r;
    r = mnemonic_name(b, l + 1);
    if (!r) r = environment_name(b, l + 1);
    return r;
  }

  // [ [ WITH_KEYWORD ] NO_KEYWORD ADVANCING_KEYWORD ]
  private static boolean display_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_3")) return false;
    display_statement_3_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] NO_KEYWORD ADVANCING_KEYWORD
  private static boolean display_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = display_statement_3_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, NO_KEYWORD, ADVANCING_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean display_statement_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "display_statement_3_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // divide-statement_1| divide-statement_2| divide-statement_3| divide-statement_4 | divide-statement_5
  public static boolean divide_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_1(b, l + 1);
    if (!r) r = divide_statement_2(b, l + 1);
    if (!r) r = divide_statement_3(b, l + 1);
    if (!r) r = divide_statement_4(b, l + 1);
    if (!r) r = divide_statement_5(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // DIVIDE_KEYWORD ( identifier | literal ) INTO_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_DIVIDE_KEYWORD ]
  public static boolean divide_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DIVIDE_KEYWORD);
    r = r && divide_statement_1_1(b, l + 1);
    r = r && consumeToken(b, INTO_KEYWORD);
    r = r && divide_statement_1_3(b, l + 1);
    r = r && divide_statement_1_4(b, l + 1);
    r = r && divide_statement_1_5(b, l + 1);
    r = r && divide_statement_1_6(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT_1, r);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean divide_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_1_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!divide_statement_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "divide_statement_1_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && divide_statement_1_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_3_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_4")) return false;
    divide_statement_1_4_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_1_4_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_1_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_4_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_5")) return false;
    divide_statement_1_5_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && divide_statement_1_5_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_1_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_5_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_DIVIDE_KEYWORD ]
  private static boolean divide_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_1_6")) return false;
    consumeToken(b, END_DIVIDE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DIVIDE_KEYWORD ( identifier | literal ) INTO_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_DIVIDE_KEYWORD ]
  public static boolean divide_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DIVIDE_KEYWORD);
    r = r && divide_statement_2_1(b, l + 1);
    r = r && consumeToken(b, INTO_KEYWORD);
    r = r && divide_statement_2_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && divide_statement_2_5(b, l + 1);
    r = r && divide_statement_2_6(b, l + 1);
    r = r && divide_statement_2_7(b, l + 1);
    r = r && divide_statement_2_8(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT_2, r);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean divide_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_2_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!divide_statement_2_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "divide_statement_2_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_2_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && divide_statement_2_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_2_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_5_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_6")) return false;
    divide_statement_2_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_2_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_2_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_7")) return false;
    divide_statement_2_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_2_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && divide_statement_2_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_2_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_DIVIDE_KEYWORD ]
  private static boolean divide_statement_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_2_8")) return false;
    consumeToken(b, END_DIVIDE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DIVIDE_KEYWORD ( identifier | literal ) BY_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_DIVIDE_KEYWORD ]
  public static boolean divide_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DIVIDE_KEYWORD);
    r = r && divide_statement_3_1(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && divide_statement_3_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && divide_statement_3_5(b, l + 1);
    r = r && divide_statement_3_6(b, l + 1);
    r = r && divide_statement_3_7(b, l + 1);
    r = r && divide_statement_3_8(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT_3, r);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_3_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean divide_statement_3_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_3_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!divide_statement_3_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "divide_statement_3_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_3_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && divide_statement_3_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_3_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_5_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_3_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_6")) return false;
    divide_statement_3_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_3_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_3_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_3_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_3_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_7")) return false;
    divide_statement_3_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_3_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && divide_statement_3_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_3_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_DIVIDE_KEYWORD ]
  private static boolean divide_statement_3_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_3_8")) return false;
    consumeToken(b, END_DIVIDE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DIVIDE_KEYWORD ( identifier | literal ) INTO_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD identifier [ ROUNDED_KEYWORD ] REMAINDER_KEYWORD identifier
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_DIVIDE_KEYWORD ]
  public static boolean divide_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DIVIDE_KEYWORD);
    r = r && divide_statement_4_1(b, l + 1);
    r = r && consumeToken(b, INTO_KEYWORD);
    r = r && divide_statement_4_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && divide_statement_4_6(b, l + 1);
    r = r && consumeToken(b, REMAINDER_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && divide_statement_4_9(b, l + 1);
    r = r && divide_statement_4_10(b, l + 1);
    r = r && divide_statement_4_11(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT_4, r);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_4_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_4_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_6")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_4_9(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_9")) return false;
    divide_statement_4_9_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_4_9_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_9_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_4_9_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_4_9_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_9_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_4_10(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_10")) return false;
    divide_statement_4_10_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_4_10_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_10_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && divide_statement_4_10_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_4_10_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_10_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_DIVIDE_KEYWORD ]
  private static boolean divide_statement_4_11(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_4_11")) return false;
    consumeToken(b, END_DIVIDE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // DIVIDE_KEYWORD ( identifier | literal ) BY_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD identifier [ ROUNDED_KEYWORD ] REMAINDER_KEYWORD identifier
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_DIVIDE_KEYWORD ]
  public static boolean divide_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5")) return false;
    if (!nextTokenIs(b, DIVIDE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DIVIDE_KEYWORD);
    r = r && divide_statement_5_1(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && divide_statement_5_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && divide_statement_5_6(b, l + 1);
    r = r && consumeToken(b, REMAINDER_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && divide_statement_5_9(b, l + 1);
    r = r && divide_statement_5_10(b, l + 1);
    r = r && divide_statement_5_11(b, l + 1);
    exit_section_(b, m, DIVIDE_STATEMENT_5, r);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_5_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean divide_statement_5_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean divide_statement_5_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_6")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_5_9(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_9")) return false;
    divide_statement_5_9_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_5_9_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_9_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = divide_statement_5_9_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_5_9_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_9_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean divide_statement_5_10(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_10")) return false;
    divide_statement_5_10_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean divide_statement_5_10_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_10_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && divide_statement_5_10_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean divide_statement_5_10_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_10_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_DIVIDE_KEYWORD ]
  private static boolean divide_statement_5_11(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "divide_statement_5_11")) return false;
    consumeToken(b, END_DIVIDE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // EJECT_KEYWORD [ DOT ]
  public static boolean eject_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eject_statement")) return false;
    if (!nextTokenIs(b, EJECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EJECT_KEYWORD);
    r = r && eject_statement_1(b, l + 1);
    exit_section_(b, m, EJECT_STATEMENT, r);
    return r;
  }

  // [ DOT ]
  private static boolean eject_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "eject_statement_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // ENTER_KEYWORD language-name [ routine-name ] DOT
  public static boolean enter_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "enter_statement")) return false;
    if (!nextTokenIs(b, ENTER_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ENTER_KEYWORD);
    r = r && language_name(b, l + 1);
    r = r && enter_statement_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, ENTER_STATEMENT, r);
    return r;
  }

  // [ routine-name ]
  private static boolean enter_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "enter_statement_2")) return false;
    routine_name(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // ENTRY_KEYWORD literal [ USING_KEYWORD { data-name }+ ]
  public static boolean entry_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entry_statement")) return false;
    if (!nextTokenIs(b, ENTRY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ENTRY_KEYWORD);
    r = r && literal(b, l + 1);
    r = r && entry_statement_2(b, l + 1);
    exit_section_(b, m, ENTRY_STATEMENT, r);
    return r;
  }

  // [ USING_KEYWORD { data-name }+ ]
  private static boolean entry_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entry_statement_2")) return false;
    entry_statement_2_0(b, l + 1);
    return true;
  }

  // USING_KEYWORD { data-name }+
  private static boolean entry_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entry_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && entry_statement_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }+
  private static boolean entry_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entry_statement_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = entry_statement_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!entry_statement_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "entry_statement_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }
  private static boolean entry_statement_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "entry_statement_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // [ configuration-section ] [ input-output-section ]
  public static boolean environment_division_content(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "environment_division_content")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, ENVIRONMENT_DIVISION_CONTENT, "<environment division content>");
    r = environment_division_content_0(b, l + 1);
    r = r && environment_division_content_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ configuration-section ]
  private static boolean environment_division_content_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "environment_division_content_0")) return false;
    configuration_section(b, l + 1);
    return true;
  }

  // [ input-output-section ]
  private static boolean environment_division_content_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "environment_division_content_1")) return false;
    input_output_section(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // SYSTEM_NAME
  public static boolean environment_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "environment_name")) return false;
    if (!nextTokenIs(b, SYSTEM_NAME)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYSTEM_NAME);
    exit_section_(b, m, ENVIRONMENT_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // ANY_KEYWORD | condition | TRUE_KEYWORD | FALSE_KEYWORD | [ NOT_KEYWORD ] ( identifier | literal | arithmetic-expression ) [ ( THROUGH_KEYWORD | THRU_KEYWORD ) ( identifier | literal | arithmetic-expression ) ]
  public static boolean evaluate_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, EVALUATE_PHRASE, "<evaluate phrase>");
    r = consumeToken(b, ANY_KEYWORD);
    if (!r) r = condition(b, l + 1);
    if (!r) r = consumeToken(b, TRUE_KEYWORD);
    if (!r) r = consumeToken(b, FALSE_KEYWORD);
    if (!r) r = evaluate_phrase_4(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ NOT_KEYWORD ] ( identifier | literal | arithmetic-expression ) [ ( THROUGH_KEYWORD | THRU_KEYWORD ) ( identifier | literal | arithmetic-expression ) ]
  private static boolean evaluate_phrase_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = evaluate_phrase_4_0(b, l + 1);
    r = r && evaluate_phrase_4_1(b, l + 1);
    r = r && evaluate_phrase_4_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ NOT_KEYWORD ]
  private static boolean evaluate_phrase_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_0")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  // identifier | literal | arithmetic-expression
  private static boolean evaluate_phrase_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) ( identifier | literal | arithmetic-expression ) ]
  private static boolean evaluate_phrase_4_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_2")) return false;
    evaluate_phrase_4_2_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) ( identifier | literal | arithmetic-expression )
  private static boolean evaluate_phrase_4_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = evaluate_phrase_4_2_0_0(b, l + 1);
    r = r && evaluate_phrase_4_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean evaluate_phrase_4_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // identifier | literal | arithmetic-expression
  private static boolean evaluate_phrase_4_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_phrase_4_2_0_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // EVALUATE_KEYWORD ( identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD ) { ALSO_KEYWORD ( identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD ) }*
  // { { WHEN_KEYWORD evaluate-phrase { ALSO_KEYWORD evaluate-phrase }* }+ statement-list }+
  // [ WHEN_KEYWORD OTHER_KEYWORD statement-list ] [ END_EVALUATE_KEYWORD ]
  public static boolean evaluate_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement")) return false;
    if (!nextTokenIs(b, EVALUATE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EVALUATE_KEYWORD);
    r = r && evaluate_statement_1(b, l + 1);
    r = r && evaluate_statement_2(b, l + 1);
    r = r && evaluate_statement_3(b, l + 1);
    r = r && evaluate_statement_4(b, l + 1);
    r = r && evaluate_statement_5(b, l + 1);
    exit_section_(b, m, EVALUATE_STATEMENT, r);
    return r;
  }

  // identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD
  private static boolean evaluate_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    if (!r) r = condition(b, l + 1);
    if (!r) r = consumeToken(b, TRUE_KEYWORD);
    if (!r) r = consumeToken(b, FALSE_KEYWORD);
    return r;
  }

  // { ALSO_KEYWORD ( identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD ) }*
  private static boolean evaluate_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!evaluate_statement_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "evaluate_statement_2", c)) break;
    }
    return true;
  }

  // ALSO_KEYWORD ( identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD )
  private static boolean evaluate_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALSO_KEYWORD);
    r = r && evaluate_statement_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal | arithmetic-expression | condition | TRUE_KEYWORD | FALSE_KEYWORD
  private static boolean evaluate_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_2_0_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    if (!r) r = condition(b, l + 1);
    if (!r) r = consumeToken(b, TRUE_KEYWORD);
    if (!r) r = consumeToken(b, FALSE_KEYWORD);
    return r;
  }

  // { { WHEN_KEYWORD evaluate-phrase { ALSO_KEYWORD evaluate-phrase }* }+ statement-list }+
  private static boolean evaluate_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = evaluate_statement_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!evaluate_statement_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "evaluate_statement_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { WHEN_KEYWORD evaluate-phrase { ALSO_KEYWORD evaluate-phrase }* }+ statement-list
  private static boolean evaluate_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = evaluate_statement_3_0_0(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { WHEN_KEYWORD evaluate-phrase { ALSO_KEYWORD evaluate-phrase }* }+
  private static boolean evaluate_statement_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = evaluate_statement_3_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!evaluate_statement_3_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "evaluate_statement_3_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // WHEN_KEYWORD evaluate-phrase { ALSO_KEYWORD evaluate-phrase }*
  private static boolean evaluate_statement_3_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, WHEN_KEYWORD);
    r = r && evaluate_phrase(b, l + 1);
    r = r && evaluate_statement_3_0_0_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ALSO_KEYWORD evaluate-phrase }*
  private static boolean evaluate_statement_3_0_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3_0_0_0_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!evaluate_statement_3_0_0_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "evaluate_statement_3_0_0_0_2", c)) break;
    }
    return true;
  }

  // ALSO_KEYWORD evaluate-phrase
  private static boolean evaluate_statement_3_0_0_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_3_0_0_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALSO_KEYWORD);
    r = r && evaluate_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WHEN_KEYWORD OTHER_KEYWORD statement-list ]
  private static boolean evaluate_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_4")) return false;
    evaluate_statement_4_0(b, l + 1);
    return true;
  }

  // WHEN_KEYWORD OTHER_KEYWORD statement-list
  private static boolean evaluate_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, WHEN_KEYWORD, OTHER_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ END_EVALUATE_KEYWORD ]
  private static boolean evaluate_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "evaluate_statement_5")) return false;
    consumeToken(b, END_EVALUATE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // EXIT_KEYWORD PROGRAM_KEYWORD
  public static boolean exit_program_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "exit_program_statement")) return false;
    if (!nextTokenIs(b, EXIT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, EXIT_KEYWORD, PROGRAM_KEYWORD);
    exit_section_(b, m, EXIT_PROGRAM_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // EXIT_KEYWORD
  public static boolean exit_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "exit_statement")) return false;
    if (!nextTokenIs(b, EXIT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EXIT_KEYWORD);
    exit_section_(b, m, EXIT_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // [ IS_KEYWORD ] EXTERNAL_KEYWORD
  public static boolean external_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "external_clause")) return false;
    if (!nextTokenIs(b, "<external clause>", EXTERNAL_KEYWORD, IS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, EXTERNAL_CLAUSE, "<external clause>");
    r = external_clause_0(b, l + 1);
    r = r && consumeToken(b, EXTERNAL_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean external_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "external_clause_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ZERO_KEYWORD | ZEROS_KEYWORD | ZEROES_KEYWORD
  // | SPACE_KEYWORD | SPACES_KEYWORD
  // | HIGH_VALUE_KEYWORD | HIGH_VALUES_KEYWORD
  // | LOW_VALUE_KEYWORD | LOW_VALUES_KEYWORD
  // | QUOTE_KEYWORD | QUOTES_KEYWORD
  // | ALL_KEYWORD literal
  // | NULL_KEYWORD | NULLS_KEYWORD
  public static boolean figurative_constant(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "figurative_constant")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FIGURATIVE_CONSTANT, "<figurative constant>");
    r = consumeToken(b, ZERO_KEYWORD);
    if (!r) r = consumeToken(b, ZEROS_KEYWORD);
    if (!r) r = consumeToken(b, ZEROES_KEYWORD);
    if (!r) r = consumeToken(b, SPACE_KEYWORD);
    if (!r) r = consumeToken(b, SPACES_KEYWORD);
    if (!r) r = consumeToken(b, HIGH_VALUE_KEYWORD);
    if (!r) r = consumeToken(b, HIGH_VALUES_KEYWORD);
    if (!r) r = consumeToken(b, LOW_VALUE_KEYWORD);
    if (!r) r = consumeToken(b, LOW_VALUES_KEYWORD);
    if (!r) r = consumeToken(b, QUOTE_KEYWORD);
    if (!r) r = consumeToken(b, QUOTES_KEYWORD);
    if (!r) r = figurative_constant_11(b, l + 1);
    if (!r) r = consumeToken(b, NULL_KEYWORD);
    if (!r) r = consumeToken(b, NULLS_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ALL_KEYWORD literal
  private static boolean figurative_constant_11(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "figurative_constant_11")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ALL_KEYWORD);
    r = r && literal(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // ( FD_KEYWORD | SD_KEYWORD ) file-name file-and-sort-description-entry-clauses DOT
  public static boolean file_and_sort_description_entry(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_and_sort_description_entry")) return false;
    if (!nextTokenIs(b, "<file and sort description entry>", FD_KEYWORD, SD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FILE_AND_SORT_DESCRIPTION_ENTRY, "<file and sort description entry>");
    r = file_and_sort_description_entry_0(b, l + 1);
    r = r && file_name(b, l + 1);
    r = r && file_and_sort_description_entry_clauses(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // FD_KEYWORD | SD_KEYWORD
  private static boolean file_and_sort_description_entry_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_and_sort_description_entry_0")) return false;
    boolean r;
    r = consumeToken(b, FD_KEYWORD);
    if (!r) r = consumeToken(b, SD_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // {  external-clause
  // |  global-clause
  // |  block-contains-clause
  // |  record-clause
  // |  label-records-clause
  // |  value-of-clause
  // |  data-records-clause
  // |  linage-clause
  // |  recording-mode-clause
  // |  code-set-clause  }*
  public static boolean file_and_sort_description_entry_clauses(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_and_sort_description_entry_clauses")) return false;
    Marker m = enter_section_(b, l, _NONE_, FILE_AND_SORT_DESCRIPTION_ENTRY_CLAUSES, "<file and sort description entry clauses>");
    while (true) {
      int c = current_position_(b);
      if (!file_and_sort_description_entry_clauses_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "file_and_sort_description_entry_clauses", c)) break;
    }
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  // external-clause
  // |  global-clause
  // |  block-contains-clause
  // |  record-clause
  // |  label-records-clause
  // |  value-of-clause
  // |  data-records-clause
  // |  linage-clause
  // |  recording-mode-clause
  // |  code-set-clause
  private static boolean file_and_sort_description_entry_clauses_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_and_sort_description_entry_clauses_0")) return false;
    boolean r;
    r = external_clause(b, l + 1);
    if (!r) r = global_clause(b, l + 1);
    if (!r) r = block_contains_clause(b, l + 1);
    if (!r) r = record_clause(b, l + 1);
    if (!r) r = label_records_clause(b, l + 1);
    if (!r) r = value_of_clause(b, l + 1);
    if (!r) r = data_records_clause(b, l + 1);
    if (!r) r = linage_clause(b, l + 1);
    if (!r) r = recording_mode_clause(b, l + 1);
    if (!r) r = code_set_clause(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // (	select-clause assign-clause
  //     (file-control-entry_added1) DOT)|(select-clause assign-clause ( file-control-entry_added2 ) DOT)| (select-clause assign-clause(file-control-entry_added3) DOT)
  public static boolean file_control_entry(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry")) return false;
    if (!nextTokenIs(b, SELECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_0(b, l + 1);
    if (!r) r = file_control_entry_1(b, l + 1);
    if (!r) r = file_control_entry_2(b, l + 1);
    exit_section_(b, m, FILE_CONTROL_ENTRY, r);
    return r;
  }

  // select-clause assign-clause
  //     (file-control-entry_added1) DOT
  private static boolean file_control_entry_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = select_clause(b, l + 1);
    r = r && assign_clause(b, l + 1);
    r = r && file_control_entry_0_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // (file-control-entry_added1)
  private static boolean file_control_entry_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // select-clause assign-clause ( file-control-entry_added2 ) DOT
  private static boolean file_control_entry_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = select_clause(b, l + 1);
    r = r && assign_clause(b, l + 1);
    r = r && file_control_entry_1_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( file-control-entry_added2 )
  private static boolean file_control_entry_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // select-clause assign-clause(file-control-entry_added3) DOT
  private static boolean file_control_entry_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = select_clause(b, l + 1);
    r = r && assign_clause(b, l + 1);
    r = r && file_control_entry_2_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // (file-control-entry_added3)
  private static boolean file_control_entry_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_2_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // reserve-clause
  //                              | [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ] SEQUENTIAL_KEYWORD
  //                              |  padding-character-clause
  //                              |  record-delimiter-clause
  //                              |  ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] SEQUENTIAL_KEYWORD
  //                              |  password-clause
  //                              |  file-status-clause
  public static boolean file_control_entry_added1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FILE_CONTROL_ENTRY_ADDED_1, "<file control entry added 1>");
    r = reserve_clause(b, l + 1);
    if (!r) r = file_control_entry_added1_1(b, l + 1);
    if (!r) r = padding_character_clause(b, l + 1);
    if (!r) r = record_delimiter_clause(b, l + 1);
    if (!r) r = file_control_entry_added1_4(b, l + 1);
    if (!r) r = password_clause(b, l + 1);
    if (!r) r = file_status_clause(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ] SEQUENTIAL_KEYWORD
  private static boolean file_control_entry_added1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added1_1_0(b, l + 1);
    r = r && consumeToken(b, SEQUENTIAL_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ]
  private static boolean file_control_entry_added1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_1_0")) return false;
    file_control_entry_added1_1_0_0(b, l + 1);
    return true;
  }

  // ORGANIZATION_KEYWORD [ IS_KEYWORD ]
  private static boolean file_control_entry_added1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ORGANIZATION_KEYWORD);
    r = r && file_control_entry_added1_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added1_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_1_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] SEQUENTIAL_KEYWORD
  private static boolean file_control_entry_added1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ACCESS_KEYWORD);
    r = r && file_control_entry_added1_4_1(b, l + 1);
    r = r && file_control_entry_added1_4_2(b, l + 1);
    r = r && consumeToken(b, SEQUENTIAL_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ MODE_KEYWORD ]
  private static boolean file_control_entry_added1_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_4_1")) return false;
    consumeToken(b, MODE_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added1_4_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added1_4_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // reserve-clause
  //                               |  ORGANIZATION_KEYWORD [ IS_KEYWORD ]  RELATIVE_KEYWORD
  //                               |  ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] ( SEQUENTIAL_KEYWORD [ relative-key-clause ] | ( RANDOM_KEYWORD | DYNAMIC_KEYWORD ) relative-key-clause )
  //                               | password-clause
  //                               |  file-status-clause
  public static boolean file_control_entry_added2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FILE_CONTROL_ENTRY_ADDED_2, "<file control entry added 2>");
    r = reserve_clause(b, l + 1);
    if (!r) r = file_control_entry_added2_1(b, l + 1);
    if (!r) r = file_control_entry_added2_2(b, l + 1);
    if (!r) r = password_clause(b, l + 1);
    if (!r) r = file_status_clause(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ORGANIZATION_KEYWORD [ IS_KEYWORD ]  RELATIVE_KEYWORD
  private static boolean file_control_entry_added2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ORGANIZATION_KEYWORD);
    r = r && file_control_entry_added2_1_1(b, l + 1);
    r = r && consumeToken(b, RELATIVE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added2_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_1_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] ( SEQUENTIAL_KEYWORD [ relative-key-clause ] | ( RANDOM_KEYWORD | DYNAMIC_KEYWORD ) relative-key-clause )
  private static boolean file_control_entry_added2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ACCESS_KEYWORD);
    r = r && file_control_entry_added2_2_1(b, l + 1);
    r = r && file_control_entry_added2_2_2(b, l + 1);
    r = r && file_control_entry_added2_2_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ MODE_KEYWORD ]
  private static boolean file_control_entry_added2_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_1")) return false;
    consumeToken(b, MODE_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added2_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // SEQUENTIAL_KEYWORD [ relative-key-clause ] | ( RANDOM_KEYWORD | DYNAMIC_KEYWORD ) relative-key-clause
  private static boolean file_control_entry_added2_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added2_2_3_0(b, l + 1);
    if (!r) r = file_control_entry_added2_2_3_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // SEQUENTIAL_KEYWORD [ relative-key-clause ]
  private static boolean file_control_entry_added2_2_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SEQUENTIAL_KEYWORD);
    r = r && file_control_entry_added2_2_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ relative-key-clause ]
  private static boolean file_control_entry_added2_2_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_3_0_1")) return false;
    relative_key_clause(b, l + 1);
    return true;
  }

  // ( RANDOM_KEYWORD | DYNAMIC_KEYWORD ) relative-key-clause
  private static boolean file_control_entry_added2_2_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added2_2_3_1_0(b, l + 1);
    r = r && relative_key_clause(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // RANDOM_KEYWORD | DYNAMIC_KEYWORD
  private static boolean file_control_entry_added2_2_3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added2_2_3_1_0")) return false;
    boolean r;
    r = consumeToken(b, RANDOM_KEYWORD);
    if (!r) r = consumeToken(b, DYNAMIC_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // reserve-clause
  //                               | [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ] INDEXED_KEYWORD
  //                               |  ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] ( SEQUENTIAL_KEYWORD | RANDOM_KEYWORD | DYNAMIC_KEYWORD )
  //                               | record-key-clause
  //                               |  password-clause
  //                               | { alternate-record-key-clause }+
  //                               |  file-status-clause
  public static boolean file_control_entry_added3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FILE_CONTROL_ENTRY_ADDED_3, "<file control entry added 3>");
    r = reserve_clause(b, l + 1);
    if (!r) r = file_control_entry_added3_1(b, l + 1);
    if (!r) r = file_control_entry_added3_2(b, l + 1);
    if (!r) r = record_key_clause(b, l + 1);
    if (!r) r = password_clause(b, l + 1);
    if (!r) r = file_control_entry_added3_5(b, l + 1);
    if (!r) r = file_status_clause(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ] INDEXED_KEYWORD
  private static boolean file_control_entry_added3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added3_1_0(b, l + 1);
    r = r && consumeToken(b, INDEXED_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ORGANIZATION_KEYWORD [ IS_KEYWORD ] ]
  private static boolean file_control_entry_added3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_1_0")) return false;
    file_control_entry_added3_1_0_0(b, l + 1);
    return true;
  }

  // ORGANIZATION_KEYWORD [ IS_KEYWORD ]
  private static boolean file_control_entry_added3_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ORGANIZATION_KEYWORD);
    r = r && file_control_entry_added3_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added3_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_1_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // ACCESS_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] ( SEQUENTIAL_KEYWORD | RANDOM_KEYWORD | DYNAMIC_KEYWORD )
  private static boolean file_control_entry_added3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ACCESS_KEYWORD);
    r = r && file_control_entry_added3_2_1(b, l + 1);
    r = r && file_control_entry_added3_2_2(b, l + 1);
    r = r && file_control_entry_added3_2_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ MODE_KEYWORD ]
  private static boolean file_control_entry_added3_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_2_1")) return false;
    consumeToken(b, MODE_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean file_control_entry_added3_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_2_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // SEQUENTIAL_KEYWORD | RANDOM_KEYWORD | DYNAMIC_KEYWORD
  private static boolean file_control_entry_added3_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_2_3")) return false;
    boolean r;
    r = consumeToken(b, SEQUENTIAL_KEYWORD);
    if (!r) r = consumeToken(b, RANDOM_KEYWORD);
    if (!r) r = consumeToken(b, DYNAMIC_KEYWORD);
    return r;
  }

  // { alternate-record-key-clause }+
  private static boolean file_control_entry_added3_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry_added3_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!file_control_entry_added3_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "file_control_entry_added3_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { alternate-record-key-clause }
  private static boolean file_control_entry_added3_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_entry_added3_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alternate_record_key_clause(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // FILE_CONTROL_KEYWORD DOT
  // { file-control-entry }*
  public static boolean file_control_paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_paragraph")) return false;
    if (!nextTokenIs(b, FILE_CONTROL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, FILE_CONTROL_KEYWORD, DOT);
    r = r && file_control_paragraph_2(b, l + 1);
    exit_section_(b, m, FILE_CONTROL_PARAGRAPH, r);
    return r;
  }

  // { file-control-entry }*
  private static boolean file_control_paragraph_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_paragraph_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!file_control_paragraph_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "file_control_paragraph_2", c)) break;
    }
    return true;
  }

  // { file-control-entry }
  private static boolean file_control_paragraph_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_control_paragraph_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_control_entry(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean file_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, FILE_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // [ FILE_KEYWORD ] STATUS_KEYWORD [ IS_KEYWORD ] qualified-data-name [ qualified-data-name ]
  public static boolean file_status_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_status_clause")) return false;
    if (!nextTokenIs(b, "<file status clause>", FILE_KEYWORD, STATUS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, FILE_STATUS_CLAUSE, "<file status clause>");
    r = file_status_clause_0(b, l + 1);
    r = r && consumeToken(b, STATUS_KEYWORD);
    r = r && file_status_clause_2(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    r = r && file_status_clause_4(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ FILE_KEYWORD ]
  private static boolean file_status_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_status_clause_0")) return false;
    consumeToken(b, FILE_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean file_status_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_status_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ qualified-data-name ]
  private static boolean file_status_clause_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "file_status_clause_4")) return false;
    qualified_data_name(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // [ IS_KEYWORD ] GLOBAL_KEYWORD
  public static boolean global_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "global_clause")) return false;
    if (!nextTokenIs(b, "<global clause>", GLOBAL_KEYWORD, IS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, GLOBAL_CLAUSE, "<global clause>");
    r = global_clause_0(b, l + 1);
    r = r && consumeToken(b, GLOBAL_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean global_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "global_clause_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // go-to-statement_1| go-to-statement_2 |go-to-statement_3
  public static boolean go_to_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement")) return false;
    if (!nextTokenIs(b, GO_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = go_to_statement_1(b, l + 1);
    if (!r) r = go_to_statement_2(b, l + 1);
    if (!r) r = go_to_statement_3(b, l + 1);
    exit_section_(b, m, GO_TO_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // GO_KEYWORD [ TO_KEYWORD ] procedure-name
  public static boolean go_to_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_1")) return false;
    if (!nextTokenIs(b, GO_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GO_KEYWORD);
    r = r && go_to_statement_1_1(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, GO_TO_STATEMENT_1, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean go_to_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_1_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // GO_KEYWORD [ TO_KEYWORD ] MORE_LABELS_KEYWORD
  public static boolean go_to_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_2")) return false;
    if (!nextTokenIs(b, GO_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GO_KEYWORD);
    r = r && go_to_statement_2_1(b, l + 1);
    r = r && consumeToken(b, MORE_LABELS_KEYWORD);
    exit_section_(b, m, GO_TO_STATEMENT_2, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean go_to_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_2_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // GO_KEYWORD [ TO_KEYWORD ] { procedure-name }+ DEPENDING_KEYWORD [ ON_KEYWORD ]
  // identifier
  public static boolean go_to_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_3")) return false;
    if (!nextTokenIs(b, GO_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GO_KEYWORD);
    r = r && go_to_statement_3_1(b, l + 1);
    r = r && go_to_statement_3_2(b, l + 1);
    r = r && consumeToken(b, DEPENDING_KEYWORD);
    r = r && go_to_statement_3_4(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, GO_TO_STATEMENT_3, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean go_to_statement_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_3_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // { procedure-name }+
  private static boolean go_to_statement_3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_3_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = go_to_statement_3_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!go_to_statement_3_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "go_to_statement_3_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { procedure-name }
  private static boolean go_to_statement_3_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_3_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean go_to_statement_3_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "go_to_statement_3_4")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // GOBACK_KEYWORD
  public static boolean goback_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "goback_statement")) return false;
    if (!nextTokenIs(b, GOBACK_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GOBACK_KEYWORD);
    exit_section_(b, m, GOBACK_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // I_O_CONTROL_KEYWORD DOT [ { ( qsam-or-sam-i-o-control-entries | vsam-i-o-control-entries ) }+ DOT ]
  // [ sort-merge-i-o-control-entries DOT ]
  public static boolean i_o_control_paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph")) return false;
    if (!nextTokenIs(b, I_O_CONTROL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, I_O_CONTROL_KEYWORD, DOT);
    r = r && i_o_control_paragraph_2(b, l + 1);
    r = r && i_o_control_paragraph_3(b, l + 1);
    exit_section_(b, m, I_O_CONTROL_PARAGRAPH, r);
    return r;
  }

  // [ { ( qsam-or-sam-i-o-control-entries | vsam-i-o-control-entries ) }+ DOT ]
  private static boolean i_o_control_paragraph_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_2")) return false;
    i_o_control_paragraph_2_0(b, l + 1);
    return true;
  }

  // { ( qsam-or-sam-i-o-control-entries | vsam-i-o-control-entries ) }+ DOT
  private static boolean i_o_control_paragraph_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = i_o_control_paragraph_2_0_0(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( qsam-or-sam-i-o-control-entries | vsam-i-o-control-entries ) }+
  private static boolean i_o_control_paragraph_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = i_o_control_paragraph_2_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!i_o_control_paragraph_2_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "i_o_control_paragraph_2_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // qsam-or-sam-i-o-control-entries | vsam-i-o-control-entries
  private static boolean i_o_control_paragraph_2_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_2_0_0_0")) return false;
    boolean r;
    r = qsam_or_sam_i_o_control_entries(b, l + 1);
    if (!r) r = vsam_i_o_control_entries(b, l + 1);
    return r;
  }

  // [ sort-merge-i-o-control-entries DOT ]
  private static boolean i_o_control_paragraph_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_3")) return false;
    i_o_control_paragraph_3_0(b, l + 1);
    return true;
  }

  // sort-merge-i-o-control-entries DOT
  private static boolean i_o_control_paragraph_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "i_o_control_paragraph_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_merge_i_o_control_entries(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // identification-division-content_added*
  public static boolean identification_division_content(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content")) return false;
    Marker m = enter_section_(b, l, _NONE_, IDENTIFICATION_DIVISION_CONTENT, "<identification division content>");
    while (true) {
      int c = current_position_(b);
      if (!identification_division_content_added(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content", c)) break;
    }
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // AUTHOR_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  //                                         |  INSTALLATION_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  //                                         |  DATE_WRITTEN_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  //                                         |  DATE_COMPILED_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  //                                         |  SECURITY_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  public static boolean identification_division_content_added(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, IDENTIFICATION_DIVISION_CONTENT_ADDED, "<identification division content added>");
    r = identification_division_content_added_0(b, l + 1);
    if (!r) r = identification_division_content_added_1(b, l + 1);
    if (!r) r = identification_division_content_added_2(b, l + 1);
    if (!r) r = identification_division_content_added_3(b, l + 1);
    if (!r) r = identification_division_content_added_4(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // AUTHOR_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, AUTHOR_KEYWORD);
    r = r && identification_division_content_added_0_1(b, l + 1);
    r = r && identification_division_content_added_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DOT ]
  private static boolean identification_division_content_added_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_0_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_0_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!consumeToken(b, COMMENT_ENTRY)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content_added_0_2", c)) break;
    }
    return true;
  }

  // INSTALLATION_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INSTALLATION_KEYWORD);
    r = r && identification_division_content_added_1_1(b, l + 1);
    r = r && identification_division_content_added_1_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DOT ]
  private static boolean identification_division_content_added_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_1_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_1_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!consumeToken(b, COMMENT_ENTRY)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content_added_1_2", c)) break;
    }
    return true;
  }

  // DATE_WRITTEN_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DATE_WRITTEN_KEYWORD);
    r = r && identification_division_content_added_2_1(b, l + 1);
    r = r && identification_division_content_added_2_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DOT ]
  private static boolean identification_division_content_added_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_2_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_2_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!consumeToken(b, COMMENT_ENTRY)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content_added_2_2", c)) break;
    }
    return true;
  }

  // DATE_COMPILED_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DATE_COMPILED_KEYWORD);
    r = r && identification_division_content_added_3_1(b, l + 1);
    r = r && identification_division_content_added_3_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DOT ]
  private static boolean identification_division_content_added_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_3_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_3_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!consumeToken(b, COMMENT_ENTRY)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content_added_3_2", c)) break;
    }
    return true;
  }

  // SECURITY_KEYWORD [ DOT ] { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SECURITY_KEYWORD);
    r = r && identification_division_content_added_4_1(b, l + 1);
    r = r && identification_division_content_added_4_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DOT ]
  private static boolean identification_division_content_added_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_4_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // { COMMENT_ENTRY }*
  private static boolean identification_division_content_added_4_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identification_division_content_added_4_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!consumeToken(b, COMMENT_ENTRY)) break;
      if (!empty_element_parsed_guard_(b, "identification_division_content_added_4_2", c)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // (qualified-data-name { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*
  // [ LPAREN_KEYWORD leftmost-character-position COLON_KEYWORD [ length ] RPAREN_KEYWORD ])|
  // 	(LINAGE_COUNTER_KEYWORD [ ( IN_KEYWORD | OF_KEYWORD ) file-name ])
  public static boolean identifier(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, IDENTIFIER, "<identifier>");
    r = identifier_0(b, l + 1);
    if (!r) r = identifier_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // qualified-data-name { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*
  // [ LPAREN_KEYWORD leftmost-character-position COLON_KEYWORD [ length ] RPAREN_KEYWORD ]
  private static boolean identifier_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    r = r && identifier_0_1(b, l + 1);
    r = r && identifier_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { LPAREN_KEYWORD subscript RPAREN_KEYWORD }*
  private static boolean identifier_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!identifier_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "identifier_0_1", c)) break;
    }
    return true;
  }

  // LPAREN_KEYWORD subscript RPAREN_KEYWORD
  private static boolean identifier_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && subscript(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LPAREN_KEYWORD leftmost-character-position COLON_KEYWORD [ length ] RPAREN_KEYWORD ]
  private static boolean identifier_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0_2")) return false;
    identifier_0_2_0(b, l + 1);
    return true;
  }

  // LPAREN_KEYWORD leftmost-character-position COLON_KEYWORD [ length ] RPAREN_KEYWORD
  private static boolean identifier_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && leftmost_character_position(b, l + 1);
    r = r && consumeToken(b, COLON_KEYWORD);
    r = r && identifier_0_2_0_3(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ length ]
  private static boolean identifier_0_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_0_2_0_3")) return false;
    length(b, l + 1);
    return true;
  }

  // LINAGE_COUNTER_KEYWORD [ ( IN_KEYWORD | OF_KEYWORD ) file-name ]
  private static boolean identifier_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LINAGE_COUNTER_KEYWORD);
    r = r && identifier_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( IN_KEYWORD | OF_KEYWORD ) file-name ]
  private static boolean identifier_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_1_1")) return false;
    identifier_1_1_0(b, l + 1);
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) file-name
  private static boolean identifier_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier_1_1_0_0(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean identifier_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "identifier_1_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // IF_KEYWORD condition [ THEN_KEYWORD ] ( { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD )
  // [ ELSE_KEYWORD ( { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD ) ] [ END_IF_KEYWORD ]
  public static boolean if_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement")) return false;
    if (!nextTokenIs(b, IF_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, IF_KEYWORD);
    r = r && condition(b, l + 1);
    r = r && if_statement_2(b, l + 1);
    r = r && if_statement_3(b, l + 1);
    r = r && if_statement_4(b, l + 1);
    r = r && if_statement_5(b, l + 1);
    exit_section_(b, m, IF_STATEMENT, r);
    return r;
  }

  // [ THEN_KEYWORD ]
  private static boolean if_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_2")) return false;
    consumeToken(b, THEN_KEYWORD);
    return true;
  }

  // { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD
  private static boolean if_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = if_statement_3_0(b, l + 1);
    if (!r) r = parseTokens(b, 0, NEXT_KEYWORD, SENTENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // { statement }+
  private static boolean if_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = if_statement_3_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!if_statement_3_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "if_statement_3_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { statement }
  private static boolean if_statement_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_3_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ELSE_KEYWORD ( { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD ) ]
  private static boolean if_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_4")) return false;
    if_statement_4_0(b, l + 1);
    return true;
  }

  // ELSE_KEYWORD ( { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD )
  private static boolean if_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ELSE_KEYWORD);
    r = r && if_statement_4_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { statement }+ | NEXT_KEYWORD SENTENCE_KEYWORD
  private static boolean if_statement_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_4_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = if_statement_4_0_1_0(b, l + 1);
    if (!r) r = parseTokens(b, 0, NEXT_KEYWORD, SENTENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // { statement }+
  private static boolean if_statement_4_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_4_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = if_statement_4_0_1_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!if_statement_4_0_1_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "if_statement_4_0_1_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { statement }
  private static boolean if_statement_4_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_4_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ END_IF_KEYWORD ]
  private static boolean if_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "if_statement_5")) return false;
    consumeToken(b, END_IF_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean index_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "index_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, INDEX_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // INITIALIZE_KEYWORD { identifier }+
  // [ REPLACING_KEYWORD { ( ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD ) [ DATA_KEYWORD ] BY_KEYWORD ( identifier | literal ) }+ ]
  public static boolean initialize_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement")) return false;
    if (!nextTokenIs(b, INITIALIZE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INITIALIZE_KEYWORD);
    r = r && initialize_statement_1(b, l + 1);
    r = r && initialize_statement_2(b, l + 1);
    exit_section_(b, m, INITIALIZE_STATEMENT, r);
    return r;
  }

  // { identifier }+
  private static boolean initialize_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = initialize_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!initialize_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "initialize_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { identifier }
  private static boolean initialize_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ REPLACING_KEYWORD { ( ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD ) [ DATA_KEYWORD ] BY_KEYWORD ( identifier | literal ) }+ ]
  private static boolean initialize_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2")) return false;
    initialize_statement_2_0(b, l + 1);
    return true;
  }

  // REPLACING_KEYWORD { ( ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD ) [ DATA_KEYWORD ] BY_KEYWORD ( identifier | literal ) }+
  private static boolean initialize_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REPLACING_KEYWORD);
    r = r && initialize_statement_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD ) [ DATA_KEYWORD ] BY_KEYWORD ( identifier | literal ) }+
  private static boolean initialize_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = initialize_statement_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!initialize_statement_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "initialize_statement_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD ) [ DATA_KEYWORD ] BY_KEYWORD ( identifier | literal )
  private static boolean initialize_statement_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = initialize_statement_2_0_1_0_0(b, l + 1);
    r = r && initialize_statement_2_0_1_0_1(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && initialize_statement_2_0_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ALPHABETIC_KEYWORD | ALPHANUMERIC_KEYWORD | NUMERIC_KEYWORD | ALPHANUMERIC_EDITED_KEYWORD | NUMERIC_EDITED_KEYWORD | DBCS_KEYWORD | EGCS_KEYWORD
  private static boolean initialize_statement_2_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, ALPHABETIC_KEYWORD);
    if (!r) r = consumeToken(b, ALPHANUMERIC_KEYWORD);
    if (!r) r = consumeToken(b, NUMERIC_KEYWORD);
    if (!r) r = consumeToken(b, ALPHANUMERIC_EDITED_KEYWORD);
    if (!r) r = consumeToken(b, NUMERIC_EDITED_KEYWORD);
    if (!r) r = consumeToken(b, DBCS_KEYWORD);
    if (!r) r = consumeToken(b, EGCS_KEYWORD);
    return r;
  }

  // [ DATA_KEYWORD ]
  private static boolean initialize_statement_2_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0_1_0_1")) return false;
    consumeToken(b, DATA_KEYWORD);
    return true;
  }

  // identifier | literal
  private static boolean initialize_statement_2_0_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "initialize_statement_2_0_1_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // INPUT_OUTPUT_KEYWORD SECTION_KEYWORD DOT [ file-control-paragraph ]
  // [ i-o-control-paragraph ]
  public static boolean input_output_section(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "input_output_section")) return false;
    if (!nextTokenIs(b, INPUT_OUTPUT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, INPUT_OUTPUT_KEYWORD, SECTION_KEYWORD, DOT);
    r = r && input_output_section_3(b, l + 1);
    r = r && input_output_section_4(b, l + 1);
    exit_section_(b, m, INPUT_OUTPUT_SECTION, r);
    return r;
  }

  // [ file-control-paragraph ]
  private static boolean input_output_section_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "input_output_section_3")) return false;
    file_control_paragraph(b, l + 1);
    return true;
  }

  // [ i-o-control-paragraph ]
  private static boolean input_output_section_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "input_output_section_4")) return false;
    i_o_control_paragraph(b, l + 1);
    return true;
  }

  /* ********************************************************** */
  // [ SEQUENCE-NUMBER ] INSERT_KEYWORD SEQUENCE-NUMBER_FIELD
  public static boolean insert_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "insert_statement")) return false;
    if (!nextTokenIs(b, "<insert statement>", INSERT_KEYWORD, SEQUENCE_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, INSERT_STATEMENT, "<insert statement>");
    r = insert_statement_0(b, l + 1);
    r = r && consumeTokens(b, 0, INSERT_KEYWORD, SEQUENCE_NUMBER_FIELD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ SEQUENCE-NUMBER ]
  private static boolean insert_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "insert_statement_0")) return false;
    consumeToken(b, SEQUENCE_NUMBER);
    return true;
  }

  /* ********************************************************** */
  // inspect-statement_1| inspect-statement_2| inspect-statement_3| inspect-statement_4
  public static boolean inspect_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement")) return false;
    if (!nextTokenIs(b, INSPECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1(b, l + 1);
    if (!r) r = inspect_statement_2(b, l + 1);
    if (!r) r = inspect_statement_3(b, l + 1);
    if (!r) r = inspect_statement_4(b, l + 1);
    exit_section_(b, m, INSPECT_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // INSPECT_KEYWORD identifier TALLYING_KEYWORD
  // { identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+ }+
  public static boolean inspect_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1")) return false;
    if (!nextTokenIs(b, INSPECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INSPECT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, TALLYING_KEYWORD);
    r = r && inspect_statement_1_3(b, l + 1);
    exit_section_(b, m, INSPECT_STATEMENT_1, r);
    return r;
  }

  // { identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+ }+
  private static boolean inspect_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_1_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && consumeToken(b, FOR_KEYWORD);
    r = r && inspect_statement_1_3_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_1_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_1_3_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_1_3_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_1_3_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0_2_0_0(b, l + 1);
    if (!r) r = inspect_statement_1_3_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD { before-after-phrase }*
  private static boolean inspect_statement_1_3_0_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CHARACTERS_KEYWORD);
    r = r && inspect_statement_1_3_0_2_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_1_3_0_2_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_1_3_0_2_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_1_3_0_2_0_0_1", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_1_3_0_2_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_1_3_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0_2_0_1_0(b, l + 1);
    r = r && inspect_statement_1_3_0_2_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ALL_KEYWORD | LEADING_KEYWORD
  private static boolean inspect_statement_1_3_0_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, ALL_KEYWORD);
    if (!r) r = consumeToken(b, LEADING_KEYWORD);
    return r;
  }

  // { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_1_3_0_2_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0_2_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_1_3_0_2_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_1_3_0_2_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_1_3_0_2_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_1_3_0_2_0_1_1_0_0(b, l + 1);
    r = r && inspect_statement_1_3_0_2_0_1_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_1_3_0_2_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_1_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_1_3_0_2_0_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_1_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_1_3_0_2_0_1_1_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_1_3_0_2_0_1_1_0_1", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_1_3_0_2_0_1_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_1_3_0_2_0_1_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // INSPECT_KEYWORD identifier CONVERTING_KEYWORD ( identifier | literal ) TO_KEYWORD
  // ( identifier | literal ) { before-after-phrase }*
  public static boolean inspect_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_2")) return false;
    if (!nextTokenIs(b, INSPECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INSPECT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, CONVERTING_KEYWORD);
    r = r && inspect_statement_2_3(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && inspect_statement_2_5(b, l + 1);
    r = r && inspect_statement_2_6(b, l + 1);
    exit_section_(b, m, INSPECT_STATEMENT_2, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_2_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_2_5")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_2_6")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_2_6_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_2_6", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // INSPECT_KEYWORD identifier TALLYING_KEYWORD
  // { identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+ }+ REPLACING_KEYWORD
  // { ( CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+ ) }+
  public static boolean inspect_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3")) return false;
    if (!nextTokenIs(b, INSPECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INSPECT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, TALLYING_KEYWORD);
    r = r && inspect_statement_3_3(b, l + 1);
    r = r && consumeToken(b, REPLACING_KEYWORD);
    r = r && inspect_statement_3_5(b, l + 1);
    exit_section_(b, m, INSPECT_STATEMENT_3, r);
    return r;
  }

  // { identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+ }+
  private static boolean inspect_statement_3_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_3_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier FOR_KEYWORD { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_3_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && consumeToken(b, FOR_KEYWORD);
    r = r && inspect_statement_3_3_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_3_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_3_3_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_3_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_3_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0_2_0_0(b, l + 1);
    if (!r) r = inspect_statement_3_3_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD { before-after-phrase }*
  private static boolean inspect_statement_3_3_0_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, CHARACTERS_KEYWORD);
    r = r && inspect_statement_3_3_0_2_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_3_3_0_2_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_3_3_0_2_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_3_0_2_0_0_1", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_3_3_0_2_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( ALL_KEYWORD | LEADING_KEYWORD ) { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_3_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0_2_0_1_0(b, l + 1);
    r = r && inspect_statement_3_3_0_2_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ALL_KEYWORD | LEADING_KEYWORD
  private static boolean inspect_statement_3_3_0_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, ALL_KEYWORD);
    if (!r) r = consumeToken(b, LEADING_KEYWORD);
    return r;
  }

  // { ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_3_0_2_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0_2_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_3_3_0_2_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_3_0_2_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_3_3_0_2_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_3_0_2_0_1_1_0_0(b, l + 1);
    r = r && inspect_statement_3_3_0_2_0_1_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_3_3_0_2_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_1_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_3_3_0_2_0_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_1_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_3_3_0_2_0_1_1_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_3_0_2_0_1_1_0_1", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_3_3_0_2_0_1_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_3_0_2_0_1_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_3_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_3_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_5_0_0(b, l + 1);
    if (!r) r = inspect_statement_3_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_3_5_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, CHARACTERS_KEYWORD, BY_KEYWORD);
    r = r && inspect_statement_3_5_0_0_2(b, l + 1);
    r = r && inspect_statement_3_5_0_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_3_5_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_3_5_0_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_3_5_0_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_5_0_0_3", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_3_5_0_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_5_0_1_0(b, l + 1);
    r = r && inspect_statement_3_5_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD
  private static boolean inspect_statement_3_5_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, ALL_KEYWORD);
    if (!r) r = consumeToken(b, LEADING_KEYWORD);
    if (!r) r = consumeToken(b, FIRST_KEYWORD);
    return r;
  }

  // { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_3_5_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_5_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_3_5_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_5_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_3_5_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_3_5_0_1_1_0_0(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && inspect_statement_3_5_0_1_1_0_2(b, l + 1);
    r = r && inspect_statement_3_5_0_1_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_3_5_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_3_5_0_1_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_3_5_0_1_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_3_5_0_1_1_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_3_5_0_1_1_0_3", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_3_5_0_1_1_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_3_5_0_1_1_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // INSPECT_KEYWORD identifier REPLACING_KEYWORD
  // { ( CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+ ) }+
  public static boolean inspect_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4")) return false;
    if (!nextTokenIs(b, INSPECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INSPECT_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, REPLACING_KEYWORD);
    r = r && inspect_statement_4_3(b, l + 1);
    exit_section_(b, m, INSPECT_STATEMENT_4, r);
    return r;
  }

  // { ( CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+ ) }+
  private static boolean inspect_statement_4_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_4_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_4_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_4_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }* | ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_4_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_4_3_0_0(b, l + 1);
    if (!r) r = inspect_statement_4_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // CHARACTERS_KEYWORD BY_KEYWORD ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_4_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, CHARACTERS_KEYWORD, BY_KEYWORD);
    r = r && inspect_statement_4_3_0_0_2(b, l + 1);
    r = r && inspect_statement_4_3_0_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_4_3_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_4_3_0_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_4_3_0_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_4_3_0_0_3", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_4_3_0_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD ) { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_4_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_4_3_0_1_0(b, l + 1);
    r = r && inspect_statement_4_3_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ALL_KEYWORD | LEADING_KEYWORD | FIRST_KEYWORD
  private static boolean inspect_statement_4_3_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, ALL_KEYWORD);
    if (!r) r = consumeToken(b, LEADING_KEYWORD);
    if (!r) r = consumeToken(b, FIRST_KEYWORD);
    return r;
  }

  // { ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }* }+
  private static boolean inspect_statement_4_3_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_4_3_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!inspect_statement_4_3_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_4_3_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // ( identifier | literal ) BY_KEYWORD ( identifier | literal ) { before-after-phrase }*
  private static boolean inspect_statement_4_3_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = inspect_statement_4_3_0_1_1_0_0(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && inspect_statement_4_3_0_1_1_0_2(b, l + 1);
    r = r && inspect_statement_4_3_0_1_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_4_3_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean inspect_statement_4_3_0_1_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { before-after-phrase }*
  private static boolean inspect_statement_4_3_0_1_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1_0_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!inspect_statement_4_3_0_1_1_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "inspect_statement_4_3_0_1_1_0_3", c)) break;
    }
    return true;
  }

  // { before-after-phrase }
  private static boolean inspect_statement_4_3_0_1_1_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "inspect_statement_4_3_0_1_1_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = before_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // ( JUSTIFIED_KEYWORD | JUST_KEYWORD ) [ RIGHT_KEYWORD ]
  public static boolean justified_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "justified_clause")) return false;
    if (!nextTokenIs(b, "<justified clause>", JUSTIFIED_KEYWORD, JUST_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, JUSTIFIED_CLAUSE, "<justified clause>");
    r = justified_clause_0(b, l + 1);
    r = r && justified_clause_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // JUSTIFIED_KEYWORD | JUST_KEYWORD
  private static boolean justified_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "justified_clause_0")) return false;
    boolean r;
    r = consumeToken(b, JUSTIFIED_KEYWORD);
    if (!r) r = consumeToken(b, JUST_KEYWORD);
    return r;
  }

  // [ RIGHT_KEYWORD ]
  private static boolean justified_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "justified_clause_1")) return false;
    consumeToken(b, RIGHT_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // LABEL_KEYWORD ( RECORD_KEYWORD [ IS_KEYWORD ] | RECORDS_KEYWORD [ ARE_KEYWORD ] ) ( STANDARD_KEYWORD | OMITTED_KEYWORD | { data-name }+ )
  public static boolean label_records_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause")) return false;
    if (!nextTokenIs(b, LABEL_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LABEL_KEYWORD);
    r = r && label_records_clause_1(b, l + 1);
    r = r && label_records_clause_2(b, l + 1);
    exit_section_(b, m, LABEL_RECORDS_CLAUSE, r);
    return r;
  }

  // RECORD_KEYWORD [ IS_KEYWORD ] | RECORDS_KEYWORD [ ARE_KEYWORD ]
  private static boolean label_records_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = label_records_clause_1_0(b, l + 1);
    if (!r) r = label_records_clause_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // RECORD_KEYWORD [ IS_KEYWORD ]
  private static boolean label_records_clause_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORD_KEYWORD);
    r = r && label_records_clause_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean label_records_clause_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_1_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // RECORDS_KEYWORD [ ARE_KEYWORD ]
  private static boolean label_records_clause_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORDS_KEYWORD);
    r = r && label_records_clause_1_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ARE_KEYWORD ]
  private static boolean label_records_clause_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_1_1_1")) return false;
    consumeToken(b, ARE_KEYWORD);
    return true;
  }

  // STANDARD_KEYWORD | OMITTED_KEYWORD | { data-name }+
  private static boolean label_records_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, STANDARD_KEYWORD);
    if (!r) r = consumeToken(b, OMITTED_KEYWORD);
    if (!r) r = label_records_clause_2_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }+
  private static boolean label_records_clause_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_2_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = label_records_clause_2_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!label_records_clause_2_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "label_records_clause_2_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }
  private static boolean label_records_clause_2_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "label_records_clause_2_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // SYSTEM_NAME
  public static boolean language_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "language_name")) return false;
    if (!nextTokenIs(b, SYSTEM_NAME)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYSTEM_NAME);
    exit_section_(b, m, LANGUAGE_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // arithmetic-expression
  public static boolean leftmost_character_position(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "leftmost_character_position")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, LEFTMOST_CHARACTER_POSITION, "<leftmost character position>");
    r = arithmetic_expression(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // arithmetic-expression
  public static boolean length(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "length")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, LENGTH, "<length>");
    r = arithmetic_expression(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean library_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "library_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, LIBRARY_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // LINAGE_KEYWORD [ IS_KEYWORD ] ( data-name | integer ) [ LINES_KEYWORD ] linage-footing-phrase
  public static boolean linage_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_clause")) return false;
    if (!nextTokenIs(b, LINAGE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LINAGE_KEYWORD);
    r = r && linage_clause_1(b, l + 1);
    r = r && linage_clause_2(b, l + 1);
    r = r && linage_clause_3(b, l + 1);
    r = r && linage_footing_phrase(b, l + 1);
    exit_section_(b, m, LINAGE_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean linage_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // data-name | integer
  private static boolean linage_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_clause_2")) return false;
    boolean r;
    r = data_name(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // [ LINES_KEYWORD ]
  private static boolean linage_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_clause_3")) return false;
    consumeToken(b, LINES_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // [ [ WITH_KEYWORD ] FOOTING_KEYWORD [ AT_KEYWORD ] ( data-name | integer ) ] [ [ LINES_KEYWORD ] [ AT_KEYWORD ] TOP_KEYWORD ( data-name | integer ) ]
  // [ [ LINES_KEYWORD ] [ AT_KEYWORD ] BOTTOM_KEYWORD ( data-name | integer ) ]
  public static boolean linage_footing_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, LINAGE_FOOTING_PHRASE, "<linage footing phrase>");
    r = linage_footing_phrase_0(b, l + 1);
    r = r && linage_footing_phrase_1(b, l + 1);
    r = r && linage_footing_phrase_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ [ WITH_KEYWORD ] FOOTING_KEYWORD [ AT_KEYWORD ] ( data-name | integer ) ]
  private static boolean linage_footing_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_0")) return false;
    linage_footing_phrase_0_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] FOOTING_KEYWORD [ AT_KEYWORD ] ( data-name | integer )
  private static boolean linage_footing_phrase_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = linage_footing_phrase_0_0_0(b, l + 1);
    r = r && consumeToken(b, FOOTING_KEYWORD);
    r = r && linage_footing_phrase_0_0_2(b, l + 1);
    r = r && linage_footing_phrase_0_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean linage_footing_phrase_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_0_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // [ AT_KEYWORD ]
  private static boolean linage_footing_phrase_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_0_0_2")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // data-name | integer
  private static boolean linage_footing_phrase_0_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_0_0_3")) return false;
    boolean r;
    r = data_name(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // [ [ LINES_KEYWORD ] [ AT_KEYWORD ] TOP_KEYWORD ( data-name | integer ) ]
  private static boolean linage_footing_phrase_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_1")) return false;
    linage_footing_phrase_1_0(b, l + 1);
    return true;
  }

  // [ LINES_KEYWORD ] [ AT_KEYWORD ] TOP_KEYWORD ( data-name | integer )
  private static boolean linage_footing_phrase_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = linage_footing_phrase_1_0_0(b, l + 1);
    r = r && linage_footing_phrase_1_0_1(b, l + 1);
    r = r && consumeToken(b, TOP_KEYWORD);
    r = r && linage_footing_phrase_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LINES_KEYWORD ]
  private static boolean linage_footing_phrase_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_1_0_0")) return false;
    consumeToken(b, LINES_KEYWORD);
    return true;
  }

  // [ AT_KEYWORD ]
  private static boolean linage_footing_phrase_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_1_0_1")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // data-name | integer
  private static boolean linage_footing_phrase_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_1_0_3")) return false;
    boolean r;
    r = data_name(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // [ [ LINES_KEYWORD ] [ AT_KEYWORD ] BOTTOM_KEYWORD ( data-name | integer ) ]
  private static boolean linage_footing_phrase_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_2")) return false;
    linage_footing_phrase_2_0(b, l + 1);
    return true;
  }

  // [ LINES_KEYWORD ] [ AT_KEYWORD ] BOTTOM_KEYWORD ( data-name | integer )
  private static boolean linage_footing_phrase_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = linage_footing_phrase_2_0_0(b, l + 1);
    r = r && linage_footing_phrase_2_0_1(b, l + 1);
    r = r && consumeToken(b, BOTTOM_KEYWORD);
    r = r && linage_footing_phrase_2_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ LINES_KEYWORD ]
  private static boolean linage_footing_phrase_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_2_0_0")) return false;
    consumeToken(b, LINES_KEYWORD);
    return true;
  }

  // [ AT_KEYWORD ]
  private static boolean linage_footing_phrase_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_2_0_1")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // data-name | integer
  private static boolean linage_footing_phrase_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "linage_footing_phrase_2_0_3")) return false;
    boolean r;
    r = data_name(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  /* ********************************************************** */
  // nonnumeric | numeric | dbcs | figurative-constant
  public static boolean literal(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "literal")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, LITERAL, "<literal>");
    r = consumeToken(b, NONNUMERIC);
    if (!r) r = consumeToken(b, NUMERIC);
    if (!r) r = consumeToken(b, DBCS);
    if (!r) r = figurative_constant(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // MERGE_KEYWORD file-name { [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+ }+
  // [ [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ] USING_KEYWORD file-name { file-name }+
  // ( OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] | GIVING_KEYWORD { file-name }+ )
  public static boolean merge_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement")) return false;
    if (!nextTokenIs(b, MERGE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MERGE_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && merge_statement_2(b, l + 1);
    r = r && merge_statement_3(b, l + 1);
    r = r && consumeToken(b, USING_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && merge_statement_6(b, l + 1);
    r = r && merge_statement_7(b, l + 1);
    exit_section_(b, m, MERGE_STATEMENT, r);
    return r;
  }

  // { [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+ }+
  private static boolean merge_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!merge_statement_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "merge_statement_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+
  private static boolean merge_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_2_0_0(b, l + 1);
    r = r && merge_statement_2_0_1(b, l + 1);
    r = r && merge_statement_2_0_2(b, l + 1);
    r = r && merge_statement_2_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean merge_statement_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // ASCENDING_KEYWORD | DESCENDING_KEYWORD
  private static boolean merge_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0_1")) return false;
    boolean r;
    r = consumeToken(b, ASCENDING_KEYWORD);
    if (!r) r = consumeToken(b, DESCENDING_KEYWORD);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean merge_statement_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // { qualified-data-name }+
  private static boolean merge_statement_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_2_0_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!merge_statement_2_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "merge_statement_2_0_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { qualified-data-name }
  private static boolean merge_statement_2_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_2_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ]
  private static boolean merge_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_3")) return false;
    merge_statement_3_0(b, l + 1);
    return true;
  }

  // [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name
  private static boolean merge_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_3_0_0(b, l + 1);
    r = r && consumeToken(b, SEQUENCE_KEYWORD);
    r = r && merge_statement_3_0_2(b, l + 1);
    r = r && alphabet_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ COLLATING_KEYWORD ]
  private static boolean merge_statement_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_3_0_0")) return false;
    consumeToken(b, COLLATING_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean merge_statement_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_3_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // { file-name }+
  private static boolean merge_statement_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_6")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_6_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!merge_statement_6_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "merge_statement_6", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean merge_statement_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] | GIVING_KEYWORD { file-name }+
  private static boolean merge_statement_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_7_0(b, l + 1);
    if (!r) r = merge_statement_7_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean merge_statement_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, OUTPUT_KEYWORD, PROCEDURE_KEYWORD);
    r = r && merge_statement_7_0_2(b, l + 1);
    r = r && procedure_name(b, l + 1);
    r = r && merge_statement_7_0_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean merge_statement_7_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean merge_statement_7_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_0_4")) return false;
    merge_statement_7_0_4_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean merge_statement_7_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_7_0_4_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean merge_statement_7_0_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_0_4_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // GIVING_KEYWORD { file-name }+
  private static boolean merge_statement_7_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GIVING_KEYWORD);
    r = r && merge_statement_7_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean merge_statement_7_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = merge_statement_7_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!merge_statement_7_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "merge_statement_7_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean merge_statement_7_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "merge_statement_7_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean mnemonic_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mnemonic_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, MNEMONIC_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // MODE_F_KEYWORD | MODE_V_KEYWORD | MODE_U_KEYWORD | MODE_S_KEYWORD
  public static boolean mode(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "mode")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, MODE, "<mode>");
    r = consumeToken(b, MODE_F_KEYWORD);
    if (!r) r = consumeToken(b, MODE_V_KEYWORD);
    if (!r) r = consumeToken(b, MODE_U_KEYWORD);
    if (!r) r = consumeToken(b, MODE_S_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // move-statement_1|move-statement_2
  public static boolean move_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement")) return false;
    if (!nextTokenIs(b, MOVE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_statement_1(b, l + 1);
    if (!r) r = move_statement_2(b, l + 1);
    exit_section_(b, m, MOVE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // MOVE_KEYWORD ( identifier | literal ) TO_KEYWORD { identifier }+
  public static boolean move_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_1")) return false;
    if (!nextTokenIs(b, MOVE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MOVE_KEYWORD);
    r = r && move_statement_1_1(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && move_statement_1_3(b, l + 1);
    exit_section_(b, m, MOVE_STATEMENT_1, r);
    return r;
  }

  // identifier | literal
  private static boolean move_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_1_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier }+
  private static boolean move_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_statement_1_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!move_statement_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "move_statement_1_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { identifier }
  private static boolean move_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // MOVE_KEYWORD ( CORRESPONDING_KEYWORD | CORR_KEYWORD ) identifier TO_KEYWORD { identifier }+
  public static boolean move_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_2")) return false;
    if (!nextTokenIs(b, MOVE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MOVE_KEYWORD);
    r = r && move_statement_2_1(b, l + 1);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && move_statement_2_4(b, l + 1);
    exit_section_(b, m, MOVE_STATEMENT_2, r);
    return r;
  }

  // CORRESPONDING_KEYWORD | CORR_KEYWORD
  private static boolean move_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_2_1")) return false;
    boolean r;
    r = consumeToken(b, CORRESPONDING_KEYWORD);
    if (!r) r = consumeToken(b, CORR_KEYWORD);
    return r;
  }

  // { identifier }+
  private static boolean move_statement_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_2_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = move_statement_2_4_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!move_statement_2_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "move_statement_2_4", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { identifier }
  private static boolean move_statement_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "move_statement_2_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // multiply-statement_1| multiply-statement_2
  public static boolean multiply_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement")) return false;
    if (!nextTokenIs(b, MULTIPLY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = multiply_statement_1(b, l + 1);
    if (!r) r = multiply_statement_2(b, l + 1);
    exit_section_(b, m, MULTIPLY_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // MULTIPLY_KEYWORD ( identifier | literal ) BY_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_MULTIPLY_KEYWORD ]
  public static boolean multiply_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1")) return false;
    if (!nextTokenIs(b, MULTIPLY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MULTIPLY_KEYWORD);
    r = r && multiply_statement_1_1(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && multiply_statement_1_3(b, l + 1);
    r = r && multiply_statement_1_4(b, l + 1);
    r = r && multiply_statement_1_5(b, l + 1);
    r = r && multiply_statement_1_6(b, l + 1);
    exit_section_(b, m, MULTIPLY_STATEMENT_1, r);
    return r;
  }

  // identifier | literal
  private static boolean multiply_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean multiply_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = multiply_statement_1_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!multiply_statement_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "multiply_statement_1_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean multiply_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && multiply_statement_1_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean multiply_statement_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_3_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean multiply_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_4")) return false;
    multiply_statement_1_4_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean multiply_statement_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = multiply_statement_1_4_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean multiply_statement_1_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_4_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean multiply_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_5")) return false;
    multiply_statement_1_5_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean multiply_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && multiply_statement_1_5_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean multiply_statement_1_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_5_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_MULTIPLY_KEYWORD ]
  private static boolean multiply_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_1_6")) return false;
    consumeToken(b, END_MULTIPLY_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // MULTIPLY_KEYWORD ( identifier | literal ) BY_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_MULTIPLY_KEYWORD ]
  public static boolean multiply_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2")) return false;
    if (!nextTokenIs(b, MULTIPLY_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MULTIPLY_KEYWORD);
    r = r && multiply_statement_2_1(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && multiply_statement_2_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && multiply_statement_2_5(b, l + 1);
    r = r && multiply_statement_2_6(b, l + 1);
    r = r && multiply_statement_2_7(b, l + 1);
    r = r && multiply_statement_2_8(b, l + 1);
    exit_section_(b, m, MULTIPLY_STATEMENT_2, r);
    return r;
  }

  // identifier | literal
  private static boolean multiply_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean multiply_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean multiply_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = multiply_statement_2_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!multiply_statement_2_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "multiply_statement_2_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean multiply_statement_2_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && multiply_statement_2_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean multiply_statement_2_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_5_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean multiply_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_6")) return false;
    multiply_statement_2_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean multiply_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = multiply_statement_2_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean multiply_statement_2_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean multiply_statement_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_7")) return false;
    multiply_statement_2_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean multiply_statement_2_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && multiply_statement_2_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean multiply_statement_2_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_MULTIPLY_KEYWORD ]
  private static boolean multiply_statement_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "multiply_statement_2_8")) return false;
    consumeToken(b, END_MULTIPLY_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // NOT_KEYWORD condition
  public static boolean negated_simple_conditions(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "negated_simple_conditions")) return false;
    if (!nextTokenIs(b, NOT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && condition(b, l + 1);
    exit_section_(b, m, NEGATED_SIMPLE_CONDITIONS, r);
    return r;
  }

  /* ********************************************************** */
  // ( IDENTIFICATION_KEYWORD | ID_KEYWORD ) DIVISION_KEYWORD DOT program-id-nested-cobol-source-program
  // [ identification-division-content ]
  // [ ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content ]
  // [ DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content ]
  // [ procedure-division ]
  // { nested-cobol-source-program }* END_KEYWORD PROGRAM_KEYWORD program-name DOT
  public static boolean nested_cobol_source_program(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program")) return false;
    if (!nextTokenIs(b, "<nested cobol source program>", IDENTIFICATION_KEYWORD, ID_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, NESTED_COBOL_SOURCE_PROGRAM, "<nested cobol source program>");
    r = nested_cobol_source_program_0(b, l + 1);
    r = r && consumeTokens(b, 0, DIVISION_KEYWORD, DOT);
    r = r && program_id_nested_cobol_source_program(b, l + 1);
    r = r && nested_cobol_source_program_4(b, l + 1);
    r = r && nested_cobol_source_program_5(b, l + 1);
    r = r && nested_cobol_source_program_6(b, l + 1);
    r = r && nested_cobol_source_program_7(b, l + 1);
    r = r && nested_cobol_source_program_8(b, l + 1);
    r = r && consumeTokens(b, 0, END_KEYWORD, PROGRAM_KEYWORD);
    r = r && program_name(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // IDENTIFICATION_KEYWORD | ID_KEYWORD
  private static boolean nested_cobol_source_program_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_0")) return false;
    boolean r;
    r = consumeToken(b, IDENTIFICATION_KEYWORD);
    if (!r) r = consumeToken(b, ID_KEYWORD);
    return r;
  }

  // [ identification-division-content ]
  private static boolean nested_cobol_source_program_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_4")) return false;
    identification_division_content(b, l + 1);
    return true;
  }

  // [ ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content ]
  private static boolean nested_cobol_source_program_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_5")) return false;
    nested_cobol_source_program_5_0(b, l + 1);
    return true;
  }

  // ENVIRONMENT_KEYWORD DIVISION_KEYWORD DOT environment-division-content
  private static boolean nested_cobol_source_program_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ENVIRONMENT_KEYWORD, DIVISION_KEYWORD, DOT);
    r = r && environment_division_content(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content ]
  private static boolean nested_cobol_source_program_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_6")) return false;
    nested_cobol_source_program_6_0(b, l + 1);
    return true;
  }

  // DATA_KEYWORD DIVISION_KEYWORD DOT data-division-content
  private static boolean nested_cobol_source_program_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, DATA_KEYWORD, DIVISION_KEYWORD, DOT);
    r = r && data_division_content(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ procedure-division ]
  private static boolean nested_cobol_source_program_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_7")) return false;
    procedure_division(b, l + 1);
    return true;
  }

  // { nested-cobol-source-program }*
  private static boolean nested_cobol_source_program_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_8")) return false;
    while (true) {
      int c = current_position_(b);
      if (!nested_cobol_source_program_8_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "nested_cobol_source_program_8", c)) break;
    }
    return true;
  }

  // { nested-cobol-source-program }
  private static boolean nested_cobol_source_program_8_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "nested_cobol_source_program_8_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = nested_cobol_source_program(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // OBJECT_COMPUTER_KEYWORD DOT
  // [ computer-name [ MEMORY_KEYWORD [ SIZE_KEYWORD ] integer ( WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD ) ] object-computer-paragraph-sequence-phrase DOT ]
  public static boolean object_computer_paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph")) return false;
    if (!nextTokenIs(b, OBJECT_COMPUTER_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, OBJECT_COMPUTER_KEYWORD, DOT);
    r = r && object_computer_paragraph_2(b, l + 1);
    exit_section_(b, m, OBJECT_COMPUTER_PARAGRAPH, r);
    return r;
  }

  // [ computer-name [ MEMORY_KEYWORD [ SIZE_KEYWORD ] integer ( WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD ) ] object-computer-paragraph-sequence-phrase DOT ]
  private static boolean object_computer_paragraph_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2")) return false;
    object_computer_paragraph_2_0(b, l + 1);
    return true;
  }

  // computer-name [ MEMORY_KEYWORD [ SIZE_KEYWORD ] integer ( WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD ) ] object-computer-paragraph-sequence-phrase DOT
  private static boolean object_computer_paragraph_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = computer_name(b, l + 1);
    r = r && object_computer_paragraph_2_0_1(b, l + 1);
    r = r && object_computer_paragraph_sequence_phrase(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ MEMORY_KEYWORD [ SIZE_KEYWORD ] integer ( WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD ) ]
  private static boolean object_computer_paragraph_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2_0_1")) return false;
    object_computer_paragraph_2_0_1_0(b, l + 1);
    return true;
  }

  // MEMORY_KEYWORD [ SIZE_KEYWORD ] integer ( WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD )
  private static boolean object_computer_paragraph_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, MEMORY_KEYWORD);
    r = r && object_computer_paragraph_2_0_1_0_1(b, l + 1);
    r = r && consumeToken(b, INTEGER);
    r = r && object_computer_paragraph_2_0_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ SIZE_KEYWORD ]
  private static boolean object_computer_paragraph_2_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2_0_1_0_1")) return false;
    consumeToken(b, SIZE_KEYWORD);
    return true;
  }

  // WORDS_KEYWORD | CHARACTERS_KEYWORD | MODULES_KEYWORD
  private static boolean object_computer_paragraph_2_0_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_2_0_1_0_3")) return false;
    boolean r;
    r = consumeToken(b, WORDS_KEYWORD);
    if (!r) r = consumeToken(b, CHARACTERS_KEYWORD);
    if (!r) r = consumeToken(b, MODULES_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // [ [ PROGRAM_KEYWORD ] [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ]
  // [ SEGMENT_LIMIT_KEYWORD [ IS_KEYWORD ] PRIORITY_NUMBER ]
  public static boolean object_computer_paragraph_sequence_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, OBJECT_COMPUTER_PARAGRAPH_SEQUENCE_PHRASE, "<object computer paragraph sequence phrase>");
    r = object_computer_paragraph_sequence_phrase_0(b, l + 1);
    r = r && object_computer_paragraph_sequence_phrase_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ [ PROGRAM_KEYWORD ] [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ]
  private static boolean object_computer_paragraph_sequence_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_0")) return false;
    object_computer_paragraph_sequence_phrase_0_0(b, l + 1);
    return true;
  }

  // [ PROGRAM_KEYWORD ] [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name
  private static boolean object_computer_paragraph_sequence_phrase_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = object_computer_paragraph_sequence_phrase_0_0_0(b, l + 1);
    r = r && object_computer_paragraph_sequence_phrase_0_0_1(b, l + 1);
    r = r && consumeToken(b, SEQUENCE_KEYWORD);
    r = r && object_computer_paragraph_sequence_phrase_0_0_3(b, l + 1);
    r = r && alphabet_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ PROGRAM_KEYWORD ]
  private static boolean object_computer_paragraph_sequence_phrase_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_0_0_0")) return false;
    consumeToken(b, PROGRAM_KEYWORD);
    return true;
  }

  // [ COLLATING_KEYWORD ]
  private static boolean object_computer_paragraph_sequence_phrase_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_0_0_1")) return false;
    consumeToken(b, COLLATING_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean object_computer_paragraph_sequence_phrase_0_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_0_0_3")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ SEGMENT_LIMIT_KEYWORD [ IS_KEYWORD ] PRIORITY_NUMBER ]
  private static boolean object_computer_paragraph_sequence_phrase_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_1")) return false;
    object_computer_paragraph_sequence_phrase_1_0(b, l + 1);
    return true;
  }

  // SEGMENT_LIMIT_KEYWORD [ IS_KEYWORD ] PRIORITY_NUMBER
  private static boolean object_computer_paragraph_sequence_phrase_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SEGMENT_LIMIT_KEYWORD);
    r = r && object_computer_paragraph_sequence_phrase_1_0_1(b, l + 1);
    r = r && consumeToken(b, PRIORITY_NUMBER);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean object_computer_paragraph_sequence_phrase_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "object_computer_paragraph_sequence_phrase_1_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // occurs-clause_1|occurs-clause_2
  public static boolean occurs_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause")) return false;
    if (!nextTokenIs(b, OCCURS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_1(b, l + 1);
    if (!r) r = occurs_clause_2(b, l + 1);
    exit_section_(b, m, OCCURS_CLAUSE, r);
    return r;
  }

  /* ********************************************************** */
  // OCCURS_KEYWORD integer [ TIMES_KEYWORD ]
  // { ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+ }*
  // [ INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+ ]
  public static boolean occurs_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1")) return false;
    if (!nextTokenIs(b, OCCURS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, OCCURS_KEYWORD, INTEGER);
    r = r && occurs_clause_1_2(b, l + 1);
    r = r && occurs_clause_1_3(b, l + 1);
    r = r && occurs_clause_1_4(b, l + 1);
    exit_section_(b, m, OCCURS_CLAUSE_1, r);
    return r;
  }

  // [ TIMES_KEYWORD ]
  private static boolean occurs_clause_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_2")) return false;
    consumeToken(b, TIMES_KEYWORD);
    return true;
  }

  // { ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+ }*
  private static boolean occurs_clause_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3")) return false;
    while (true) {
      int c = current_position_(b);
      if (!occurs_clause_1_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_1_3", c)) break;
    }
    return true;
  }

  // ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+
  private static boolean occurs_clause_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_1_3_0_0(b, l + 1);
    r = r && occurs_clause_1_3_0_1(b, l + 1);
    r = r && occurs_clause_1_3_0_2(b, l + 1);
    r = r && occurs_clause_1_3_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ASCENDING_KEYWORD | DESCENDING_KEYWORD
  private static boolean occurs_clause_1_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0_0")) return false;
    boolean r;
    r = consumeToken(b, ASCENDING_KEYWORD);
    if (!r) r = consumeToken(b, DESCENDING_KEYWORD);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean occurs_clause_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean occurs_clause_1_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // { qualified-data-name }+
  private static boolean occurs_clause_1_3_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_1_3_0_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!occurs_clause_1_3_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_1_3_0_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { qualified-data-name }
  private static boolean occurs_clause_1_3_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_3_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+ ]
  private static boolean occurs_clause_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_4")) return false;
    occurs_clause_1_4_0(b, l + 1);
    return true;
  }

  // INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+
  private static boolean occurs_clause_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INDEXED_KEYWORD);
    r = r && occurs_clause_1_4_0_1(b, l + 1);
    r = r && occurs_clause_1_4_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean occurs_clause_1_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_4_0_1")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { index-name }+
  private static boolean occurs_clause_1_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_4_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_1_4_0_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!occurs_clause_1_4_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_1_4_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { index-name }
  private static boolean occurs_clause_1_4_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_1_4_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = index_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // OCCURS_KEYWORD [ ( integer | zero ) TO_KEYWORD ] integer [ TIMES_KEYWORD ] DEPENDING_KEYWORD
  // [ ON_KEYWORD ] qualified-data-name
  // { ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+ }*
  // [ INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+ ]
  public static boolean occurs_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2")) return false;
    if (!nextTokenIs(b, OCCURS_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OCCURS_KEYWORD);
    r = r && occurs_clause_2_1(b, l + 1);
    r = r && consumeToken(b, INTEGER);
    r = r && occurs_clause_2_3(b, l + 1);
    r = r && consumeToken(b, DEPENDING_KEYWORD);
    r = r && occurs_clause_2_5(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    r = r && occurs_clause_2_7(b, l + 1);
    r = r && occurs_clause_2_8(b, l + 1);
    exit_section_(b, m, OCCURS_CLAUSE_2, r);
    return r;
  }

  // [ ( integer | zero ) TO_KEYWORD ]
  private static boolean occurs_clause_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_1")) return false;
    occurs_clause_2_1_0(b, l + 1);
    return true;
  }

  // ( integer | zero ) TO_KEYWORD
  private static boolean occurs_clause_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_2_1_0_0(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // integer | zero
  private static boolean occurs_clause_2_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // [ TIMES_KEYWORD ]
  private static boolean occurs_clause_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_3")) return false;
    consumeToken(b, TIMES_KEYWORD);
    return true;
  }

  // [ ON_KEYWORD ]
  private static boolean occurs_clause_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_5")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // { ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+ }*
  private static boolean occurs_clause_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7")) return false;
    while (true) {
      int c = current_position_(b);
      if (!occurs_clause_2_7_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_2_7", c)) break;
    }
    return true;
  }

  // ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] [ IS_KEYWORD ] { qualified-data-name }+
  private static boolean occurs_clause_2_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_2_7_0_0(b, l + 1);
    r = r && occurs_clause_2_7_0_1(b, l + 1);
    r = r && occurs_clause_2_7_0_2(b, l + 1);
    r = r && occurs_clause_2_7_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ASCENDING_KEYWORD | DESCENDING_KEYWORD
  private static boolean occurs_clause_2_7_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0_0")) return false;
    boolean r;
    r = consumeToken(b, ASCENDING_KEYWORD);
    if (!r) r = consumeToken(b, DESCENDING_KEYWORD);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean occurs_clause_2_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean occurs_clause_2_7_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // { qualified-data-name }+
  private static boolean occurs_clause_2_7_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_2_7_0_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!occurs_clause_2_7_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_2_7_0_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { qualified-data-name }
  private static boolean occurs_clause_2_7_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_7_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+ ]
  private static boolean occurs_clause_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_8")) return false;
    occurs_clause_2_8_0(b, l + 1);
    return true;
  }

  // INDEXED_KEYWORD [ BY_KEYWORD ] { index-name }+
  private static boolean occurs_clause_2_8_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_8_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INDEXED_KEYWORD);
    r = r && occurs_clause_2_8_0_1(b, l + 1);
    r = r && occurs_clause_2_8_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean occurs_clause_2_8_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_8_0_1")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // { index-name }+
  private static boolean occurs_clause_2_8_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_8_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = occurs_clause_2_8_0_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!occurs_clause_2_8_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "occurs_clause_2_8_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { index-name }
  private static boolean occurs_clause_2_8_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "occurs_clause_2_8_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = index_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // (	OPEN_KEYWORD { ( INPUT_KEYWORD { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+ | OUTPUT_KEYWORD { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+)|
  // 	(OPEN_KEYWORD { ( INPUT_KEYWORD { file-name }+ | OUTPUT_KEYWORD { file-name }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+)
  public static boolean open_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement")) return false;
    if (!nextTokenIs(b, OPEN_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0(b, l + 1);
    if (!r) r = open_statement_1(b, l + 1);
    exit_section_(b, m, OPEN_STATEMENT, r);
    return r;
  }

  // OPEN_KEYWORD { ( INPUT_KEYWORD { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+ | OUTPUT_KEYWORD { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+
  private static boolean open_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OPEN_KEYWORD);
    r = r && open_statement_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( INPUT_KEYWORD { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+ | OUTPUT_KEYWORD { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+
  private static boolean open_statement_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // INPUT_KEYWORD { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+ | OUTPUT_KEYWORD { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+
  private static boolean open_statement_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_0(b, l + 1);
    if (!r) r = open_statement_0_1_0_1(b, l + 1);
    if (!r) r = open_statement_0_1_0_2(b, l + 1);
    if (!r) r = open_statement_0_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // INPUT_KEYWORD { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+
  private static boolean open_statement_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INPUT_KEYWORD);
    r = r && open_statement_0_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ] }+
  private static boolean open_statement_0_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_0_1_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_0_1_0_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // file-name [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ]
  private static boolean open_statement_0_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    r = r && open_statement_0_1_0_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ) ]
  private static boolean open_statement_0_1_0_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1_0_1")) return false;
    open_statement_0_1_0_0_1_0_1_0(b, l + 1);
    return true;
  }

  // REVERSED_KEYWORD | [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD
  private static boolean open_statement_0_1_0_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REVERSED_KEYWORD);
    if (!r) r = open_statement_0_1_0_0_1_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD
  private static boolean open_statement_0_1_0_0_1_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_0_1_0_1_0_1_0(b, l + 1);
    r = r && consumeTokens(b, 0, NO_KEYWORD, REWIND_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean open_statement_0_1_0_0_1_0_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_0_1_0_1_0_1_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // OUTPUT_KEYWORD { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+
  private static boolean open_statement_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OUTPUT_KEYWORD);
    r = r && open_statement_0_1_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ] }+
  private static boolean open_statement_0_1_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_0_1_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_0_1_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // file-name [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ]
  private static boolean open_statement_0_1_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    r = r && open_statement_0_1_0_1_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD ]
  private static boolean open_statement_0_1_0_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1_1_0_1")) return false;
    open_statement_0_1_0_1_1_0_1_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] NO_KEYWORD REWIND_KEYWORD
  private static boolean open_statement_0_1_0_1_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_1_1_0_1_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, NO_KEYWORD, REWIND_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean open_statement_0_1_0_1_1_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_1_1_0_1_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // I_O_KEYWORD { file-name }+
  private static boolean open_statement_0_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, I_O_KEYWORD);
    r = r && open_statement_0_1_0_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_0_1_0_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_2_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_0_1_0_2_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_0_1_0_2_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_0_1_0_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // EXTEND_KEYWORD { file-name }+
  private static boolean open_statement_0_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EXTEND_KEYWORD);
    r = r && open_statement_0_1_0_3_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_0_1_0_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_0_1_0_3_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_0_1_0_3_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_0_1_0_3_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_0_1_0_3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_0_1_0_3_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OPEN_KEYWORD { ( INPUT_KEYWORD { file-name }+ | OUTPUT_KEYWORD { file-name }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+
  private static boolean open_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OPEN_KEYWORD);
    r = r && open_statement_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( INPUT_KEYWORD { file-name }+ | OUTPUT_KEYWORD { file-name }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+ ) }+
  private static boolean open_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // INPUT_KEYWORD { file-name }+ | OUTPUT_KEYWORD { file-name }+ | I_O_KEYWORD { file-name }+ | EXTEND_KEYWORD { file-name }+
  private static boolean open_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0_0(b, l + 1);
    if (!r) r = open_statement_1_1_0_1(b, l + 1);
    if (!r) r = open_statement_1_1_0_2(b, l + 1);
    if (!r) r = open_statement_1_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // INPUT_KEYWORD { file-name }+
  private static boolean open_statement_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INPUT_KEYWORD);
    r = r && open_statement_1_1_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_1_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_1_1_0_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_1_1_0_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_1_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OUTPUT_KEYWORD { file-name }+
  private static boolean open_statement_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OUTPUT_KEYWORD);
    r = r && open_statement_1_1_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_1_1_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_1_1_0_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_1_1_0_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_1_1_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // I_O_KEYWORD { file-name }+
  private static boolean open_statement_1_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, I_O_KEYWORD);
    r = r && open_statement_1_1_0_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_1_1_0_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0_2_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_1_1_0_2_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_1_1_0_2_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_1_1_0_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // EXTEND_KEYWORD { file-name }+
  private static boolean open_statement_1_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EXTEND_KEYWORD);
    r = r && open_statement_1_1_0_3_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean open_statement_1_1_0_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = open_statement_1_1_0_3_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!open_statement_1_1_0_3_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "open_statement_1_1_0_3_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean open_statement_1_1_0_3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "open_statement_1_1_0_3_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // PADDING_KEYWORD [ CHARACTER_KEYWORD ] [ IS_KEYWORD ] ( qualified-data-name | literal )
  public static boolean padding_character_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "padding_character_clause")) return false;
    if (!nextTokenIs(b, PADDING_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, PADDING_KEYWORD);
    r = r && padding_character_clause_1(b, l + 1);
    r = r && padding_character_clause_2(b, l + 1);
    r = r && padding_character_clause_3(b, l + 1);
    exit_section_(b, m, PADDING_CHARACTER_CLAUSE, r);
    return r;
  }

  // [ CHARACTER_KEYWORD ]
  private static boolean padding_character_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "padding_character_clause_1")) return false;
    consumeToken(b, CHARACTER_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean padding_character_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "padding_character_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // qualified-data-name | literal
  private static boolean padding_character_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "padding_character_clause_3")) return false;
    boolean r;
    r = qualified_data_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // (paragraph-name DOT { sentence }*)|	altered-goto
  public static boolean paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraph")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = paragraph_0(b, l + 1);
    if (!r) r = altered_goto(b, l + 1);
    exit_section_(b, m, PARAGRAPH, r);
    return r;
  }

  // paragraph-name DOT { sentence }*
  private static boolean paragraph_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraph_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = paragraph_name(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && paragraph_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { sentence }*
  private static boolean paragraph_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraph_0_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!paragraph_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "paragraph_0_2", c)) break;
    }
    return true;
  }

  // { sentence }
  private static boolean paragraph_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraph_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sentence(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean paragraph_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraph_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, PARAGRAPH_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // { sentence }* { paragraph }*
  public static boolean paragraphs(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphs")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, PARAGRAPHS, "<paragraphs>");
    r = paragraphs_0(b, l + 1);
    r = r && paragraphs_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { sentence }*
  private static boolean paragraphs_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphs_0")) return false;
    while (true) {
      int c = current_position_(b);
      if (!paragraphs_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "paragraphs_0", c)) break;
    }
    return true;
  }

  // { sentence }
  private static boolean paragraphs_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphs_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sentence(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { paragraph }*
  private static boolean paragraphs_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphs_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!paragraphs_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "paragraphs_1", c)) break;
    }
    return true;
  }

  // { paragraph }
  private static boolean paragraphs_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "paragraphs_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = paragraph(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // PASSWORD_KEYWORD [ IS_KEYWORD ] data-name
  public static boolean password_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "password_clause")) return false;
    if (!nextTokenIs(b, PASSWORD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, PASSWORD_KEYWORD);
    r = r && password_clause_1(b, l + 1);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, PASSWORD_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean password_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "password_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // { AFTER_KEYWORD ( identifier | index-name ) FROM_KEYWORD ( identifier | index-name | literal ) BY_KEYWORD ( identifier | literal ) UNTIL_KEYWORD condition }*
  public static boolean perform_after_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_after_phrase")) return false;
    Marker m = enter_section_(b, l, _NONE_, PERFORM_AFTER_PHRASE, "<perform after phrase>");
    while (true) {
      int c = current_position_(b);
      if (!perform_after_phrase_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "perform_after_phrase", c)) break;
    }
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  // AFTER_KEYWORD ( identifier | index-name ) FROM_KEYWORD ( identifier | index-name | literal ) BY_KEYWORD ( identifier | literal ) UNTIL_KEYWORD condition
  private static boolean perform_after_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_after_phrase_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, AFTER_KEYWORD);
    r = r && perform_after_phrase_0_1(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && perform_after_phrase_0_3(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && perform_after_phrase_0_5(b, l + 1);
    r = r && consumeToken(b, UNTIL_KEYWORD);
    r = r && condition(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | index-name
  private static boolean perform_after_phrase_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_after_phrase_0_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = index_name(b, l + 1);
    return r;
  }

  // identifier | index-name | literal
  private static boolean perform_after_phrase_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_after_phrase_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = index_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean perform_after_phrase_0_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_after_phrase_0_5")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // PERFORM_KEYWORD (
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-varying-phrase perform-after-phrase | perform-varying-phrase statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] | statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] ( identifier | integer ) TIMES_KEYWORD | ( identifier | integer ) TIMES_KEYWORD statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-until-phrase | perform-until-phrase statement-list END_PERFORM_KEYWORD ))
  public static boolean perform_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement")) return false;
    if (!nextTokenIs(b, PERFORM_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, PERFORM_KEYWORD);
    r = r && perform_statement_1(b, l + 1);
    exit_section_(b, m, PERFORM_STATEMENT, r);
    return r;
  }

  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-varying-phrase perform-after-phrase | perform-varying-phrase statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] | statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] ( identifier | integer ) TIMES_KEYWORD | ( identifier | integer ) TIMES_KEYWORD statement-list END_PERFORM_KEYWORD )|
  // ( procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-until-phrase | perform-until-phrase statement-list END_PERFORM_KEYWORD )
  private static boolean perform_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_0(b, l + 1);
    if (!r) r = perform_statement_1_1(b, l + 1);
    if (!r) r = perform_statement_1_2(b, l + 1);
    if (!r) r = perform_statement_1_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-varying-phrase perform-after-phrase | perform-varying-phrase statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_0_0(b, l + 1);
    if (!r) r = perform_statement_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-varying-phrase perform-after-phrase
  private static boolean perform_statement_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    r = r && perform_statement_1_0_0_1(b, l + 1);
    r = r && perform_varying_phrase(b, l + 1);
    r = r && perform_after_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean perform_statement_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0_0_1")) return false;
    perform_statement_1_0_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean perform_statement_1_0_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_0_0_1_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean perform_statement_1_0_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // perform-varying-phrase statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_varying_phrase(b, l + 1);
    r = r && statement_list(b, l + 1);
    r = r && consumeToken(b, END_PERFORM_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] | statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_1_0(b, l + 1);
    if (!r) r = perform_statement_1_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean perform_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    r = r && perform_statement_1_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean perform_statement_1_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1_0_1")) return false;
    perform_statement_1_1_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean perform_statement_1_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_1_0_1_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean perform_statement_1_1_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement_list(b, l + 1);
    r = r && consumeToken(b, END_PERFORM_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] ( identifier | integer ) TIMES_KEYWORD | ( identifier | integer ) TIMES_KEYWORD statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_2_0(b, l + 1);
    if (!r) r = perform_statement_1_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] ( identifier | integer ) TIMES_KEYWORD
  private static boolean perform_statement_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    r = r && perform_statement_1_2_0_1(b, l + 1);
    r = r && perform_statement_1_2_0_2(b, l + 1);
    r = r && consumeToken(b, TIMES_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean perform_statement_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_0_1")) return false;
    perform_statement_1_2_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean perform_statement_1_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_2_0_1_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean perform_statement_1_2_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // identifier | integer
  private static boolean perform_statement_1_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // ( identifier | integer ) TIMES_KEYWORD statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_2_1_0(b, l + 1);
    r = r && consumeToken(b, TIMES_KEYWORD);
    r = r && statement_list(b, l + 1);
    r = r && consumeToken(b, END_PERFORM_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | integer
  private static boolean perform_statement_1_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_2_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-until-phrase | perform-until-phrase statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_3_0(b, l + 1);
    if (!r) r = perform_statement_1_3_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] perform-until-phrase
  private static boolean perform_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    r = r && perform_statement_1_3_0_1(b, l + 1);
    r = r && perform_until_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean perform_statement_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3_0_1")) return false;
    perform_statement_1_3_0_1_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean perform_statement_1_3_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_statement_1_3_0_1_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean perform_statement_1_3_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // perform-until-phrase statement-list END_PERFORM_KEYWORD
  private static boolean perform_statement_1_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_statement_1_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_until_phrase(b, l + 1);
    r = r && statement_list(b, l + 1);
    r = r && consumeToken(b, END_PERFORM_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // [ [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD ) ] UNTIL_KEYWORD condition
  public static boolean perform_until_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_until_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, PERFORM_UNTIL_PHRASE, "<perform until phrase>");
    r = perform_until_phrase_0(b, l + 1);
    r = r && consumeToken(b, UNTIL_KEYWORD);
    r = r && condition(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD ) ]
  private static boolean perform_until_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_until_phrase_0")) return false;
    perform_until_phrase_0_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD )
  private static boolean perform_until_phrase_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_until_phrase_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_until_phrase_0_0_0(b, l + 1);
    r = r && consumeToken(b, TEST_KEYWORD);
    r = r && perform_until_phrase_0_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean perform_until_phrase_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_until_phrase_0_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // BEFORE_KEYWORD | AFTER_KEYWORD
  private static boolean perform_until_phrase_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_until_phrase_0_0_2")) return false;
    boolean r;
    r = consumeToken(b, BEFORE_KEYWORD);
    if (!r) r = consumeToken(b, AFTER_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // [ [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD ) ] VARYING_KEYWORD ( identifier | index-name ) FROM_KEYWORD ( identifier | index-name | literal ) BY_KEYWORD ( identifier | literal ) UNTIL_KEYWORD
  // condition
  public static boolean perform_varying_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, PERFORM_VARYING_PHRASE, "<perform varying phrase>");
    r = perform_varying_phrase_0(b, l + 1);
    r = r && consumeToken(b, VARYING_KEYWORD);
    r = r && perform_varying_phrase_2(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && perform_varying_phrase_4(b, l + 1);
    r = r && consumeToken(b, BY_KEYWORD);
    r = r && perform_varying_phrase_6(b, l + 1);
    r = r && consumeToken(b, UNTIL_KEYWORD);
    r = r && condition(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD ) ]
  private static boolean perform_varying_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_0")) return false;
    perform_varying_phrase_0_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] TEST_KEYWORD ( BEFORE_KEYWORD | AFTER_KEYWORD )
  private static boolean perform_varying_phrase_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = perform_varying_phrase_0_0_0(b, l + 1);
    r = r && consumeToken(b, TEST_KEYWORD);
    r = r && perform_varying_phrase_0_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean perform_varying_phrase_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_0_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // BEFORE_KEYWORD | AFTER_KEYWORD
  private static boolean perform_varying_phrase_0_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_0_0_2")) return false;
    boolean r;
    r = consumeToken(b, BEFORE_KEYWORD);
    if (!r) r = consumeToken(b, AFTER_KEYWORD);
    return r;
  }

  // identifier | index-name
  private static boolean perform_varying_phrase_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = index_name(b, l + 1);
    return r;
  }

  // identifier | index-name | literal
  private static boolean perform_varying_phrase_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_4")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = index_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean perform_varying_phrase_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "perform_varying_phrase_6")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // ( PICTURE_KEYWORD | PIC_KEYWORD ) [ IS_KEYWORD ] PICTURE-STRING
  public static boolean picture_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "picture_clause")) return false;
    if (!nextTokenIs(b, "<picture clause>", PICTURE_KEYWORD, PIC_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, PICTURE_CLAUSE, "<picture clause>");
    r = picture_clause_0(b, l + 1);
    r = r && picture_clause_1(b, l + 1);
    r = r && consumeToken(b, PICTURE_STRING);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // PICTURE_KEYWORD | PIC_KEYWORD
  private static boolean picture_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "picture_clause_0")) return false;
    boolean r;
    r = consumeToken(b, PICTURE_KEYWORD);
    if (!r) r = consumeToken(b, PIC_KEYWORD);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean picture_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "picture_clause_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // [ ( PLUS_KEYWORD | MINUS_KEYWORD ) ] basis { DOUBLE_ASTERISK_KEYWORD basis }*
  public static boolean power(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "power")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, POWER, "<power>");
    r = power_0(b, l + 1);
    r = r && basis(b, l + 1);
    r = r && power_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ ( PLUS_KEYWORD | MINUS_KEYWORD ) ]
  private static boolean power_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "power_0")) return false;
    power_0_0(b, l + 1);
    return true;
  }

  // PLUS_KEYWORD | MINUS_KEYWORD
  private static boolean power_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "power_0_0")) return false;
    boolean r;
    r = consumeToken(b, PLUS_KEYWORD);
    if (!r) r = consumeToken(b, MINUS_KEYWORD);
    return r;
  }

  // { DOUBLE_ASTERISK_KEYWORD basis }*
  private static boolean power_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "power_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!power_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "power_2", c)) break;
    }
    return true;
  }

  // DOUBLE_ASTERISK_KEYWORD basis
  private static boolean power_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "power_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DOUBLE_ASTERISK_KEYWORD);
    r = r && basis(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // (	PROCEDURE_KEYWORD DIVISION_KEYWORD [ USING_KEYWORD { data-name }+ ] DOT
  // [ DECLARATIVES_KEYWORD DOT { section-header DOT use-statement DOT paragraphs }+ END_KEYWORD DECLARATIVES_KEYWORD DOT ]
  // sections)
  // |(PROCEDURE_KEYWORD DIVISION_KEYWORD [ USING_KEYWORD { data-name }+ ] DOT
  // paragraphs)
  public static boolean procedure_division(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division")) return false;
    if (!nextTokenIs(b, PROCEDURE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_division_0(b, l + 1);
    if (!r) r = procedure_division_1(b, l + 1);
    exit_section_(b, m, PROCEDURE_DIVISION, r);
    return r;
  }

  // PROCEDURE_KEYWORD DIVISION_KEYWORD [ USING_KEYWORD { data-name }+ ] DOT
  // [ DECLARATIVES_KEYWORD DOT { section-header DOT use-statement DOT paragraphs }+ END_KEYWORD DECLARATIVES_KEYWORD DOT ]
  // sections
  private static boolean procedure_division_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROCEDURE_KEYWORD, DIVISION_KEYWORD);
    r = r && procedure_division_0_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && procedure_division_0_4(b, l + 1);
    r = r && sections(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ USING_KEYWORD { data-name }+ ]
  private static boolean procedure_division_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_2")) return false;
    procedure_division_0_2_0(b, l + 1);
    return true;
  }

  // USING_KEYWORD { data-name }+
  private static boolean procedure_division_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && procedure_division_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }+
  private static boolean procedure_division_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_division_0_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!procedure_division_0_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "procedure_division_0_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }
  private static boolean procedure_division_0_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DECLARATIVES_KEYWORD DOT { section-header DOT use-statement DOT paragraphs }+ END_KEYWORD DECLARATIVES_KEYWORD DOT ]
  private static boolean procedure_division_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_4")) return false;
    procedure_division_0_4_0(b, l + 1);
    return true;
  }

  // DECLARATIVES_KEYWORD DOT { section-header DOT use-statement DOT paragraphs }+ END_KEYWORD DECLARATIVES_KEYWORD DOT
  private static boolean procedure_division_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, DECLARATIVES_KEYWORD, DOT);
    r = r && procedure_division_0_4_0_2(b, l + 1);
    r = r && consumeTokens(b, 0, END_KEYWORD, DECLARATIVES_KEYWORD, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // { section-header DOT use-statement DOT paragraphs }+
  private static boolean procedure_division_0_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_4_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_division_0_4_0_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!procedure_division_0_4_0_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "procedure_division_0_4_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // section-header DOT use-statement DOT paragraphs
  private static boolean procedure_division_0_4_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_0_4_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = section_header(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && use_statement(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && paragraphs(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // PROCEDURE_KEYWORD DIVISION_KEYWORD [ USING_KEYWORD { data-name }+ ] DOT
  // paragraphs
  private static boolean procedure_division_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, PROCEDURE_KEYWORD, DIVISION_KEYWORD);
    r = r && procedure_division_1_2(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && paragraphs(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ USING_KEYWORD { data-name }+ ]
  private static boolean procedure_division_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_1_2")) return false;
    procedure_division_1_2_0(b, l + 1);
    return true;
  }

  // USING_KEYWORD { data-name }+
  private static boolean procedure_division_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && procedure_division_1_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }+
  private static boolean procedure_division_1_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_1_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_division_1_2_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!procedure_division_1_2_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "procedure_division_1_2_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { data-name }
  private static boolean procedure_division_1_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_division_1_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // (paragraph-name [ ( IN_KEYWORD | OF_KEYWORD ) section-name ])|section-name
  public static boolean procedure_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name_0(b, l + 1);
    if (!r) r = section_name(b, l + 1);
    exit_section_(b, m, PROCEDURE_NAME, r);
    return r;
  }

  // paragraph-name [ ( IN_KEYWORD | OF_KEYWORD ) section-name ]
  private static boolean procedure_name_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_name_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = paragraph_name(b, l + 1);
    r = r && procedure_name_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( IN_KEYWORD | OF_KEYWORD ) section-name ]
  private static boolean procedure_name_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_name_0_1")) return false;
    procedure_name_0_1_0(b, l + 1);
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) section-name
  private static boolean procedure_name_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_name_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name_0_1_0_0(b, l + 1);
    r = r && section_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean procedure_name_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "procedure_name_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // PROGRAM_ID_KEYWORD [ DOT ] program-name
  // [ [ IS_KEYWORD ] INITIAL_KEYWORD [ PROGRAM_KEYWORD ] ] [ DOT ]
  public static boolean program_id_cobol_source_program(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program")) return false;
    if (!nextTokenIs(b, PROGRAM_ID_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, PROGRAM_ID_KEYWORD);
    r = r && program_id_cobol_source_program_1(b, l + 1);
    r = r && program_name(b, l + 1);
    r = r && program_id_cobol_source_program_3(b, l + 1);
    r = r && program_id_cobol_source_program_4(b, l + 1);
    exit_section_(b, m, PROGRAM_ID_COBOL_SOURCE_PROGRAM, r);
    return r;
  }

  // [ DOT ]
  private static boolean program_id_cobol_source_program_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // [ [ IS_KEYWORD ] INITIAL_KEYWORD [ PROGRAM_KEYWORD ] ]
  private static boolean program_id_cobol_source_program_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_3")) return false;
    program_id_cobol_source_program_3_0(b, l + 1);
    return true;
  }

  // [ IS_KEYWORD ] INITIAL_KEYWORD [ PROGRAM_KEYWORD ]
  private static boolean program_id_cobol_source_program_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = program_id_cobol_source_program_3_0_0(b, l + 1);
    r = r && consumeToken(b, INITIAL_KEYWORD);
    r = r && program_id_cobol_source_program_3_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean program_id_cobol_source_program_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_3_0_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ PROGRAM_KEYWORD ]
  private static boolean program_id_cobol_source_program_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_3_0_2")) return false;
    consumeToken(b, PROGRAM_KEYWORD);
    return true;
  }

  // [ DOT ]
  private static boolean program_id_cobol_source_program_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_cobol_source_program_4")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // PROGRAM_ID_KEYWORD [ DOT ] program-name
  // [ [ IS_KEYWORD ] ( COMMON_KEYWORD [ INITIAL_KEYWORD ] | INITIAL_KEYWORD [ COMMON_KEYWORD ] ) [ PROGRAM_KEYWORD ] ] [ DOT ]
  public static boolean program_id_nested_cobol_source_program(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program")) return false;
    if (!nextTokenIs(b, PROGRAM_ID_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, PROGRAM_ID_KEYWORD);
    r = r && program_id_nested_cobol_source_program_1(b, l + 1);
    r = r && program_name(b, l + 1);
    r = r && program_id_nested_cobol_source_program_3(b, l + 1);
    r = r && program_id_nested_cobol_source_program_4(b, l + 1);
    exit_section_(b, m, PROGRAM_ID_NESTED_COBOL_SOURCE_PROGRAM, r);
    return r;
  }

  // [ DOT ]
  private static boolean program_id_nested_cobol_source_program_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  // [ [ IS_KEYWORD ] ( COMMON_KEYWORD [ INITIAL_KEYWORD ] | INITIAL_KEYWORD [ COMMON_KEYWORD ] ) [ PROGRAM_KEYWORD ] ]
  private static boolean program_id_nested_cobol_source_program_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3")) return false;
    program_id_nested_cobol_source_program_3_0(b, l + 1);
    return true;
  }

  // [ IS_KEYWORD ] ( COMMON_KEYWORD [ INITIAL_KEYWORD ] | INITIAL_KEYWORD [ COMMON_KEYWORD ] ) [ PROGRAM_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = program_id_nested_cobol_source_program_3_0_0(b, l + 1);
    r = r && program_id_nested_cobol_source_program_3_0_1(b, l + 1);
    r = r && program_id_nested_cobol_source_program_3_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // COMMON_KEYWORD [ INITIAL_KEYWORD ] | INITIAL_KEYWORD [ COMMON_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = program_id_nested_cobol_source_program_3_0_1_0(b, l + 1);
    if (!r) r = program_id_nested_cobol_source_program_3_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // COMMON_KEYWORD [ INITIAL_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, COMMON_KEYWORD);
    r = r && program_id_nested_cobol_source_program_3_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INITIAL_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_1_0_1")) return false;
    consumeToken(b, INITIAL_KEYWORD);
    return true;
  }

  // INITIAL_KEYWORD [ COMMON_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INITIAL_KEYWORD);
    r = r && program_id_nested_cobol_source_program_3_0_1_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ COMMON_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_1_1_1")) return false;
    consumeToken(b, COMMON_KEYWORD);
    return true;
  }

  // [ PROGRAM_KEYWORD ]
  private static boolean program_id_nested_cobol_source_program_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_3_0_2")) return false;
    consumeToken(b, PROGRAM_KEYWORD);
    return true;
  }

  // [ DOT ]
  private static boolean program_id_nested_cobol_source_program_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_id_nested_cobol_source_program_4")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean program_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "program_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, PROGRAM_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // RERUN_KEYWORD ON_KEYWORD ( assignment-name | file-name ) [ EVERY_KEYWORD ] ( integer RECORDS_KEYWORD | END_KEYWORD [ OF_KEYWORD ] ( REEL_KEYWORD | UNIT_KEYWORD ) ) [ OF_KEYWORD ] file-name | SAME_KEYWORD [ RECORD_KEYWORD ] [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+ | MULTIPLE_KEYWORD FILE_KEYWORD [ TAPE_KEYWORD ] [ CONTAINS_KEYWORD ] { file-name [ POSITION_KEYWORD integer ] }+ | APPLY_KEYWORD WRITE_ONLY_KEYWORD [ ON_KEYWORD ] { file-name }+
  public static boolean qsam_or_sam_i_o_control_entries(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, QSAM_OR_SAM_I_O_CONTROL_ENTRIES, "<qsam or sam i o control entries>");
    r = qsam_or_sam_i_o_control_entries_0(b, l + 1);
    if (!r) r = qsam_or_sam_i_o_control_entries_1(b, l + 1);
    if (!r) r = qsam_or_sam_i_o_control_entries_2(b, l + 1);
    if (!r) r = qsam_or_sam_i_o_control_entries_3(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // RERUN_KEYWORD ON_KEYWORD ( assignment-name | file-name ) [ EVERY_KEYWORD ] ( integer RECORDS_KEYWORD | END_KEYWORD [ OF_KEYWORD ] ( REEL_KEYWORD | UNIT_KEYWORD ) ) [ OF_KEYWORD ] file-name
  private static boolean qsam_or_sam_i_o_control_entries_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, RERUN_KEYWORD, ON_KEYWORD);
    r = r && qsam_or_sam_i_o_control_entries_0_2(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_0_3(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_0_4(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_0_5(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // assignment-name | file-name
  private static boolean qsam_or_sam_i_o_control_entries_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_2")) return false;
    boolean r;
    r = assignment_name(b, l + 1);
    if (!r) r = file_name(b, l + 1);
    return r;
  }

  // [ EVERY_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_3")) return false;
    consumeToken(b, EVERY_KEYWORD);
    return true;
  }

  // integer RECORDS_KEYWORD | END_KEYWORD [ OF_KEYWORD ] ( REEL_KEYWORD | UNIT_KEYWORD )
  private static boolean qsam_or_sam_i_o_control_entries_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = parseTokens(b, 0, INTEGER, RECORDS_KEYWORD);
    if (!r) r = qsam_or_sam_i_o_control_entries_0_4_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // END_KEYWORD [ OF_KEYWORD ] ( REEL_KEYWORD | UNIT_KEYWORD )
  private static boolean qsam_or_sam_i_o_control_entries_0_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_4_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, END_KEYWORD);
    r = r && qsam_or_sam_i_o_control_entries_0_4_1_1(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_0_4_1_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ OF_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_0_4_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_4_1_1")) return false;
    consumeToken(b, OF_KEYWORD);
    return true;
  }

  // REEL_KEYWORD | UNIT_KEYWORD
  private static boolean qsam_or_sam_i_o_control_entries_0_4_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_4_1_2")) return false;
    boolean r;
    r = consumeToken(b, REEL_KEYWORD);
    if (!r) r = consumeToken(b, UNIT_KEYWORD);
    return r;
  }

  // [ OF_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_0_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_0_5")) return false;
    consumeToken(b, OF_KEYWORD);
    return true;
  }

  // SAME_KEYWORD [ RECORD_KEYWORD ] [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+
  private static boolean qsam_or_sam_i_o_control_entries_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SAME_KEYWORD);
    r = r && qsam_or_sam_i_o_control_entries_1_1(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_1_2(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_1_3(b, l + 1);
    r = r && file_name(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_1_5(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1_1")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ AREA_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1_2")) return false;
    consumeToken(b, AREA_KEYWORD);
    return true;
  }

  // [ FOR_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1_3")) return false;
    consumeToken(b, FOR_KEYWORD);
    return true;
  }

  // { file-name }+
  private static boolean qsam_or_sam_i_o_control_entries_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qsam_or_sam_i_o_control_entries_1_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!qsam_or_sam_i_o_control_entries_1_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "qsam_or_sam_i_o_control_entries_1_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean qsam_or_sam_i_o_control_entries_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // MULTIPLE_KEYWORD FILE_KEYWORD [ TAPE_KEYWORD ] [ CONTAINS_KEYWORD ] { file-name [ POSITION_KEYWORD integer ] }+
  private static boolean qsam_or_sam_i_o_control_entries_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, MULTIPLE_KEYWORD, FILE_KEYWORD);
    r = r && qsam_or_sam_i_o_control_entries_2_2(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_2_3(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_2_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ TAPE_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2_2")) return false;
    consumeToken(b, TAPE_KEYWORD);
    return true;
  }

  // [ CONTAINS_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2_3")) return false;
    consumeToken(b, CONTAINS_KEYWORD);
    return true;
  }

  // { file-name [ POSITION_KEYWORD integer ] }+
  private static boolean qsam_or_sam_i_o_control_entries_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qsam_or_sam_i_o_control_entries_2_4_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!qsam_or_sam_i_o_control_entries_2_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "qsam_or_sam_i_o_control_entries_2_4", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // file-name [ POSITION_KEYWORD integer ]
  private static boolean qsam_or_sam_i_o_control_entries_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_2_4_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ POSITION_KEYWORD integer ]
  private static boolean qsam_or_sam_i_o_control_entries_2_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_2_4_0_1")) return false;
    parseTokens(b, 0, POSITION_KEYWORD, INTEGER);
    return true;
  }

  // APPLY_KEYWORD WRITE_ONLY_KEYWORD [ ON_KEYWORD ] { file-name }+
  private static boolean qsam_or_sam_i_o_control_entries_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, APPLY_KEYWORD, WRITE_ONLY_KEYWORD);
    r = r && qsam_or_sam_i_o_control_entries_3_2(b, l + 1);
    r = r && qsam_or_sam_i_o_control_entries_3_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean qsam_or_sam_i_o_control_entries_3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_3_2")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // { file-name }+
  private static boolean qsam_or_sam_i_o_control_entries_3_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_3_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qsam_or_sam_i_o_control_entries_3_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!qsam_or_sam_i_o_control_entries_3_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "qsam_or_sam_i_o_control_entries_3_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean qsam_or_sam_i_o_control_entries_3_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qsam_or_sam_i_o_control_entries_3_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // (data-name { ( IN_KEYWORD | OF_KEYWORD ) data-name }* [ ( IN_KEYWORD | OF_KEYWORD ) file-name ])|	special-register
  public static boolean qualified_data_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, QUALIFIED_DATA_NAME, "<qualified data name>");
    r = qualified_data_name_0(b, l + 1);
    if (!r) r = special_register(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // data-name { ( IN_KEYWORD | OF_KEYWORD ) data-name }* [ ( IN_KEYWORD | OF_KEYWORD ) file-name ]
  private static boolean qualified_data_name_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_name(b, l + 1);
    r = r && qualified_data_name_0_1(b, l + 1);
    r = r && qualified_data_name_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( IN_KEYWORD | OF_KEYWORD ) data-name }*
  private static boolean qualified_data_name_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!qualified_data_name_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "qualified_data_name_0_1", c)) break;
    }
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) data-name
  private static boolean qualified_data_name_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name_0_1_0_0(b, l + 1);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean qualified_data_name_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  // [ ( IN_KEYWORD | OF_KEYWORD ) file-name ]
  private static boolean qualified_data_name_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_2")) return false;
    qualified_data_name_0_2_0(b, l + 1);
    return true;
  }

  // ( IN_KEYWORD | OF_KEYWORD ) file-name
  private static boolean qualified_data_name_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name_0_2_0_0(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // IN_KEYWORD | OF_KEYWORD
  private static boolean qualified_data_name_0_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "qualified_data_name_0_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, IN_KEYWORD);
    if (!r) r = consumeToken(b, OF_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // read-statement_1| read-statement_2
  public static boolean read_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement")) return false;
    if (!nextTokenIs(b, READ_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = read_statement_1(b, l + 1);
    if (!r) r = read_statement_2(b, l + 1);
    exit_section_(b, m, READ_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // READ_KEYWORD file-name [ NEXT_KEYWORD ] [ RECORD_KEYWORD ]
  // [ INTO_KEYWORD identifier ]
  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list ] [ END_READ_KEYWORD ]
  public static boolean read_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1")) return false;
    if (!nextTokenIs(b, READ_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, READ_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && read_statement_1_2(b, l + 1);
    r = r && read_statement_1_3(b, l + 1);
    r = r && read_statement_1_4(b, l + 1);
    r = r && read_statement_1_5(b, l + 1);
    r = r && read_statement_1_6(b, l + 1);
    r = r && read_statement_1_7(b, l + 1);
    exit_section_(b, m, READ_STATEMENT_1, r);
    return r;
  }

  // [ NEXT_KEYWORD ]
  private static boolean read_statement_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_2")) return false;
    consumeToken(b, NEXT_KEYWORD);
    return true;
  }

  // [ RECORD_KEYWORD ]
  private static boolean read_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_3")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ INTO_KEYWORD identifier ]
  private static boolean read_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_4")) return false;
    read_statement_1_4_0(b, l + 1);
    return true;
  }

  // INTO_KEYWORD identifier
  private static boolean read_statement_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INTO_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  private static boolean read_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_5")) return false;
    read_statement_1_5_0(b, l + 1);
    return true;
  }

  // [ AT_KEYWORD ] END_KEYWORD statement-list
  private static boolean read_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = read_statement_1_5_0_0(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean read_statement_1_5_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_5_0_0")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list ]
  private static boolean read_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_6")) return false;
    read_statement_1_6_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list
  private static boolean read_statement_1_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && read_statement_1_6_0_1(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean read_statement_1_6_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_6_0_1")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // [ END_READ_KEYWORD ]
  private static boolean read_statement_1_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_1_7")) return false;
    consumeToken(b, END_READ_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // READ_KEYWORD file-name [ RECORD_KEYWORD ] [ INTO_KEYWORD identifier ]
  // [ KEY_KEYWORD [ IS_KEYWORD ] qualified-data-name ]
  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] [ END_READ_KEYWORD ]
  public static boolean read_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2")) return false;
    if (!nextTokenIs(b, READ_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, READ_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && read_statement_2_2(b, l + 1);
    r = r && read_statement_2_3(b, l + 1);
    r = r && read_statement_2_4(b, l + 1);
    r = r && read_statement_2_5(b, l + 1);
    r = r && read_statement_2_6(b, l + 1);
    r = r && read_statement_2_7(b, l + 1);
    exit_section_(b, m, READ_STATEMENT_2, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean read_statement_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_2")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ INTO_KEYWORD identifier ]
  private static boolean read_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_3")) return false;
    read_statement_2_3_0(b, l + 1);
    return true;
  }

  // INTO_KEYWORD identifier
  private static boolean read_statement_2_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INTO_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD [ IS_KEYWORD ] qualified-data-name ]
  private static boolean read_statement_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_4")) return false;
    read_statement_2_4_0(b, l + 1);
    return true;
  }

  // KEY_KEYWORD [ IS_KEYWORD ] qualified-data-name
  private static boolean read_statement_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, KEY_KEYWORD);
    r = r && read_statement_2_4_0_1(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean read_statement_2_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_4_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean read_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_5")) return false;
    read_statement_2_5_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean read_statement_2_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && read_statement_2_5_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean read_statement_2_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_5_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean read_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_6")) return false;
    read_statement_2_6_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean read_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && read_statement_2_6_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean read_statement_2_6_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_6_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_READ_KEYWORD ]
  private static boolean read_statement_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "read_statement_2_7")) return false;
    consumeToken(b, END_READ_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ( READY_KEYWORD | RESET_KEYWORD ) TRACE_KEYWORD DOT
  public static boolean ready_or_reset_trace_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ready_or_reset_trace_statement")) return false;
    if (!nextTokenIs(b, "<ready or reset trace statement>", READY_KEYWORD, RESET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, READY_OR_RESET_TRACE_STATEMENT, "<ready or reset trace statement>");
    r = ready_or_reset_trace_statement_0(b, l + 1);
    r = r && consumeTokens(b, 0, TRACE_KEYWORD, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // READY_KEYWORD | RESET_KEYWORD
  private static boolean ready_or_reset_trace_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "ready_or_reset_trace_statement_0")) return false;
    boolean r;
    r = consumeToken(b, READY_KEYWORD);
    if (!r) r = consumeToken(b, RESET_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // RECORD_KEYWORD
  // ( [ CONTAINS_KEYWORD ] ( integer | zero ) [ CHARACTERS_KEYWORD ]
  // | [ CONTAINS_KEYWORD ] ( integer | zero ) TO_KEYWORD ( integer | zero ) [ CHARACTERS_KEYWORD ]
  // | record-varying-phrase [ DEPENDING_KEYWORD [ ON_KEYWORD ] data-name ]
  // )
  public static boolean record_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause")) return false;
    if (!nextTokenIs(b, RECORD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORD_KEYWORD);
    r = r && record_clause_1(b, l + 1);
    exit_section_(b, m, RECORD_CLAUSE, r);
    return r;
  }

  // [ CONTAINS_KEYWORD ] ( integer | zero ) [ CHARACTERS_KEYWORD ]
  // | [ CONTAINS_KEYWORD ] ( integer | zero ) TO_KEYWORD ( integer | zero ) [ CHARACTERS_KEYWORD ]
  // | record-varying-phrase [ DEPENDING_KEYWORD [ ON_KEYWORD ] data-name ]
  private static boolean record_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_clause_1_0(b, l + 1);
    if (!r) r = record_clause_1_1(b, l + 1);
    if (!r) r = record_clause_1_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ CONTAINS_KEYWORD ] ( integer | zero ) [ CHARACTERS_KEYWORD ]
  private static boolean record_clause_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_clause_1_0_0(b, l + 1);
    r = r && record_clause_1_0_1(b, l + 1);
    r = r && record_clause_1_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ CONTAINS_KEYWORD ]
  private static boolean record_clause_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_0_0")) return false;
    consumeToken(b, CONTAINS_KEYWORD);
    return true;
  }

  // integer | zero
  private static boolean record_clause_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_0_1")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // [ CHARACTERS_KEYWORD ]
  private static boolean record_clause_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_0_2")) return false;
    consumeToken(b, CHARACTERS_KEYWORD);
    return true;
  }

  // [ CONTAINS_KEYWORD ] ( integer | zero ) TO_KEYWORD ( integer | zero ) [ CHARACTERS_KEYWORD ]
  private static boolean record_clause_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_clause_1_1_0(b, l + 1);
    r = r && record_clause_1_1_1(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && record_clause_1_1_3(b, l + 1);
    r = r && record_clause_1_1_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ CONTAINS_KEYWORD ]
  private static boolean record_clause_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_1_0")) return false;
    consumeToken(b, CONTAINS_KEYWORD);
    return true;
  }

  // integer | zero
  private static boolean record_clause_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_1_1")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // integer | zero
  private static boolean record_clause_1_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_1_3")) return false;
    boolean r;
    r = consumeToken(b, INTEGER);
    if (!r) r = consumeToken(b, ZERO);
    return r;
  }

  // [ CHARACTERS_KEYWORD ]
  private static boolean record_clause_1_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_1_4")) return false;
    consumeToken(b, CHARACTERS_KEYWORD);
    return true;
  }

  // record-varying-phrase [ DEPENDING_KEYWORD [ ON_KEYWORD ] data-name ]
  private static boolean record_clause_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_varying_phrase(b, l + 1);
    r = r && record_clause_1_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DEPENDING_KEYWORD [ ON_KEYWORD ] data-name ]
  private static boolean record_clause_1_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_2_1")) return false;
    record_clause_1_2_1_0(b, l + 1);
    return true;
  }

  // DEPENDING_KEYWORD [ ON_KEYWORD ] data-name
  private static boolean record_clause_1_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DEPENDING_KEYWORD);
    r = r && record_clause_1_2_1_0_1(b, l + 1);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean record_clause_1_2_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_clause_1_2_1_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // RECORD_KEYWORD DELIMITER_KEYWORD [ IS_KEYWORD ] ( STANDARD_1_KEYWORD | assignment-name )
  public static boolean record_delimiter_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_delimiter_clause")) return false;
    if (!nextTokenIs(b, RECORD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, RECORD_KEYWORD, DELIMITER_KEYWORD);
    r = r && record_delimiter_clause_2(b, l + 1);
    r = r && record_delimiter_clause_3(b, l + 1);
    exit_section_(b, m, RECORD_DELIMITER_CLAUSE, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean record_delimiter_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_delimiter_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // STANDARD_1_KEYWORD | assignment-name
  private static boolean record_delimiter_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_delimiter_clause_3")) return false;
    boolean r;
    r = consumeToken(b, STANDARD_1_KEYWORD);
    if (!r) r = assignment_name(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // data-description-entry
  public static boolean record_description_entry(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_description_entry")) return false;
    if (!nextTokenIs(b, LEVEL_NUMBER)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = data_description_entry(b, l + 1);
    exit_section_(b, m, RECORD_DESCRIPTION_ENTRY, r);
    return r;
  }

  /* ********************************************************** */
  // RECORD_KEYWORD [ KEY_KEYWORD ] [ IS_KEYWORD ] qualified-data-name
  public static boolean record_key_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_key_clause")) return false;
    if (!nextTokenIs(b, RECORD_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORD_KEYWORD);
    r = r && record_key_clause_1(b, l + 1);
    r = r && record_key_clause_2(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    exit_section_(b, m, RECORD_KEY_CLAUSE, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean record_key_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_key_clause_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean record_key_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_key_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // qualified-data-name
  public static boolean record_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_name")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RECORD_NAME, "<record name>");
    r = qualified_data_name(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // [ IS_KEYWORD ] VARYING_KEYWORD [ IN_KEYWORD ] [ SIZE_KEYWORD ] [ [ FROM_KEYWORD ] integer ] [ TO_KEYWORD integer ] [ CHARACTERS_KEYWORD ]
  public static boolean record_varying_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase")) return false;
    if (!nextTokenIs(b, "<record varying phrase>", IS_KEYWORD, VARYING_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RECORD_VARYING_PHRASE, "<record varying phrase>");
    r = record_varying_phrase_0(b, l + 1);
    r = r && consumeToken(b, VARYING_KEYWORD);
    r = r && record_varying_phrase_2(b, l + 1);
    r = r && record_varying_phrase_3(b, l + 1);
    r = r && record_varying_phrase_4(b, l + 1);
    r = r && record_varying_phrase_5(b, l + 1);
    r = r && record_varying_phrase_6(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean record_varying_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ IN_KEYWORD ]
  private static boolean record_varying_phrase_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_2")) return false;
    consumeToken(b, IN_KEYWORD);
    return true;
  }

  // [ SIZE_KEYWORD ]
  private static boolean record_varying_phrase_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_3")) return false;
    consumeToken(b, SIZE_KEYWORD);
    return true;
  }

  // [ [ FROM_KEYWORD ] integer ]
  private static boolean record_varying_phrase_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_4")) return false;
    record_varying_phrase_4_0(b, l + 1);
    return true;
  }

  // [ FROM_KEYWORD ] integer
  private static boolean record_varying_phrase_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = record_varying_phrase_4_0_0(b, l + 1);
    r = r && consumeToken(b, INTEGER);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ FROM_KEYWORD ]
  private static boolean record_varying_phrase_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_4_0_0")) return false;
    consumeToken(b, FROM_KEYWORD);
    return true;
  }

  // [ TO_KEYWORD integer ]
  private static boolean record_varying_phrase_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_5")) return false;
    parseTokens(b, 0, TO_KEYWORD, INTEGER);
    return true;
  }

  // [ CHARACTERS_KEYWORD ]
  private static boolean record_varying_phrase_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "record_varying_phrase_6")) return false;
    consumeToken(b, CHARACTERS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // RECORDING_KEYWORD [ MODE_KEYWORD ] [ IS_KEYWORD ] mode
  public static boolean recording_mode_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "recording_mode_clause")) return false;
    if (!nextTokenIs(b, RECORDING_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RECORDING_KEYWORD);
    r = r && recording_mode_clause_1(b, l + 1);
    r = r && recording_mode_clause_2(b, l + 1);
    r = r && mode(b, l + 1);
    exit_section_(b, m, RECORDING_MODE_CLAUSE, r);
    return r;
  }

  // [ MODE_KEYWORD ]
  private static boolean recording_mode_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "recording_mode_clause_1")) return false;
    consumeToken(b, MODE_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean recording_mode_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "recording_mode_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // REDEFINES_KEYWORD data-name
  public static boolean redefines_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "redefines_clause")) return false;
    if (!nextTokenIs(b, REDEFINES_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REDEFINES_KEYWORD);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, REDEFINES_CLAUSE, r);
    return r;
  }

  /* ********************************************************** */
  // arithmetic-expression relational-operator
  // arithmetic-expression
  public static boolean relation_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relation_condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RELATION_CONDITION, "<relation condition>");
    r = arithmetic_expression(b, l + 1);
    r = r && relational_operator(b, l + 1);
    r = r && arithmetic_expression(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // [ IS_KEYWORD ]
  // ( [ NOT_KEYWORD ] ( GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | LESS_KEYWORD [ THAN_KEYWORD ] | LESS_THAN_KEYWORD | EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD )
  // | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  // | GREATER_THAN_OR_EQUAL_KEYWORD
  // | LESS_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  // | LESS_THAN_KEYWORD EQUALS_KEYWORD )
  public static boolean relational_operator(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, RELATIONAL_OPERATOR, "<relational operator>");
    r = relational_operator_0(b, l + 1);
    r = r && relational_operator_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean relational_operator_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD ] ( GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | LESS_KEYWORD [ THAN_KEYWORD ] | LESS_THAN_KEYWORD | EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD )
  // | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  // | GREATER_THAN_OR_EQUAL_KEYWORD
  // | LESS_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  // | LESS_THAN_KEYWORD EQUALS_KEYWORD
  private static boolean relational_operator_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = relational_operator_1_0(b, l + 1);
    if (!r) r = relational_operator_1_1(b, l + 1);
    if (!r) r = consumeToken(b, GREATER_THAN_OR_EQUAL_KEYWORD);
    if (!r) r = relational_operator_1_3(b, l + 1);
    if (!r) r = parseTokens(b, 0, LESS_THAN_KEYWORD, EQUALS_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ NOT_KEYWORD ] ( GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | LESS_KEYWORD [ THAN_KEYWORD ] | LESS_THAN_KEYWORD | EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD )
  private static boolean relational_operator_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = relational_operator_1_0_0(b, l + 1);
    r = r && relational_operator_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ NOT_KEYWORD ]
  private static boolean relational_operator_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_0")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  // GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | LESS_KEYWORD [ THAN_KEYWORD ] | LESS_THAN_KEYWORD | EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD
  private static boolean relational_operator_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = relational_operator_1_0_1_0(b, l + 1);
    if (!r) r = consumeToken(b, GREATER_THAN_KEYWORD);
    if (!r) r = relational_operator_1_0_1_2(b, l + 1);
    if (!r) r = consumeToken(b, LESS_THAN_KEYWORD);
    if (!r) r = relational_operator_1_0_1_4(b, l + 1);
    if (!r) r = consumeToken(b, EQUALS_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // GREATER_KEYWORD [ THAN_KEYWORD ]
  private static boolean relational_operator_1_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GREATER_KEYWORD);
    r = r && relational_operator_1_0_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean relational_operator_1_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_0_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // LESS_KEYWORD [ THAN_KEYWORD ]
  private static boolean relational_operator_1_0_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LESS_KEYWORD);
    r = r && relational_operator_1_0_1_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean relational_operator_1_0_1_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_2_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean relational_operator_1_0_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EQUAL_KEYWORD);
    r = r && relational_operator_1_0_1_4_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean relational_operator_1_0_1_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_0_1_4_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean relational_operator_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GREATER_KEYWORD);
    r = r && relational_operator_1_1_1(b, l + 1);
    r = r && consumeTokens(b, 0, OR_KEYWORD, EQUAL_KEYWORD);
    r = r && relational_operator_1_1_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean relational_operator_1_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_1_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // [ TO_KEYWORD ]
  private static boolean relational_operator_1_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_1_4")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // LESS_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean relational_operator_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LESS_KEYWORD);
    r = r && relational_operator_1_3_1(b, l + 1);
    r = r && consumeTokens(b, 0, OR_KEYWORD, EQUAL_KEYWORD);
    r = r && relational_operator_1_3_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean relational_operator_1_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_3_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // [ TO_KEYWORD ]
  private static boolean relational_operator_1_3_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relational_operator_1_3_4")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // RELATIVE_KEYWORD [ KEY_KEYWORD ] [ IS_KEYWORD ] qualified-data-name
  public static boolean relative_key_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relative_key_clause")) return false;
    if (!nextTokenIs(b, RELATIVE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RELATIVE_KEYWORD);
    r = r && relative_key_clause_1(b, l + 1);
    r = r && relative_key_clause_2(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    exit_section_(b, m, RELATIVE_KEY_CLAUSE, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean relative_key_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relative_key_clause_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean relative_key_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "relative_key_clause_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // RELEASE_KEYWORD record-name [ FROM_KEYWORD identifier ]
  public static boolean release_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "release_statement")) return false;
    if (!nextTokenIs(b, RELEASE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RELEASE_KEYWORD);
    r = r && record_name(b, l + 1);
    r = r && release_statement_2(b, l + 1);
    exit_section_(b, m, RELEASE_STATEMENT, r);
    return r;
  }

  // [ FROM_KEYWORD identifier ]
  private static boolean release_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "release_statement_2")) return false;
    release_statement_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD identifier
  private static boolean release_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "release_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // RENAMES_KEYWORD qualified-data-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) qualified-data-name ]
  public static boolean renames_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "renames_clause")) return false;
    if (!nextTokenIs(b, RENAMES_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RENAMES_KEYWORD);
    r = r && qualified_data_name(b, l + 1);
    r = r && renames_clause_2(b, l + 1);
    exit_section_(b, m, RENAMES_CLAUSE, r);
    return r;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) qualified-data-name ]
  private static boolean renames_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "renames_clause_2")) return false;
    renames_clause_2_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) qualified-data-name
  private static boolean renames_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "renames_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = renames_clause_2_0_0(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean renames_clause_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "renames_clause_2_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // (	REPLACE_KEYWORD { QUOTED_PSEUDO_TEXT BY_KEYWORD QUOTED_PSEUDO_TEXT }+ DOT)|REPLACE_KEYWORD OFF_KEYWORD DOT
  public static boolean replace_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "replace_statement")) return false;
    if (!nextTokenIs(b, REPLACE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = replace_statement_0(b, l + 1);
    if (!r) r = parseTokens(b, 0, REPLACE_KEYWORD, OFF_KEYWORD, DOT);
    exit_section_(b, m, REPLACE_STATEMENT, r);
    return r;
  }

  // REPLACE_KEYWORD { QUOTED_PSEUDO_TEXT BY_KEYWORD QUOTED_PSEUDO_TEXT }+ DOT
  private static boolean replace_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "replace_statement_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REPLACE_KEYWORD);
    r = r && replace_statement_0_1(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // { QUOTED_PSEUDO_TEXT BY_KEYWORD QUOTED_PSEUDO_TEXT }+
  private static boolean replace_statement_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "replace_statement_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = replace_statement_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!replace_statement_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "replace_statement_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // QUOTED_PSEUDO_TEXT BY_KEYWORD QUOTED_PSEUDO_TEXT
  private static boolean replace_statement_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "replace_statement_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, QUOTED_PSEUDO_TEXT, BY_KEYWORD, QUOTED_PSEUDO_TEXT);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // RESERVE_KEYWORD integer [ ( AREA_KEYWORD | AREAS_KEYWORD ) ]
  public static boolean reserve_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "reserve_clause")) return false;
    if (!nextTokenIs(b, RESERVE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, RESERVE_KEYWORD, INTEGER);
    r = r && reserve_clause_2(b, l + 1);
    exit_section_(b, m, RESERVE_CLAUSE, r);
    return r;
  }

  // [ ( AREA_KEYWORD | AREAS_KEYWORD ) ]
  private static boolean reserve_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "reserve_clause_2")) return false;
    reserve_clause_2_0(b, l + 1);
    return true;
  }

  // AREA_KEYWORD | AREAS_KEYWORD
  private static boolean reserve_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "reserve_clause_2_0")) return false;
    boolean r;
    r = consumeToken(b, AREA_KEYWORD);
    if (!r) r = consumeToken(b, AREAS_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // RETURN_KEYWORD file-name [ RECORD_KEYWORD ] [ INTO_KEYWORD identifier ]
  // [ AT_KEYWORD ] END_KEYWORD statement-list
  // [ NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list ] [ END_RETURN_KEYWORD ]
  public static boolean return_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement")) return false;
    if (!nextTokenIs(b, RETURN_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, RETURN_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && return_statement_2(b, l + 1);
    r = r && return_statement_3(b, l + 1);
    r = r && return_statement_4(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    r = r && return_statement_7(b, l + 1);
    r = r && return_statement_8(b, l + 1);
    exit_section_(b, m, RETURN_STATEMENT, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean return_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_2")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ INTO_KEYWORD identifier ]
  private static boolean return_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_3")) return false;
    return_statement_3_0(b, l + 1);
    return true;
  }

  // INTO_KEYWORD identifier
  private static boolean return_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INTO_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean return_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_4")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list ]
  private static boolean return_statement_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_7")) return false;
    return_statement_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ AT_KEYWORD ] END_KEYWORD statement-list
  private static boolean return_statement_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && return_statement_7_0_1(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean return_statement_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_7_0_1")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // [ END_RETURN_KEYWORD ]
  private static boolean return_statement_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "return_statement_8")) return false;
    consumeToken(b, END_RETURN_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // REWRITE_KEYWORD record-name [ FROM_KEYWORD identifier ]
  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ END_REWRITE_KEYWORD ]
  public static boolean rewrite_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement")) return false;
    if (!nextTokenIs(b, REWRITE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, REWRITE_KEYWORD);
    r = r && record_name(b, l + 1);
    r = r && rewrite_statement_2(b, l + 1);
    r = r && rewrite_statement_3(b, l + 1);
    r = r && rewrite_statement_4(b, l + 1);
    r = r && rewrite_statement_5(b, l + 1);
    exit_section_(b, m, REWRITE_STATEMENT, r);
    return r;
  }

  // [ FROM_KEYWORD identifier ]
  private static boolean rewrite_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_2")) return false;
    rewrite_statement_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD identifier
  private static boolean rewrite_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean rewrite_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_3")) return false;
    rewrite_statement_3_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean rewrite_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && rewrite_statement_3_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean rewrite_statement_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_3_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean rewrite_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_4")) return false;
    rewrite_statement_4_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean rewrite_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && rewrite_statement_4_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean rewrite_statement_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_4_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_REWRITE_KEYWORD ]
  private static boolean rewrite_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "rewrite_statement_5")) return false;
    consumeToken(b, END_REWRITE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean routine_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "routine_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, ROUTINE_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // (SEARCH_KEYWORD identifier [ VARYING_KEYWORD ( identifier | index-name ) ]
  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  // { WHEN_KEYWORD condition ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD ) }+
  // [ END_SEARCH_KEYWORD ])|
  // (SEARCH_KEYWORD ALL_KEYWORD identifier [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  // WHEN_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference )
  // { AND_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference ) }*
  // ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD ) [ END_SEARCH_KEYWORD ])
  public static boolean search_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement")) return false;
    if (!nextTokenIs(b, SEARCH_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_0(b, l + 1);
    if (!r) r = search_statement_1(b, l + 1);
    exit_section_(b, m, SEARCH_STATEMENT, r);
    return r;
  }

  // SEARCH_KEYWORD identifier [ VARYING_KEYWORD ( identifier | index-name ) ]
  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  // { WHEN_KEYWORD condition ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD ) }+
  // [ END_SEARCH_KEYWORD ]
  private static boolean search_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SEARCH_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && search_statement_0_2(b, l + 1);
    r = r && search_statement_0_3(b, l + 1);
    r = r && search_statement_0_4(b, l + 1);
    r = r && search_statement_0_5(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ VARYING_KEYWORD ( identifier | index-name ) ]
  private static boolean search_statement_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_2")) return false;
    search_statement_0_2_0(b, l + 1);
    return true;
  }

  // VARYING_KEYWORD ( identifier | index-name )
  private static boolean search_statement_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, VARYING_KEYWORD);
    r = r && search_statement_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | index-name
  private static boolean search_statement_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_2_0_1")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = index_name(b, l + 1);
    return r;
  }

  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  private static boolean search_statement_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_3")) return false;
    search_statement_0_3_0(b, l + 1);
    return true;
  }

  // [ AT_KEYWORD ] END_KEYWORD statement-list
  private static boolean search_statement_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_0_3_0_0(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean search_statement_0_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_3_0_0")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // { WHEN_KEYWORD condition ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD ) }+
  private static boolean search_statement_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_0_4_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!search_statement_0_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "search_statement_0_4", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // WHEN_KEYWORD condition ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD )
  private static boolean search_statement_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, WHEN_KEYWORD);
    r = r && condition(b, l + 1);
    r = r && search_statement_0_4_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // statement-list | NEXT_KEYWORD SENTENCE_KEYWORD
  private static boolean search_statement_0_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_4_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement_list(b, l + 1);
    if (!r) r = parseTokens(b, 0, NEXT_KEYWORD, SENTENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ END_SEARCH_KEYWORD ]
  private static boolean search_statement_0_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_0_5")) return false;
    consumeToken(b, END_SEARCH_KEYWORD);
    return true;
  }

  // SEARCH_KEYWORD ALL_KEYWORD identifier [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  // WHEN_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference )
  // { AND_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference ) }*
  // ( statement-list | NEXT_KEYWORD SENTENCE_KEYWORD ) [ END_SEARCH_KEYWORD ]
  private static boolean search_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, SEARCH_KEYWORD, ALL_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && search_statement_1_3(b, l + 1);
    r = r && consumeToken(b, WHEN_KEYWORD);
    r = r && search_statement_1_5(b, l + 1);
    r = r && search_statement_1_6(b, l + 1);
    r = r && search_statement_1_7(b, l + 1);
    r = r && search_statement_1_8(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ AT_KEYWORD ] END_KEYWORD statement-list ]
  private static boolean search_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_3")) return false;
    search_statement_1_3_0(b, l + 1);
    return true;
  }

  // [ AT_KEYWORD ] END_KEYWORD statement-list
  private static boolean search_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_1_3_0_0(b, l + 1);
    r = r && consumeToken(b, END_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean search_statement_1_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_3_0_0")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference
  private static boolean search_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_1_5_0(b, l + 1);
    if (!r) r = condition_name_reference(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression )
  private static boolean search_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    r = r && search_statement_1_5_0_1(b, l + 1);
    r = r && search_statement_1_5_0_2(b, l + 1);
    r = r && search_statement_1_5_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean search_statement_1_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD
  private static boolean search_statement_1_5_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_1_5_0_2_0(b, l + 1);
    if (!r) r = consumeToken(b, EQUALS_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean search_statement_1_5_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EQUAL_KEYWORD);
    r = r && search_statement_1_5_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean search_statement_1_5_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0_2_0_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // identifier | literal | arithmetic-expression
  private static boolean search_statement_1_5_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_5_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    return r;
  }

  // { AND_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference ) }*
  private static boolean search_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6")) return false;
    while (true) {
      int c = current_position_(b);
      if (!search_statement_1_6_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "search_statement_1_6", c)) break;
    }
    return true;
  }

  // AND_KEYWORD ( qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference )
  private static boolean search_statement_1_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, AND_KEYWORD);
    r = r && search_statement_1_6_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression ) | condition-name-reference
  private static boolean search_statement_1_6_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_1_6_0_1_0(b, l + 1);
    if (!r) r = condition_name_reference(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // qualified-data-name [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD ) ( identifier | literal | arithmetic-expression )
  private static boolean search_statement_1_6_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    r = r && search_statement_1_6_0_1_0_1(b, l + 1);
    r = r && search_statement_1_6_0_1_0_2(b, l + 1);
    r = r && search_statement_1_6_0_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean search_statement_1_6_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD
  private static boolean search_statement_1_6_0_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = search_statement_1_6_0_1_0_2_0(b, l + 1);
    if (!r) r = consumeToken(b, EQUALS_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean search_statement_1_6_0_1_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EQUAL_KEYWORD);
    r = r && search_statement_1_6_0_1_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean search_statement_1_6_0_1_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0_2_0_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // identifier | literal | arithmetic-expression
  private static boolean search_statement_1_6_0_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_6_0_1_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = arithmetic_expression(b, l + 1);
    return r;
  }

  // statement-list | NEXT_KEYWORD SENTENCE_KEYWORD
  private static boolean search_statement_1_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_7")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement_list(b, l + 1);
    if (!r) r = parseTokens(b, 0, NEXT_KEYWORD, SENTENCE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ END_SEARCH_KEYWORD ]
  private static boolean search_statement_1_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "search_statement_1_8")) return false;
    consumeToken(b, END_SEARCH_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // section-name SECTION_KEYWORD [ PRIORITY_NUMBER ]
  public static boolean section_header(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "section_header")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = section_name(b, l + 1);
    r = r && consumeToken(b, SECTION_KEYWORD);
    r = r && section_header_2(b, l + 1);
    exit_section_(b, m, SECTION_HEADER, r);
    return r;
  }

  // [ PRIORITY_NUMBER ]
  private static boolean section_header_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "section_header_2")) return false;
    consumeToken(b, PRIORITY_NUMBER);
    return true;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean section_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "section_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, SECTION_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // paragraphs { section-header DOT paragraphs }*
  public static boolean sections(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sections")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SECTIONS, "<sections>");
    r = paragraphs(b, l + 1);
    r = r && sections_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { section-header DOT paragraphs }*
  private static boolean sections_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sections_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!sections_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sections_1", c)) break;
    }
    return true;
  }

  // section-header DOT paragraphs
  private static boolean sections_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sections_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = section_header(b, l + 1);
    r = r && consumeToken(b, DOT);
    r = r && paragraphs(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // SELECT_KEYWORD [ OPTIONAL_KEYWORD ] file-name
  public static boolean select_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "select_clause")) return false;
    if (!nextTokenIs(b, SELECT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SELECT_KEYWORD);
    r = r && select_clause_1(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, SELECT_CLAUSE, r);
    return r;
  }

  // [ OPTIONAL_KEYWORD ]
  private static boolean select_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "select_clause_1")) return false;
    consumeToken(b, OPTIONAL_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // statement-list DOT
  public static boolean sentence(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sentence")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SENTENCE, "<sentence>");
    r = statement_list(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // SERVICE_KEYWORD LABEL_KEYWORD
  public static boolean service_label_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "service_label_statement")) return false;
    if (!nextTokenIs(b, SERVICE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, SERVICE_KEYWORD, LABEL_KEYWORD);
    exit_section_(b, m, SERVICE_LABEL_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // SERVICE_KEYWORD RELOAD_KEYWORD identifier
  public static boolean service_reload_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "service_reload_statement")) return false;
    if (!nextTokenIs(b, SERVICE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, SERVICE_KEYWORD, RELOAD_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, SERVICE_RELOAD_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // set-statement_1| set-statement_2| set-statement_3 | set-statement_4| set-statement_5
  public static boolean set_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_1(b, l + 1);
    if (!r) r = set_statement_2(b, l + 1);
    if (!r) r = set_statement_3(b, l + 1);
    if (!r) r = set_statement_4(b, l + 1);
    if (!r) r = set_statement_5(b, l + 1);
    exit_section_(b, m, SET_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // SET_KEYWORD { ( index-name | identifier ) }+ TO_KEYWORD ( index-name | identifier | integer )
  public static boolean set_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_1")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SET_KEYWORD);
    r = r && set_statement_1_1(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && set_statement_1_3(b, l + 1);
    exit_section_(b, m, SET_STATEMENT_1, r);
    return r;
  }

  // { ( index-name | identifier ) }+
  private static boolean set_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // index-name | identifier
  private static boolean set_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_1_1_0")) return false;
    boolean r;
    r = index_name(b, l + 1);
    if (!r) r = identifier(b, l + 1);
    return r;
  }

  // index-name | identifier | integer
  private static boolean set_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_1_3")) return false;
    boolean r;
    r = index_name(b, l + 1);
    if (!r) r = identifier(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  /* ********************************************************** */
  // SET_KEYWORD { index-name }+ ( UP_KEYWORD BY_KEYWORD | DOWN_KEYWORD BY_KEYWORD ) ( identifier | integer )
  public static boolean set_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_2")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SET_KEYWORD);
    r = r && set_statement_2_1(b, l + 1);
    r = r && set_statement_2_2(b, l + 1);
    r = r && set_statement_2_3(b, l + 1);
    exit_section_(b, m, SET_STATEMENT_2, r);
    return r;
  }

  // { index-name }+
  private static boolean set_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_2_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_2_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_2_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_2_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { index-name }
  private static boolean set_statement_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = index_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // UP_KEYWORD BY_KEYWORD | DOWN_KEYWORD BY_KEYWORD
  private static boolean set_statement_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_2_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = parseTokens(b, 0, UP_KEYWORD, BY_KEYWORD);
    if (!r) r = parseTokens(b, 0, DOWN_KEYWORD, BY_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | integer
  private static boolean set_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_2_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  /* ********************************************************** */
  // SET_KEYWORD { { mnemonic-name }+ TO_KEYWORD ( ON_KEYWORD | OFF_KEYWORD ) }+
  public static boolean set_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SET_KEYWORD);
    r = r && set_statement_3_1(b, l + 1);
    exit_section_(b, m, SET_STATEMENT_3, r);
    return r;
  }

  // { { mnemonic-name }+ TO_KEYWORD ( ON_KEYWORD | OFF_KEYWORD ) }+
  private static boolean set_statement_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_3_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_3_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_3_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { mnemonic-name }+ TO_KEYWORD ( ON_KEYWORD | OFF_KEYWORD )
  private static boolean set_statement_3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_3_1_0_0(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && set_statement_3_1_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { mnemonic-name }+
  private static boolean set_statement_3_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_3_1_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_3_1_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_3_1_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { mnemonic-name }
  private static boolean set_statement_3_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3_1_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = mnemonic_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ON_KEYWORD | OFF_KEYWORD
  private static boolean set_statement_3_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_3_1_0_2")) return false;
    boolean r;
    r = consumeToken(b, ON_KEYWORD);
    if (!r) r = consumeToken(b, OFF_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // SET_KEYWORD { condition-name-reference }+ TO_KEYWORD TRUE_KEYWORD
  public static boolean set_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_4")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SET_KEYWORD);
    r = r && set_statement_4_1(b, l + 1);
    r = r && consumeTokens(b, 0, TO_KEYWORD, TRUE_KEYWORD);
    exit_section_(b, m, SET_STATEMENT_4, r);
    return r;
  }

  // { condition-name-reference }+
  private static boolean set_statement_4_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_4_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_4_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_4_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_4_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { condition-name-reference }
  private static boolean set_statement_4_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_4_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // SET_KEYWORD { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier ) }+
  // TO_KEYWORD ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | NULL_KEYWORD | NULLS_KEYWORD )
  public static boolean set_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5")) return false;
    if (!nextTokenIs(b, SET_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SET_KEYWORD);
    r = r && set_statement_5_1(b, l + 1);
    r = r && consumeToken(b, TO_KEYWORD);
    r = r && set_statement_5_3(b, l + 1);
    exit_section_(b, m, SET_STATEMENT_5, r);
    return r;
  }

  // { ( identifier | ADDRESS_KEYWORD OF_KEYWORD identifier ) }+
  private static boolean set_statement_5_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = set_statement_5_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!set_statement_5_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "set_statement_5_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean set_statement_5_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    if (!r) r = set_statement_5_1_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean set_statement_5_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5_1_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | ADDRESS_KEYWORD OF_KEYWORD identifier | NULL_KEYWORD | NULLS_KEYWORD
  private static boolean set_statement_5_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    if (!r) r = set_statement_5_3_1(b, l + 1);
    if (!r) r = consumeToken(b, NULL_KEYWORD);
    if (!r) r = consumeToken(b, NULLS_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // ADDRESS_KEYWORD OF_KEYWORD identifier
  private static boolean set_statement_5_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "set_statement_5_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // [ SIGN_KEYWORD [ IS_KEYWORD ] ] ( LEADING_KEYWORD | TRAILING_KEYWORD ) [ SEPARATE_KEYWORD [ CHARACTER_KEYWORD ] ]
  public static boolean sign_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SIGN_CLAUSE, "<sign clause>");
    r = sign_clause_0(b, l + 1);
    r = r && sign_clause_1(b, l + 1);
    r = r && sign_clause_2(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ SIGN_KEYWORD [ IS_KEYWORD ] ]
  private static boolean sign_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_0")) return false;
    sign_clause_0_0(b, l + 1);
    return true;
  }

  // SIGN_KEYWORD [ IS_KEYWORD ]
  private static boolean sign_clause_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SIGN_KEYWORD);
    r = r && sign_clause_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean sign_clause_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // LEADING_KEYWORD | TRAILING_KEYWORD
  private static boolean sign_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_1")) return false;
    boolean r;
    r = consumeToken(b, LEADING_KEYWORD);
    if (!r) r = consumeToken(b, TRAILING_KEYWORD);
    return r;
  }

  // [ SEPARATE_KEYWORD [ CHARACTER_KEYWORD ] ]
  private static boolean sign_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_2")) return false;
    sign_clause_2_0(b, l + 1);
    return true;
  }

  // SEPARATE_KEYWORD [ CHARACTER_KEYWORD ]
  private static boolean sign_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SEPARATE_KEYWORD);
    r = r && sign_clause_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ CHARACTER_KEYWORD ]
  private static boolean sign_clause_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_clause_2_0_1")) return false;
    consumeToken(b, CHARACTER_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // arithmetic-expression [ IS_KEYWORD ] [ NOT_KEYWORD ] ( POSITIVE_KEYWORD | NEGATIVE_KEYWORD | ZERO_KEYWORD )
  public static boolean sign_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SIGN_CONDITION, "<sign condition>");
    r = arithmetic_expression(b, l + 1);
    r = r && sign_condition_1(b, l + 1);
    r = r && sign_condition_2(b, l + 1);
    r = r && sign_condition_3(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean sign_condition_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_condition_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD ]
  private static boolean sign_condition_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_condition_2")) return false;
    consumeToken(b, NOT_KEYWORD);
    return true;
  }

  // POSITIVE_KEYWORD | NEGATIVE_KEYWORD | ZERO_KEYWORD
  private static boolean sign_condition_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sign_condition_3")) return false;
    boolean r;
    r = consumeToken(b, POSITIVE_KEYWORD);
    if (!r) r = consumeToken(b, NEGATIVE_KEYWORD);
    if (!r) r = consumeToken(b, ZERO_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // relation-condition
  // | condition-name-condition
  // | class-condition
  // | sign-condition
  // | switch-status-condition
  // | LPAREN_KEYWORD condition RPAREN_KEYWORD
  public static boolean simple_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "simple_condition")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SIMPLE_CONDITION, "<simple condition>");
    r = relation_condition(b, l + 1);
    if (!r) r = condition_name_condition(b, l + 1);
    if (!r) r = class_condition(b, l + 1);
    if (!r) r = sign_condition(b, l + 1);
    if (!r) r = switch_status_condition(b, l + 1);
    if (!r) r = simple_condition_5(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // LPAREN_KEYWORD condition RPAREN_KEYWORD
  private static boolean simple_condition_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "simple_condition_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, LPAREN_KEYWORD);
    r = r && condition(b, l + 1);
    r = r && consumeToken(b, RPAREN_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // ( SKIP1_KEYWORD | SKIP2_KEYWORD | SKIP3_KEYWORD ) [ DOT ]
  public static boolean skip1_2_3_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "skip1_2_3_statement")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SKIP_1_2_3_STATEMENT, "<skip 1 2 3 statement>");
    r = skip1_2_3_statement_0(b, l + 1);
    r = r && skip1_2_3_statement_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // SKIP1_KEYWORD | SKIP2_KEYWORD | SKIP3_KEYWORD
  private static boolean skip1_2_3_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "skip1_2_3_statement_0")) return false;
    boolean r;
    r = consumeToken(b, SKIP1_KEYWORD);
    if (!r) r = consumeToken(b, SKIP2_KEYWORD);
    if (!r) r = consumeToken(b, SKIP3_KEYWORD);
    return r;
  }

  // [ DOT ]
  private static boolean skip1_2_3_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "skip1_2_3_statement_1")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // [ RERUN_KEYWORD ON_KEYWORD assignment-name ]
  // { SAME_KEYWORD ( RECORD_KEYWORD | SORT_KEYWORD | SORT_MERGE_KEYWORD ) [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+ }+
  public static boolean sort_merge_i_o_control_entries(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries")) return false;
    if (!nextTokenIs(b, "<sort merge i o control entries>", RERUN_KEYWORD, SAME_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SORT_MERGE_I_O_CONTROL_ENTRIES, "<sort merge i o control entries>");
    r = sort_merge_i_o_control_entries_0(b, l + 1);
    r = r && sort_merge_i_o_control_entries_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ RERUN_KEYWORD ON_KEYWORD assignment-name ]
  private static boolean sort_merge_i_o_control_entries_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_0")) return false;
    sort_merge_i_o_control_entries_0_0(b, l + 1);
    return true;
  }

  // RERUN_KEYWORD ON_KEYWORD assignment-name
  private static boolean sort_merge_i_o_control_entries_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, RERUN_KEYWORD, ON_KEYWORD);
    r = r && assignment_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { SAME_KEYWORD ( RECORD_KEYWORD | SORT_KEYWORD | SORT_MERGE_KEYWORD ) [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+ }+
  private static boolean sort_merge_i_o_control_entries_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_merge_i_o_control_entries_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_merge_i_o_control_entries_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_merge_i_o_control_entries_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // SAME_KEYWORD ( RECORD_KEYWORD | SORT_KEYWORD | SORT_MERGE_KEYWORD ) [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+
  private static boolean sort_merge_i_o_control_entries_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SAME_KEYWORD);
    r = r && sort_merge_i_o_control_entries_1_0_1(b, l + 1);
    r = r && sort_merge_i_o_control_entries_1_0_2(b, l + 1);
    r = r && sort_merge_i_o_control_entries_1_0_3(b, l + 1);
    r = r && file_name(b, l + 1);
    r = r && sort_merge_i_o_control_entries_1_0_5(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // RECORD_KEYWORD | SORT_KEYWORD | SORT_MERGE_KEYWORD
  private static boolean sort_merge_i_o_control_entries_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0_1")) return false;
    boolean r;
    r = consumeToken(b, RECORD_KEYWORD);
    if (!r) r = consumeToken(b, SORT_KEYWORD);
    if (!r) r = consumeToken(b, SORT_MERGE_KEYWORD);
    return r;
  }

  // [ AREA_KEYWORD ]
  private static boolean sort_merge_i_o_control_entries_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0_2")) return false;
    consumeToken(b, AREA_KEYWORD);
    return true;
  }

  // [ FOR_KEYWORD ]
  private static boolean sort_merge_i_o_control_entries_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0_3")) return false;
    consumeToken(b, FOR_KEYWORD);
    return true;
  }

  // { file-name }+
  private static boolean sort_merge_i_o_control_entries_1_0_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_merge_i_o_control_entries_1_0_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_merge_i_o_control_entries_1_0_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_merge_i_o_control_entries_1_0_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean sort_merge_i_o_control_entries_1_0_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_merge_i_o_control_entries_1_0_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // SORT_KEYWORD file-name { [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+ }+
  // [ [ WITH_KEYWORD ] DUPLICATES_KEYWORD [ IN_KEYWORD ] [ ORDER_KEYWORD ] ]
  // [ [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ]
  // ( USING_KEYWORD { file-name }+ | INPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] )
  // ( GIVING_KEYWORD { file-name }+ | OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ] )
  public static boolean sort_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement")) return false;
    if (!nextTokenIs(b, SORT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SORT_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && sort_statement_2(b, l + 1);
    r = r && sort_statement_3(b, l + 1);
    r = r && sort_statement_4(b, l + 1);
    r = r && sort_statement_5(b, l + 1);
    r = r && sort_statement_6(b, l + 1);
    exit_section_(b, m, SORT_STATEMENT, r);
    return r;
  }

  // { [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+ }+
  private static boolean sort_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_statement_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_statement_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ] ( ASCENDING_KEYWORD | DESCENDING_KEYWORD ) [ KEY_KEYWORD ] { qualified-data-name }+
  private static boolean sort_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_2_0_0(b, l + 1);
    r = r && sort_statement_2_0_1(b, l + 1);
    r = r && sort_statement_2_0_2(b, l + 1);
    r = r && sort_statement_2_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean sort_statement_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // ASCENDING_KEYWORD | DESCENDING_KEYWORD
  private static boolean sort_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0_1")) return false;
    boolean r;
    r = consumeToken(b, ASCENDING_KEYWORD);
    if (!r) r = consumeToken(b, DESCENDING_KEYWORD);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean sort_statement_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // { qualified-data-name }+
  private static boolean sort_statement_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_2_0_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_statement_2_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_statement_2_0_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { qualified-data-name }
  private static boolean sort_statement_2_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_2_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ WITH_KEYWORD ] DUPLICATES_KEYWORD [ IN_KEYWORD ] [ ORDER_KEYWORD ] ]
  private static boolean sort_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_3")) return false;
    sort_statement_3_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] DUPLICATES_KEYWORD [ IN_KEYWORD ] [ ORDER_KEYWORD ]
  private static boolean sort_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_3_0_0(b, l + 1);
    r = r && consumeToken(b, DUPLICATES_KEYWORD);
    r = r && sort_statement_3_0_2(b, l + 1);
    r = r && sort_statement_3_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean sort_statement_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_3_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // [ IN_KEYWORD ]
  private static boolean sort_statement_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_3_0_2")) return false;
    consumeToken(b, IN_KEYWORD);
    return true;
  }

  // [ ORDER_KEYWORD ]
  private static boolean sort_statement_3_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_3_0_3")) return false;
    consumeToken(b, ORDER_KEYWORD);
    return true;
  }

  // [ [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name ]
  private static boolean sort_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_4")) return false;
    sort_statement_4_0(b, l + 1);
    return true;
  }

  // [ COLLATING_KEYWORD ] SEQUENCE_KEYWORD [ IS_KEYWORD ] alphabet-name
  private static boolean sort_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_4_0_0(b, l + 1);
    r = r && consumeToken(b, SEQUENCE_KEYWORD);
    r = r && sort_statement_4_0_2(b, l + 1);
    r = r && alphabet_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ COLLATING_KEYWORD ]
  private static boolean sort_statement_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_4_0_0")) return false;
    consumeToken(b, COLLATING_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean sort_statement_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_4_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // USING_KEYWORD { file-name }+ | INPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_5_0(b, l + 1);
    if (!r) r = sort_statement_5_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // USING_KEYWORD { file-name }+
  private static boolean sort_statement_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USING_KEYWORD);
    r = r && sort_statement_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean sort_statement_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_5_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_statement_5_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_statement_5_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean sort_statement_5_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // INPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_5_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, INPUT_KEYWORD, PROCEDURE_KEYWORD);
    r = r && sort_statement_5_1_2(b, l + 1);
    r = r && procedure_name(b, l + 1);
    r = r && sort_statement_5_1_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean sort_statement_5_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_1_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_5_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_1_4")) return false;
    sort_statement_5_1_4_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean sort_statement_5_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_5_1_4_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean sort_statement_5_1_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_5_1_4_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  // GIVING_KEYWORD { file-name }+ | OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_6_0(b, l + 1);
    if (!r) r = sort_statement_6_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // GIVING_KEYWORD { file-name }+
  private static boolean sort_statement_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GIVING_KEYWORD);
    r = r && sort_statement_6_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean sort_statement_6_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_6_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!sort_statement_6_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "sort_statement_6_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean sort_statement_6_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // OUTPUT_KEYWORD PROCEDURE_KEYWORD [ IS_KEYWORD ] procedure-name [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_6_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, OUTPUT_KEYWORD, PROCEDURE_KEYWORD);
    r = r && sort_statement_6_1_2(b, l + 1);
    r = r && procedure_name(b, l + 1);
    r = r && sort_statement_6_1_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean sort_statement_6_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_1_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name ]
  private static boolean sort_statement_6_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_1_4")) return false;
    sort_statement_6_1_4_0(b, l + 1);
    return true;
  }

  // ( THROUGH_KEYWORD | THRU_KEYWORD ) procedure-name
  private static boolean sort_statement_6_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = sort_statement_6_1_4_0_0(b, l + 1);
    r = r && procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // THROUGH_KEYWORD | THRU_KEYWORD
  private static boolean sort_statement_6_1_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "sort_statement_6_1_4_0_0")) return false;
    boolean r;
    r = consumeToken(b, THROUGH_KEYWORD);
    if (!r) r = consumeToken(b, THRU_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // SOURCE_COMPUTER_KEYWORD DOT
  // [ computer-name [ [ WITH_KEYWORD ] DEBUGGING_KEYWORD MODE_KEYWORD ] DOT ]
  public static boolean source_computer_paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph")) return false;
    if (!nextTokenIs(b, SOURCE_COMPUTER_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, SOURCE_COMPUTER_KEYWORD, DOT);
    r = r && source_computer_paragraph_2(b, l + 1);
    exit_section_(b, m, SOURCE_COMPUTER_PARAGRAPH, r);
    return r;
  }

  // [ computer-name [ [ WITH_KEYWORD ] DEBUGGING_KEYWORD MODE_KEYWORD ] DOT ]
  private static boolean source_computer_paragraph_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph_2")) return false;
    source_computer_paragraph_2_0(b, l + 1);
    return true;
  }

  // computer-name [ [ WITH_KEYWORD ] DEBUGGING_KEYWORD MODE_KEYWORD ] DOT
  private static boolean source_computer_paragraph_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = computer_name(b, l + 1);
    r = r && source_computer_paragraph_2_0_1(b, l + 1);
    r = r && consumeToken(b, DOT);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ [ WITH_KEYWORD ] DEBUGGING_KEYWORD MODE_KEYWORD ]
  private static boolean source_computer_paragraph_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph_2_0_1")) return false;
    source_computer_paragraph_2_0_1_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] DEBUGGING_KEYWORD MODE_KEYWORD
  private static boolean source_computer_paragraph_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph_2_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = source_computer_paragraph_2_0_1_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, DEBUGGING_KEYWORD, MODE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean source_computer_paragraph_2_0_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "source_computer_paragraph_2_0_1_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // SPECIAL_NAMES_KEYWORD DOT { ( environment-name [ IS_KEYWORD ] mnemonic-name | environment-name ( [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ] | special-names-paragraph-status-phrase ) ) }*
  // special-names-paragraph-clauses [ DOT ]
  public static boolean special_names_paragraph(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph")) return false;
    if (!nextTokenIs(b, SPECIAL_NAMES_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, SPECIAL_NAMES_KEYWORD, DOT);
    r = r && special_names_paragraph_2(b, l + 1);
    r = r && special_names_paragraph_clauses(b, l + 1);
    r = r && special_names_paragraph_4(b, l + 1);
    exit_section_(b, m, SPECIAL_NAMES_PARAGRAPH, r);
    return r;
  }

  // { ( environment-name [ IS_KEYWORD ] mnemonic-name | environment-name ( [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ] | special-names-paragraph-status-phrase ) ) }*
  private static boolean special_names_paragraph_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2")) return false;
    while (true) {
      int c = current_position_(b);
      if (!special_names_paragraph_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "special_names_paragraph_2", c)) break;
    }
    return true;
  }

  // environment-name [ IS_KEYWORD ] mnemonic-name | environment-name ( [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ] | special-names-paragraph-status-phrase )
  private static boolean special_names_paragraph_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_2_0_0(b, l + 1);
    if (!r) r = special_names_paragraph_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // environment-name [ IS_KEYWORD ] mnemonic-name
  private static boolean special_names_paragraph_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = environment_name(b, l + 1);
    r = r && special_names_paragraph_2_0_0_1(b, l + 1);
    r = r && mnemonic_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_2_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // environment-name ( [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ] | special-names-paragraph-status-phrase )
  private static boolean special_names_paragraph_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = environment_name(b, l + 1);
    r = r && special_names_paragraph_2_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ] | special-names-paragraph-status-phrase
  private static boolean special_names_paragraph_2_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_2_0_1_1_0(b, l + 1);
    if (!r) r = special_names_paragraph_status_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ] mnemonic-name [ special-names-paragraph-status-phrase ]
  private static boolean special_names_paragraph_2_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_2_0_1_1_0_0(b, l + 1);
    r = r && mnemonic_name(b, l + 1);
    r = r && special_names_paragraph_2_0_1_1_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_2_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_1_1_0_0")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ special-names-paragraph-status-phrase ]
  private static boolean special_names_paragraph_2_0_1_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_2_0_1_1_0_2")) return false;
    special_names_paragraph_status_phrase(b, l + 1);
    return true;
  }

  // [ DOT ]
  private static boolean special_names_paragraph_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_4")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // special-names-paragraph-clauses_added*
  public static boolean special_names_paragraph_clauses(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses")) return false;
    Marker m = enter_section_(b, l, _NONE_, SPECIAL_NAMES_PARAGRAPH_CLAUSES, "<special names paragraph clauses>");
    while (true) {
      int c = current_position_(b);
      if (!special_names_paragraph_clauses_added(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "special_names_paragraph_clauses", c)) break;
    }
    exit_section_(b, l, m, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // { alphabet-clause }+
  //                                         | { symbolic-characters-clause }+
  //                                         | { class-clause }+
  //                                         |  currency-sign-clause
  //                                         | decimal-point-clause
  public static boolean special_names_paragraph_clauses_added(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SPECIAL_NAMES_PARAGRAPH_CLAUSES_ADDED, "<special names paragraph clauses added>");
    r = special_names_paragraph_clauses_added_0(b, l + 1);
    if (!r) r = special_names_paragraph_clauses_added_1(b, l + 1);
    if (!r) r = special_names_paragraph_clauses_added_2(b, l + 1);
    if (!r) r = currency_sign_clause(b, l + 1);
    if (!r) r = decimal_point_clause(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { alphabet-clause }+
  private static boolean special_names_paragraph_clauses_added_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_clauses_added_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!special_names_paragraph_clauses_added_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "special_names_paragraph_clauses_added_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { alphabet-clause }
  private static boolean special_names_paragraph_clauses_added_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = alphabet_clause(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { symbolic-characters-clause }+
  private static boolean special_names_paragraph_clauses_added_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_clauses_added_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!special_names_paragraph_clauses_added_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "special_names_paragraph_clauses_added_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { symbolic-characters-clause }
  private static boolean special_names_paragraph_clauses_added_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = symbolic_characters_clause(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { class-clause }+
  private static boolean special_names_paragraph_clauses_added_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = special_names_paragraph_clauses_added_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!special_names_paragraph_clauses_added_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "special_names_paragraph_clauses_added_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { class-clause }
  private static boolean special_names_paragraph_clauses_added_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_clauses_added_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = class_clause(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition [ OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ] | OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition [ ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ]
  public static boolean special_names_paragraph_status_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase")) return false;
    if (!nextTokenIs(b, "<special names paragraph status phrase>", OFF_KEYWORD, ON_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SPECIAL_NAMES_PARAGRAPH_STATUS_PHRASE, "<special names paragraph status phrase>");
    r = special_names_paragraph_status_phrase_0(b, l + 1);
    if (!r) r = special_names_paragraph_status_phrase_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition [ OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ]
  private static boolean special_names_paragraph_status_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ON_KEYWORD);
    r = r && special_names_paragraph_status_phrase_0_1(b, l + 1);
    r = r && special_names_paragraph_status_phrase_0_2(b, l + 1);
    r = r && condition(b, l + 1);
    r = r && special_names_paragraph_status_phrase_0_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ STATUS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_1")) return false;
    consumeToken(b, STATUS_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ]
  private static boolean special_names_paragraph_status_phrase_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_4")) return false;
    special_names_paragraph_status_phrase_0_4_0(b, l + 1);
    return true;
  }

  // OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition
  private static boolean special_names_paragraph_status_phrase_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OFF_KEYWORD);
    r = r && special_names_paragraph_status_phrase_0_4_0_1(b, l + 1);
    r = r && special_names_paragraph_status_phrase_0_4_0_2(b, l + 1);
    r = r && condition(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ STATUS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_0_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_4_0_1")) return false;
    consumeToken(b, STATUS_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_0_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_0_4_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // OFF_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition [ ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ]
  private static boolean special_names_paragraph_status_phrase_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OFF_KEYWORD);
    r = r && special_names_paragraph_status_phrase_1_1(b, l + 1);
    r = r && special_names_paragraph_status_phrase_1_2(b, l + 1);
    r = r && condition(b, l + 1);
    r = r && special_names_paragraph_status_phrase_1_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ STATUS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_1")) return false;
    consumeToken(b, STATUS_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // [ ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition ]
  private static boolean special_names_paragraph_status_phrase_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_4")) return false;
    special_names_paragraph_status_phrase_1_4_0(b, l + 1);
    return true;
  }

  // ON_KEYWORD [ STATUS_KEYWORD ] [ IS_KEYWORD ] condition
  private static boolean special_names_paragraph_status_phrase_1_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, ON_KEYWORD);
    r = r && special_names_paragraph_status_phrase_1_4_0_1(b, l + 1);
    r = r && special_names_paragraph_status_phrase_1_4_0_2(b, l + 1);
    r = r && condition(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ STATUS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_1_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_4_0_1")) return false;
    consumeToken(b, STATUS_KEYWORD);
    return true;
  }

  // [ IS_KEYWORD ]
  private static boolean special_names_paragraph_status_phrase_1_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_names_paragraph_status_phrase_1_4_0_2")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // ADDRESS_KEYWORD OF_KEYWORD data-name
  // | DEBUG_ITEM_KEYWORD
  // | LENGTH_KEYWORD OF_KEYWORD identifier
  // | RETURN_CODE_KEYWORD
  // | SHIFT_OUT_KEYWORD
  // | SHIFT_IN_KEYWORD
  // | SORT_CONTROL_KEYWORD
  // | SORT_CORE_SIZE_KEYWORD
  // | SORT_FILE_SIZE_KEYWORD
  // | SORT_MESSAGE_KEYWORD
  // | SORT_MODE_SIZE_KEYWORD
  // | SORT_RETURN_KEYWORD
  // | TALLY_KEYWORD
  // | WHEN_COMPILED_KEYWORD
  public static boolean special_register(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_register")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SPECIAL_REGISTER, "<special register>");
    r = special_register_0(b, l + 1);
    if (!r) r = consumeToken(b, DEBUG_ITEM_KEYWORD);
    if (!r) r = special_register_2(b, l + 1);
    if (!r) r = consumeToken(b, RETURN_CODE_KEYWORD);
    if (!r) r = consumeToken(b, SHIFT_OUT_KEYWORD);
    if (!r) r = consumeToken(b, SHIFT_IN_KEYWORD);
    if (!r) r = consumeToken(b, SORT_CONTROL_KEYWORD);
    if (!r) r = consumeToken(b, SORT_CORE_SIZE_KEYWORD);
    if (!r) r = consumeToken(b, SORT_FILE_SIZE_KEYWORD);
    if (!r) r = consumeToken(b, SORT_MESSAGE_KEYWORD);
    if (!r) r = consumeToken(b, SORT_MODE_SIZE_KEYWORD);
    if (!r) r = consumeToken(b, SORT_RETURN_KEYWORD);
    if (!r) r = consumeToken(b, TALLY_KEYWORD);
    if (!r) r = consumeToken(b, WHEN_COMPILED_KEYWORD);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // ADDRESS_KEYWORD OF_KEYWORD data-name
  private static boolean special_register_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_register_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, ADDRESS_KEYWORD, OF_KEYWORD);
    r = r && data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // LENGTH_KEYWORD OF_KEYWORD identifier
  private static boolean special_register_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "special_register_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, LENGTH_KEYWORD, OF_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // START_KEYWORD file-name
  // [ KEY_KEYWORD [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | NOT_KEYWORD LESS_KEYWORD [ THAN_KEYWORD ] | NOT_KEYWORD LESS_THAN_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ] | GREATER_THAN_OR_EQUAL_KEYWORD ) qualified-data-name ]
  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] [ END_START_KEYWORD ]
  public static boolean start_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement")) return false;
    if (!nextTokenIs(b, START_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, START_KEYWORD);
    r = r && file_name(b, l + 1);
    r = r && start_statement_2(b, l + 1);
    r = r && start_statement_3(b, l + 1);
    r = r && start_statement_4(b, l + 1);
    r = r && start_statement_5(b, l + 1);
    exit_section_(b, m, START_STATEMENT, r);
    return r;
  }

  // [ KEY_KEYWORD [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | NOT_KEYWORD LESS_KEYWORD [ THAN_KEYWORD ] | NOT_KEYWORD LESS_THAN_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ] | GREATER_THAN_OR_EQUAL_KEYWORD ) qualified-data-name ]
  private static boolean start_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2")) return false;
    start_statement_2_0(b, l + 1);
    return true;
  }

  // KEY_KEYWORD [ IS_KEYWORD ] ( EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | NOT_KEYWORD LESS_KEYWORD [ THAN_KEYWORD ] | NOT_KEYWORD LESS_THAN_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ] | GREATER_THAN_OR_EQUAL_KEYWORD ) qualified-data-name
  private static boolean start_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, KEY_KEYWORD);
    r = r && start_statement_2_0_1(b, l + 1);
    r = r && start_statement_2_0_2(b, l + 1);
    r = r && qualified_data_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean start_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ] | EQUALS_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] | GREATER_THAN_KEYWORD | NOT_KEYWORD LESS_KEYWORD [ THAN_KEYWORD ] | NOT_KEYWORD LESS_THAN_KEYWORD | GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ] | GREATER_THAN_OR_EQUAL_KEYWORD
  private static boolean start_statement_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = start_statement_2_0_2_0(b, l + 1);
    if (!r) r = consumeToken(b, EQUALS_KEYWORD);
    if (!r) r = start_statement_2_0_2_2(b, l + 1);
    if (!r) r = consumeToken(b, GREATER_THAN_KEYWORD);
    if (!r) r = start_statement_2_0_2_4(b, l + 1);
    if (!r) r = parseTokens(b, 0, NOT_KEYWORD, LESS_THAN_KEYWORD);
    if (!r) r = start_statement_2_0_2_6(b, l + 1);
    if (!r) r = consumeToken(b, GREATER_THAN_OR_EQUAL_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean start_statement_2_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, EQUAL_KEYWORD);
    r = r && start_statement_2_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ TO_KEYWORD ]
  private static boolean start_statement_2_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_0_1")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // GREATER_KEYWORD [ THAN_KEYWORD ]
  private static boolean start_statement_2_0_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GREATER_KEYWORD);
    r = r && start_statement_2_0_2_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean start_statement_2_0_2_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_2_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // NOT_KEYWORD LESS_KEYWORD [ THAN_KEYWORD ]
  private static boolean start_statement_2_0_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, LESS_KEYWORD);
    r = r && start_statement_2_0_2_4_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean start_statement_2_0_2_4_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_4_2")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // GREATER_KEYWORD [ THAN_KEYWORD ] OR_KEYWORD EQUAL_KEYWORD [ TO_KEYWORD ]
  private static boolean start_statement_2_0_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_6")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, GREATER_KEYWORD);
    r = r && start_statement_2_0_2_6_1(b, l + 1);
    r = r && consumeTokens(b, 0, OR_KEYWORD, EQUAL_KEYWORD);
    r = r && start_statement_2_0_2_6_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ THAN_KEYWORD ]
  private static boolean start_statement_2_0_2_6_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_6_1")) return false;
    consumeToken(b, THAN_KEYWORD);
    return true;
  }

  // [ TO_KEYWORD ]
  private static boolean start_statement_2_0_2_6_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_2_0_2_6_4")) return false;
    consumeToken(b, TO_KEYWORD);
    return true;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean start_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_3")) return false;
    start_statement_3_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean start_statement_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && start_statement_3_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean start_statement_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_3_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean start_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_4")) return false;
    start_statement_4_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean start_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && start_statement_4_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean start_statement_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_4_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_START_KEYWORD ]
  private static boolean start_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "start_statement_5")) return false;
    consumeToken(b, END_START_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // accept-statement
  // | add-statement
  // | alter-statement
  // | call-statement
  // | cancel-statement
  // | close-statement
  // | compute-statement
  // | continue-statement
  // | delete-statement
  // | display-statement
  // | divide-statement
  // | entry-statement
  // | evaluate-statement
  // | exit-statement
  // | exit-program-statement
  // | goback-statement
  // | go-to-statement
  // | if-statement
  // | initialize-statement
  // | inspect-statement
  // | merge-statement
  // | move-statement
  // | multiply-statement
  // | open-statement
  // | perform-statement
  // | read-statement
  // | release-statement
  // | return-statement
  // | rewrite-statement
  // | search-statement
  // | set-statement
  // | sort-statement
  // | start-statement
  // | stop-statement
  // | string-statement
  // | subtract-statement
  // | unstring-statement
  // | write-statement
  public static boolean statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "statement")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, STATEMENT, "<statement>");
    r = accept_statement(b, l + 1);
    if (!r) r = add_statement(b, l + 1);
    if (!r) r = alter_statement(b, l + 1);
    if (!r) r = call_statement(b, l + 1);
    if (!r) r = cancel_statement(b, l + 1);
    if (!r) r = close_statement(b, l + 1);
    if (!r) r = compute_statement(b, l + 1);
    if (!r) r = continue_statement(b, l + 1);
    if (!r) r = delete_statement(b, l + 1);
    if (!r) r = display_statement(b, l + 1);
    if (!r) r = divide_statement(b, l + 1);
    if (!r) r = entry_statement(b, l + 1);
    if (!r) r = evaluate_statement(b, l + 1);
    if (!r) r = exit_statement(b, l + 1);
    if (!r) r = exit_program_statement(b, l + 1);
    if (!r) r = goback_statement(b, l + 1);
    if (!r) r = go_to_statement(b, l + 1);
    if (!r) r = if_statement(b, l + 1);
    if (!r) r = initialize_statement(b, l + 1);
    if (!r) r = inspect_statement(b, l + 1);
    if (!r) r = merge_statement(b, l + 1);
    if (!r) r = move_statement(b, l + 1);
    if (!r) r = multiply_statement(b, l + 1);
    if (!r) r = open_statement(b, l + 1);
    if (!r) r = perform_statement(b, l + 1);
    if (!r) r = read_statement(b, l + 1);
    if (!r) r = release_statement(b, l + 1);
    if (!r) r = return_statement(b, l + 1);
    if (!r) r = rewrite_statement(b, l + 1);
    if (!r) r = search_statement(b, l + 1);
    if (!r) r = set_statement(b, l + 1);
    if (!r) r = sort_statement(b, l + 1);
    if (!r) r = start_statement(b, l + 1);
    if (!r) r = stop_statement(b, l + 1);
    if (!r) r = string_statement(b, l + 1);
    if (!r) r = subtract_statement(b, l + 1);
    if (!r) r = unstring_statement(b, l + 1);
    if (!r) r = write_statement(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  /* ********************************************************** */
  // { statement }+
  public static boolean statement_list(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "statement_list")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, STATEMENT_LIST, "<statement list>");
    r = statement_list_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!statement_list_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "statement_list", c)) break;
    }
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { statement }
  private static boolean statement_list_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "statement_list_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = statement(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // STOP_KEYWORD ( RUN_KEYWORD | literal )
  public static boolean stop_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "stop_statement")) return false;
    if (!nextTokenIs(b, STOP_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, STOP_KEYWORD);
    r = r && stop_statement_1(b, l + 1);
    exit_section_(b, m, STOP_STATEMENT, r);
    return r;
  }

  // RUN_KEYWORD | literal
  private static boolean stop_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "stop_statement_1")) return false;
    boolean r;
    r = consumeToken(b, RUN_KEYWORD);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // STRING_KEYWORD
  // { { ( identifier | literal ) }+ DELIMITED_KEYWORD [ BY_KEYWORD ] ( identifier | literal | SIZE_KEYWORD ) }+
  // INTO_KEYWORD identifier [ [ WITH_KEYWORD ] POINTER_KEYWORD identifier ]
  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  // [ END_STRING_KEYWORD ]
  public static boolean string_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement")) return false;
    if (!nextTokenIs(b, STRING_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, STRING_KEYWORD);
    r = r && string_statement_1(b, l + 1);
    r = r && consumeToken(b, INTO_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && string_statement_4(b, l + 1);
    r = r && string_statement_5(b, l + 1);
    r = r && string_statement_6(b, l + 1);
    r = r && string_statement_7(b, l + 1);
    exit_section_(b, m, STRING_STATEMENT, r);
    return r;
  }

  // { { ( identifier | literal ) }+ DELIMITED_KEYWORD [ BY_KEYWORD ] ( identifier | literal | SIZE_KEYWORD ) }+
  private static boolean string_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = string_statement_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!string_statement_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "string_statement_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( identifier | literal ) }+ DELIMITED_KEYWORD [ BY_KEYWORD ] ( identifier | literal | SIZE_KEYWORD )
  private static boolean string_statement_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = string_statement_1_0_0(b, l + 1);
    r = r && consumeToken(b, DELIMITED_KEYWORD);
    r = r && string_statement_1_0_2(b, l + 1);
    r = r && string_statement_1_0_3(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean string_statement_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = string_statement_1_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!string_statement_1_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "string_statement_1_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean string_statement_1_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1_0_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean string_statement_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1_0_2")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // identifier | literal | SIZE_KEYWORD
  private static boolean string_statement_1_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_1_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    if (!r) r = consumeToken(b, SIZE_KEYWORD);
    return r;
  }

  // [ [ WITH_KEYWORD ] POINTER_KEYWORD identifier ]
  private static boolean string_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_4")) return false;
    string_statement_4_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] POINTER_KEYWORD identifier
  private static boolean string_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = string_statement_4_0_0(b, l + 1);
    r = r && consumeToken(b, POINTER_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean string_statement_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_4_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  private static boolean string_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_5")) return false;
    string_statement_5_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list
  private static boolean string_statement_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = string_statement_5_0_0(b, l + 1);
    r = r && consumeToken(b, OVERFLOW_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean string_statement_5_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_5_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  private static boolean string_statement_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_6")) return false;
    string_statement_6_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list
  private static boolean string_statement_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && string_statement_6_0_1(b, l + 1);
    r = r && consumeToken(b, OVERFLOW_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean string_statement_6_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_6_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_STRING_KEYWORD ]
  private static boolean string_statement_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "string_statement_7")) return false;
    consumeToken(b, END_STRING_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // { ( integer | qualified-data-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ] | index-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ] ) }+
  public static boolean subscript(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SUBSCRIPT, "<subscript>");
    r = subscript_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!subscript_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "subscript", c)) break;
    }
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // integer | qualified-data-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ] | index-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ]
  private static boolean subscript_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INTEGER);
    if (!r) r = subscript_0_1(b, l + 1);
    if (!r) r = subscript_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // qualified-data-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ]
  private static boolean subscript_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = qualified_data_name(b, l + 1);
    r = r && subscript_0_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ]
  private static boolean subscript_0_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_1_1")) return false;
    subscript_0_1_1_0(b, l + 1);
    return true;
  }

  // ( PLUS_KEYWORD | MINUS_KEYWORD ) integer
  private static boolean subscript_0_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subscript_0_1_1_0_0(b, l + 1);
    r = r && consumeToken(b, INTEGER);
    exit_section_(b, m, null, r);
    return r;
  }

  // PLUS_KEYWORD | MINUS_KEYWORD
  private static boolean subscript_0_1_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_1_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, PLUS_KEYWORD);
    if (!r) r = consumeToken(b, MINUS_KEYWORD);
    return r;
  }

  // index-name [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ]
  private static boolean subscript_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = index_name(b, l + 1);
    r = r && subscript_0_2_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( PLUS_KEYWORD | MINUS_KEYWORD ) integer ]
  private static boolean subscript_0_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_2_1")) return false;
    subscript_0_2_1_0(b, l + 1);
    return true;
  }

  // ( PLUS_KEYWORD | MINUS_KEYWORD ) integer
  private static boolean subscript_0_2_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_2_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subscript_0_2_1_0_0(b, l + 1);
    r = r && consumeToken(b, INTEGER);
    exit_section_(b, m, null, r);
    return r;
  }

  // PLUS_KEYWORD | MINUS_KEYWORD
  private static boolean subscript_0_2_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subscript_0_2_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, PLUS_KEYWORD);
    if (!r) r = consumeToken(b, MINUS_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // (SUBTRACT_KEYWORD { ( identifier | literal ) }+ FROM_KEYWORD
  // { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ])|
  // (SUBTRACT_KEYWORD { ( identifier | literal ) }+ FROM_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ])|
  // (SUBTRACT_KEYWORD ( CORRESPONDING_KEYWORD | CORR_KEYWORD ) identifier FROM_KEYWORD
  // identifier [ ROUNDED_KEYWORD ]
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ])
  public static boolean subtract_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement")) return false;
    if (!nextTokenIs(b, SUBTRACT_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_0(b, l + 1);
    if (!r) r = subtract_statement_1(b, l + 1);
    if (!r) r = subtract_statement_2(b, l + 1);
    exit_section_(b, m, SUBTRACT_STATEMENT, r);
    return r;
  }

  // SUBTRACT_KEYWORD { ( identifier | literal ) }+ FROM_KEYWORD
  // { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SUBTRACT_KEYWORD);
    r = r && subtract_statement_0_1(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && subtract_statement_0_3(b, l + 1);
    r = r && subtract_statement_0_4(b, l + 1);
    r = r && subtract_statement_0_5(b, l + 1);
    r = r && subtract_statement_0_6(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean subtract_statement_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_0_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!subtract_statement_0_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "subtract_statement_0_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean subtract_statement_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean subtract_statement_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_0_3_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!subtract_statement_0_3_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "subtract_statement_0_3", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean subtract_statement_0_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && subtract_statement_0_3_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean subtract_statement_0_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_3_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_4")) return false;
    subtract_statement_0_4_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_0_4_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_0_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_4_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_0_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_5")) return false;
    subtract_statement_0_5_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_0_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && subtract_statement_0_5_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_0_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_5_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_0_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_0_6")) return false;
    consumeToken(b, END_SUBTRACT_KEYWORD);
    return true;
  }

  // SUBTRACT_KEYWORD { ( identifier | literal ) }+ FROM_KEYWORD ( identifier | literal )
  // GIVING_KEYWORD { identifier [ ROUNDED_KEYWORD ] }+
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SUBTRACT_KEYWORD);
    r = r && subtract_statement_1_1(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && subtract_statement_1_3(b, l + 1);
    r = r && consumeToken(b, GIVING_KEYWORD);
    r = r && subtract_statement_1_5(b, l + 1);
    r = r && subtract_statement_1_6(b, l + 1);
    r = r && subtract_statement_1_7(b, l + 1);
    r = r && subtract_statement_1_8(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { ( identifier | literal ) }+
  private static boolean subtract_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_1_1_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!subtract_statement_1_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "subtract_statement_1_1", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | literal
  private static boolean subtract_statement_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_1_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // identifier | literal
  private static boolean subtract_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ ROUNDED_KEYWORD ] }+
  private static boolean subtract_statement_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_1_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!subtract_statement_1_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "subtract_statement_1_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ ROUNDED_KEYWORD ]
  private static boolean subtract_statement_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && subtract_statement_1_5_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean subtract_statement_1_5_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_5_0_1")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_6")) return false;
    subtract_statement_1_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_1_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_1_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_1_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_1_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_7")) return false;
    subtract_statement_1_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_1_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && subtract_statement_1_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_1_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_1_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_1_8")) return false;
    consumeToken(b, END_SUBTRACT_KEYWORD);
    return true;
  }

  // SUBTRACT_KEYWORD ( CORRESPONDING_KEYWORD | CORR_KEYWORD ) identifier FROM_KEYWORD
  // identifier [ ROUNDED_KEYWORD ]
  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SUBTRACT_KEYWORD);
    r = r && subtract_statement_2_1(b, l + 1);
    r = r && identifier(b, l + 1);
    r = r && consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && subtract_statement_2_5(b, l + 1);
    r = r && subtract_statement_2_6(b, l + 1);
    r = r && subtract_statement_2_7(b, l + 1);
    r = r && subtract_statement_2_8(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // CORRESPONDING_KEYWORD | CORR_KEYWORD
  private static boolean subtract_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_1")) return false;
    boolean r;
    r = consumeToken(b, CORRESPONDING_KEYWORD);
    if (!r) r = consumeToken(b, CORR_KEYWORD);
    return r;
  }

  // [ ROUNDED_KEYWORD ]
  private static boolean subtract_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_5")) return false;
    consumeToken(b, ROUNDED_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_2_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_6")) return false;
    subtract_statement_2_6_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_2_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = subtract_statement_2_6_0_0(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_2_6_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_6_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list ]
  private static boolean subtract_statement_2_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_7")) return false;
    subtract_statement_2_7_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] SIZE_KEYWORD ERROR_KEYWORD statement-list
  private static boolean subtract_statement_2_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && subtract_statement_2_7_0_1(b, l + 1);
    r = r && consumeTokens(b, 0, SIZE_KEYWORD, ERROR_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean subtract_statement_2_7_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_7_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_SUBTRACT_KEYWORD ]
  private static boolean subtract_statement_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "subtract_statement_2_8")) return false;
    consumeToken(b, END_SUBTRACT_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // condition-name-reference
  public static boolean switch_status_condition(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "switch_status_condition")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = condition_name_reference(b, l + 1);
    exit_section_(b, m, SWITCH_STATUS_CONDITION, r);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean symbolic_character(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_character")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, SYMBOLIC_CHARACTER, r);
    return r;
  }

  /* ********************************************************** */
  // SYMBOLIC_KEYWORD [ CHARACTERS_KEYWORD ] { { symbolic-character }+ [ ( ARE_KEYWORD | IS_KEYWORD ) ] { integer }+ }+ [ IN_KEYWORD alphabet-name ]
  public static boolean symbolic_characters_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause")) return false;
    if (!nextTokenIs(b, SYMBOLIC_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYMBOLIC_KEYWORD);
    r = r && symbolic_characters_clause_1(b, l + 1);
    r = r && symbolic_characters_clause_2(b, l + 1);
    r = r && symbolic_characters_clause_3(b, l + 1);
    exit_section_(b, m, SYMBOLIC_CHARACTERS_CLAUSE, r);
    return r;
  }

  // [ CHARACTERS_KEYWORD ]
  private static boolean symbolic_characters_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_1")) return false;
    consumeToken(b, CHARACTERS_KEYWORD);
    return true;
  }

  // { { symbolic-character }+ [ ( ARE_KEYWORD | IS_KEYWORD ) ] { integer }+ }+
  private static boolean symbolic_characters_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = symbolic_characters_clause_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!symbolic_characters_clause_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "symbolic_characters_clause_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { symbolic-character }+ [ ( ARE_KEYWORD | IS_KEYWORD ) ] { integer }+
  private static boolean symbolic_characters_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = symbolic_characters_clause_2_0_0(b, l + 1);
    r = r && symbolic_characters_clause_2_0_1(b, l + 1);
    r = r && symbolic_characters_clause_2_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // { symbolic-character }+
  private static boolean symbolic_characters_clause_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = symbolic_characters_clause_2_0_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!symbolic_characters_clause_2_0_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "symbolic_characters_clause_2_0_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { symbolic-character }
  private static boolean symbolic_characters_clause_2_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = symbolic_character(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ( ARE_KEYWORD | IS_KEYWORD ) ]
  private static boolean symbolic_characters_clause_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0_1")) return false;
    symbolic_characters_clause_2_0_1_0(b, l + 1);
    return true;
  }

  // ARE_KEYWORD | IS_KEYWORD
  private static boolean symbolic_characters_clause_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, ARE_KEYWORD);
    if (!r) r = consumeToken(b, IS_KEYWORD);
    return r;
  }

  // { integer }+
  private static boolean symbolic_characters_clause_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_2_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INTEGER);
    while (r) {
      int c = current_position_(b);
      if (!consumeToken(b, INTEGER)) break;
      if (!empty_element_parsed_guard_(b, "symbolic_characters_clause_2_0_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IN_KEYWORD alphabet-name ]
  private static boolean symbolic_characters_clause_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_3")) return false;
    symbolic_characters_clause_3_0(b, l + 1);
    return true;
  }

  // IN_KEYWORD alphabet-name
  private static boolean symbolic_characters_clause_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "symbolic_characters_clause_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, IN_KEYWORD);
    r = r && alphabet_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // ( SYNCHRONIZED_KEYWORD | SYNC_KEYWORD ) [ ( LEFT_KEYWORD | RIGHT_KEYWORD ) ]
  public static boolean synchronized_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "synchronized_clause")) return false;
    if (!nextTokenIs(b, "<synchronized clause>", SYNCHRONIZED_KEYWORD, SYNC_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, SYNCHRONIZED_CLAUSE, "<synchronized clause>");
    r = synchronized_clause_0(b, l + 1);
    r = r && synchronized_clause_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // SYNCHRONIZED_KEYWORD | SYNC_KEYWORD
  private static boolean synchronized_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "synchronized_clause_0")) return false;
    boolean r;
    r = consumeToken(b, SYNCHRONIZED_KEYWORD);
    if (!r) r = consumeToken(b, SYNC_KEYWORD);
    return r;
  }

  // [ ( LEFT_KEYWORD | RIGHT_KEYWORD ) ]
  private static boolean synchronized_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "synchronized_clause_1")) return false;
    synchronized_clause_1_0(b, l + 1);
    return true;
  }

  // LEFT_KEYWORD | RIGHT_KEYWORD
  private static boolean synchronized_clause_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "synchronized_clause_1_0")) return false;
    boolean r;
    r = consumeToken(b, LEFT_KEYWORD);
    if (!r) r = consumeToken(b, RIGHT_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // USER_DEFINED_WORD
  public static boolean text_name(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "text_name")) return false;
    if (!nextTokenIs(b, USER_DEFINED_WORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USER_DEFINED_WORD);
    exit_section_(b, m, TEXT_NAME, r);
    return r;
  }

  /* ********************************************************** */
  // power { ( ASTERISK_KEYWORD | SLASH_KEYWORD ) power }*
  public static boolean times_div(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "times_div")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, TIMES_DIV, "<times div>");
    r = power(b, l + 1);
    r = r && times_div_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // { ( ASTERISK_KEYWORD | SLASH_KEYWORD ) power }*
  private static boolean times_div_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "times_div_1")) return false;
    while (true) {
      int c = current_position_(b);
      if (!times_div_1_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "times_div_1", c)) break;
    }
    return true;
  }

  // ( ASTERISK_KEYWORD | SLASH_KEYWORD ) power
  private static boolean times_div_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "times_div_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = times_div_1_0_0(b, l + 1);
    r = r && power(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ASTERISK_KEYWORD | SLASH_KEYWORD
  private static boolean times_div_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "times_div_1_0_0")) return false;
    boolean r;
    r = consumeToken(b, ASTERISK_KEYWORD);
    if (!r) r = consumeToken(b, SLASH_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // TITLE_KEYWORD literal [ DOT ]
  public static boolean title_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "title_statement")) return false;
    if (!nextTokenIs(b, TITLE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, TITLE_KEYWORD);
    r = r && literal(b, l + 1);
    r = r && title_statement_2(b, l + 1);
    exit_section_(b, m, TITLE_STATEMENT, r);
    return r;
  }

  // [ DOT ]
  private static boolean title_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "title_statement_2")) return false;
    consumeToken(b, DOT);
    return true;
  }

  /* ********************************************************** */
  // UNSTRING_KEYWORD identifier
  // [ DELIMITED_KEYWORD [ BY_KEYWORD ] [ ALL_KEYWORD ] ( identifier | literal ) { OR_KEYWORD [ ALL_KEYWORD ] ( identifier | literal ) }* ] INTO_KEYWORD
  // { identifier [ DELIMITER_KEYWORD [ IN_KEYWORD ] identifier ] [ COUNT_KEYWORD [ IN_KEYWORD ] identifier ] }+
  // [ [ WITH_KEYWORD ] POINTER_KEYWORD identifier ] [ TALLYING_KEYWORD [ IN_KEYWORD ] identifier ]
  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ] [ NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  // [ END_UNSTRING_KEYWORD ]
  public static boolean unstring_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement")) return false;
    if (!nextTokenIs(b, UNSTRING_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, UNSTRING_KEYWORD);
    r = r && identifier(b, l + 1);
    r = r && unstring_statement_2(b, l + 1);
    r = r && consumeToken(b, INTO_KEYWORD);
    r = r && unstring_statement_4(b, l + 1);
    r = r && unstring_statement_5(b, l + 1);
    r = r && unstring_statement_6(b, l + 1);
    r = r && unstring_statement_7(b, l + 1);
    r = r && unstring_statement_8(b, l + 1);
    r = r && unstring_statement_9(b, l + 1);
    exit_section_(b, m, UNSTRING_STATEMENT, r);
    return r;
  }

  // [ DELIMITED_KEYWORD [ BY_KEYWORD ] [ ALL_KEYWORD ] ( identifier | literal ) { OR_KEYWORD [ ALL_KEYWORD ] ( identifier | literal ) }* ]
  private static boolean unstring_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2")) return false;
    unstring_statement_2_0(b, l + 1);
    return true;
  }

  // DELIMITED_KEYWORD [ BY_KEYWORD ] [ ALL_KEYWORD ] ( identifier | literal ) { OR_KEYWORD [ ALL_KEYWORD ] ( identifier | literal ) }*
  private static boolean unstring_statement_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DELIMITED_KEYWORD);
    r = r && unstring_statement_2_0_1(b, l + 1);
    r = r && unstring_statement_2_0_2(b, l + 1);
    r = r && unstring_statement_2_0_3(b, l + 1);
    r = r && unstring_statement_2_0_4(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ BY_KEYWORD ]
  private static boolean unstring_statement_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_1")) return false;
    consumeToken(b, BY_KEYWORD);
    return true;
  }

  // [ ALL_KEYWORD ]
  private static boolean unstring_statement_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_2")) return false;
    consumeToken(b, ALL_KEYWORD);
    return true;
  }

  // identifier | literal
  private static boolean unstring_statement_2_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_3")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { OR_KEYWORD [ ALL_KEYWORD ] ( identifier | literal ) }*
  private static boolean unstring_statement_2_0_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_4")) return false;
    while (true) {
      int c = current_position_(b);
      if (!unstring_statement_2_0_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "unstring_statement_2_0_4", c)) break;
    }
    return true;
  }

  // OR_KEYWORD [ ALL_KEYWORD ] ( identifier | literal )
  private static boolean unstring_statement_2_0_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, OR_KEYWORD);
    r = r && unstring_statement_2_0_4_0_1(b, l + 1);
    r = r && unstring_statement_2_0_4_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ALL_KEYWORD ]
  private static boolean unstring_statement_2_0_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_4_0_1")) return false;
    consumeToken(b, ALL_KEYWORD);
    return true;
  }

  // identifier | literal
  private static boolean unstring_statement_2_0_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_2_0_4_0_2")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  // { identifier [ DELIMITER_KEYWORD [ IN_KEYWORD ] identifier ] [ COUNT_KEYWORD [ IN_KEYWORD ] identifier ] }+
  private static boolean unstring_statement_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = unstring_statement_4_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!unstring_statement_4_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "unstring_statement_4", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier [ DELIMITER_KEYWORD [ IN_KEYWORD ] identifier ] [ COUNT_KEYWORD [ IN_KEYWORD ] identifier ]
  private static boolean unstring_statement_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = identifier(b, l + 1);
    r = r && unstring_statement_4_0_1(b, l + 1);
    r = r && unstring_statement_4_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ DELIMITER_KEYWORD [ IN_KEYWORD ] identifier ]
  private static boolean unstring_statement_4_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_1")) return false;
    unstring_statement_4_0_1_0(b, l + 1);
    return true;
  }

  // DELIMITER_KEYWORD [ IN_KEYWORD ] identifier
  private static boolean unstring_statement_4_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, DELIMITER_KEYWORD);
    r = r && unstring_statement_4_0_1_0_1(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IN_KEYWORD ]
  private static boolean unstring_statement_4_0_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_1_0_1")) return false;
    consumeToken(b, IN_KEYWORD);
    return true;
  }

  // [ COUNT_KEYWORD [ IN_KEYWORD ] identifier ]
  private static boolean unstring_statement_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_2")) return false;
    unstring_statement_4_0_2_0(b, l + 1);
    return true;
  }

  // COUNT_KEYWORD [ IN_KEYWORD ] identifier
  private static boolean unstring_statement_4_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, COUNT_KEYWORD);
    r = r && unstring_statement_4_0_2_0_1(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IN_KEYWORD ]
  private static boolean unstring_statement_4_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_4_0_2_0_1")) return false;
    consumeToken(b, IN_KEYWORD);
    return true;
  }

  // [ [ WITH_KEYWORD ] POINTER_KEYWORD identifier ]
  private static boolean unstring_statement_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_5")) return false;
    unstring_statement_5_0(b, l + 1);
    return true;
  }

  // [ WITH_KEYWORD ] POINTER_KEYWORD identifier
  private static boolean unstring_statement_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = unstring_statement_5_0_0(b, l + 1);
    r = r && consumeToken(b, POINTER_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ WITH_KEYWORD ]
  private static boolean unstring_statement_5_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_5_0_0")) return false;
    consumeToken(b, WITH_KEYWORD);
    return true;
  }

  // [ TALLYING_KEYWORD [ IN_KEYWORD ] identifier ]
  private static boolean unstring_statement_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_6")) return false;
    unstring_statement_6_0(b, l + 1);
    return true;
  }

  // TALLYING_KEYWORD [ IN_KEYWORD ] identifier
  private static boolean unstring_statement_6_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_6_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, TALLYING_KEYWORD);
    r = r && unstring_statement_6_0_1(b, l + 1);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IN_KEYWORD ]
  private static boolean unstring_statement_6_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_6_0_1")) return false;
    consumeToken(b, IN_KEYWORD);
    return true;
  }

  // [ [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  private static boolean unstring_statement_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_7")) return false;
    unstring_statement_7_0(b, l + 1);
    return true;
  }

  // [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list
  private static boolean unstring_statement_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = unstring_statement_7_0_0(b, l + 1);
    r = r && consumeToken(b, OVERFLOW_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean unstring_statement_7_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_7_0_0")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list ]
  private static boolean unstring_statement_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_8")) return false;
    unstring_statement_8_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ ON_KEYWORD ] OVERFLOW_KEYWORD statement-list
  private static boolean unstring_statement_8_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_8_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && unstring_statement_8_0_1(b, l + 1);
    r = r && consumeToken(b, OVERFLOW_KEYWORD);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean unstring_statement_8_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_8_0_1")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // [ END_UNSTRING_KEYWORD ]
  private static boolean unstring_statement_9(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "unstring_statement_9")) return false;
    consumeToken(b, END_UNSTRING_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // [ USAGE_KEYWORD [ IS_KEYWORD ] ] ( BINARY_KEYWORD | COMP_KEYWORD | COMP_1_KEYWORD | COMP_2_KEYWORD | COMP_3_KEYWORD | COMP_4_KEYWORD | COMPUTATIONAL_KEYWORD | COMPUTATIONAL_1_KEYWORD | COMPUTATIONAL_2_KEYWORD | COMPUTATIONAL_3_KEYWORD | COMPUTATIONAL_4_KEYWORD | DISPLAY_KEYWORD | DISPLAY_1_KEYWORD | INDEX_KEYWORD | PACKED_DECIMAL_KEYWORD | POINTER_KEYWORD )
  public static boolean usage_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "usage_clause")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, USAGE_CLAUSE, "<usage clause>");
    r = usage_clause_0(b, l + 1);
    r = r && usage_clause_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ USAGE_KEYWORD [ IS_KEYWORD ] ]
  private static boolean usage_clause_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "usage_clause_0")) return false;
    usage_clause_0_0(b, l + 1);
    return true;
  }

  // USAGE_KEYWORD [ IS_KEYWORD ]
  private static boolean usage_clause_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "usage_clause_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USAGE_KEYWORD);
    r = r && usage_clause_0_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean usage_clause_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "usage_clause_0_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // BINARY_KEYWORD | COMP_KEYWORD | COMP_1_KEYWORD | COMP_2_KEYWORD | COMP_3_KEYWORD | COMP_4_KEYWORD | COMPUTATIONAL_KEYWORD | COMPUTATIONAL_1_KEYWORD | COMPUTATIONAL_2_KEYWORD | COMPUTATIONAL_3_KEYWORD | COMPUTATIONAL_4_KEYWORD | DISPLAY_KEYWORD | DISPLAY_1_KEYWORD | INDEX_KEYWORD | PACKED_DECIMAL_KEYWORD | POINTER_KEYWORD
  private static boolean usage_clause_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "usage_clause_1")) return false;
    boolean r;
    r = consumeToken(b, BINARY_KEYWORD);
    if (!r) r = consumeToken(b, COMP_KEYWORD);
    if (!r) r = consumeToken(b, COMP_1_KEYWORD);
    if (!r) r = consumeToken(b, COMP_2_KEYWORD);
    if (!r) r = consumeToken(b, COMP_3_KEYWORD);
    if (!r) r = consumeToken(b, COMP_4_KEYWORD);
    if (!r) r = consumeToken(b, COMPUTATIONAL_KEYWORD);
    if (!r) r = consumeToken(b, COMPUTATIONAL_1_KEYWORD);
    if (!r) r = consumeToken(b, COMPUTATIONAL_2_KEYWORD);
    if (!r) r = consumeToken(b, COMPUTATIONAL_3_KEYWORD);
    if (!r) r = consumeToken(b, COMPUTATIONAL_4_KEYWORD);
    if (!r) r = consumeToken(b, DISPLAY_KEYWORD);
    if (!r) r = consumeToken(b, DISPLAY_1_KEYWORD);
    if (!r) r = consumeToken(b, INDEX_KEYWORD);
    if (!r) r = consumeToken(b, PACKED_DECIMAL_KEYWORD);
    if (!r) r = consumeToken(b, POINTER_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // use-statement_1| use-statement_2 |use-statement_3
  public static boolean use_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement")) return false;
    if (!nextTokenIs(b, USE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_1(b, l + 1);
    if (!r) r = use_statement_2(b, l + 1);
    if (!r) r = use_statement_3(b, l + 1);
    exit_section_(b, m, USE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // USE_KEYWORD [ GLOBAL_KEYWORD ] AFTER_KEYWORD [ STANDARD_KEYWORD ] ( EXCEPTION_KEYWORD | ERROR_KEYWORD ) PROCEDURE_KEYWORD
  // [ ON_KEYWORD ] ( { file-name }+ | INPUT_KEYWORD | OUTPUT_KEYWORD | I_O_KEYWORD | EXTEND_KEYWORD )
  public static boolean use_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1")) return false;
    if (!nextTokenIs(b, USE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USE_KEYWORD);
    r = r && use_statement_1_1(b, l + 1);
    r = r && consumeToken(b, AFTER_KEYWORD);
    r = r && use_statement_1_3(b, l + 1);
    r = r && use_statement_1_4(b, l + 1);
    r = r && consumeToken(b, PROCEDURE_KEYWORD);
    r = r && use_statement_1_6(b, l + 1);
    r = r && use_statement_1_7(b, l + 1);
    exit_section_(b, m, USE_STATEMENT_1, r);
    return r;
  }

  // [ GLOBAL_KEYWORD ]
  private static boolean use_statement_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_1")) return false;
    consumeToken(b, GLOBAL_KEYWORD);
    return true;
  }

  // [ STANDARD_KEYWORD ]
  private static boolean use_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_3")) return false;
    consumeToken(b, STANDARD_KEYWORD);
    return true;
  }

  // EXCEPTION_KEYWORD | ERROR_KEYWORD
  private static boolean use_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_4")) return false;
    boolean r;
    r = consumeToken(b, EXCEPTION_KEYWORD);
    if (!r) r = consumeToken(b, ERROR_KEYWORD);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean use_statement_1_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_6")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // { file-name }+ | INPUT_KEYWORD | OUTPUT_KEYWORD | I_O_KEYWORD | EXTEND_KEYWORD
  private static boolean use_statement_1_7(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_7")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_1_7_0(b, l + 1);
    if (!r) r = consumeToken(b, INPUT_KEYWORD);
    if (!r) r = consumeToken(b, OUTPUT_KEYWORD);
    if (!r) r = consumeToken(b, I_O_KEYWORD);
    if (!r) r = consumeToken(b, EXTEND_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean use_statement_1_7_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_7_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_1_7_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!use_statement_1_7_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "use_statement_1_7_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean use_statement_1_7_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_1_7_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USE_KEYWORD [ GLOBAL_KEYWORD ] AFTER_KEYWORD [ STANDARD_KEYWORD ] [ ( BEGINNING_KEYWORD | ENDING_KEYWORD ) ]
  // [ ( FILE_KEYWORD | REEL_KEYWORD | UNIT_KEYWORD ) ] LABEL_KEYWORD PROCEDURE_KEYWORD [ ON_KEYWORD ] ( { file-name }+ | INPUT_KEYWORD | OUTPUT_KEYWORD | I_O_KEYWORD | EXTEND_KEYWORD )
  public static boolean use_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2")) return false;
    if (!nextTokenIs(b, USE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USE_KEYWORD);
    r = r && use_statement_2_1(b, l + 1);
    r = r && consumeToken(b, AFTER_KEYWORD);
    r = r && use_statement_2_3(b, l + 1);
    r = r && use_statement_2_4(b, l + 1);
    r = r && use_statement_2_5(b, l + 1);
    r = r && consumeTokens(b, 0, LABEL_KEYWORD, PROCEDURE_KEYWORD);
    r = r && use_statement_2_8(b, l + 1);
    r = r && use_statement_2_9(b, l + 1);
    exit_section_(b, m, USE_STATEMENT_2, r);
    return r;
  }

  // [ GLOBAL_KEYWORD ]
  private static boolean use_statement_2_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_1")) return false;
    consumeToken(b, GLOBAL_KEYWORD);
    return true;
  }

  // [ STANDARD_KEYWORD ]
  private static boolean use_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_3")) return false;
    consumeToken(b, STANDARD_KEYWORD);
    return true;
  }

  // [ ( BEGINNING_KEYWORD | ENDING_KEYWORD ) ]
  private static boolean use_statement_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_4")) return false;
    use_statement_2_4_0(b, l + 1);
    return true;
  }

  // BEGINNING_KEYWORD | ENDING_KEYWORD
  private static boolean use_statement_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_4_0")) return false;
    boolean r;
    r = consumeToken(b, BEGINNING_KEYWORD);
    if (!r) r = consumeToken(b, ENDING_KEYWORD);
    return r;
  }

  // [ ( FILE_KEYWORD | REEL_KEYWORD | UNIT_KEYWORD ) ]
  private static boolean use_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_5")) return false;
    use_statement_2_5_0(b, l + 1);
    return true;
  }

  // FILE_KEYWORD | REEL_KEYWORD | UNIT_KEYWORD
  private static boolean use_statement_2_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_5_0")) return false;
    boolean r;
    r = consumeToken(b, FILE_KEYWORD);
    if (!r) r = consumeToken(b, REEL_KEYWORD);
    if (!r) r = consumeToken(b, UNIT_KEYWORD);
    return r;
  }

  // [ ON_KEYWORD ]
  private static boolean use_statement_2_8(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_8")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // { file-name }+ | INPUT_KEYWORD | OUTPUT_KEYWORD | I_O_KEYWORD | EXTEND_KEYWORD
  private static boolean use_statement_2_9(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_9")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_2_9_0(b, l + 1);
    if (!r) r = consumeToken(b, INPUT_KEYWORD);
    if (!r) r = consumeToken(b, OUTPUT_KEYWORD);
    if (!r) r = consumeToken(b, I_O_KEYWORD);
    if (!r) r = consumeToken(b, EXTEND_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }+
  private static boolean use_statement_2_9_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_9_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_2_9_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!use_statement_2_9_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "use_statement_2_9_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean use_statement_2_9_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_2_9_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // USE_KEYWORD [ FOR_KEYWORD ] DEGUGGING_KEYWORD [ ON_KEYWORD ] ( { procedure-name }+ | ALL_KEYWORD PROCEDURES_KEYWORD )
  public static boolean use_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3")) return false;
    if (!nextTokenIs(b, USE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, USE_KEYWORD);
    r = r && use_statement_3_1(b, l + 1);
    r = r && consumeToken(b, DEGUGGING_KEYWORD);
    r = r && use_statement_3_3(b, l + 1);
    r = r && use_statement_3_4(b, l + 1);
    exit_section_(b, m, USE_STATEMENT_3, r);
    return r;
  }

  // [ FOR_KEYWORD ]
  private static boolean use_statement_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3_1")) return false;
    consumeToken(b, FOR_KEYWORD);
    return true;
  }

  // [ ON_KEYWORD ]
  private static boolean use_statement_3_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3_3")) return false;
    consumeToken(b, ON_KEYWORD);
    return true;
  }

  // { procedure-name }+ | ALL_KEYWORD PROCEDURES_KEYWORD
  private static boolean use_statement_3_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3_4")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_3_4_0(b, l + 1);
    if (!r) r = parseTokens(b, 0, ALL_KEYWORD, PROCEDURES_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // { procedure-name }+
  private static boolean use_statement_3_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = use_statement_3_4_0_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!use_statement_3_4_0_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "use_statement_3_4_0", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { procedure-name }
  private static boolean use_statement_3_4_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "use_statement_3_4_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = procedure_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // VALUE_KEYWORD OF_KEYWORD { SYSTEM_NAME [ IS_KEYWORD ] ( qualified-data-name | literal ) }+
  public static boolean value_of_clause(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value_of_clause")) return false;
    if (!nextTokenIs(b, VALUE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, VALUE_KEYWORD, OF_KEYWORD);
    r = r && value_of_clause_2(b, l + 1);
    exit_section_(b, m, VALUE_OF_CLAUSE, r);
    return r;
  }

  // { SYSTEM_NAME [ IS_KEYWORD ] ( qualified-data-name | literal ) }+
  private static boolean value_of_clause_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value_of_clause_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = value_of_clause_2_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!value_of_clause_2_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "value_of_clause_2", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // SYSTEM_NAME [ IS_KEYWORD ] ( qualified-data-name | literal )
  private static boolean value_of_clause_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value_of_clause_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SYSTEM_NAME);
    r = r && value_of_clause_2_0_1(b, l + 1);
    r = r && value_of_clause_2_0_2(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ IS_KEYWORD ]
  private static boolean value_of_clause_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value_of_clause_2_0_1")) return false;
    consumeToken(b, IS_KEYWORD);
    return true;
  }

  // qualified-data-name | literal
  private static boolean value_of_clause_2_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "value_of_clause_2_0_2")) return false;
    boolean r;
    r = qualified_data_name(b, l + 1);
    if (!r) r = literal(b, l + 1);
    return r;
  }

  /* ********************************************************** */
  // RERUN_KEYWORD ON_KEYWORD ( assignment-name | file-name ) [ EVERY_KEYWORD ] integer RECORDS_KEYWORD [ OF_KEYWORD ] file-name | SAME_KEYWORD [ RECORD_KEYWORD ] [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+
  public static boolean vsam_i_o_control_entries(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries")) return false;
    if (!nextTokenIs(b, "<vsam i o control entries>", RERUN_KEYWORD, SAME_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, VSAM_I_O_CONTROL_ENTRIES, "<vsam i o control entries>");
    r = vsam_i_o_control_entries_0(b, l + 1);
    if (!r) r = vsam_i_o_control_entries_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // RERUN_KEYWORD ON_KEYWORD ( assignment-name | file-name ) [ EVERY_KEYWORD ] integer RECORDS_KEYWORD [ OF_KEYWORD ] file-name
  private static boolean vsam_i_o_control_entries_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, RERUN_KEYWORD, ON_KEYWORD);
    r = r && vsam_i_o_control_entries_0_2(b, l + 1);
    r = r && vsam_i_o_control_entries_0_3(b, l + 1);
    r = r && consumeTokens(b, 0, INTEGER, RECORDS_KEYWORD);
    r = r && vsam_i_o_control_entries_0_6(b, l + 1);
    r = r && file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // assignment-name | file-name
  private static boolean vsam_i_o_control_entries_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_0_2")) return false;
    boolean r;
    r = assignment_name(b, l + 1);
    if (!r) r = file_name(b, l + 1);
    return r;
  }

  // [ EVERY_KEYWORD ]
  private static boolean vsam_i_o_control_entries_0_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_0_3")) return false;
    consumeToken(b, EVERY_KEYWORD);
    return true;
  }

  // [ OF_KEYWORD ]
  private static boolean vsam_i_o_control_entries_0_6(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_0_6")) return false;
    consumeToken(b, OF_KEYWORD);
    return true;
  }

  // SAME_KEYWORD [ RECORD_KEYWORD ] [ AREA_KEYWORD ] [ FOR_KEYWORD ] file-name { file-name }+
  private static boolean vsam_i_o_control_entries_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, SAME_KEYWORD);
    r = r && vsam_i_o_control_entries_1_1(b, l + 1);
    r = r && vsam_i_o_control_entries_1_2(b, l + 1);
    r = r && vsam_i_o_control_entries_1_3(b, l + 1);
    r = r && file_name(b, l + 1);
    r = r && vsam_i_o_control_entries_1_5(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ RECORD_KEYWORD ]
  private static boolean vsam_i_o_control_entries_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1_1")) return false;
    consumeToken(b, RECORD_KEYWORD);
    return true;
  }

  // [ AREA_KEYWORD ]
  private static boolean vsam_i_o_control_entries_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1_2")) return false;
    consumeToken(b, AREA_KEYWORD);
    return true;
  }

  // [ FOR_KEYWORD ]
  private static boolean vsam_i_o_control_entries_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1_3")) return false;
    consumeToken(b, FOR_KEYWORD);
    return true;
  }

  // { file-name }+
  private static boolean vsam_i_o_control_entries_1_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1_5")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = vsam_i_o_control_entries_1_5_0(b, l + 1);
    while (r) {
      int c = current_position_(b);
      if (!vsam_i_o_control_entries_1_5_0(b, l + 1)) break;
      if (!empty_element_parsed_guard_(b, "vsam_i_o_control_entries_1_5", c)) break;
    }
    exit_section_(b, m, null, r);
    return r;
  }

  // { file-name }
  private static boolean vsam_i_o_control_entries_1_5_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "vsam_i_o_control_entries_1_5_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = file_name(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  /* ********************************************************** */
  // write-statement_1| write-statement_2| write-statement_3
  public static boolean write_statement(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement")) return false;
    if (!nextTokenIs(b, WRITE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1(b, l + 1);
    if (!r) r = write_statement_2(b, l + 1);
    if (!r) r = write_statement_3(b, l + 1);
    exit_section_(b, m, WRITE_STATEMENT, r);
    return r;
  }

  /* ********************************************************** */
  // [ [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list ] [ NOT_KEYWORD [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list ]
  public static boolean write_statement_phrase(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase")) return false;
    boolean r;
    Marker m = enter_section_(b, l, _NONE_, WRITE_STATEMENT_PHRASE, "<write statement phrase>");
    r = write_statement_phrase_0(b, l + 1);
    r = r && write_statement_phrase_1(b, l + 1);
    exit_section_(b, l, m, r, false, null);
    return r;
  }

  // [ [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list ]
  private static boolean write_statement_phrase_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_0")) return false;
    write_statement_phrase_0_0(b, l + 1);
    return true;
  }

  // [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list
  private static boolean write_statement_phrase_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_phrase_0_0_0(b, l + 1);
    r = r && write_statement_phrase_0_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean write_statement_phrase_0_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_0_0_0")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // END_OF_PAGE_KEYWORD | EOP_KEYWORD
  private static boolean write_statement_phrase_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_0_0_1")) return false;
    boolean r;
    r = consumeToken(b, END_OF_PAGE_KEYWORD);
    if (!r) r = consumeToken(b, EOP_KEYWORD);
    return r;
  }

  // [ NOT_KEYWORD [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list ]
  private static boolean write_statement_phrase_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_1")) return false;
    write_statement_phrase_1_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD [ AT_KEYWORD ] ( END_OF_PAGE_KEYWORD | EOP_KEYWORD ) statement-list
  private static boolean write_statement_phrase_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, NOT_KEYWORD);
    r = r && write_statement_phrase_1_0_1(b, l + 1);
    r = r && write_statement_phrase_1_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ AT_KEYWORD ]
  private static boolean write_statement_phrase_1_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_1_0_1")) return false;
    consumeToken(b, AT_KEYWORD);
    return true;
  }

  // END_OF_PAGE_KEYWORD | EOP_KEYWORD
  private static boolean write_statement_phrase_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_phrase_1_0_2")) return false;
    boolean r;
    r = consumeToken(b, END_OF_PAGE_KEYWORD);
    if (!r) r = consumeToken(b, EOP_KEYWORD);
    return r;
  }

  /* ********************************************************** */
  // WRITE_KEYWORD record-name [ FROM_KEYWORD identifier ]
  // (  ( BEFORE_KEYWORD | AFTER_KEYWORD ) [ ADVANCING_KEYWORD ] ( ( identifier | integer ) [ ( LINE_KEYWORD | LINES_KEYWORD ) ] | mnemonic-name | PAGE_KEYWORD )  write-statement-phrase | [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] ) [ END_WRITE_KEYWORD ]
  public static boolean write_statement_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1")) return false;
    if (!nextTokenIs(b, WRITE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, WRITE_KEYWORD);
    r = r && record_name(b, l + 1);
    r = r && write_statement_1_2(b, l + 1);
    r = r && write_statement_1_3(b, l + 1);
    r = r && write_statement_1_4(b, l + 1);
    exit_section_(b, m, WRITE_STATEMENT_1, r);
    return r;
  }

  // [ FROM_KEYWORD identifier ]
  private static boolean write_statement_1_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_2")) return false;
    write_statement_1_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD identifier
  private static boolean write_statement_1_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( BEFORE_KEYWORD | AFTER_KEYWORD ) [ ADVANCING_KEYWORD ] ( ( identifier | integer ) [ ( LINE_KEYWORD | LINES_KEYWORD ) ] | mnemonic-name | PAGE_KEYWORD )  write-statement-phrase | [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_1_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1_3_0(b, l + 1);
    if (!r) r = write_statement_1_3_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( BEFORE_KEYWORD | AFTER_KEYWORD ) [ ADVANCING_KEYWORD ] ( ( identifier | integer ) [ ( LINE_KEYWORD | LINES_KEYWORD ) ] | mnemonic-name | PAGE_KEYWORD )  write-statement-phrase
  private static boolean write_statement_1_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1_3_0_0(b, l + 1);
    r = r && write_statement_1_3_0_1(b, l + 1);
    r = r && write_statement_1_3_0_2(b, l + 1);
    r = r && write_statement_phrase(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // BEFORE_KEYWORD | AFTER_KEYWORD
  private static boolean write_statement_1_3_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_0")) return false;
    boolean r;
    r = consumeToken(b, BEFORE_KEYWORD);
    if (!r) r = consumeToken(b, AFTER_KEYWORD);
    return r;
  }

  // [ ADVANCING_KEYWORD ]
  private static boolean write_statement_1_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_1")) return false;
    consumeToken(b, ADVANCING_KEYWORD);
    return true;
  }

  // ( identifier | integer ) [ ( LINE_KEYWORD | LINES_KEYWORD ) ] | mnemonic-name | PAGE_KEYWORD
  private static boolean write_statement_1_3_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_2")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1_3_0_2_0(b, l + 1);
    if (!r) r = mnemonic_name(b, l + 1);
    if (!r) r = consumeToken(b, PAGE_KEYWORD);
    exit_section_(b, m, null, r);
    return r;
  }

  // ( identifier | integer ) [ ( LINE_KEYWORD | LINES_KEYWORD ) ]
  private static boolean write_statement_1_3_0_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1_3_0_2_0_0(b, l + 1);
    r = r && write_statement_1_3_0_2_0_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // identifier | integer
  private static boolean write_statement_1_3_0_2_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_2_0_0")) return false;
    boolean r;
    r = identifier(b, l + 1);
    if (!r) r = consumeToken(b, INTEGER);
    return r;
  }

  // [ ( LINE_KEYWORD | LINES_KEYWORD ) ]
  private static boolean write_statement_1_3_0_2_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_2_0_1")) return false;
    write_statement_1_3_0_2_0_1_0(b, l + 1);
    return true;
  }

  // LINE_KEYWORD | LINES_KEYWORD
  private static boolean write_statement_1_3_0_2_0_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_0_2_0_1_0")) return false;
    boolean r;
    r = consumeToken(b, LINE_KEYWORD);
    if (!r) r = consumeToken(b, LINES_KEYWORD);
    return r;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ] [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_1_3_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = write_statement_1_3_1_0(b, l + 1);
    r = r && write_statement_1_3_1_1(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_1_3_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_0")) return false;
    write_statement_1_3_1_0_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean write_statement_1_3_1_0_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_0_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && write_statement_1_3_1_0_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean write_statement_1_3_1_0_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_0_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_1_3_1_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_1")) return false;
    write_statement_1_3_1_1_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean write_statement_1_3_1_1_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_1_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && write_statement_1_3_1_1_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean write_statement_1_3_1_1_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_3_1_1_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_WRITE_KEYWORD ]
  private static boolean write_statement_1_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_1_4")) return false;
    consumeToken(b, END_WRITE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // WRITE_KEYWORD record-name [ FROM_KEYWORD identifier ]
  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  // [ END_WRITE_KEYWORD ]
  public static boolean write_statement_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2")) return false;
    if (!nextTokenIs(b, WRITE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, WRITE_KEYWORD);
    r = r && record_name(b, l + 1);
    r = r && write_statement_2_2(b, l + 1);
    r = r && write_statement_2_3(b, l + 1);
    r = r && write_statement_2_4(b, l + 1);
    r = r && write_statement_2_5(b, l + 1);
    exit_section_(b, m, WRITE_STATEMENT_2, r);
    return r;
  }

  // [ FROM_KEYWORD identifier ]
  private static boolean write_statement_2_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_2")) return false;
    write_statement_2_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD identifier
  private static boolean write_statement_2_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_2_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_3")) return false;
    write_statement_2_3_0(b, l + 1);
    return true;
  }

  // INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean write_statement_2_3_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_3_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, INVALID_KEYWORD);
    r = r && write_statement_2_3_0_1(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean write_statement_2_3_0_1(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_3_0_1")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list ]
  private static boolean write_statement_2_4(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_4")) return false;
    write_statement_2_4_0(b, l + 1);
    return true;
  }

  // NOT_KEYWORD INVALID_KEYWORD [ KEY_KEYWORD ] statement-list
  private static boolean write_statement_2_4_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_4_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeTokens(b, 0, NOT_KEYWORD, INVALID_KEYWORD);
    r = r && write_statement_2_4_0_2(b, l + 1);
    r = r && statement_list(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ KEY_KEYWORD ]
  private static boolean write_statement_2_4_0_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_4_0_2")) return false;
    consumeToken(b, KEY_KEYWORD);
    return true;
  }

  // [ END_WRITE_KEYWORD ]
  private static boolean write_statement_2_5(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_2_5")) return false;
    consumeToken(b, END_WRITE_KEYWORD);
    return true;
  }

  /* ********************************************************** */
  // WRITE_KEYWORD record-name [ FROM_KEYWORD identifier ] [ END_WRITE_KEYWORD ]
  public static boolean write_statement_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_3")) return false;
    if (!nextTokenIs(b, WRITE_KEYWORD)) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, WRITE_KEYWORD);
    r = r && record_name(b, l + 1);
    r = r && write_statement_3_2(b, l + 1);
    r = r && write_statement_3_3(b, l + 1);
    exit_section_(b, m, WRITE_STATEMENT_3, r);
    return r;
  }

  // [ FROM_KEYWORD identifier ]
  private static boolean write_statement_3_2(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_3_2")) return false;
    write_statement_3_2_0(b, l + 1);
    return true;
  }

  // FROM_KEYWORD identifier
  private static boolean write_statement_3_2_0(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_3_2_0")) return false;
    boolean r;
    Marker m = enter_section_(b);
    r = consumeToken(b, FROM_KEYWORD);
    r = r && identifier(b, l + 1);
    exit_section_(b, m, null, r);
    return r;
  }

  // [ END_WRITE_KEYWORD ]
  private static boolean write_statement_3_3(PsiBuilder b, int l) {
    if (!recursion_guard_(b, l, "write_statement_3_3")) return false;
    consumeToken(b, END_WRITE_KEYWORD);
    return true;
  }

}
