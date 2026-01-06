// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolEvaluateStatement extends PsiElement {

  @NotNull
  List<CobolArithmeticExpression> getArithmeticExpressionList();

  @NotNull
  List<CobolCondition> getConditionList();

  @NotNull
  List<CobolEvaluatePhrase> getEvaluatePhraseList();

  @NotNull
  List<CobolIdentifier> getIdentifierList();

  @NotNull
  List<CobolLiteral> getLiteralList();

  @NotNull
  List<CobolStatementList> getStatementListList();

}
