package plugin.xiguananshan.mCDungeon.api;

import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import plugin.xiguananshan.mCDungeon.api.boss.Boss;

import java.util.HashSet;

public interface IToolClass {
    void registerItemPool(ItemStack item,float property);
    void registerShopPool(ItemStack stack,int iron,int goal);
    void registerBukkitEventListener(Listener listener);
    void registerBoss(Boss boss);
    void damageEntity(ElementType type, int count, LivingEntity entity);
    void damageEntity(ElementType type, int count, LivingEntity entity, @NotNull Player source);
    void bossDamage(int count,LivingEntity boss,LivingEntity target);
    void addEntityElementStrongShield(LivingEntity entity,ElementType type,float count);
    void addEntityElementWeakShield(LivingEntity entity,ElementType type,float count);
    void tagMCDungeonEntity(LivingEntity entity,int health);
    void setElementEntity(LivingEntity entity,ElementType type);
    void setEntityElementImmune(LivingEntity entity,HashSet<ElementType> elementImmune);
    int getEntityHealth(LivingEntity entity);
    float getEntityShield(LivingEntity entity);
    ElementType getEntityStrongShieldElement(LivingEntity entity);
    ElementType getEntityWeakShieldElement(LivingEntity entity);
    boolean isBossTarget(LivingEntity livingEntity);
    boolean isMCDungeonEntity(Entity entity);
}
