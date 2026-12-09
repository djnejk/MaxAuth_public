# MaxAuth / Account Shield hook examples

These are source examples for integration developers, not installable plugins or an automatically enabled MaxAuth hook. They use the public Account Shield API from [v4Guard/account-shield](https://github.com/v4Guard/account-shield/tree/682a497d3fa8bf60792adaa364a0f5a1f8ba0117/api), inspected at commit `682a497d3fa8bf60792adaa364a0f5a1f8ba0117`. A current proprietary/vendor build may require adapter changes.

Compile the appropriate platform example against the updated MaxAuth API 1.0.1 SDK supplied with MaxAuth 1.2.0, Account Shield's API, and your platform API, all as `compileOnly`/`provided`. Do not bundle any of these APIs. Load after both MaxAuth and Account Shield.

1. Get the initialized Shield service: `ShieldAPI shield = v4GuardShieldProvider.get();`.
2. Create the platform hook: `MaxAuthShieldHook hook = new MaxAuthShieldHook(shield);`.
3. If this integration owns Shield's authentication hook, call `shield.registerAuthHook(hook)`. Do not replace an already active hook owned by another integration; coordinate registration with Account Shield's own plugin.
4. Register this listener through Bukkit's plugin manager, Bungee's plugin manager, or Velocity's event manager using your installed plugin instance.
5. On shutdown, unregister the listener and unregister this exact Shield hook only if it is still the active hook.

The examples report verified Mojang logins as `MOJANG`, other successful authentication (including cracked, address session and Floodgate) as `LOGIN`, connected-player registrations as `REGISTER`, and actual password/2FA rejections as `WRONG`. They preserve the player's `v4guard.accshield` permission flag. A linked Bedrock player using Floodgate proof is not mislabeled as a Mojang session.

Use one reporting hook per authentication path, normally on the proxy. Bukkit events are backend-local observations; reporting the same connection on every backend can duplicate successful-login telemetry. A failed-login event has a stable `getFailureId()` for deduplication if an integration aggregates multiple nodes. Offline administrator registration has no connected player and is not reported as a player registration.

This forwards authentication notifications. It does not claim that a vendor's latest cloud/account-protection logic has been installed or enabled. If a security check must veto authentication, use `MaxAuthPreAuthenticateEvent.deny(...)` or register a proxy `AuthenticationGuard`; a post-login notification cannot undo an authentication that already happened. Login, registration, address sessions, premium, Floodgate, admin and external authentication all pass the pre-auth security boundary.

No MaxAuth integration registration or external-auth allowlist entry is required just to listen for events. `forceAuthenticate` is optional and requires separate operator approval through `apiExternalAuthenticationPlugins`. Never bypass premium/Floodgate proof or send passwords, password hashes, TOTP secrets, or recovery codes to Shield.
