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

public class CobolDivideStatementImpl extends ASTWrapperPsiElement implements CobolDivideStatement {

  public CobolDivideStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitDivideStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolDivideStatement1 getDivideStatement1() {
    return findChildByClass(CobolDivideStatement1.class);
  }

  @Override
  @Nullable
  public CobolDivideStatement2 getDivideStatement2() {
    return findChildByClass(CobolDivideStatement2.class);
  }

  @Override
  @Nullable
  public CobolDivideStatement3 getDivideStatement3() {
    return findChildByClass(CobolDivideStatement3.class);
  }

  @Override
  @Nullable
  public CobolDivideStatement4 getDivideStatement4() {
    return findChildByClass(CobolDivideStatement4.class);
  }

  @Override
  @Nullable
  public CobolDivideStatement5 getDivideStatement5() {
    return findChildByClass(CobolDivideStatement5.class);
  }

}
