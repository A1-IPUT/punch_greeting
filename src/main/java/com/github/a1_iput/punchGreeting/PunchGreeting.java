package com.github.a1_iput.punchGreeting;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class PunchGreeting extends JavaPlugin {

    @Override
    public void onEnable() {
        // コンソールに色付きメッセージを表示
        getServer().sendMessage(Component.text("プラグインを起動します").color(NamedTextColor.GREEN));

        // イベントリスナーに登録
        getServer().getPluginManager().registerEvents(new Process(), this);
    }

    @Override
    public void onDisable() {
        getServer().sendMessage(Component.text("プラグインを終了します..."));
    }
}
