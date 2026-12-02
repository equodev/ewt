# Setup (once per machine; labels once per project)

Every step here is done by a person, or by the agent after that person says yes.

## GitLab

```bash
glab auth status
glab label create --name widget-batch --color "#428bca" --description "MR opened by the widget campaign"
glab label create --name widget-blocked --color "#d9534f" --description "Widget or batch that cannot go on"
```

## Discord bot

1. <https://discord.com/developers/applications> → New Application → Bot →
   Reset Token. Copy it once.
2. OAuth2 → URL Generator: scope `bot`; permissions View Channels, Manage
   Channels, Send Messages. Open the URL and add it to the server.
3. User settings → Advanced → Developer Mode. Right-click → Copy ID for the
   server, the category that will hold the MR channels, and the alerts channel.
4. Write the file with an editor, so the token stays out of the shell history:

   ```bash
   mkdir -p ~/.config/ewt-campaign && install -m 600 /dev/null ~/.config/ewt-campaign/discord.env
   ```
   ```
   EWT_DISCORD_BOT_TOKEN=...
   EWT_DISCORD_GUILD_ID=...
   EWT_DISCORD_CATEGORY_ID=...
   EWT_DISCORD_ALERTS_CHANNEL_ID=...
   ```
5. `python3 .claude/skills/widget-campaign/scripts/discord.py alert --text "widget campaign: test"`

## Native render tests

Linux only. They need an X display; `xvfb-run -a` in front makes them headless
(`xorg-server-xvfb` on Arch, `xvfb` on Debian).
