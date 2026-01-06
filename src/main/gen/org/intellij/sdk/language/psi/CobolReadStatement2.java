// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolReadStatement2 extends PsiElement {

  @NotNull
  CobolFileName getFileName();

  @Nullable
  CobolIdentifier getIdentifier();

  @Nullable
  CobolQualifiedDataName getQualifiedDataName();

  @NotNull
  List<CobolStatementList> getStatementListList();

}
