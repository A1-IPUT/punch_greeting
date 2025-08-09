package com.github.a1_iput.punchGreeting;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Process implements Listener {

    // もしプレイヤーがプレイヤーから殴られた場合、ダメージを0にする。
    @EventHandler
    public void onPunchPlayer(EntityDamageByEntityEvent event) {
        if (event.getEntity() instanceof Player && event.getDamager() instanceof Player) {
            event.setDamage(0);
        }
    }
}
