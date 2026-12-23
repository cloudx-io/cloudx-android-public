package io.cloudx.demo.demoapp.ui.screens

import io.cloudx.demo.demoapp.DemoApplication

class RewardedFragment : FullscreenAdFragment() {

    override fun adControls(app: DemoApplication): AdControls =
        app.rewardedAd.let { AdControls(it::load, it::show) }
}
