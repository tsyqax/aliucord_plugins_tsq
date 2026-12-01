version = "2.0.3" // Plugin version. Increment this to trigger an update
description = "Add Method to do onboarding" // Plugin description that will be shown to user

aliucord {
    // Changelog of your plugin
    changelog.set(
        """
        # 2.0.3
        * Fix channel browsing bug
        * Fix not diminished channel bug
        * Make send once channel follow update

        # 2.0.2
        * Fix scroll bug

        # 2.0.1
        * Add setting for visibility of onboarding button in guild menu
        * Add comment for inspired(refered) on 2.0.0

        # 2.0.0
        * Add "channels & Roles" feature inspired by Onboarding(yuta), ChannelBrowser(lamp) 
        * Big refactoring hugely thanks to Pebble
        * Sincerely, thanks to developers for this update

        # 1.3.2
        * Some slightly change

        # 1.3.1
        * Fix bug when using background image with theme
        * UI uses SettingPage: I'm so stupid

        # 1.3.0
        * Rewrite to Kotlin!
        * by lazy
        * Make Better Better UI!!!

        # 1.2.1
        * Change better subtitle with guildId

        # 1.2.0
        * Finally fix auto mode, oh yea maybe?
        * If you still have bug, pls report to me!

        # 1.1.5
        * Add early return for guild check (maybe)

        # 1.1.4
        * Add support to change answers after complete onboarding
        * Better answer: if you did not choose, it did not selected
        * Better SeenTime

        # 1.1.3
        * Add support auto mode
        * This display onboarding if auto mode is on

        # 1.1.2
        * Add displaying emoji
        * Fix bug about title and improve UI

        # 1.1.1
        * Now can onboarding from guild menu
        * Guild Menu = the menu that appears when long-press guild icon

        # 1.1.0
        * Better UI: using SettingsPage
        * Support for dark theme: your eyes are now safe
        * Back to indicator of 1.0.1

        # 1.0.2
        * Change Title Indicator

        # 1.0.1
        * Better Exception?

        # 1.0.0
        * IPR!
        * refered from FixOnboarding by @scourage_main
        """.trimIndent(),
    )
    // Image or Gif that will be shown at the top of your changelog page
    // changelogMedia.set("https://cool.png")

    // Add additional authors to this plugin
    // author("Name", 0L, hyperlink = true)
    // author("Name", 0L, hyperlink = true)

    // Excludes this plugin from publishing and global plugin repositories.
    // Set this to false if the plugin is unfinished
    deploy.set(true)

    // Builds and deploys this plugin but excludes it from global plugin repositories.
    // Set this if the plugin has reached EOL but a last update should still occur.
    // deployHidden.set(true)
}
