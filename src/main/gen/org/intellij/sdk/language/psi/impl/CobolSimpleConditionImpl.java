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

public class CobolSimpleConditionImpl extends ASTWrapperPsiElement implements CobolSimpleCondition {

  public CobolSimpleConditionImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitSimpleCondition(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolClassCondition getClassCondition() {
    return findChildByClass(CobolClassCondition.class);
  }

  @Override
  @Nullable
  public CobolCondition getCondition() {
    return findChildByClass(CobolCondition.class);
  }

  @Override
  @Nullable
  public CobolConditionNameCondition getConditionNameCondition() {
    return findChildByClass(CobolConditionNameCondition.class);
  }

  @Override
  @Nullable
  public CobolRelationCondition getRelationCondition() {
    return findChildByClass(CobolRelationCondition.class);
  }

  @Override
  @Nullable
  public CobolSignCondition getSignCondition() {
    return findChildByClass(CobolSignCondition.class);
  }

  @Override
  @Nullable
  public CobolSwitchStatusCondition getSwitchStatusCondition() {
    return findChildByClass(CobolSwitchStatusCondition.class);
  }

}
