package com.mobile.ads

object AdMobConfig {
    const val TEST_BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/6300978111"
    const val TEST_INTERSTITIAL_AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712"
    const val TEST_REWARDED_AD_UNIT_ID = "ca-app-pub-3940256099942544/5224354917"
    const val TEST_NATIVE_ADVANCED_AD_UNIT_ID = "ca-app-pub-3940256099942544/2247696110"

    private const val USE_TEST_ADS = true

    val bannerAdUnitId: String get() = if (USE_TEST_ADS) TEST_BANNER_AD_UNIT_ID else TODO("Set production banner ad unit ID")
    val interstitialAdUnitId: String get() = if (USE_TEST_ADS) TEST_INTERSTITIAL_AD_UNIT_ID else TODO("Set production interstitial ad unit ID")
    val rewardedAdUnitId: String get() = if (USE_TEST_ADS) TEST_REWARDED_AD_UNIT_ID else TODO("Set production rewarded ad unit ID")
    val nativeAdUnitId: String get() = if (USE_TEST_ADS) TEST_NATIVE_ADVANCED_AD_UNIT_ID else TODO("Set production native ad unit ID")

    val BANNER_ALLOWED_ROUTES: Set<String> = emptySet()

    fun isBannerAllowedOn(route: String): Boolean = false
}
