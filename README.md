# GTAG Universal v1.0 — original companion source

This is a clean-room Android project inspired by the broad app architecture visible in the supplied LUNEX APK: category-based menu, ADB connection area, companion-style controls, and a safety/disarm mindset. It does not copy LUNEX source code or its individual mods.

## Included
- Original Quest companion UI.
- Mod catalogue with clear capability labels.
- ADB transport interface boundary.
- Per-game adapter interface for movement and spawning.
- Spawner page explaining the game-side requirement.
- GitHub Actions workflow.

## Not implemented
- ADB secure pairing/connection or shell command execution.
- Floating overlay service and VR controller input.
- Actual game movement modifications.
- Actual object spawning.
- Verified game-specific adapters.

The supplied APK's visible strings indicate a wireless ADB pairing flow, an overlay service, left-grip menu activation, right-trigger actions, a disarm-all safety action, and Quest debug-property commands. This project uses those only as architectural inspiration. It does not copy the reference APK's mod list or command implementations.

## Build
Push the repository contents to GitHub. Open Actions → Build GTAG Universal APK → Run workflow. Download the generated debug APK artifact.

## Important
No universal external API can modify movement or instantiate Unity objects in every fangame. Implement each GameAdapter only against a documented, permitted game API or a plugin interface you are authorised to use. ADB pairing is a transport/authentication step, not a game mod API.
