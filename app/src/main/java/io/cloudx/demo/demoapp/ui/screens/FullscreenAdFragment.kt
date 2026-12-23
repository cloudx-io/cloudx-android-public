package io.cloudx.demo.demoapp.ui.screens

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import io.cloudx.demo.demoapp.DemoApplication
import io.cloudx.demo.demoapp.R
import io.cloudx.demo.demoapp.ui.log.setupLogListView

/**
 * Load and Show buttons over the log list for one fullscreen sample from the `ads` package. The
 * sample belongs to [DemoApplication], so it outlives this screen and keeps a loaded ad for the
 * next visit.
 */
abstract class FullscreenAdFragment : Fragment(R.layout.fragment_fullscreen_ad) {

    /** The two calls the screen makes on its sample. */
    protected class AdControls(
        val load: () -> Unit,
        val show: (Activity) -> Unit,
    )

    /** Returns the controls of this screen's sample, which [app] holds for the life of the app. */
    protected abstract fun adControls(app: DemoApplication): AdControls

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val ad = adControls(requireActivity().application as DemoApplication)
        view.findViewById<Button>(R.id.btn_load).setOnClickListener { ad.load() }
        view.findViewById<Button>(R.id.btn_show).setOnClickListener { ad.show(requireActivity()) }
        setupLogListView(view.findViewById(R.id.log_list))
    }
}
