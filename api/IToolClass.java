package plugin.xiguananshan.mCDungeon.api;

import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

public interface IToolClass {
    void registerItemPool(ItemStack item,float property);
    void registerShopPool(ItemStack stack,int iron,int goal);
    void registerBukkitEventListener(Listener listener);
}
