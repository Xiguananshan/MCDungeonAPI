package plugin.xiguananshan.mCDungeon.api.boss;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

import java.util.HashSet;

public interface BossContext {
    LivingEntity getBossEntity();
    BoundingBox getBossRoomBoundingBox();
    HashSet<Player> getLifePlayers();
    HashSet<Player> getAllGamePlayers();
}
