// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolPerformVaryingPhrase extends PsiElement {

  @NotNull
  CobolCondition getCondition();

  @NotNull
  List<CobolIdentifier> getIdentifierList();

  @NotNull
  List<CobolIndexName> getIndexNameList();

  @NotNull
  List<CobolLiteral> getLiteralList();

}
