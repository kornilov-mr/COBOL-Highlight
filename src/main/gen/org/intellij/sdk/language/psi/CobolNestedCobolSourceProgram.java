// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolNestedCobolSourceProgram extends PsiElement {

  @Nullable
  CobolDataDivisionContent getDataDivisionContent();

  @Nullable
  CobolEnvironmentDivisionContent getEnvironmentDivisionContent();

  @Nullable
  CobolIdentificationDivisionContent getIdentificationDivisionContent();

  @NotNull
  List<CobolNestedCobolSourceProgram> getNestedCobolSourceProgramList();

  @Nullable
  CobolProcedureDivision getProcedureDivision();

  @NotNull
  CobolProgramIdNestedCobolSourceProgram getProgramIdNestedCobolSourceProgram();

  @NotNull
  CobolProgramName getProgramName();

}
