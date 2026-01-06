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

public class CobolGoToStatementImpl extends ASTWrapperPsiElement implements CobolGoToStatement {

  public CobolGoToStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitGoToStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolGoToStatement1 getGoToStatement1() {
    return findChildByClass(CobolGoToStatement1.class);
  }

  @Override
  @Nullable
  public CobolGoToStatement2 getGoToStatement2() {
    return findChildByClass(CobolGoToStatement2.class);
  }

  @Override
  @Nullable
  public CobolGoToStatement3 getGoToStatement3() {
    return findChildByClass(CobolGoToStatement3.class);
  }

}
