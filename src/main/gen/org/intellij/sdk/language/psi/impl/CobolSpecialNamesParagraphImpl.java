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

public class CobolSpecialNamesParagraphImpl extends ASTWrapperPsiElement implements CobolSpecialNamesParagraph {

  public CobolSpecialNamesParagraphImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitSpecialNamesParagraph(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CobolEnvironmentName> getEnvironmentNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolEnvironmentName.class);
  }

  @Override
  @NotNull
  public List<CobolMnemonicName> getMnemonicNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolMnemonicName.class);
  }

  @Override
  @NotNull
  public CobolSpecialNamesParagraphClauses getSpecialNamesParagraphClauses() {
    return findNotNullChildByClass(CobolSpecialNamesParagraphClauses.class);
  }

  @Override
  @NotNull
  public List<CobolSpecialNamesParagraphStatusPhrase> getSpecialNamesParagraphStatusPhraseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolSpecialNamesParagraphStatusPhrase.class);
  }

}
