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

public class CobolSpecialNamesParagraphClausesAddedImpl extends ASTWrapperPsiElement implements CobolSpecialNamesParagraphClausesAdded {

  public CobolSpecialNamesParagraphClausesAddedImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitSpecialNamesParagraphClausesAdded(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CobolAlphabetClause> getAlphabetClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolAlphabetClause.class);
  }

  @Override
  @NotNull
  public List<CobolClassClause> getClassClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolClassClause.class);
  }

  @Override
  @Nullable
  public CobolCurrencySignClause getCurrencySignClause() {
    return findChildByClass(CobolCurrencySignClause.class);
  }

  @Override
  @Nullable
  public CobolDecimalPointClause getDecimalPointClause() {
    return findChildByClass(CobolDecimalPointClause.class);
  }

  @Override
  @NotNull
  public List<CobolSymbolicCharactersClause> getSymbolicCharactersClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolSymbolicCharactersClause.class);
  }

}
