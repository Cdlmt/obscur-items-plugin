package fr.cdlmt.obscuritems.listeners;

import org.bukkit.CropState;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.Crops;

import com.massivecraft.factions.Board;
import com.massivecraft.factions.FLocation;
import com.massivecraft.factions.FPlayers;
import com.massivecraft.factions.Faction;
import com.massivecraft.factions.Factions;

import fr.cdlmt.obscuritems.ObscurItems;
import fr.cdlmt.obscuritems.manager.ObscurItemsManager;
import net.minecraft.server.v1_8_R3.BlockContainer;
import net.minecraft.server.v1_8_R3.BlockDoor;
import net.minecraft.server.v1_8_R3.BlockTrapdoor;

public class ObscurItemsListeners implements Listener {
	
	private ObscurItemsManager obscurItemsManager;
	
	public ObscurItemsListeners() {
		obscurItemsManager = ObscurItems.getInstance().getObscurItemsManager();
	}
	
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onBlockBreak(BlockBreakEvent event) {
		Player player = event.getPlayer();
		ItemStack itemStack = player.getItemInHand();
		
		if(itemStack != null) {
			Block block = event.getBlock();
			
			if(itemStack.getType() == Material.HAMMER) {
				
				if(!obscurItemsManager.getLastBlockDirection().containsKey(player.getUniqueId())) return;
			
				if (obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.DOWN || obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.UP) {
		           
					obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH_EAST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.EAST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH_EAST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH_WEST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.WEST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH_WEST), player);
		        
				} else if (obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.EAST || obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.WEST) {
		            
		        	obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.DOWN), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH).getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.NORTH).getRelative(BlockFace.DOWN), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH).getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.SOUTH).getRelative(BlockFace.DOWN), player);
		        
		        } else if (obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.NORTH || obscurItemsManager.getLastBlockDirection().get(player.getUniqueId()) == BlockFace.SOUTH) {
		            
		        	obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.DOWN), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.EAST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.WEST), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.EAST).getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.EAST).getRelative(BlockFace.DOWN), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.WEST).getRelative(BlockFace.UP), player);
		            obscurItemsManager.breakBlock(itemStack, block.getRelative(BlockFace.WEST).getRelative(BlockFace.DOWN), player);
		        
		        }
				
			} else if(itemStack.getType() == Material.HARVESTOR_HOE) {
				
				if(block.getType() == Material.CROPS || block.getType() == Material.CARROT || block.getType() == Material.POTATO) {
					
					BlockState state = block.getState();
					Crops cropData = (Crops) state.getData();
					CropState cropState = cropData.getState();
					if(cropState == CropState.RIPE) {
						
						event.setCancelled(true);
						block.getDrops().forEach(drop -> player.getInventory().addItem(drop));
						block.setData((byte) 0);
						
					}
					
					itemStack.setDurability((short) (itemStack.getDurability() + 1));
					
				} else if(event.getBlock().getType() == Material.NETHER_WARTS) {
					
					int data = block.getData();
					if(data == 3) {
						
						event.setCancelled(true);
						player.getInventory().addItem(new ItemStack(Material.NETHER_WARTS, itemStack.getEnchantmentLevel(Enchantment.LOOT_BONUS_BLOCKS) + 3));
						block.setData((byte) 0);
						
					}
					
					itemStack.setDurability((short) (itemStack.getDurability() + 1));
				}
				
			} else if(itemStack.getType() == Material.CLAIM_PICKAXE) {
				
				Faction factionAt = Board.getInstance().getFactionAt(new FLocation(block));
				
				if(factionAt == null || 
						factionAt == Factions.getInstance().getNone() || 
						factionAt == Factions.getInstance().getWilderness() || 
						factionAt == Factions.getInstance().getWarZone() || 
						factionAt == Factions.getInstance().getSafeZone() || 
						factionAt == FPlayers.getInstance().getByPlayer(player).getFaction() ||
						block instanceof BlockContainer ||
						block instanceof BlockDoor ||
						block instanceof BlockTrapdoor) {
					
					event.setCancelled(true);
					return;
					
				}
				
				block.breakNaturally();
				player.setItemInHand(null);
				
			}

		}
	}
	
	@EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerInteract(PlayerInteractEvent e) {
        if (e.getAction() == Action.LEFT_CLICK_BLOCK) obscurItemsManager.getLastBlockDirection().put(e.getPlayer().getUniqueId(), e.getBlockFace());
    }
}
