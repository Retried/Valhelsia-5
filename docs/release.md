# Releasing a version

**English** | [Polski](release.pl.md)

Changes go to `main` first. Players and the server take the pack from the `release` branch, so merging a change into `main` does not affect them.

## New version

1. Check `main` in a test instance: `python3 tools/export-prism.py "Test.zip" main`.
2. Change the number and merge that change into `main`:

   ```
   python3 tools/set-version.py 1.1
   packwiz refresh
   ```

3. Stop the server and back up the `world` folder.
4. Open the [comparison of `main` with `release`](https://github.com/Retried/Youngwilcy-ModPack/compare/release...main), create a pull request and merge it with **Create a merge commit**. Do not choose "Squash", because the next release could then show conflicts.
5. After about 5 minutes, run `update.bat` or `./update.sh` on the server and start it. GitHub may still serve the old version for a few minutes.

Players get the new version the next time they start the game. Do not send them a new zip file. Anyone who had the game open has to start it again.

After the merge the version appears in [Releases](https://github.com/Retried/Youngwilcy-ModPack/releases/latest) on its own, with a file for players and a file for the server. This takes about a minute. You can edit the description on the release page afterwards. The automation never touches a release that already exists, so a fix without a new number does not create a new release. The description template is `.github/release-notes.md`.

The version number is shown in the corner of the main menu. Better Compatibility Checker also compares it with the server in the server list.

## Changes that skip `main`

Do not change files directly on the `release` branch. Merge the fix into `main` and release it as usual. Otherwise it disappears or causes a conflict in the next release.
