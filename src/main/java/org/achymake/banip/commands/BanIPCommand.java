package org.achymake.banip.commands;

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;

public class BanIPCommand extends AbstractCommandCollection {
    public BanIPCommand() {
        super("ban-ip", "ban-ip command");
        requirePermission("hytale.command.ban-ip");
        addSubCommand(new BanIPAddStringCommand());
        addSubCommand(new BanIPListCommand());
        addSubCommand(new BanIPRemoveStringCommand());
    }
}