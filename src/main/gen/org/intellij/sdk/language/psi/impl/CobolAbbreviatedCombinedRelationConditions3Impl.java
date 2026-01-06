// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static org.intellij.sdk.language.psi.CobolTypes.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import org.intellij.sdk.language.psi.*;

public class CobolAbbreviatedCombinedRelationConditions3Impl extends ASTWrapperPsiElement implements CobolAbbreviatedCombinedRelationConditions3 {

  public CobolAbbreviatedCombinedRelationConditions3Impl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitAbbreviatedCombinedRelationConditions3(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public CobolAbbreviationRest getAbbreviationRest() {
    return findNotNullChildByClass(CobolAbbreviationRest.class);
  }

  @Override
  @NotNull
  public List<CobolArithmeticExpression> getArithmeticExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolArithmeticExpression.class);
  }

  @Override
  @NotNull
  public CobolRelationalOperator getRelationalOperator() {
    return findNotNullChildByClass(CobolRelationalOperator.class);
  }

}
