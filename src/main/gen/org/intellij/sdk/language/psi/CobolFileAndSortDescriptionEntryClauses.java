// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolFileAndSortDescriptionEntryClauses extends PsiElement {

  @NotNull
  List<CobolBlockContainsClause> getBlockContainsClauseList();

  @NotNull
  List<CobolCodeSetClause> getCodeSetClauseList();

  @NotNull
  List<CobolDataRecordsClause> getDataRecordsClauseList();

  @NotNull
  List<CobolExternalClause> getExternalClauseList();

  @NotNull
  List<CobolGlobalClause> getGlobalClauseList();

  @NotNull
  List<CobolLabelRecordsClause> getLabelRecordsClauseList();

  @NotNull
  List<CobolLinageClause> getLinageClauseList();

  @NotNull
  List<CobolRecordClause> getRecordClauseList();

  @NotNull
  List<CobolRecordingModeClause> getRecordingModeClauseList();

  @NotNull
  List<CobolValueOfClause> getValueOfClauseList();

}
