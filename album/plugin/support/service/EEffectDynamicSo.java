package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.effect_core_api.foundation.k;
import com.xunmeng.effect_core_api.foundation.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EEffectDynamicSo {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface SO_Callback {
        void onFailed(String str, String str2);

        void onReady(String str);
    }

    public static EEffectDynamicSo getInstance() {
        return new EEffectDynamicSo();
    }

    public void checkAndFetchSo(List<String> list, final SO_Callback sO_Callback, boolean z) {
        d.a().dynamicSO().b(list, new k.a() { // from class: com.xunmeng.pinduoduo.album.plugin.support.service.EEffectDynamicSo.1
            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onFailed(String str, String str2) {
                sO_Callback.onFailed(str, str2);
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onReady(String str) {
                sO_Callback.onReady(str);
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onLocalSoCheckEnd(boolean z2, List list2) {
                l.a(this, z2, list2);
            }
        }, z);
    }
}
