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

public class CobolPerformStatementImpl extends ASTWrapperPsiElement implements CobolPerformStatement {

  public CobolPerformStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitPerformStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolIdentifier getIdentifier() {
    return findChildByClass(CobolIdentifier.class);
  }

  @Override
  @Nullable
  public CobolPerformAfterPhrase getPerformAfterPhrase() {
    return findChildByClass(CobolPerformAfterPhrase.class);
  }

  @Override
  @Nullable
  public CobolPerformUntilPhrase getPerformUntilPhrase() {
    return findChildByClass(CobolPerformUntilPhrase.class);
  }

  @Override
  @Nullable
  public CobolPerformVaryingPhrase getPerformVaryingPhrase() {
    return findChildByClass(CobolPerformVaryingPhrase.class);
  }

  @Override
  @NotNull
  public List<CobolProcedureName> getProcedureNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolProcedureName.class);
  }

  @Override
  @Nullable
  public CobolStatementList getStatementList() {
    return findChildByClass(CobolStatementList.class);
  }

}
