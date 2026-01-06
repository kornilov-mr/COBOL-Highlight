// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolSpecialNamesParagraph extends PsiElement {

  @NotNull
  List<CobolEnvironmentName> getEnvironmentNameList();

  @NotNull
  List<CobolMnemonicName> getMnemonicNameList();

  @NotNull
  CobolSpecialNamesParagraphClauses getSpecialNamesParagraphClauses();

  @NotNull
  List<CobolSpecialNamesParagraphStatusPhrase> getSpecialNamesParagraphStatusPhraseList();

}
