package app.bloodytube.ui.now

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import app.bloodytube.data.Account
import app.bloodytube.data.Keep
import app.bloodytube.data.YouTube
import app.bloodytube.engine.Track
import app.bloodytube.engine.Trouble
import app.bloodytube.ui.localized
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/** Likes outlive the page, so closing it at once does not lose one. */
internal object Likes {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    @Composable
    fun has(id: String): Boolean {
        val all by Keep.likedSongs.collectAsState()
        return all.any { it.id == id }
    }

    fun set(context: Context, track: Track, on: Boolean) {
        Keep.likeSong(track, on)
        if (!Account.signedIn) return
        val app = context.applicationContext
        scope.launch {
            try { YouTube.rate(track.id, on) } catch (e: CancellationException) { throw e } catch (e: Exception) {
                if (Keep.likedSongs.value.any { it.id == track.id } == on) Keep.likeSong(track, !on)
                Toast.makeText(app, localized(app, (e as? Trouble)?.message ?: "YouTube did not save this like"), Toast.LENGTH_LONG).show()
            }
        }
    }
}

internal fun share(context: Context, id: String) {
    val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, "https://music.youtube.com/watch?v=$id")
    context.startActivity(Intent.createChooser(send, null))
}
