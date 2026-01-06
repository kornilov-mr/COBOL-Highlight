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

public class CobolAddStatementImpl extends ASTWrapperPsiElement implements CobolAddStatement {

  public CobolAddStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitAddStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolAddStatement1 getAddStatement1() {
    return findChildByClass(CobolAddStatement1.class);
  }

  @Override
  @Nullable
  public CobolAddStatement2 getAddStatement2() {
    return findChildByClass(CobolAddStatement2.class);
  }

  @Override
  @Nullable
  public CobolAddStatement3 getAddStatement3() {
    return findChildByClass(CobolAddStatement3.class);
  }

}
