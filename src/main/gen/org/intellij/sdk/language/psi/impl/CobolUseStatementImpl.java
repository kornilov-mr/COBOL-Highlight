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

public class CobolUseStatementImpl extends ASTWrapperPsiElement implements CobolUseStatement {

  public CobolUseStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitUseStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolUseStatement1 getUseStatement1() {
    return findChildByClass(CobolUseStatement1.class);
  }

  @Override
  @Nullable
  public CobolUseStatement2 getUseStatement2() {
    return findChildByClass(CobolUseStatement2.class);
  }

  @Override
  @Nullable
  public CobolUseStatement3 getUseStatement3() {
    return findChildByClass(CobolUseStatement3.class);
  }

}
