package org.intellij.sdk.language.parser;

import com.intellij.openapi.fileTypes.LanguageFileType;
import org.intellij.sdk.language.CobolLanguage;
import org.intellij.sdk.language.file.CobolIcons;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public final class CobolFileType extends LanguageFileType {

    public static final CobolFileType INSTANCE = new CobolFileType();

    private CobolFileType() {
        super(CobolLanguage.INSTANCE);
    }

    @NotNull
    @Override
    public String getName() {
        return "cobol File";
    }

    @NotNull
    @Override
    public String getDescription() {
        return "File with cobol code";
    }

    @NotNull
    @Override
    public String getDefaultExtension() {
        return "cob;cbl;cobol";
    }

    @Override
    public Icon getIcon() {
        return CobolIcons.FILE;
    }

}