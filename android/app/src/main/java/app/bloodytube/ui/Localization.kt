package app.bloodytube.ui

import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.TextUnit
import app.bloodytube.R

private val STRING_IDS = mapOf(
    "About" to R.string.about,
    "Account" to R.string.account,
    "Already in your downloads" to R.string.already_in_your_downloads,
    "Android refused the update" to R.string.android_refused_the_update,
    "Android's web view could not go on." to R.string.android_s_web_view_could_not_go_on,
    "Add to queue" to R.string.add_to_queue,
    "Added to queue" to R.string.added_to_queue,
    "All" to R.string.all,
    "Apply" to R.string.apply,
    "Audio" to R.string.audio,
    "Autoplay" to R.string.autoplay,
    "Back" to R.string.back,
    "Back to settings" to R.string.back_to_settings,
    "Blood effects" to R.string.blood_effects,
    "Blood when you switch between video and music" to R.string.blood_when_you_switch_between_video_and_music,
    "Bring your own music" to R.string.bring_your_own_music,
    "Cancel" to R.string.cancel,
    "Cancel the download" to R.string.cancel_the_download,
    "Captions" to R.string.captions,
    "Charts and new" to R.string.charts_and_new,
    "Change the search" to R.string.change_the_search,
    "Check the spelling or try other words." to R.string.check_the_spelling_or_try_other_words,
    "Check your connection." to R.string.check_your_connection,
    "Clear" to R.string.clear,
    "Clear history on this phone" to R.string.clear_history_on_this_phone,
    "Clear history on this phone?" to R.string.clear_history_on_this_phone_28556e,
    "Clear picture cache" to R.string.clear_picture_cache,
    "Close" to R.string.close,
    "Close settings" to R.string.close_settings,
    "Close sign-in" to R.string.close_sign_in,
    "Close the player" to R.string.close_the_player,
    "Close the video" to R.string.close_the_video,
    "Comedy" to R.string.comedy,
    "Comments" to R.string.comments,
    "Comments and suggestions come back with the internet." to R.string.comments_and_suggestions_come_back_with_the_internet,
    "Could not look for updates" to R.string.could_not_look_for_updates,
    "Current song" to R.string.current_song,
    "Creative Commons" to R.string.creative_commons,
    "Description" to R.string.description,
    "Download" to R.string.download,
    "Download all" to R.string.download_all,
    "Downloaded" to R.string.downloaded,
    "Downloading" to R.string.downloading,
    "Downloads" to R.string.downloads,
    "Drag to reorder" to R.string.drag_to_reorder,
    "Duration" to R.string.duration,
    "End of song" to R.string.end_of_song,
    "Explore" to R.string.explore,
    "Features" to R.string.features,
    "Fill the screen" to R.string.fill_the_screen,
    "Filters" to R.string.filters,
    "Filters, some are on" to R.string.filters_some_are_on,
    "Fonts and libraries used here" to R.string.fonts_and_libraries_used_here,
    "Full screen" to R.string.full_screen,
    "Gaming" to R.string.gaming,
    "Go on with another video when one ends" to R.string.go_on_with_another_video_when_one_ends,
    "Go to channel" to R.string.go_to_channel,
    "Go to home" to R.string.go_to_home,
    "Go to what is on now" to R.string.go_to_what_is_on_now,
    "Google does not always allow signing in inside another app. You can use BloodyTube without an account." to R.string.google_sign_in_note,
    "Google refused the sign-in window here" to R.string.google_refused_sign_in,
    "Hide replies" to R.string.hide_replies,
    "History" to R.string.history,
    "History and playlists" to R.string.history_and_playlists,
    "History on this phone" to R.string.history_on_this_phone,
    "Home" to R.string.home,
    "Installing" to R.string.installing,
    "Keep" to R.string.keep,
    "Keep the sound going when you leave the app or turn the screen off" to R.string.keep_the_sound_going_when_you_leave_the_app_or_turn_the_screen_off,
    "Later" to R.string.later,
    "Leave full screen" to R.string.leave_full_screen,
    "Library" to R.string.library,
    "Licences" to R.string.licences,
    "LIVE" to R.string.live,
    "Like" to R.string.like,
    "Liked" to R.string.liked,
    "Liked by the channel" to R.string.liked_by_the_channel,
    "Liked songs" to R.string.liked_songs,
    "Liked videos" to R.string.liked_videos,
    "Likes" to R.string.likes,
    "Listen again" to R.string.listen_again,
    "Live" to R.string.live_65c821,
    "Live streams cannot be downloaded" to R.string.live_streams_cannot_be_downloaded,
    "Loading" to R.string.loading,
    "Loading comments" to R.string.loading_comments,
    "Look" to R.string.look,
    "Look for updates" to R.string.look_for_updates,
    "Loop this video" to R.string.loop_this_video,
    "Make it yours" to R.string.make_it_yours,
    "Moods" to R.string.moods,
    "More" to R.string.more,
    "Move down" to R.string.move_down,
    "Move up" to R.string.move_up,
    "Movies" to R.string.movies,
    "Music" to R.string.music,
    "Next" to R.string.next,
    "Next song" to R.string.next_song,
    "New releases" to R.string.new_releases,
    "New videos from your subscriptions show here." to R.string.new_videos_from_subscriptions_show_here,
    "New versions are also found on their own" to R.string.new_versions_are_also_found_on_their_own,
    "News" to R.string.news,
    "No comments yet" to R.string.no_comments_yet,
    "No connection to YouTube" to R.string.no_connection_to_youtube,
    "No alternate audio tracks" to R.string.no_alternate_audio_tracks,
    "No connection to YouTube Music" to R.string.no_connection_to_youtube_music,
    "No description" to R.string.no_description,
    "No downloaded songs yet" to R.string.no_downloaded_songs_yet,
    "No downloaded videos yet" to R.string.no_downloaded_videos_yet,
    "No internet connection" to R.string.no_internet_connection,
    "No liked songs yet" to R.string.no_liked_songs_yet,
    "No lyrics for this song" to R.string.no_lyrics_for_this_song,
    "No lyrics to show" to R.string.no_lyrics_to_show,
    "No new videos" to R.string.no_new_videos,
    "No songs here" to R.string.no_songs_here,
    "No subscriptions yet" to R.string.no_subscriptions_yet,
    "No videos here" to R.string.no_videos_here,
    "No videos here right now" to R.string.no_videos_here_right_now,
    "No videos yet" to R.string.no_videos_yet,
    "Normal" to R.string.normal,
    "Not enough room on this phone" to R.string.not_enough_room_on_this_phone,
    "Not liked" to R.string.not_liked,
    "Nothing found" to R.string.nothing_found,
    "Nothing found for “\$query”" to R.string.nothing_found_for_query,
    "Nothing here" to R.string.nothing_here,
    "Nothing here yet" to R.string.nothing_here_yet,
    "Off" to R.string.off,
    "Open" to R.string.open,
    "Open a channel and press Subscribe to keep it on this phone, or sign in to see the channels you follow on YouTube." to R.string.open_a_channel_and_press_subscribe_to_keep_it_on_this_phone_or_sign_in,
    "Open on Music" to R.string.open_on_music,
    "Open phone settings" to R.string.open_phone_settings,
    "Open the channel" to R.string.open_the_channel,
    "Open the menu of a song and choose Like." to R.string.open_the_menu_of_a_song_and_choose_like,
    "Open the player" to R.string.open_the_player,
    "Open the video" to R.string.open_the_video,
    "Open your account" to R.string.open_your_account,
    "Open your downloads" to R.string.open_your_downloads,
    "Original" to R.string.original,
    "Over 20 minutes" to R.string.over_20_minutes,
    "Pause" to R.string.pause,
    "Playback" to R.string.playback,
    "Play" to R.string.play,
    "Play again" to R.string.play_again,
    "Play all" to R.string.play_all,
    "Play from here" to R.string.play_from_here,
    "Play next" to R.string.play_next,
    "Play videos in the background" to R.string.play_videos_in_the_background,
    "Playing from your downloads" to R.string.playing_from_your_downloads,
    "Playing from" to R.string.playing_from,
    "Playing sound only" to R.string.playing_sound_only,
    "Playlists" to R.string.playlists,
    "Plays next" to R.string.plays_next,
    "Place in the Short" to R.string.place_in_the_short,
    "Place in the song" to R.string.place_in_the_song,
    "Place in the video" to R.string.place_in_the_video,
    "Pull down to look again." to R.string.pull_down_to_look_again,
    "Podcasts" to R.string.podcasts,
    "Popularity" to R.string.popularity,
    "Previous" to R.string.previous,
    "Previous song" to R.string.previous_song,
    "Privacy" to R.string.privacy,
    "Quality" to R.string.quality,
    "Read more" to R.string.read_more,
    "Read the Apache License 2.0" to R.string.read_the_apache_license_2_0,
    "Read the description" to R.string.read_the_description,
    "Reading the whole playlist" to R.string.reading_the_whole_playlist,
    "Recently played" to R.string.recently_played,
    "Relevance" to R.string.relevance,
    "Repeat is off" to R.string.repeat_is_off,
    "Repeating the queue" to R.string.repeating_the_queue,
    "Repeating this song" to R.string.repeating_this_song,
    "Remove" to R.string.remove,
    "Remove download" to R.string.remove_download,
    "Remove like" to R.string.remove_like,
    "Remove from queue" to R.string.remove_from_queue,
    "Remove from this phone" to R.string.remove_from_this_phone,
    "Remove this playlist from the phone" to R.string.remove_this_playlist_from_the_phone,
    "Remove this playlist?" to R.string.remove_this_playlist,
    "Reset" to R.string.reset,
    "Search" to R.string.search,
    "Search filters" to R.string.search_filters,
    "Search songs, albums, artists" to R.string.search_songs_albums_artists,
    "Search YouTube" to R.string.search_youtube,
    "Settings" to R.string.settings,
    "Sand waves" to R.string.sand_waves,
    "Secure connection" to R.string.secure_connection,
    "See what is new and install it" to R.string.see_what_is_new_and_install_it,
    "See your subscriptions, playlists and likes" to R.string.see_your_subscriptions_playlists_and_likes,
    "Share" to R.string.share,
    "Shorts" to R.string.shorts,
    "Shorts did not load" to R.string.shorts_did_not_load,
    "Shorts on" to R.string.shorts_on,
    "Shrink the video into a small window when you leave the app" to R.string.shrink_video_when_leaving_app,
    "Still reading the list" to R.string.still_reading_the_list,
    "Sign in to see your playlists, albums, artists and liked songs. Until then, songs you like and play are kept on this phone." to R.string.sign_in_to_see_your_playlists_albums_artists_and_liked_songs_until_the,
    "Show all" to R.string.show_all,
    "Show all comments" to R.string.show_all_comments,
    "Show less" to R.string.show_less,
    "Show more replies" to R.string.show_more_replies,
    "Show or hide the controls" to R.string.show_or_hide_the_controls,
    "Show replies" to R.string.show_replies,
    "Show the description" to R.string.show_the_description,
    "Show the whole picture" to R.string.show_the_whole_picture,
    "Shrink the video" to R.string.shrink_the_video,
    "Shuffle" to R.string.shuffle,
    "Shuffle is off" to R.string.shuffle_is_off,
    "Shuffle is on" to R.string.shuffle_is_on,
    "Sign in" to R.string.sign_in,
    "Sign in to see your subscriptions, playlists and liked songs." to R.string.sign_in_to_see_your_subscriptions_playlists_and_liked_songs,
    "Sign in with Google" to R.string.sign_in_with_google,
    "Sign in with Google to see your subscriptions, playlists and history here." to R.string.sign_in_with_google_to_see_your_subscriptions_playlists_and_history_he,
    "Sign out" to R.string.sign_out,
    "Sign out of your Google account?" to R.string.sign_out_of_your_google_account,
    "Sign out?" to R.string.sign_out_b11555,
    "Signed in" to R.string.signed_in,
    "Signed in with Google" to R.string.signed_in_with_google,
    "Single songs" to R.string.single_songs,
    "Single videos" to R.string.single_videos,
    "Sleep timer" to R.string.sleep_timer,
    "Something went wrong" to R.string.something_went_wrong,
    "Starting" to R.string.starting,
    "Song" to R.string.song,
    "Songs" to R.string.songs,
    "Songs to play without internet" to R.string.songs_to_play_without_internet,
    "Sort by" to R.string.sort_by,
    "Sound only" to R.string.sound_only,
    "Speed" to R.string.speed,
    "Sports" to R.string.sports,
    "Start radio" to R.string.start_radio,
    "Start the app on the music side" to R.string.start_the_app_on_the_music_side,
    "Subscribe" to R.string.subscribe,
    "Subscribed" to R.string.subscribed,
    "Subscriptions" to R.string.subscriptions,
    "Switch to Music" to R.string.switch_to_music,
    "Switch to YouTube" to R.string.switch_to_youtube,
    "Technology" to R.string.technology,
    "That link" to R.string.that_link,
    "The best picture to ask for. Higher uses more data." to R.string.the_best_picture_to_ask_for_higher_uses_more_data,
    "The channels you follow have no videos to show." to R.string.the_channels_you_follow_have_no_videos_to_show,
    "The connection was lost" to R.string.the_connection_was_lost,
    "The engine gave no answer" to R.string.the_engine_gave_no_answer,
    "The rest did not load" to R.string.the_rest_did_not_load,
    "The search did not work" to R.string.the_search_did_not_work,
    "The sign-in could not be saved" to R.string.the_sign_in_could_not_be_saved,
    "The sign-in page did not load" to R.string.the_sign_in_page_did_not_load,
    "The sign-in window stopped" to R.string.the_sign_in_window_stopped,
    "The update could not be installed" to R.string.the_update_could_not_be_installed,
    "The update did not load" to R.string.the_update_did_not_load,
    "This cannot be downloaded" to R.string.this_cannot_be_downloaded,
    "This cannot be undone. History in your Google account is not changed." to R.string.this_cannot_be_undone_history_in_your_google_account_is_not_changed,
    "This did not load" to R.string.this_did_not_load,
    "This month" to R.string.this_month,
    "This phone's secure storage did not answer." to R.string.this_phone_s_secure_storage_did_not_answer,
    "It can be downloaded once YouTube has put it together." to R.string.it_can_be_downloaded_once_youtube_has_put_it_together,
    "When the stream is over, it can be." to R.string.when_stream_is_over_it_can_be,
    "This stream has only just ended" to R.string.this_stream_has_only_just_ended,
    "This stream has only just ended. Try again later" to R.string.this_stream_has_only_just_ended_try_again_later,
    "This video has no captions" to R.string.this_video_has_no_captions,
    "This week" to R.string.this_week,
    "This would not play" to R.string.this_would_not_play,
    "This year" to R.string.this_year,
    "Today" to R.string.today,
    "Top hits" to R.string.top_hits,
    "Top result" to R.string.top_result,
    "Travel" to R.string.travel,
    "Try again" to R.string.try_again,
    "Try again what did not load" to R.string.try_again_what_did_not_load,
    "Try other words or fewer filters." to R.string.try_other_words_or_fewer_filters,
    "Try other words." to R.string.try_other_words,
    "Try the download again" to R.string.try_the_download_again,
    "Turn captions off" to R.string.turn_captions_off,
    "Turn captions on" to R.string.turn_captions_on,
    "Turn off" to R.string.turn_off,
    "Type" to R.string.type,
    "Under 3 minutes" to R.string.under_3_minutes,
    "3 - 20 minutes" to R.string.three_to_twenty_minutes,
    "Unlike" to R.string.unlike,
    "Unofficial app" to R.string.unofficial_app,
    "Up next" to R.string.up_next,
    "Update" to R.string.update,
    "Upload date" to R.string.upload_date,
    "Version" to R.string.version,
    "Very large" to R.string.very_large,
    "Video" to R.string.video,
    "Video quality" to R.string.video_quality,
    "Video settings" to R.string.video_settings,
    "Videos" to R.string.videos,
    "Its downloads leave this phone. What you also downloaded by itself or in another playlist stays." to R.string.its_downloads_leave_this_phone_what_you_also_downloaded_by_itself_or_i,
    "Videos you like show here" to R.string.videos_you_like_show_here,
    "Videos you watch show here" to R.string.videos_you_watch_show_here,
    "Videos you watch show here." to R.string.videos_you_watch_show_here_60079b,
    "Videos you watch show here. They stay on this phone." to R.string.videos_you_watch_show_here_they_stay_on_this_phone,
    "View all" to R.string.view_all,
    "Waiting" to R.string.waiting,
    "Watch later" to R.string.watch_later,
    "You" to R.string.you,
    "You are not signed in" to R.string.you_are_not_signed_in,
    "You have the newest version" to R.string.you_have_the_newest_version,
    "Your history did not load" to R.string.your_history_did_not_load,
    "Your password goes straight to Google. BloodyTube never sees it." to R.string.your_password_goes_straight_to_google_bloodytube_never_sees_it,
    "Your phone does not allow picture-in-picture for BloodyTube." to R.string.your_phone_does_not_allow_picture_in_picture_for_bloodytube,
    "Your playlists did not load" to R.string.your_playlists_did_not_load,
    "Your sign-in, downloads and settings stay as they are." to R.string.your_sign_in_downloads_and_settings_stay_as_they_are,
    "Your subscriptions, playlists and likes stay in your Google account." to R.string.your_subscriptions_playlists_and_likes_stay_in_your_google_account,
    "Your usual quality" to R.string.your_usual_quality,
    "Press Download on a playlist, or in the menu of a song. Downloads play without internet." to R.string.press_download_on_playlist,
    "Press Download under a video or on a playlist. Downloads play without internet." to R.string.press_download_under_video,
    "YouTube did not save this like" to R.string.youtube_did_not_save_this_like,
    "YouTube has just put this stream together. Try again" to R.string.youtube_has_just_put_this_stream_together_try_again,
    "YouTube has no more Shorts now" to R.string.youtube_has_no_more_shorts_now,
    "YouTube is still preparing this. Try again later" to R.string.youtube_is_still_preparing_this_try_again_later,
    "YouTube suggested nothing here" to R.string.youtube_suggested_nothing_here,
    "Zoomed to fill" to R.string.zoomed_to_fill,
    "Grains around the disc that move with the music" to R.string.grains_around_disc_move_with_music,
    "UP NEXT" to R.string.up_next_heading,

    "...more" to R.string.more_8af5eb,
    "2x" to R.string.two_x,
)

private fun translated(context: android.content.Context, text: String): String {
    STRING_IDS[text]?.let { return context.getString(it) }
    val resources = context.resources
    val quantityRules = listOf(
        Regex("""(\d+)\+? videos?""") to R.plurals.video_count,
        Regex("""(\d+)\+? songs?""") to R.plurals.song_count,
        Regex("""(\d+) replies?""") to R.plurals.reply_count,
        Regex("""(\d+) minutes?""") to R.plurals.minute_count,
        Regex("""(\d+) seconds?""") to R.plurals.second_count,
    )
    fun localizeCounts(value: String): String {
        var result = value
        for ((pattern, id) in quantityRules) {
            pattern.findAll(result).toList().asReversed().forEach { match ->
                val number = match.groupValues[1].toInt()
                val count = resources.getQuantityString(id, number, number)
                result = result.replaceRange(match.range, if ('+' in match.value) count.replaceFirst(" ", "+ ") else count)
            }
        }
        return result
    }
    Regex("""^(\d+) on the way$""").matchEntire(text)?.let {
        return context.getString(R.string.coming_soon_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^(\d+) of (\d+) ready$""").matchEntire(text)?.let {
        return context.getString(R.string.ready_count_dynamic, it.groupValues[1].toInt(), it.groupValues[2].toInt())
    }
    Regex("""^(\d+) did not load$""").matchEntire(text)?.let {
        return context.getString(R.string.failed_count_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^(.+) so far$""").matchEntire(text)?.let {
        return context.getString(R.string.so_far_dynamic, localizeCounts(it.groupValues[1]))
    }
    Regex("""^(.+) free on this phone$""").matchEntire(text)?.let {
        return context.getString(R.string.free_space_dynamic, it.groupValues[1])
    }
    Regex("""^about (.+)$""").matchEntire(text)?.let {
        return context.getString(R.string.about_size_dynamic, it.groupValues[1])
    }
    Regex("""^Up to (\d+)p$""").matchEntire(text)?.let {
        return context.getString(R.string.up_to_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^(\d+)\+ videos?$""").matchEntire(text)?.let {
        return context.getString(R.string.more_videos_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^(\d+)\+ songs?$""").matchEntire(text)?.let {
        return context.getString(R.string.more_songs_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^Try again, (\d+) did not load$""").matchEntire(text)?.let {
        return context.getString(R.string.try_again_failures_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^(.+) is not part of signing in, so it was not opened\.$""").matchEntire(text)?.let {
        return context.getString(R.string.refused_sign_in_dynamic, it.groupValues[1])
    }
    Regex("""^(\d+)p \(your usual\)$""").matchEntire(text)?.let {
        return context.getString(R.string.usual_quality_dynamic, it.groupValues[1].toInt())
    }
    Regex("""^BloodyTube (.+) is here$""").matchEntire(text)?.let {
        return context.getString(R.string.update_here_dynamic, it.groupValues[1])
    }
    Regex("""^At (.+)$""").matchEntire(text)?.let {
        return context.getString(R.string.at_time_dynamic, it.groupValues[1])
    }
    Regex("""^Moods did not load\. (.+)$""").matchEntire(text)?.let {
        return context.getString(R.string.moods_did_not_load_dynamic, translated(context, it.groupValues[1]))
    }
    Regex("""^Remove (.+) from recent searches$""").matchEntire(text)?.let {
        return context.getString(R.string.remove_recent_search_dynamic, it.groupValues[1])
    }
    Regex("""^Go to (.+)$""").matchEntire(text)?.let {
        return context.getString(R.string.go_to_dynamic, it.groupValues[1])
    }
    val formatted = when {
        text.startsWith("Download ") -> context.getString(R.string.download_dynamic, localizeCounts(text.removePrefix("Download ")))
        text.startsWith("Update to ") -> context.getString(R.string.update_to_dynamic, text.removePrefix("Update to "))
        text.startsWith("Downloading, ") -> context.getString(R.string.downloading_dynamic, localizeCounts(text.removePrefix("Downloading, ")))
        text.startsWith("Downloading ") -> context.getString(R.string.downloading_dynamic, localizeCounts(text.removePrefix("Downloading ")))
        text.startsWith("No video for ") -> context.getString(R.string.no_videos_for_dynamic, text.removePrefix("No video for "))
        text.startsWith("No videos for ") -> context.getString(R.string.no_videos_for_dynamic, text.removePrefix("No videos for "))
        text.startsWith("No song for ") -> context.getString(R.string.no_songs_for_dynamic, text.removePrefix("No song for "))
        text.startsWith("No songs for ") -> context.getString(R.string.no_songs_for_dynamic, text.removePrefix("No songs for "))
        text.endsWith(" did not load") -> context.getString(R.string.did_not_load_dynamic, text.removeSuffix(" did not load"))
        Regex("""^\d+\+? (?:videos?|songs?|replies?|minutes?|seconds?)$""").matches(text) -> localizeCounts(text)
        text.contains(" • ") -> localizeSummary(context, text) ?: text
        else -> text
    }
    return formatted
}

private fun localizeSummary(context: android.content.Context, value: String): String? {
    val parts = value.split(" • ")
    if (parts.any { it.matches(Regex("""\d+\+? (?:videos?|songs?)""")) || it.matches(Regex("""(?:\d+ (?:hr|min|sec) ?)+""")) }) {
        return parts.joinToString(" • ") { part ->
            when {
                Regex("""^\d+\+? (?:videos?|songs?|replies?|minutes?|seconds?)$""").matches(part) -> translated(context, part)
                Regex("""^\d+ hr(?: \d+ min)?$""").matches(part) -> part.replace(" hr", " h")
                else -> part
            }
        }
    }
    return null
}

fun localized(context: android.content.Context, text: String): String =
    if (context.resources.configuration.locales[0].language == "es") {
        val leading = text.takeWhile(Char::isWhitespace)
        val trailing = text.takeLastWhile(Char::isWhitespace)
        leading + translated(context, text.trim()) + trailing
    } else text

@Composable
private fun translated(text: String): String = localized(androidx.compose.ui.platform.LocalContext.current, text)

@Composable
fun SpanishText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = androidx.compose.material3.LocalTextStyle.current,
    autoSize: TextAutoSize? = null,
) {
    MaterialText(
        text = translated(text),
        modifier = modifier,
        color = color,
        autoSize = autoSize,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style,
    )
}

@Composable
fun SpanishText(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = androidx.compose.material3.LocalTextStyle.current,
    autoSize: TextAutoSize? = null,
) {
    MaterialText(
        text = text,
        modifier = modifier,
        color = color,
        autoSize = autoSize,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        fontFamily = fontFamily,
        letterSpacing = letterSpacing,
        textDecoration = textDecoration,
        textAlign = textAlign,
        lineHeight = lineHeight,
        overflow = overflow,
        softWrap = softWrap,
        maxLines = maxLines,
        minLines = minLines,
        onTextLayout = onTextLayout,
        style = style,
    )
}

@Composable
fun localizedLabel(text: String): String =
    localized(androidx.compose.ui.platform.LocalContext.current, text)
