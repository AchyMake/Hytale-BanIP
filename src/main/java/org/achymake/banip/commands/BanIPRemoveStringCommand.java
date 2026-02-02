package org.achymake.banip.commands;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import org.achymake.banip.BanIP;
import org.achymake.banip.handlers.FileHandler;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.awt.*;

public class BanIPRemoveStringCommand extends CommandBase {
    private BanIP getInstance() {
        return BanIP.getInstance();
    }
    private FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    private final RequiredArg<String> ipValue;
    public BanIPRemoveStringCommand() {
        super("remove", "ban ip remove");
        ipValue = withRequiredArg("ipString", "server.commands.argtype.string.desc", ArgTypes.STRING);
        requirePermission("hytale.command.ban-ip");
    }
    @Override
    protected void executeSync(@NonNullDecl CommandContext commandContext) {
        var ipString = this.ipValue.get(commandContext);
        var ipBanned = getFileHandler().getBannedIP();
        if (ipBanned != null) {
            if (getFileHandler().removeIPBanned(ipString)) {
                commandContext.sendMessage(Message.join(
                        Message.raw("You removed ").color(Color.ORANGE),
                        Message.raw(ipString + " "),
                        Message.raw("from ip-ban").color(Color.ORANGE)
                ));
            } else commandContext.sendMessage(Message.raw("Seems like an there was an error while saving the file").color(Color.RED));
        } else commandContext.sendMessage(Message.raw("Seems like the file doesn't exist").color(Color.RED));
    }
}