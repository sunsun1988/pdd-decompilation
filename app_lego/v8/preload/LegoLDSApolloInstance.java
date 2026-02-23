package com.xunmeng.pinduoduo.app_lego.v8.preload;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public enum LegoLDSApolloInstance {
    LEGO_FIX_CACLE_DIRECT_LOAD("ab_lego_android_fix_cache_direct_load_7010", false),
    LEGO_CLOSE_POPUP_WHEN_RESET("ab_lego_android_close_popup_when_reset_6960", false),
    LEGO_LDS_CACHE_LOAD_ENABLE("ab_lego_android_cache_load_enable_6630", true);
    
    private boolean defaultValue;
    private String key;

    public boolean isOn() {
        return com.xunmeng.pinduoduo.lego.v8.utils.k.d(this.key, this.defaultValue);
    }

    LegoLDSApolloInstance(String str, boolean z) {
        this.defaultValue = false;
        this.key = str;
        this.defaultValue = z;
    }

    public static boolean isOn(String str, boolean z) {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().d(str, z);
    }
}
