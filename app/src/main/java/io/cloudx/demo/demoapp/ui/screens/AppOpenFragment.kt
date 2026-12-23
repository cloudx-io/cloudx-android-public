package io.cloudx.demo.demoapp.ui.screens

import io.cloudx.demo.demoapp.DemoApplication

class AppOpenFragment : FullscreenAdFragment() {

    override fun adControls(app: DemoApplication): AdControls =
        app.appOpenAd.let { AdControls(it::load, it::show) }
}
