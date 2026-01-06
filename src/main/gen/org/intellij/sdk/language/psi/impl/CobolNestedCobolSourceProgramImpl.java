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

public class CobolNestedCobolSourceProgramImpl extends ASTWrapperPsiElement implements CobolNestedCobolSourceProgram {

  public CobolNestedCobolSourceProgramImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitNestedCobolSourceProgram(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public CobolDataDivisionContent getDataDivisionContent() {
    return findChildByClass(CobolDataDivisionContent.class);
  }

  @Override
  @Nullable
  public CobolEnvironmentDivisionContent getEnvironmentDivisionContent() {
    return findChildByClass(CobolEnvironmentDivisionContent.class);
  }

  @Override
  @Nullable
  public CobolIdentificationDivisionContent getIdentificationDivisionContent() {
    return findChildByClass(CobolIdentificationDivisionContent.class);
  }

  @Override
  @NotNull
  public List<CobolNestedCobolSourceProgram> getNestedCobolSourceProgramList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolNestedCobolSourceProgram.class);
  }

  @Override
  @Nullable
  public CobolProcedureDivision getProcedureDivision() {
    return findChildByClass(CobolProcedureDivision.class);
  }

  @Override
  @NotNull
  public CobolProgramIdNestedCobolSourceProgram getProgramIdNestedCobolSourceProgram() {
    return findNotNullChildByClass(CobolProgramIdNestedCobolSourceProgram.class);
  }

  @Override
  @NotNull
  public CobolProgramName getProgramName() {
    return findNotNullChildByClass(CobolProgramName.class);
  }

}
