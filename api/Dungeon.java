package plugin.xiguananshan.mCDungeon.api;

public enum Dungeon {
    BRICK(1),
    SAND(2),
    WATER(3);
    private final int id;
    Dungeon(int id){
        this.id = id;
    }
    public int getId(){
        return this.id;
    }
}
