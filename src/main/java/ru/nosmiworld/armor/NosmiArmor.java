package ru.nosmiworld.armor;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.concurrent.ThreadLocalRandom;

public class NosmiArmor extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onArmorDamage(PlayerItemDamageEvent e) {
        ItemStack item = e.getItem();
        String type = item.getType().name();

        if (type.endsWith("_HELMET") || type.endsWith("_CHESTPLATE")
                || type.endsWith("_LEGGINGS") || type.endsWith("_BOOTS")) {

            // Шанс полностью спасти прочность (50% по умолчанию)
            double saveChance = getConfig().getDouble("save-durability-chance", 50.0);
            if (ThreadLocalRandom.current().nextDouble() * 100.0 < saveChance) {
                e.setCancelled(true);
                return;
            }

            // Ограничиваем максимальный урон по броне за 1 удар (как на FT — не больше 1)
            int maxDamage = getConfig().getInt("max-damage-per-hit", 1);
            if (e.getDamage() > maxDamage) {
                e.setDamage(maxDamage);
            }
        }
    }
}
