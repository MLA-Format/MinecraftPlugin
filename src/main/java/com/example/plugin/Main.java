package com.example.plugin;

// Library imports.
import org.bukkit.plugin.java.JavaPlugin;
import com.example.plugin.modules.Listeners;

public final class Main extends JavaPlugin {
  @Override
  public void onEnable() {
    getServer().getPluginManager().registerEvents(new Listeners(this), this);
    getLogger().info("Plugin is running!");
  }
}
