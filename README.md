# MCDungeonAPI

MCDungeon 的 Mod API，用于开发和加载 MCDungeon Paper 插件的 Mod。

## Maven 引入

### JitPack（推荐）

JitPack 会根据本仓库的 `1.0.0` 标签构建 API。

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
    <version>1.0.0</version>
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

## 编写 Mod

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
        toolClass.registerBukkitEventListener(new JoinListener());
    }

    @Override
    public void onUnload() {
    }

    public static final class JoinListener implements Listener {

        @EventHandler
        public void onJoin(PlayerJoinEvent event) {
            Player player = event.getPlayer();
            player.sendMessage("我的 Mod 已加载");
        }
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
