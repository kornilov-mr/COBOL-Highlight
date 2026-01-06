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

public class CobolParagraphImpl extends ASTWrapperPsiElement implements CobolParagraph {

  public CobolParagraphImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitParagraph(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolAlteredGoto getAlteredGoto() {
    return findChildByClass(CobolAlteredGoto.class);
  }

  @Override
  @Nullable
  public CobolParagraphName getParagraphName() {
    return findChildByClass(CobolParagraphName.class);
  }

  @Override
  @NotNull
  public List<CobolSentence> getSentenceList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolSentence.class);
  }

}
