package plugin.xiguananshan.mCDungeon.api;

public interface Mod {
    String getName();
    void onLoad(IToolClass toolClass);
    void onUnload();
}
