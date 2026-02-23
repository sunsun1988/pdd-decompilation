package com.xunmeng.pinduoduo.lego.service;

import android.os.Bundle;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILegoPreloadService extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(String str);
    }

    c findLDSCache(String str);

    void preloadLDS(String str);

    boolean preloadLDSForCS(String str, String str2);

    String preloadLDSForRouter(String str, Bundle bundle);

    void preloadLDSWithCallback(String str, a aVar);

    void preloadSubLibWithBundleCache(String str, k<Boolean> kVar);
}
