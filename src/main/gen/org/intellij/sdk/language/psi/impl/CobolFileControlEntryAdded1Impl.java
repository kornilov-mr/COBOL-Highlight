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

public class CobolFileControlEntryAdded1Impl extends ASTWrapperPsiElement implements CobolFileControlEntryAdded1 {

  public CobolFileControlEntryAdded1Impl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitFileControlEntryAdded1(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolFileStatusClause getFileStatusClause() {
    return findChildByClass(CobolFileStatusClause.class);
  }

  @Override
  @Nullable
  public CobolPaddingCharacterClause getPaddingCharacterClause() {
    return findChildByClass(CobolPaddingCharacterClause.class);
  }

  @Override
  @Nullable
  public CobolPasswordClause getPasswordClause() {
    return findChildByClass(CobolPasswordClause.class);
  }

  @Override
  @Nullable
  public CobolRecordDelimiterClause getRecordDelimiterClause() {
    return findChildByClass(CobolRecordDelimiterClause.class);
  }

  @Override
  @Nullable
  public CobolReserveClause getReserveClause() {
    return findChildByClass(CobolReserveClause.class);
  }

}
