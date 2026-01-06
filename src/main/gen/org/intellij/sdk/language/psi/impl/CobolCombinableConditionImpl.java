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

public class CobolCombinableConditionImpl extends ASTWrapperPsiElement implements CobolCombinableCondition {

  public CobolCombinableConditionImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitCombinableCondition(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolAbbreviatedCombinedRelationConditions getAbbreviatedCombinedRelationConditions() {
    return findChildByClass(CobolAbbreviatedCombinedRelationConditions.class);
  }

  @Override
  @Nullable
  public CobolNegatedSimpleConditions getNegatedSimpleConditions() {
    return findChildByClass(CobolNegatedSimpleConditions.class);
  }

  @Override
  @Nullable
  public CobolSimpleCondition getSimpleCondition() {
    return findChildByClass(CobolSimpleCondition.class);
  }

}
