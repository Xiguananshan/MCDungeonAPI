package plugin.xiguananshan.mCDungeon.api.boss;

import org.bukkit.entity.LivingEntity;
import plugin.xiguananshan.mCDungeon.api.Dungeon;

import java.util.HashSet;

public class BossMeta {
    public int health;
    public int minSkillTicks;
    public int maxSkillTicks;
    public LivingEntity boss;
    public HashSet<Dungeon> spawns;
    BossMeta(int health,int minSkillTicks,int maxSkillTicks,HashSet<Dungeon> dungeons){
        this.health = health;
        this.minSkillTicks = minSkillTicks;
        this.maxSkillTicks = maxSkillTicks;
        this.spawns = dungeons;
    }
    public static Builder builder(LivingEntity entity){
        return new Builder(entity);
    }
    public static class Builder{
        int health;
        int minSkillType;
        int maxSkillType;
        LivingEntity boss;
        HashSet<Dungeon> spawns;
        Builder(LivingEntity boss){
            this.boss = boss;
            this.minSkillType = 100;
            this.maxSkillType = 200;
            this.health = 10000;
            this.spawns = new HashSet<>();
        }
        public Builder health(int health){
            this.health = health;
            return this;
        }

        public Builder minSkillTicks(int v){
            this.minSkillType = Math.min(v,maxSkillType-1);
            return this;
        }

        public Builder maxSkillTicks(int v){
            this.maxSkillType = Math.max(v,minSkillType+1);
            return this;
        }

        public Builder canSpawn(Dungeon dungeon){
            this.spawns.add(dungeon);
            return this;
        }
        public BossMeta build(){
            return new BossMeta(this.health,this.minSkillType,this.maxSkillType,this.spawns);
        }

    }
}
