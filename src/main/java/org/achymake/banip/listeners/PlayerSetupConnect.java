package org.achymake.banip.listeners;

import com.hypixel.hytale.server.core.event.events.player.PlayerSetupConnectEvent;
import com.hypixel.hytale.server.core.io.netty.NettyUtil;
import org.achymake.banip.BanIP;
import org.achymake.banip.handlers.FileHandler;

import java.net.InetSocketAddress;

public class PlayerSetupConnect {
    private static BanIP getInstance() {
        return BanIP.getInstance();
    }
    private static FileHandler getFileHandler() {
        return getInstance().getFileHandler();
    }
    public static void onPlayerSetupConnect(PlayerSetupConnectEvent event) {
        var packetHandler = event.getPacketHandler();
        var socketAddress = (InetSocketAddress) NettyUtil.getRemoteSocketAddress(packetHandler.getChannel());
        if (socketAddress != null) {
            var ip = socketAddress.getAddress().getHostAddress();
            if (!getFileHandler().getBannedIP().contains(ip))return;
            event.setCancelled(true);
            event.setReason("You are ip banned :c");
            packetHandler.disconnect("You are ip banned :c");
        } else packetHandler.disconnect("Seems like you are a bot...");
    }
}