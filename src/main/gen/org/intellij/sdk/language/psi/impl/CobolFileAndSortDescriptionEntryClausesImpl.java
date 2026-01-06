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

public class CobolFileAndSortDescriptionEntryClausesImpl extends ASTWrapperPsiElement implements CobolFileAndSortDescriptionEntryClauses {

  public CobolFileAndSortDescriptionEntryClausesImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull CobolVisitor visitor) {
    visitor.visitFileAndSortDescriptionEntryClauses(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof CobolVisitor) accept((CobolVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<CobolBlockContainsClause> getBlockContainsClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolBlockContainsClause.class);
  }

  @Override
  @NotNull
  public List<CobolCodeSetClause> getCodeSetClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolCodeSetClause.class);
  }

  @Override
  @NotNull
  public List<CobolDataRecordsClause> getDataRecordsClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolDataRecordsClause.class);
  }

  @Override
  @NotNull
  public List<CobolExternalClause> getExternalClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolExternalClause.class);
  }

  @Override
  @NotNull
  public List<CobolGlobalClause> getGlobalClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolGlobalClause.class);
  }

  @Override
  @NotNull
  public List<CobolLabelRecordsClause> getLabelRecordsClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolLabelRecordsClause.class);
  }

  @Override
  @NotNull
  public List<CobolLinageClause> getLinageClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolLinageClause.class);
  }

  @Override
  @NotNull
  public List<CobolRecordClause> getRecordClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolRecordClause.class);
  }

  @Override
  @NotNull
  public List<CobolRecordingModeClause> getRecordingModeClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolRecordingModeClause.class);
  }

  @Override
  @NotNull
  public List<CobolValueOfClause> getValueOfClauseList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, CobolValueOfClause.class);
  }

}
