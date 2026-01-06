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

public class CobolSetStatementImpl extends ASTWrapperPsiElement implements CobolSetStatement {

  public CobolSetStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitSetStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolSetStatement1 getSetStatement1() {
    return findChildByClass(CobolSetStatement1.class);
  }

  @Override
  @Nullable
  public CobolSetStatement2 getSetStatement2() {
    return findChildByClass(CobolSetStatement2.class);
  }

  @Override
  @Nullable
  public CobolSetStatement3 getSetStatement3() {
    return findChildByClass(CobolSetStatement3.class);
  }

  @Override
  @Nullable
  public CobolSetStatement4 getSetStatement4() {
    return findChildByClass(CobolSetStatement4.class);
  }

  @Override
  @Nullable
  public CobolSetStatement5 getSetStatement5() {
    return findChildByClass(CobolSetStatement5.class);
  }

}
