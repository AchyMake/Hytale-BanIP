package org.achymake.banip.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import org.achymake.banip.BanIP;
import org.achymake.banip.handlers.FileHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.*;

public class BanIPListCommand extends CommandBase {
    private BanIP getInstance() {
        return BanIP.getInstance();
    }
    private FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    public BanIPListCommand() {
        super("list", "ban ip list");
        requirePermission("hytale.command.ban-ip");
    }
    @Override
    protected void executeSync(@NonNullDecl CommandContext commandContext) {
        var ipBanned = getFileHandler().getBannedIP();
        if (ipBanned != null) {
            if (!ipBanned.isEmpty()) {
                commandContext.sendMessage(Message.raw("IP Banned").color(Color.ORANGE));
                for (var listed : ipBanned) {
                    commandContext.sendMessage(Message.raw(listed));
                }
            } else commandContext.sendMessage(Message.raw("Seems like ip banned is empty").color(Color.ORANGE));
        } else commandContext.sendMessage(Message.raw("Seems like the file doesn't exist").color(Color.RED));
    }
}