package org.achymake.banip;

import com.hypixel.hytale.server.core.event.events.player.PlayerSetupConnectEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.achymake.banip.commands.BanIPCommand;
import org.achymake.banip.handlers.FileHandler;
import org.achymake.banip.listeners.PlayerSetupConnect;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class BanIP extends JavaPlugin {
    private static BanIP instance;
    private FileHandler fileHandler;
    public BanIP(@NonNullDecl JavaPluginInit init) {
        super(init);
    }
    @Override
    protected void setup() {
        super.setup();
        instance = this;
        fileHandler = new FileHandler();
        getFileHandler().create();
        getCommandRegistry().registerCommand(new BanIPCommand());
        getEventRegistry().registerGlobal(PlayerSetupConnectEvent.class, PlayerSetupConnect::onPlayerSetupConnect);
    }
    public FileHandler getFileHandler() {
        return fileHandler;
    }
    public static BanIP getInstance() {
        return instance;
    }
}
