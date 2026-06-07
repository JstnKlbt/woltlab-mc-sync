package de.jstnklbt.wscsync.commands;

import de.jstnklbt.wscsync.Main;
import de.jstnklbt.wscsync.misc.DatabaseConnection;
import de.jstnklbt.wscsync.misc.RandomString;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.security.SecureRandom;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SyncExecutor implements CommandExecutor {
    private final Main plugin;
    private String syncCode;

    public SyncExecutor(Main plugin) {
        this.plugin = plugin;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] args) {
        if (commandSender instanceof Player) {
            Player p = (Player) commandSender;

            if (hasExecuted(p)) {
                ResultSet resultSet = (new DatabaseConnection())
                        .sendQuery("SELECT * FROM ForumSync WHERE uuid = '" + p.getUniqueId() + "'");
                try {
                    if (resultSet.next()) {
                        this.syncCode = resultSet.getString("syncCode");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }

                p.sendMessage(this.plugin.getPrefix() + "§7Dein Verifizierungscode lautet: §e" + this.syncCode);
            } else {
                String easy = "0123456789ACEFGHJKLMNPQRUVWXYabcdefhijkprstuvwx";
                RandomString tickets = new RandomString(6, new SecureRandom(), easy);

                this.syncCode = tickets.nextString();

                (new DatabaseConnection()).sendUpdate("INSERT INTO ForumSync(playername, uuid, syncCode) VALUES ('"
                        + p.getName() + "', '" + p.getUniqueId().toString() + "', '" + this.syncCode + "')");

                p.sendMessage(this.plugin.getPrefix() + "§7Dein Verifizierungscode lautet: §e" + this.syncCode);
            }
        } else {
            commandSender.sendMessage(this.plugin.getPrefix() + "§7Du musst ein Spieler sein.");
        }
        return false;
    }

    private boolean hasExecuted(Player p) {
        ResultSet resultSet = (new DatabaseConnection())
                .sendQuery("SELECT * FROM ForumSync WHERE uuid = '" + p.getUniqueId() + "'");
        try {
            if (resultSet.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
