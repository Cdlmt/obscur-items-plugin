package fr.cdlmt.obscuritems;

import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import fr.cdlmt.obscuritems.listeners.ObscurItemsListeners;
import fr.cdlmt.obscuritems.manager.ObscurItemsManager;

public class ObscurItems extends JavaPlugin {

	private ObscurItemsManager obscurItemsManager;
	private static ObscurItems instance;
	
	public void onEnable() {
		instance = this;
		
		registerManagers();
		registerListeners();
	}
	
	private void registerManagers() {
		obscurItemsManager = new ObscurItemsManager();
	}

	private void registerListeners() {
		PluginManager plManager = Bukkit.getPluginManager();
		
		plManager.registerEvents(new ObscurItemsListeners(), this);
	}

	public static ObscurItems getInstance() {
		return instance;
	}

	public ObscurItemsManager getObscurItemsManager() {
		return obscurItemsManager;
	}
}
