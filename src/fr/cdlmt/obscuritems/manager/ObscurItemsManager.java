package fr.cdlmt.obscuritems.manager;

import java.util.HashMap;
import java.util.UUID;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import com.google.common.collect.Maps;
import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;

public class ObscurItemsManager {
	
	private HashMap<UUID, BlockFace> lastBlockDirection;
	
	public ObscurItemsManager() {
		lastBlockDirection = Maps.newHashMap();
	}

	@SuppressWarnings("deprecation")
	public void breakBlock(ItemStack itemStack, Block block, Player player) {
		if(block.getType() == Material.BEDROCK || 
				block.getType() == Material.BARRIER || 
				block.getType() == Material.MOB_SPAWNER || 
				block.getType() == Material.ICE || 
				block.getType() == Material.PACKED_ICE || 
				block.getType() == Material.ENDER_CHEST ||
				block.getType() == Material.LAVA ||
				block.getType() == Material.STATIONARY_LAVA ||
				block.getType() == Material.WATER ||
				block.getType() == Material.STATIONARY_WATER) return;
		
		Faction factionAt = Board.getInstance().getFactionAt(new FLocation(block));
		
		if(factionAt != null && 
				factionAt != Factions.getInstance().getNone() && 
				factionAt != Factions.getInstance().getWilderness() && 
				factionAt != FPlayers.getInstance().getByPlayer(player).getFaction()) return;
		
		block.breakNaturally(itemStack);
	}
	
	public HashMap<UUID, BlockFace> getLastBlockDirection() {
		return lastBlockDirection;
	}
}
