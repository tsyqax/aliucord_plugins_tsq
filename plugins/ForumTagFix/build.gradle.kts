version = "1.3.3" // Plugin version. Increment this to trigger an update
description = "Fix issues with Tags on ForumTag" // Plugin description that will be shown to user

aliucord {
    // Changelog of your plugin
    changelog.set(
        """
        # 1.3.3
        * Fix not closing actions
        * Fix tag reset bug on changing title
        * Add indicator for selected tags count

        # 1.3.2
        * Make better tagSheet renewal
        * Fix padding of tagPickerSheet
        * Fix fm of 'Change Tag'

        # 1.3.1
        * Fix: no tagSheet renewal

        # 1.3.0
        * Make much better TagSelector
        * TagSelector is now compatible with themer

        # 1.2.6
        * Fix setting maybe

        # 1.2.5
        * Change Indicator text color

        # 1.2.4
        * Rewrite to Kotlin!
        * by lazy
        * Better tagPicker

        # 1.2.3
        * Remove debug code

        # 1.2.2
        * Add indicator when post forum

        # 1.2.1
        * Fix not display selected tags before

        # 1.2.0
        * NOW SUPPORT CHANGE TAG!!!
        * To use it, you should in forum channel (intuitively, post list)
        * then long press post that you want to change tags
        * Will display Tag select menus!

        # 1.1.2
        * Remove Debug code
        * Change changelog lol

        # 1.1.1
        * Refactor UI Logic
        * background improvement
        * Text Fix.

        # 1.0.2
        * selectedTagIds.clear();
        * background color

        # 1.0.0
        * IPR!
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
