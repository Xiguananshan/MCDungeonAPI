# MCDungeonAPI

MCDungeon 的 Mod API，用于开发和加载 MCDungeon Paper 插件的 Mod。

## Maven 引入

### JitPack（推荐）

JitPack 会根据本仓库的 `1.1.0` 标签构建 API。

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.Xiguananshan</groupId>
    <artifactId>MCDungeonAPI</artifactId>
    <version>1.1.0</version>
    <scope>provided</scope>
</dependency>
```

首次引用某个版本时，JitPack 需要先构建，第一次解析可能会等待一段时间。

### Paper API

Mod 的编译还需要 Paper API。Maven 的 `provided` 依赖不会自动传递，因此需要在自己的 Mod 项目中单独声明：

```xml
<repositories>
    <repository>
        <id>papermc</id>
        <url>https://repo.papermc.io/repository/maven-public/</url>
    </repository>
</repositories>

<dependency>
    <groupId>io.papermc.paper</groupId>
    <artifactId>paper-api</artifactId>
    <version>26.2.build.133-stable</version>
    <scope>provided</scope>
</dependency>
```

本项目使用 Java 25。

`MCDungeonAPI` 和 `paper-api` 都使用 `provided`，因为运行时它们由 MCDungeon 插件和 Paper 服务端提供，不应被 Mod 再次打包进 JAR。

## 编写你的第一个Mod

实现 `plugin.xiguananshan.mCDungeon.api.Mod`：

```java
package com.example.mymod;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import plugin.xiguananshan.mCDungeon.api.IToolClass;
import plugin.xiguananshan.mCDungeon.api.Mod;

public final class MyMod implements Mod {

    @Override
    public String getName() {
        return "my-mod";
    }

    @Override
    public void onLoad(IToolClass toolClass) {
        System.out.println("My first mod loaded.");
    }

    @Override
    public void onUnload() {
         System.out.println("My first mod unloaded.");
    }
}
```

### 注册 Mod

MCDungeon 使用 Java `ServiceLoader` 查找 Mod。因此在 Mod 资源目录中添加：

```text
src/main/resources/META-INF/services/plugin.xiguananshan.mCDungeon.api.Mod
```

文件内容是实现类的完整类名，例如：

```text
com.example.mymod.MyMod
```

打包后的 Mod JAR 放到：

```text
plugins/MCDungeon/mods/
```

## Mod 发布注意

- `MCDungeonAPI` 应使用 `provided`，不要 shade 进 Mod。
- Mod 的 `getName()` 必须唯一，否则加载时会被判定为名称冲突。
- 一个 JAR 中可以包含多个 Mod 实现类，但推荐一个 Mod 一个实现类。
- 重新加载/卸载 Mod 时，MCDungeon 会调用 `onUnload()` 并关闭 Mod 的类加载器。
## Mod编写基础教程


## 编写你的第一个MCD物品

如果你想要向MCD中添加你的第一个物品，你可以调用IToolClass接口中的registerItemPool方法和registerShopPool方法

```java
package org.example;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import plugin.xiguananshan.mCDungeon.api.IToolClass;
import plugin.xiguananshan.mCDungeon.api.Mod;


public class Main implements Mod {

    @Override
    public String getName() {
        return "test";
    }

    @Override
    public void onLoad(IToolClass iToolClass) {
        ItemStack stack = new ItemStack(Material.PAPER);
        ItemMeta meta = stack.getItemMeta();
        assert meta != null;
        meta.displayName(Component.text("test item for mod"));
        stack.setItemMeta(meta);
        //向MCD的物品池中注册一个物品，刷新概率为95%
        iToolClass.registerItemPool(stack,0.95f);
        //向MCD的商店池中注册一个物品，价格为10铁锭1金锭
        iToolClass.registerShopPool(stack,10,1);
        System.out.println("Mod Load");

    }
    @Override
    public void onUnload() {
        System.out.println("Mod unLoad");
    }
}

```
注册之后，你就可以在MCD刷新的箱子中找到你的物品
## 编写你的第一个MCDBoss

如果你想要向MCD中添加Boss，你先要新建一个类，并让这个类继承于MCDAPI提供的Boss抽象类

```java
package org.example.boss;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Zombie;
import org.example.Main;
import plugin.xiguananshan.mCDungeon.api.Dungeon;
import plugin.xiguananshan.mCDungeon.api.boss.Boss;
import plugin.xiguananshan.mCDungeon.api.boss.BossContext;
import plugin.xiguananshan.mCDungeon.api.boss.BossMeta;
import plugin.xiguananshan.mCDungeon.api.boss.BossSkillRegister;


public class TestBoss extends Boss {

    @Override
    public String getName() {
        return "My First Boss";
    }

    @Override
    public BossMeta getMeta() {
        //生成一只僵尸作为boss
        Zombie zombie = center.getWorld().spawn(center, Zombie.class);
        return BossMeta.builder(zombie) // 将僵尸传入Builder进行BossMeta的构建
                .health(12000) // 将boss的血量设置为12000血
                .minSkillTicks(200) // 将boss的最小技能释放间隔设置为200ticks
                .maxSkillTicks(400) // 将boss的最大技能释放间隔设置为400ticks
                .canSpawn(Dungeon.BRICK) // 可以在Brick地图中生成
                .canSpawn(Dungeon.SAND) // 可以在Sand地图中生成
                .build();  //构造BossMeta并返回
    }
    //boss注册技能时被调用
    @Override
    public void onSkillRegister(BossContext context, BossSkillRegister register) {
        register.registerSkill("Spawn"); //向Boss注册Spawn技能
        super.onSkillRegister(context, register);
    }
    //boss技能被触发的时候每刻调用
    @Override
    public void onSkillTicks(BossContext context, int ticks, String skill) {
        if(skill.equals("Spawn")){
            // 判断触发的是Spawn
            //通过Boss上下文来获取Boss的Entity的对象
            LivingEntity entity = context.getBossEntity();
            //每秒生成一直僵尸，并且将僵尸标记为MCD怪物，血量设置为400
            if(ticks%20==0){
                Zombie zombie = entity.getWorld().spawn(entity.getLocation(), Zombie.class);
                Main.iToolClass.tagMCDungeonEntity(zombie,400);
            }
            if(ticks>=60){
                is_in_skill = false; //当持续ticks>=60s的时候退出，技能结束后务必调用
            }
        }

        super.onSkillTicks(context, ticks, skill);
    }
}
```
写完后在主类注册这个Boss
```java
iToolClass.registerBoss(new TestBoss());
```
之后你就可以在MCD中看到这个boss了
