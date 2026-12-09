# MaxAuth

**Authentication for Minecraft networks — Java premium, cracked Java and Bedrock.**

MaxAuth protects player accounts on Velocity and BungeeCord networks. Cracked players register and log in with a password, premium Java players can log in automatically, and Bedrock players are supported through Geyser and Floodgate.

Install the same MaxAuth JAR on your proxy and backend servers. Players stay protected during registration and login, then continue to the server you have configured.

Developed by [DjDevs.eu](https://djdevs.eu/).

## Download and documentation

- **[Download MaxAuth on SpigotMC](https://www.spigotmc.org/resources/135024/)**
- [English wiki](https://github.com/djnejk/MaxAuth_public/wiki/01-%7C-MaxAuth-Wiki)
- [Česká wiki](https://github.com/djnejk/MaxAuth_public/wiki/CZ_01-%7C-MaxAuth-Wiki)
- [Data Migration](https://github.com/djnejk/MaxAuth_public/wiki/02-%7C-Data-Migration)
- [Account recovery guide](https://github.com/djnejk/MaxAuth_public/wiki/Authentication-Recovery)
- [Public API for developers](https://github.com/djnejk/MaxAuth_public/wiki/03-%7C-MaxAuth-API) · [API SDK downloads](https://github.com/djnejk/MaxAuth_public/tree/main/API%20SDK)
- [Bug reports and feature requests](https://github.com/djnejk/MaxAuth_public/issues)

## What's new in 1.2.0?

This release brings together the improvements since **1.1.8**:

- Reworked Bedrock/Floodgate login and improved support for linked Java/Bedrock accounts, including different Xbox and Java names.
- Linked players can use their existing account and keep its server UUID in REAL, OFFLINE and FIXED modes. Existing duplicate accounts can be reviewed and resolved by an administrator.
- Built-in PlaceholderAPI placeholders and LuckPerms contexts to distinguish account types and login status.
- A public API and separate **API SDK 1.0.1** for other plugin developers.
- Clearer errors with reference IDs and tools to help administrators resolve account conflicts.
- Original backend ban/kick messages are preserved, with improved fallback handling.
- Paper **26.4** compatibility, including build 53-alpha.

See the wiki for [updating instructions](https://github.com/djnejk/MaxAuth_public/wiki/01-%7C-MaxAuth-Wiki#updating-to-120) and the [placeholder reference](https://github.com/djnejk/MaxAuth_public/wiki/01-%7C-MaxAuth-Wiki#placeholderapi-and-luckperms).

## Features

- Password registration and login, automatic premium login, and Geyser/Floodgate support.
- Linked Java/Bedrock access to the same account, with a stable server UUID.
- Argon2id and bcrypt passwords, compatible legacy password formats and password upgrades after login.
- Saved login sessions, `/premium` and `/cracked` account settings.
- Email password recovery and authenticator-app two-factor authentication.
- Captcha maps with case-insensitive code entry and a locked map slot.
- Login spawn, movement and optional head-rotation restrictions.
- Player and TAB visibility settings in both directions, plus optional join/leave message suppression.
- Protection from damage and hunger during login and registration.
- Optional authentication game mode, displayed hearts, time, weather and empty inventory, with the original settings/items restored after login.
- Multiple login and destination servers, fallbacks and a player-controlled last-server preference.
- PlaceholderAPI placeholders and LuckPerms contexts.
- Public API, administrator tools, support references and optional Discord audit reports.
- SQLite, MySQL, MariaDB and PostgreSQL storage.
- Automatic additions of missing configuration and message settings.

## PlaceholderAPI and LuckPerms

Install PlaceholderAPI on the backend and restart. MaxAuth registers its own expansion; no eCloud download is needed.

```text
%maxauth_account_type%
%maxauth_is_premium%
%maxauth_is_mojang%
%maxauth_is_bedrock%
%maxauth_is_authenticated%
```

`is_premium` describes the account's Mojang identity, including linked accounts. `is_mojang` identifies a currently authenticated Java connection verified by Mojang. A linked Bedrock player can therefore be premium while `is_mojang` is false.

LuckPerms can use the same information for conditional permissions on backends and both proxy platforms. See the [complete guide](https://github.com/djnejk/MaxAuth_public/wiki/01-%7C-MaxAuth-Wiki#placeholderapi-and-luckperms) for all placeholders, contexts and examples.

## Installation

1. Download MaxAuth from [SpigotMC](https://www.spigotmc.org/resources/135024/).
2. Put the **same JAR** in the proxy's plugin folder and every protected backend's plugin folder.
3. Start the servers once to generate the configuration, then stop them for setup.
4. Configure storage, login servers and destination servers on the proxy. Use the same private `accessToken` on the proxy and backends.
5. Configure proxy forwarding and keep backend ports accessible only to your proxy.
6. Enable optional features such as Floodgate, captcha, recovery email or two-factor authentication as needed.
7. Restart and test your account types before opening the network to players.

Follow the [English](https://github.com/djnejk/MaxAuth_public/wiki/01-%7C-MaxAuth-Wiki) or [Czech](https://github.com/djnejk/MaxAuth_public/wiki/CZ_01-%7C-MaxAuth-Wiki) wiki for platform-specific setup and configuration examples.

## Compatibility

- **Proxies:** Velocity and official BungeeCord. Use a proxy build that supports your Minecraft version.
- **Backends:** Paper, Purpur and Spigot. Paper 26.4 build 53-alpha is included in the compatibility checks for this release.
- **Java:** MaxAuth requires Java 17 or newer; your server or proxy may require a newer Java version.
- **Bedrock:** Geyser and Floodgate 2 on the proxy. Verified Floodgate account linking is supported.
- **Optional plugins:** PlaceholderAPI, LuckPerms, BungeeGuard 1.4.0+ and ProtocolLib where applicable. On Paper 26.4, use a compatible PlaceholderAPI release; testing used 2.12.3.
- **First startup:** internet access is needed to download required libraries.

Waterfall and Folia have not been validated for this release.

## Updating and migration

**From MaxAuth 1.1.8:** back up your files, database and player data, stop the network, and replace MaxAuth on the proxy and every backend with version 1.2.0. Existing configuration and messages are kept; missing settings are added automatically. No database conversion is required.

**From MaxAuth BETA 0.9.x or JPremium:** use the separate **MaxAuth Migration Tool** first. Follow [Data Migration](https://github.com/djnejk/MaxAuth_public/wiki/02-%7C-Data-Migration). After completing and verifying migration, leave `storageTableName: ''` empty in the new configuration.

**Separate Java/Bedrock accounts:** updating does not automatically merge or delete them. Use the [recovery guide](https://github.com/djnejk/MaxAuth_public/wiki/Authentication-Recovery) to review the conflict and select the account to keep. Inventories, ranks, homes and progress belonging to a discarded account are not transferred automatically.

## Common player commands

```text
/register, /login, /confirm
/startsession, /destroysession
/changepassword, /createpassword, /unregister
/premium, /cracked
/changeemailaddress, /requestpasswordrecovery, /confirmpasswordrecovery
/requestsecondfactor, /activatesecondfactor, /deactivatesecondfactor
/maxauth lastserver
```

Administrator commands are available under `/maxauth` and `/mauth`; see the wiki for their permissions and usage.

## Support

Please [open an issue](https://github.com/djnejk/MaxAuth_public/issues) with your MaxAuth version, proxy/backend versions and relevant logs. Include the reference ID if the error displays one. Remove passwords, access tokens, database credentials and other private information before sharing files.

### Servers using MaxAuth

**play.aestros.cz**

[View server status](https://mcapi.us/server/image?ip=play.aestros.cz&theme=light)
