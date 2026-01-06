// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolRelationCondition extends PsiElement {

  @NotNull
  List<CobolArithmeticExpression> getArithmeticExpressionList();

  @NotNull
  CobolRelationalOperator getRelationalOperator();

}
