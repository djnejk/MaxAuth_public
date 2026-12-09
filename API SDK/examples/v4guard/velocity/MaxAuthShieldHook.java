package eu.djdevs.maxauth.examples.v4guard.velocity;

import com.djdevs.maxauth.api.AuthenticationSource;
import com.djdevs.maxauth.api.event.velocity.*;
import io.v4guard.shield.api.ShieldAPI;
import io.v4guard.shield.api.auth.Authentication;
import io.v4guard.shield.api.auth.AuthType;
import io.v4guard.shield.api.hook.AuthenticationHook;

/** Standalone hook example, not bundled into MaxAuth. See the accompanying README for registration. */
public final class MaxAuthShieldHook extends AuthenticationHook {
    private final ShieldAPI shield;
    public MaxAuthShieldHook(ShieldAPI shield) { super("MaxAuth"); this.shield = java.util.Objects.requireNonNull(shield); }

    @com.velocitypowered.api.event.Subscribe
    public void onLogin(MaxAuthLoginEvent event) {
        report(event.getPlayer(), event.getAuthenticationSource() == AuthenticationSource.MOJANG_SESSION ? AuthType.MOJANG : AuthType.LOGIN);
    }

    @com.velocitypowered.api.event.Subscribe
    public void onRegister(MaxAuthRegisterEvent event) { report(event.getPlayer(), AuthType.REGISTER); }

    @com.velocitypowered.api.event.Subscribe
    public void onFailedLogin(MaxAuthFailedLoginEvent event) { report(event.getPlayer(), AuthType.WRONG); }

    private void report(com.velocitypowered.api.proxy.Player player, AuthType result) {
        if (player == null) return;
        shield.sendAuthenticationData(new Authentication(player.getUsername(), player.getUniqueId(), result,
                player.hasPermission("v4guard.accshield")));
    }
}
