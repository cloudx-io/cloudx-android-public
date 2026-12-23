package io.cloudx.demo.demoapp.ui.screens

import io.cloudx.demo.demoapp.DemoApplication

class InterstitialFragment : FullscreenAdFragment() {

    override fun adControls(app: DemoApplication): AdControls =
        app.interstitialAd.let { AdControls(it::load, it::show) }
}
