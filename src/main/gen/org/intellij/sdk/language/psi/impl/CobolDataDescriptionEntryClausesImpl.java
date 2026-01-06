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

public class CobolDataDescriptionEntryClausesImpl extends ASTWrapperPsiElement implements CobolDataDescriptionEntryClauses {

  public CobolDataDescriptionEntryClausesImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitDataDescriptionEntryClauses(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CobolDataDescriptionEntryClausesAdded> getDataDescriptionEntryClausesAddedList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolDataDescriptionEntryClausesAdded.class);
  }

}
