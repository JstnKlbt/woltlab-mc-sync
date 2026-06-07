package de.jstnklbt.wscsync.api.misc;

import de.jstnklbt.wscsync.api.managers.YamlManager;
import de.jstnklbt.wscsync.api.util.DataFileType;
import de.jstnklbt.wscsync.api.util.LanguageType;

import java.io.File;

public class LanguageParser {
    private LanguageType languageType;
    private YamlManager yamlManager;

    public LanguageParser(LanguageType languageType, File dataFolder) {
        this.languageType = languageType;
        DataFile dataFile = new DataFile(DataFileType.YAMLFILE, "language-" + languageType.getLanguage() + ".yml",
                dataFolder);
        this.yamlManager = new YamlManager((File) dataFile.generate());
    }

    public void add(String key, String value) {
        this.yamlManager.setSystemCodeParser(key, value);
    }

    public void remove(String key) {
        this.yamlManager.set(key, "");
    }

    public YamlManager getYamlManager() {
        return this.yamlManager;
    }

    public LanguageType getLanguageType() {
        return this.languageType;
    }
}
