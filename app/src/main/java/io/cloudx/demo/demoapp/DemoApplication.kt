package io.cloudx.demo.demoapp

import android.app.Application
import io.cloudx.demo.demoapp.ads.AppOpenAd
import io.cloudx.demo.demoapp.ads.InterstitialAd
import io.cloudx.demo.demoapp.ads.RewardedAd

/**
 * Holds one ad object per fullscreen ad unit for the life of the app, as [InterstitialAd],
 * [RewardedAd] and [AppOpenAd] ask. Each is created the first time a screen asks for it, so
 * opening the app makes no SDK calls.
 */
class DemoApplication : Application() {

    val interstitialAd: InterstitialAd by lazy { InterstitialAd(this, DemoConfig.INTERSTITIAL_AD_UNIT_ID) }

    val rewardedAd: RewardedAd by lazy { RewardedAd(this, DemoConfig.REWARDED_AD_UNIT_ID) }

    val appOpenAd: AppOpenAd by lazy { AppOpenAd(this, DemoConfig.APP_OPEN_AD_UNIT_ID) }
}
