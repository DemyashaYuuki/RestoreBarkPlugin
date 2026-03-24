package pro.edenworld.restorebark;

import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;
import pro.edenworld.restorebark.listener.RestoreBarkListener;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class RestoreBarkPlugin extends JavaPlugin {

    private Map<Material, Material> restoreMap;

    @Override
    public void onEnable() {
        this.restoreMap = createRestoreMap();
        getServer().getPluginManager().registerEvents(new RestoreBarkListener(restoreMap), this);
        getLogger().info("RestoreBark enabled. Supported stripped blocks: " + restoreMap.size());
    }

    public Map<Material, Material> getRestoreMap() {
        return restoreMap;
    }

    private Map<Material, Material> createRestoreMap() {
        EnumMap<Material, Material> map = new EnumMap<>(Material.class);

        // Overworld logs
        map.put(Material.STRIPPED_OAK_LOG, Material.OAK_LOG);
        map.put(Material.STRIPPED_SPRUCE_LOG, Material.SPRUCE_LOG);
        map.put(Material.STRIPPED_BIRCH_LOG, Material.BIRCH_LOG);
        map.put(Material.STRIPPED_JUNGLE_LOG, Material.JUNGLE_LOG);
        map.put(Material.STRIPPED_ACACIA_LOG, Material.ACACIA_LOG);
        map.put(Material.STRIPPED_DARK_OAK_LOG, Material.DARK_OAK_LOG);
        map.put(Material.STRIPPED_MANGROVE_LOG, Material.MANGROVE_LOG);
        map.put(Material.STRIPPED_CHERRY_LOG, Material.CHERRY_LOG);
        map.put(Material.STRIPPED_PALE_OAK_LOG, Material.PALE_OAK_LOG);

        // Woods
        map.put(Material.STRIPPED_OAK_WOOD, Material.OAK_WOOD);
        map.put(Material.STRIPPED_SPRUCE_WOOD, Material.SPRUCE_WOOD);
        map.put(Material.STRIPPED_BIRCH_WOOD, Material.BIRCH_WOOD);
        map.put(Material.STRIPPED_JUNGLE_WOOD, Material.JUNGLE_WOOD);
        map.put(Material.STRIPPED_ACACIA_WOOD, Material.ACACIA_WOOD);
        map.put(Material.STRIPPED_DARK_OAK_WOOD, Material.DARK_OAK_WOOD);
        map.put(Material.STRIPPED_MANGROVE_WOOD, Material.MANGROVE_WOOD);
        map.put(Material.STRIPPED_CHERRY_WOOD, Material.CHERRY_WOOD);
        map.put(Material.STRIPPED_PALE_OAK_WOOD, Material.PALE_OAK_WOOD);

        // Nether stems / hyphae
        map.put(Material.STRIPPED_CRIMSON_STEM, Material.CRIMSON_STEM);
        map.put(Material.STRIPPED_WARPED_STEM, Material.WARPED_STEM);
        map.put(Material.STRIPPED_CRIMSON_HYPHAE, Material.CRIMSON_HYPHAE);
        map.put(Material.STRIPPED_WARPED_HYPHAE, Material.WARPED_HYPHAE);

        // Bamboo block
        map.put(Material.STRIPPED_BAMBOO_BLOCK, Material.BAMBOO_BLOCK);

        return Collections.unmodifiableMap(map);
    }
}
