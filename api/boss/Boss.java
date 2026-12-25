package plugin.xiguananshan.mCDungeon.api.boss;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.Nullable;

public abstract class Boss {
    public boolean is_in_skill = true;
    public Location center;
    public abstract String getName();
    public abstract BossMeta getMeta();
    public void onSpawn(BossContext context){}
    public void onSkillRegister(BossContext context,BossSkillRegister register){}
    public void onBossDamage(BossContext context, @Nullable Entity source){}
    public void onSkillTicks(BossContext context,int ticks,String skill){}
}
