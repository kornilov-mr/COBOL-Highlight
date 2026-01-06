// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolSpecialNamesParagraphClausesAdded extends PsiElement {

  @NotNull
  List<CobolAlphabetClause> getAlphabetClauseList();

  @NotNull
  List<CobolClassClause> getClassClauseList();

  @Nullable
  CobolCurrencySignClause getCurrencySignClause();

  @Nullable
  CobolDecimalPointClause getDecimalPointClause();

  @NotNull
  List<CobolSymbolicCharactersClause> getSymbolicCharactersClauseList();

}
