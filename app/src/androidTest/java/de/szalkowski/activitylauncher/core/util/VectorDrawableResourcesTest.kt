package de.szalkowski.activitylauncher.core.util

import android.content.Context
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import de.szalkowski.activitylauncher.R
import de.szalkowski.activitylauncher.presentation.common.SwipeToDeleteCallback
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VectorDrawableResourcesTest {

    private val context = ApplicationProvider.getApplicationContext<Context>()

    @Test
    fun codeLoadedVectorDrawablesResolveThroughAppCompat() {
        listOf(
            R.drawable.ic_delete,
            R.drawable.ic_favorite,
            R.drawable.ic_favorite_border,
        ).forEach { resId ->
            assertNotNull(
                "Drawable $resId should resolve on all supported API levels",
                AppCompatResources.getDrawable(context, resId),
            )
        }
    }

    @Test
    fun swipeToDeleteCallbackCanBeConstructed() {
        val callback =
            object : SwipeToDeleteCallback(context) {
                override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) = Unit
            }

        assertNotNull(callback)
    }
}
