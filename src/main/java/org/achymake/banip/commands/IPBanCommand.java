package org.achymake.banip.commands;

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;

public class IPBanCommand extends AbstractCommandCollection {
    public IPBanCommand() {
        super("ip-ban", "ip-ban command");
        requirePermission("hytale.command.ip-ban");
        addSubCommand(new IPBanAddStringCommand());
        addSubCommand(new IPBanListCommand());
        addSubCommand(new IPBanRemoveStringCommand());
    }
}