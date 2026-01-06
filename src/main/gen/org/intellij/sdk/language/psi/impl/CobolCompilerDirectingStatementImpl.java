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

public class CobolCompilerDirectingStatementImpl extends ASTWrapperPsiElement implements CobolCompilerDirectingStatement {

  public CobolCompilerDirectingStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitCompilerDirectingStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolBasisStatement getBasisStatement() {
    return findChildByClass(CobolBasisStatement.class);
  }

  @Override
  @Nullable
  public CobolCblProcessStatement getCblProcessStatement() {
    return findChildByClass(CobolCblProcessStatement.class);
  }

  @Override
  @Nullable
  public CobolControlCblStatement getControlCblStatement() {
    return findChildByClass(CobolControlCblStatement.class);
  }

  @Override
  @Nullable
  public CobolCopyStatement getCopyStatement() {
    return findChildByClass(CobolCopyStatement.class);
  }

  @Override
  @Nullable
  public CobolDeleteCompilerDirectingStatement getDeleteCompilerDirectingStatement() {
    return findChildByClass(CobolDeleteCompilerDirectingStatement.class);
  }

  @Override
  @Nullable
  public CobolEjectStatement getEjectStatement() {
    return findChildByClass(CobolEjectStatement.class);
  }

  @Override
  @Nullable
  public CobolEnterStatement getEnterStatement() {
    return findChildByClass(CobolEnterStatement.class);
  }

  @Override
  @Nullable
  public CobolInsertStatement getInsertStatement() {
    return findChildByClass(CobolInsertStatement.class);
  }

  @Override
  @Nullable
  public CobolReadyOrResetTraceStatement getReadyOrResetTraceStatement() {
    return findChildByClass(CobolReadyOrResetTraceStatement.class);
  }

  @Override
  @Nullable
  public CobolReplaceStatement getReplaceStatement() {
    return findChildByClass(CobolReplaceStatement.class);
  }

  @Override
  @Nullable
  public CobolServiceLabelStatement getServiceLabelStatement() {
    return findChildByClass(CobolServiceLabelStatement.class);
  }

  @Override
  @Nullable
  public CobolServiceReloadStatement getServiceReloadStatement() {
    return findChildByClass(CobolServiceReloadStatement.class);
  }

  @Override
  @Nullable
  public CobolSkip123Statement getSkip123Statement() {
    return findChildByClass(CobolSkip123Statement.class);
  }

  @Override
  @Nullable
  public CobolTitleStatement getTitleStatement() {
    return findChildByClass(CobolTitleStatement.class);
  }

  @Override
  @Nullable
  public CobolUseStatement getUseStatement() {
    return findChildByClass(CobolUseStatement.class);
  }

}
