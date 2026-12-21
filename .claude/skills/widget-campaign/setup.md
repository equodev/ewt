# Setup (once per machine; labels once per project)

Every step here is done by a person, or by the agent after that person says yes.

## GitLab

```bash
glab auth status
glab label create --name widget-batch --color "#428bca" --description "MR opened by the widget campaign"
glab label create --name widget-blocked --color "#d9534f" --description "Widget or batch that cannot go on"
```

## Discord bot

The campaign uses the team's existing bot (`claude_create_channel`, the one
swt-flutter's `discord-channel` skill uses). Its token and the server id are in
that repo, in `.claude/skills/discord-channel/.env`. The rest is fixed:

- category for the per-MR channels: `EWT`, id `1513669612145999902`
- alerts channel: `#ewt-widget-campaign`, id `1578169923614543954`

Write the config with an editor, so the token stays out of the shell history:

```bash
mkdir -p ~/.config/ewt-campaign && install -m 600 /dev/null ~/.config/ewt-campaign/discord.env
```
```
EWT_DISCORD_BOT_TOKEN=<DISCORD_BOT_TOKEN from swt-flutter's .env>
EWT_DISCORD_GUILD_ID=<DISCORD_GUILD_ID from swt-flutter's .env>
EWT_DISCORD_CATEGORY_ID=1513669612145999902
EWT_DISCORD_ALERTS_CHANNEL_ID=1578169923614543954
```

Check it: `python3 .claude/skills/widget-campaign/scripts/discord.py alert --text "widget campaign: test"`.

## Demo videos

`widget-demo` records on Linux with GNOME, off screen. It needs `mutter`, `ffmpeg`,
PyGObject and GStreamer's PipeWire and x264 plugins (Arch: `mutter ffmpeg
python-gobject gst-plugin-pipewire gst-plugins-ugly gst-plugins-good`); its script
names what is missing.

## Native render tests

Linux only. They need an X display; `xvfb-run -a` in front makes them headless
(`xorg-server-xvfb` on Arch, `xvfb` on Debian).
