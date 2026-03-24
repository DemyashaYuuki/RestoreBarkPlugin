package pro.edenworld.restorebark.listener;

import org.bukkit.Effect;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Orientable;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

public final class RestoreBarkListener implements Listener {

    private final Map<Material, Material> restoreMap;

    public RestoreBarkListener(@NotNull Map<Material, Material> restoreMap) {
        this.restoreMap = restoreMap;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        final ItemStack item = event.getItem();
        if (item == null || item.getType() != Material.BONE_MEAL) {
            return;
        }

        final Player player = event.getPlayer();
        if (!player.hasPermission("restorebark.use")) {
            return;
        }

        final Block clickedBlock = event.getClickedBlock();
        if (clickedBlock == null) {
            return;
        }

        final Material restoredMaterial = restoreMap.get(clickedBlock.getType());
        if (restoredMaterial == null) {
            return;
        }

        BlockData oldData = clickedBlock.getBlockData();
        BlockData newData = restoredMaterial.createBlockData();

        if (oldData instanceof Orientable oldOrientable && newData instanceof Orientable newOrientable) {
            newOrientable.setAxis(oldOrientable.getAxis());
        }

        clickedBlock.setBlockData(newData, true);
        playRestoreEffects(clickedBlock);

        if (player.getGameMode() != GameMode.CREATIVE) {
            item.setAmount(item.getAmount() - 1);
            if (item.getAmount() <= 0) {
                if (event.getHand() == EquipmentSlot.HAND) {
                    player.getInventory().setItemInMainHand(null);
                } else if (event.getHand() == EquipmentSlot.OFF_HAND) {
                    player.getInventory().setItemInOffHand(null);
                }
            }
        }

        event.setUseInteractedBlock(Event.Result.DENY);
        event.setUseItemInHand(Event.Result.DENY);
        event.setCancelled(true);
    }

    private void playRestoreEffects(@NotNull Block block) {
        block.getWorld().playEffect(block.getLocation(), Effect.BONE_MEAL_USE, 15);
        block.getWorld().playSound(
                block.getLocation(),
                Sound.ITEM_BONE_MEAL_USE,
                1.0f,
                0.9f
        );
    }
}
