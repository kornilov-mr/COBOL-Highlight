// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolWriteStatement2 extends PsiElement {

  @Nullable
  CobolIdentifier getIdentifier();

  @NotNull
  CobolRecordName getRecordName();

  @NotNull
  List<CobolStatementList> getStatementListList();

}
