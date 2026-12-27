package com.mobile.ads

import android.app.Activity
import android.content.Context
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.nativead.NativeAd

object AdMobService {
    fun initialize(activity: Activity) {
        // Ads and consent pop-ups disabled for personal build
    }

    fun loadInterstitial(context: Context) {
        // Disabled
    }

    fun showInterstitialIfLoaded(activity: Activity, onClosed: () -> Unit = {}) {
        onClosed()
    }

    fun loadRewarded(context: Context) {
        // Disabled
    }

    val isRewardedAdReady: Boolean get() = true

    fun showRewardedIfLoaded(activity: Activity, onReward: () -> Unit, onClosed: () -> Unit = {}) {
        onReward()
        onClosed()
    }

    fun loadNativeAd(context: Context, onLoaded: (NativeAd) -> Unit, onFailed: (LoadAdError) -> Unit = {}) {
        // Disabled
    }
}
