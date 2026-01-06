package org.intellij.sdk.language;

import com.intellij.psi.tree.TokenSet;
import org.intellij.sdk.language.psi.CobolTypes;

public interface CobolTokenSets {
    TokenSet COBOL_WORD = TokenSet.create(CobolTypes.COBOL_WORD);
    TokenSet COMMENT_ENTRY = TokenSet.create(CobolTypes.COMMENT_ENTRY);
    TokenSet INTEGER = TokenSet.create(CobolTypes.INTEGER);
    TokenSet LEVEL_NUMBER = TokenSet.create(CobolTypes.LEVEL_NUMBER);
    TokenSet NONNUMERIC = TokenSet.create(CobolTypes.NONNUMERIC);
    TokenSet NUMERIC = TokenSet.create(CobolTypes.NUMERIC);
    TokenSet PICTURE_STRING = TokenSet.create(CobolTypes.PICTURE_STRING);
    TokenSet PRIORITY_NUMBER = TokenSet.create(CobolTypes.PRIORITY_NUMBER);
    TokenSet QUOTED_PSEUDO_TEXT = TokenSet.create(CobolTypes.QUOTED_PSEUDO_TEXT);
    TokenSet SEQUENCE_NUMBER = TokenSet.create(CobolTypes.SEQUENCE_NUMBER);
    TokenSet SEQUENCE_NUMBER_FIELD = TokenSet.create(CobolTypes.SEQUENCE_NUMBER_FIELD);
    TokenSet ZERO = TokenSet.create(CobolTypes.ZERO);

}