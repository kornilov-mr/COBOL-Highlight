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

public class CobolCopyStatementImpl extends ASTWrapperPsiElement implements CobolCopyStatement {

  public CobolCopyStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitCopyStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CobolCopyOperand> getCopyOperandList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolCopyOperand.class);
  }

  @Override
  @Nullable
  public CobolLibraryName getLibraryName() {
    return findChildByClass(CobolLibraryName.class);
  }

  @Override
  @NotNull
  public List<CobolLiteral> getLiteralList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolLiteral.class);
  }

  @Override
  @Nullable
  public CobolTextName getTextName() {
    return findChildByClass(CobolTextName.class);
  }

}
