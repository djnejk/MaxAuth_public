package eu.djdevs.maxauth.examples.v4guard.bungee;

import com.djdevs.maxauth.api.AuthenticationSource;
import com.djdevs.maxauth.api.event.bungee.*;
import io.v4guard.shield.api.ShieldAPI;
import io.v4guard.shield.api.auth.Authentication;
import io.v4guard.shield.api.auth.AuthType;
import io.v4guard.shield.api.hook.AuthenticationHook;

/** Standalone hook example, not bundled into MaxAuth. See the accompanying README for registration. */
public final class MaxAuthShieldHook extends AuthenticationHook implements net.md_5.bungee.api.plugin.Listener {
    private final ShieldAPI shield;
    public MaxAuthShieldHook(ShieldAPI shield) { super("MaxAuth"); this.shield = java.util.Objects.requireNonNull(shield); }

    @net.md_5.bungee.event.EventHandler
    public void onLogin(MaxAuthLoginEvent event) {
        report(event.getPlayer(), event.getAuthenticationSource() == AuthenticationSource.MOJANG_SESSION ? AuthType.MOJANG : AuthType.LOGIN);
    }

    @net.md_5.bungee.event.EventHandler
    public void onRegister(MaxAuthRegisterEvent event) { report(event.getPlayer(), AuthType.REGISTER); }

    @net.md_5.bungee.event.EventHandler
    public void onFailedLogin(MaxAuthFailedLoginEvent event) { report(event.getPlayer(), AuthType.WRONG); }

    private void report(net.md_5.bungee.api.connection.ProxiedPlayer player, AuthType result) {
        if (player == null) return;
        shield.sendAuthenticationData(new Authentication(player.getName(), player.getUniqueId(), result,
                player.hasPermission("v4guard.accshield")));
    }
}
