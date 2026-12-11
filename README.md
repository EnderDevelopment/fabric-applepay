# Fabric ApplePay

Fabric ApplePay is a client-sided Minecraft mod for Fabric that simulates in-game player payments without sending anything to the server. Using the `/payy <player> <amount>` command, it displays a fake payment message in your own chat with a configurable 2% tax, styled like a vanilla `/give` broadcast. Because it is fully client-sided, no packets are sent and no real money or in-game currency is transferred — it is purely a visual, chat-based effect for roleplay, videos, or fun.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11.
2. Install Fabric API and place it in your `mods` folder.
3. Place the Fabric ApplePay jar file in your `mods` folder.
4. Launch Minecraft with the Fabric 1.21.11 profile.

Requirements: Minecraft 1.21.11, Fabric Loader >= 0.20.1, Fabric API, Java 21 or newer.

## Use

1. Join any server or single-player world.
2. Open the chat and type:

   ```
   /payy <player> <amount>
   ```

3. If the player name contains spaces, quote it: `/payy "Player Name" 1000`.
4. The mod prints a message in your own chat only, for example:

   `[YourName -> PlayerName] $1,000 [Tax 2%: $20 | Net: $980]`

5. The amount must be greater than 0 and at most $1,000,000,000. Invalid input shows an error message instead.

Note: A client mod cannot display messages to other players — the output appears only in your own chat and mimics the look of a server-wide payment broadcast.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/fce94d16-9d54-4da4-b1bd-e75c8d8e150e?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=fce94d16-9d54-4da4-b1bd-e75c8d8e150e
