// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolSearchStatement extends PsiElement {

  @NotNull
  List<CobolArithmeticExpression> getArithmeticExpressionList();

  @NotNull
  List<CobolCondition> getConditionList();

  @NotNull
  List<CobolConditionNameReference> getConditionNameReferenceList();

  @NotNull
  List<CobolIdentifier> getIdentifierList();

  @Nullable
  CobolIndexName getIndexName();

  @NotNull
  List<CobolLiteral> getLiteralList();

  @NotNull
  List<CobolQualifiedDataName> getQualifiedDataNameList();

  @NotNull
  List<CobolStatementList> getStatementListList();

}
