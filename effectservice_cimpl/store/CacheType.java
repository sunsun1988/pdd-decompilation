package com.xunmeng.pinduoduo.effectservice_cimpl.store;

import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public enum CacheType {
    AYSNC_CACHE("effect_aysnc_cache_mmkv"),
    APP_CACHE("effect_app_cache_mmkv"),
    EFFECT_CACHE("effect_cache_mmkv"),
    PROCESS_CACHE("effect_process_cache_mmkv"),
    PERMANENT_CACHE("effect_permanent_cache_mmkv");
    
    private static final String TAG = g.a("CacheType");
    private String name;

    public void clearCache() {
        External.instance.MMKV(moduleName()).clear();
    }

    public boolean enableCache() {
        ELogger logger = External.instance.logger();
        String str = TAG;
        logger.i(str, "enableCache() called with: cacheType = [" + name() + "]");
        return External.instance.ab().isFlowControl(name(), true);
    }

    CacheType(String str) {
        this.name = str;
    }

    public String moduleName() {
        return this.name;
    }
}
