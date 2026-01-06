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

public class CobolWriteStatementImpl extends ASTWrapperPsiElement implements CobolWriteStatement {

  public CobolWriteStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitWriteStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolWriteStatement1 getWriteStatement1() {
    return findChildByClass(CobolWriteStatement1.class);
  }

  @Override
  @Nullable
  public CobolWriteStatement2 getWriteStatement2() {
    return findChildByClass(CobolWriteStatement2.class);
  }

  @Override
  @Nullable
  public CobolWriteStatement3 getWriteStatement3() {
    return findChildByClass(CobolWriteStatement3.class);
  }

}
