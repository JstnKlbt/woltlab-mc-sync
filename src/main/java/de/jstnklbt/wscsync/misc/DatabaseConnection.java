package de.jstnklbt.wscsync.misc;

import de.jstnklbt.wscsync.Main;
import de.jstnklbt.wscsync.api.managers.YamlManager;
import de.jstnklbt.wscsync.api.misc.DataFile;
import de.jstnklbt.wscsync.api.misc.MySQL;
import de.jstnklbt.wscsync.api.util.DataFileType;

import java.sql.ResultSet;

public class DatabaseConnection {
    private MySQL mySQL;

    public DatabaseConnection() {
        DataFile dataFile = new DataFile(DataFileType.YAMLFILE, "mysql.yml", Main.getInstance().getMainFolder());
        YamlManager yamlManager = dataFile.getYamlManager();

        String HOSTNAME = yamlManager.getString("MySQL.Hostname");
        int PORT = yamlManager.getInteger("MySQL.Port").intValue();
        String DATABASENAME = yamlManager.getString("MySQL.Database");
        String USERNAME = yamlManager.getString("MySQL.Username");
        String PASSWORD = yamlManager.getString("MySQL.Password");

        this.mySQL = new MySQL(HOSTNAME, PORT, DATABASENAME, USERNAME, PASSWORD);
        this.mySQL.connect();

        sendUpdate("CREATE TABLE IF NOT EXISTS ForumSync (userID INT(10) NOT NULL AUTO_INCREMENT PRIMARY KEY, playername VARCHAR(255) NOT NULL, uuid VARCHAR(255) NOT NULL, syncCode VARCHAR(255) NOT NULL);");
    }

    public ResultSet sendQuery(String query) {
        return this.mySQL.query(query);
    }

    public void sendUpdate(String query) {
        this.mySQL.update(query);
    }
}
