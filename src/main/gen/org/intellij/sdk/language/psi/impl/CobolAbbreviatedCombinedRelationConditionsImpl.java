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

public class CobolAbbreviatedCombinedRelationConditionsImpl extends ASTWrapperPsiElement implements CobolAbbreviatedCombinedRelationConditions {

  public CobolAbbreviatedCombinedRelationConditionsImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitAbbreviatedCombinedRelationConditions(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolAbbreviatedCombinedRelationConditions1 getAbbreviatedCombinedRelationConditions1() {
    return findChildByClass(CobolAbbreviatedCombinedRelationConditions1.class);
  }

  @Override
  @Nullable
  public CobolAbbreviatedCombinedRelationConditions2 getAbbreviatedCombinedRelationConditions2() {
    return findChildByClass(CobolAbbreviatedCombinedRelationConditions2.class);
  }

  @Override
  @Nullable
  public CobolAbbreviatedCombinedRelationConditions3 getAbbreviatedCombinedRelationConditions3() {
    return findChildByClass(CobolAbbreviatedCombinedRelationConditions3.class);
  }

}
