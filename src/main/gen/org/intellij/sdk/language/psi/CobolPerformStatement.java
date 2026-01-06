// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolPerformStatement extends PsiElement {

  @Nullable
  CobolIdentifier getIdentifier();

  @Nullable
  CobolPerformAfterPhrase getPerformAfterPhrase();

  @Nullable
  CobolPerformUntilPhrase getPerformUntilPhrase();

  @Nullable
  CobolPerformVaryingPhrase getPerformVaryingPhrase();

  @NotNull
  List<CobolProcedureName> getProcedureNameList();

  @Nullable
  CobolStatementList getStatementList();

}
