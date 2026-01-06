// This is a generated file. Not intended for manual editing.
package org.intellij.sdk.language.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface CobolCompilerDirectingStatement extends PsiElement {

  @Nullable
  CobolBasisStatement getBasisStatement();

  @Nullable
  CobolCblProcessStatement getCblProcessStatement();

  @Nullable
  CobolControlCblStatement getControlCblStatement();

  @Nullable
  CobolCopyStatement getCopyStatement();

  @Nullable
  CobolDeleteCompilerDirectingStatement getDeleteCompilerDirectingStatement();

  @Nullable
  CobolEjectStatement getEjectStatement();

  @Nullable
  CobolEnterStatement getEnterStatement();

  @Nullable
  CobolInsertStatement getInsertStatement();

  @Nullable
  CobolReadyOrResetTraceStatement getReadyOrResetTraceStatement();

  @Nullable
  CobolReplaceStatement getReplaceStatement();

  @Nullable
  CobolServiceLabelStatement getServiceLabelStatement();

  @Nullable
  CobolServiceReloadStatement getServiceReloadStatement();

  @Nullable
  CobolSkip123Statement getSkip123Statement();

  @Nullable
  CobolTitleStatement getTitleStatement();

  @Nullable
  CobolUseStatement getUseStatement();

}
