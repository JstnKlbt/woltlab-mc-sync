package de.jstnklbt.wscsync.api.misc;

import de.jstnklbt.wscsync.api.managers.YamlManager;
import de.jstnklbt.wscsync.api.util.DataFileType;

import java.io.File;
import java.io.IOException;

public class DataFile {
    private DataFileType dataFileType;
    private String fileName;
    private File dataFolder;
    private File file;

    public DataFile(DataFileType dataFileType, String fileName, File dataFolder) {
        this.dataFileType = dataFileType;
        this.fileName = fileName;
        this.dataFolder = dataFolder;

        this.file = new File(dataFolder, fileName);

        if (!this.file.exists()) {
            try {
                this.file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Object generate() {
        if (this.dataFileType.equals(DataFileType.YAMLFILE)) {
            return new YamlManager(this.file);
        }
        return null;
    }

    public YamlManager getYamlManager() {
        return new YamlManager(this.file);
    }

    public DataFileType getDataFileType() {
        return this.dataFileType;
    }

    public String getFileName() {
        return this.fileName;
    }

    public File getDataFolder() {
        return this.dataFolder;
    }

    public File getFile() {
        return this.file;
    }
}
