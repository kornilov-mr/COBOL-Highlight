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

public class CobolDataDescriptionEntryClausesAddedImpl extends ASTWrapperPsiElement implements CobolDataDescriptionEntryClausesAdded {

  public CobolDataDescriptionEntryClausesAddedImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitDataDescriptionEntryClausesAdded(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolBlankWhenZeroClause getBlankWhenZeroClause() {
    return findChildByClass(CobolBlankWhenZeroClause.class);
  }

  @Override
  @Nullable
  public CobolDataValueClause getDataValueClause() {
    return findChildByClass(CobolDataValueClause.class);
  }

  @Override
  @Nullable
  public CobolExternalClause getExternalClause() {
    return findChildByClass(CobolExternalClause.class);
  }

  @Override
  @Nullable
  public CobolGlobalClause getGlobalClause() {
    return findChildByClass(CobolGlobalClause.class);
  }

  @Override
  @Nullable
  public CobolJustifiedClause getJustifiedClause() {
    return findChildByClass(CobolJustifiedClause.class);
  }

  @Override
  @Nullable
  public CobolOccursClause getOccursClause() {
    return findChildByClass(CobolOccursClause.class);
  }

  @Override
  @Nullable
  public CobolPictureClause getPictureClause() {
    return findChildByClass(CobolPictureClause.class);
  }

  @Override
  @Nullable
  public CobolRedefinesClause getRedefinesClause() {
    return findChildByClass(CobolRedefinesClause.class);
  }

  @Override
  @Nullable
  public CobolSignClause getSignClause() {
    return findChildByClass(CobolSignClause.class);
  }

  @Override
  @Nullable
  public CobolSynchronizedClause getSynchronizedClause() {
    return findChildByClass(CobolSynchronizedClause.class);
  }

  @Override
  @Nullable
  public CobolUsageClause getUsageClause() {
    return findChildByClass(CobolUsageClause.class);
  }

}
