package org.intellij.sdk.language.highlight;

import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.HighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import org.intellij.sdk.language.CobolLexerAdapter;
import org.intellij.sdk.language.psi.CobolTypes;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey;

public class CobolSyntaxHighlighter extends SyntaxHighlighterBase {

    public static final TextAttributesKey LITERAL = createTextAttributesKey("LITERAL", DefaultLanguageHighlighterColors.CONSTANT);
    public static final TextAttributesKey KEYWORD = createTextAttributesKey("KEYWORD", DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey VARIABLE = createTextAttributesKey("VARIABLE", DefaultLanguageHighlighterColors.LOCAL_VARIABLE);
    public static final TextAttributesKey USER_DEFINED_WORD = createTextAttributesKey("KEYWORD", DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey COBOL_WORD = createTextAttributesKey("KEYWORD", DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey PICTURE_STRING = createTextAttributesKey("PICTURE_STRING", DefaultLanguageHighlighterColors.INSTANCE_FIELD);
    public static final TextAttributesKey LEVEL = createTextAttributesKey("LEVEL", DefaultLanguageHighlighterColors.STATIC_FIELD);
    public static final TextAttributesKey BAD_CHARACTER =
            createTextAttributesKey("SIMPLE_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER);

    private static final TextAttributesKey[] KEYWORDS = new TextAttributesKey[]{KEYWORD};
    private static final TextAttributesKey[] LITERALS = new TextAttributesKey[]{LITERAL};
    private static final TextAttributesKey[] VARIABLES = new TextAttributesKey[]{VARIABLE};
    private static final TextAttributesKey[] WORDS = new TextAttributesKey[]{USER_DEFINED_WORD,COBOL_WORD};
    private static final TextAttributesKey[] PICTURE_STRINGS = new TextAttributesKey[]{PICTURE_STRING};
    private static final TextAttributesKey[] LEVELS = new TextAttributesKey[]{LEVEL};
    private static final TextAttributesKey[] BAD_CHAR_KEYS = new TextAttributesKey[]{BAD_CHARACTER};
    private static final TextAttributesKey[] EMPTY_KEYS = new TextAttributesKey[0];

    public final List<IElementType> keywordTokens;

    public CobolSyntaxHighlighter() {
        this.keywordTokens = new ArrayList<>();

        Field[] fields = CobolTypes.class.getFields();
        for (Field field : fields) {
            if (field.getName().endsWith("_KEYWORD")) {
                try {
                    Object value = field.get(null);
                    if (value instanceof IElementType) {
                        keywordTokens.add((IElementType) value);
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @NotNull
    @Override
    public Lexer getHighlightingLexer() {
        return new CobolLexerAdapter();
    }

    @Override
    public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
        if (tokenType.equals(CobolTypes.NONNUMERIC)) {
            return LITERALS;
        }
        if (keywordTokens.contains(tokenType)) {
            return KEYWORDS;
        }
        if (tokenType.equals(CobolTypes.IDENTIFIER)){
            return VARIABLES;
        }
        if (tokenType.equals(CobolTypes.USER_DEFINED_WORD)){
            return WORDS;
        }
        if (tokenType.equals(CobolTypes.COBOL_WORD)){
            return WORDS;
        }
        if (tokenType.equals(CobolTypes.PICTURE_STRING)){
            return PICTURE_STRINGS;
        }
        if (tokenType.equals(CobolTypes.LEVEL_NUMBER)){
            return LEVELS;
        }
        if (tokenType.equals(TokenType.BAD_CHARACTER)) {
            return BAD_CHAR_KEYS;
        }
        return EMPTY_KEYS;
    }

}