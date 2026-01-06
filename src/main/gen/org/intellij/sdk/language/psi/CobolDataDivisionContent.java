// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolDataDivisionContent extends PsiElement {

  @NotNull
  List<CobolDataItemDescriptionEntry> getDataItemDescriptionEntryList();

  @NotNull
  List<CobolFileAndSortDescriptionEntry> getFileAndSortDescriptionEntryList();

  @NotNull
  List<CobolRecordDescriptionEntry> getRecordDescriptionEntryList();

}
