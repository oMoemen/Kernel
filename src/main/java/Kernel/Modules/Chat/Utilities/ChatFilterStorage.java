package Kernel.Modules.Chat.Utilities;

import Kernel.Core.Utilities.Messages;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ChatFilterStorage {

    private final File file;
    private final FileConfiguration config;
    private final List<String> chatFilterWords;

    public ChatFilterStorage(File pluginStorageFile) {

        if (!pluginStorageFile.exists()) {
            pluginStorageFile.mkdirs();
        }

        this.file = new File(pluginStorageFile, "filter-words.yml");

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        this.config = YamlConfiguration.loadConfiguration(file);

        this.chatFilterWords = new ArrayList<>();
        loadWords();
    }

    /// Load Filter Words & Save Filter Words

    private void loadWords() {
        List<String> loadedWords = config.getStringList("filter-words");
        chatFilterWords.clear();
        chatFilterWords.addAll(loadedWords);
    }

    private void saveWords() {
        config.set("filter-words", chatFilterWords);
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /// List Words & Add Words & Remove Words & Check Words

    public List<String> listChatFilterWords() {
        return new ArrayList<>(chatFilterWords);
    }

    public boolean isFiltered(String message) {
        return (chatFilterWords.contains(message));
    }

    public boolean removeChatFilterWord(String word, Player player) {
        if (!chatFilterWords.contains(word.toLowerCase())) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "The word you have specified does not exist.");
            return false;
        } else {
            chatFilterWords.remove(word.toLowerCase());
            player.sendMessage(Messages.prefix + ChatColor.GREEN + "The word " + ChatColor.WHITE + word + ChatColor.GREEN + " has been removed from the chat filter!");
            saveWords();
            return true;
        }
    }

    public boolean addChatFilterWord(String word, Player player) {
        if (chatFilterWords.contains(word.toLowerCase())) {
            player.sendMessage(Messages.prefix + ChatColor.RED + "The word you have specified already exists " + ChatColor.LIGHT_PURPLE + "/Chatfilter list " + ChatColor.RED + "to view it.");
            return false;
        } else {
            chatFilterWords.add(word.toLowerCase());
            player.sendMessage(Messages.prefix + ChatColor.GREEN + "The word " + ChatColor.WHITE + word + ChatColor.GREEN + " has been added to the chat filter!");
            saveWords();
            return true;
        }
    }
}
