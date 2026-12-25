package plugin.xiguananshan.mCDungeon.api.boss;

import java.util.List;

public interface BossSkillRegister {
    void registerSkill(String name);
    void unregisterSkill(String name);
    List<String> getAllSkills();
}
