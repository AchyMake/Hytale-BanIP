package org.achymake.banip.handlers;

import com.google.gson.Gson;
import org.achymake.banip.files.BanIPFile;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    public File getFile(String path) {
        return new File(path);
    }
    public FileReader getFileReader(String path) throws FileNotFoundException {
        return new FileReader(path);
    }
    public FileWriter getFileWriter(String path) throws IOException {
        return new FileWriter(path);
    }
    public Gson getGson() {
        return new Gson();
    }
    public void create() {
        if (getFile("ip-banned.json").exists())return;
        try (var writer = getFileWriter("ip-banned.json")) {
            getGson().toJson(new BanIPFile(new ArrayList<>()), writer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public ArrayList<String> getBannedIP() {
        try (var reader = getFileReader("ip-banned.json")) {
            var json = getGson().fromJson(reader, BanIPFile.class);
            return json.BannedIP();
        } catch (IOException e) {
            return null;
        }
    }
    public boolean addIPBanned(String ipValue) {
        var ipBanned = getBannedIP();
        if (ipBanned != null) {
            ipBanned.add(ipValue);
            try (var writer = getFileWriter("ip-banned.json")) {
                getGson().toJson(new BanIPFile(ipBanned), writer);
                return true;
            } catch (IOException e) {
                return false;
            }
        } else return false;
    }
    public boolean removeIPBanned(String ipValue) {
        var ipBanned = getBannedIP();
        if (ipBanned != null) {
            ipBanned.remove(ipValue);
            try (var writer = getFileWriter("ip-banned.json")) {
                getGson().toJson(new BanIPFile(ipBanned), writer);
                return true;
            } catch (IOException e) {
                return false;
            }
        } else return false;
    }
}