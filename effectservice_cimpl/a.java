package com.xunmeng.pinduoduo.effectservice_cimpl;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.effect_plgx.EHttpCall;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.c.c;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import com.xunmeng.pinduoduo.effectservice_cimpl.store.CacheType;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14570a = g.a("CacheDEffectServiceCImpl");
    public com.xunmeng.pinduoduo.effectservice_cimpl.store.a<String> b = new com.xunmeng.pinduoduo.effectservice_cimpl.store.c();

    private void c(final HashMap<String, String> hashMap, final String str, boolean z, final com.xunmeng.pinduoduo.effectservice.c.a<String> aVar) {
        External.instance.httpCall().requestServerData(hashMap, str, z, new EHttpCall.HttpCallback() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.a.1
            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onFailure(Exception exc) {
                External.instance.logger().e(a.f14570a, "requestServerData onFailure", exc);
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(-1, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseError(int i, String str2) {
                External.instance.logger().e(a.f14570a, "requestServerData onResponseError");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(i, str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseSuccess(int i, String str2) {
                External.instance.logger().i(a.f14570a, "requestServerData onResponseSuccess");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseSuccess(i, str2);
                }
                if (i == 200) {
                    ELogger logger = External.instance.logger();
                    String str3 = a.f14570a;
                    logger.i(str3, "refresh cache requestServerData onResponseSuccess  " + str2);
                    a.this.b.a(hashMap.toString(), str, str2);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.c
    public void requestServerData(final String str, final String str2, boolean z, long j, final com.xunmeng.pinduoduo.effectservice.c.a<String> aVar) {
        ELogger logger = External.instance.logger();
        String str3 = f14570a;
        logger.i(str3, "requestServerData() called with: param = [" + str + "], url = [" + str2 + "], callbackOnMain = [" + z + "], requestTimeout = [" + j + "], callBack = [" + aVar + "]");
        String b = this.b.b(str, str2);
        if (!TextUtils.isEmpty(b)) {
            if (aVar != null) {
                aVar.onResponseSuccess(CommandConfig.VIDEO_DUMP, b);
                ELogger logger2 = External.instance.logger();
                logger2.i(str3, "requestServerData() cachedResponse called with: param = [" + str + "], url = [" + str2 + "], cachedResponse = [" + b + "]");
                return;
            }
            return;
        }
        External.instance.httpCall().requestServerData(str, str2, z, j, new EHttpCall.HttpCallback() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.a.2
            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onFailure(Exception exc) {
                External.instance.logger().i(a.f14570a, "loadEffectTabList onFailure");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(-1, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseError(int i, String str4) {
                External.instance.logger().e(a.f14570a, "loadEffectTabList onResponseError");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(i, str4);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseSuccess(int i, String str4) {
                ELogger logger3 = External.instance.logger();
                String str5 = a.f14570a;
                logger3.i(str5, "onResponseSuccess() called with: code = [" + i + "], response = [" + str4 + "]");
                if (i == 200) {
                    a.this.b.a(str, str2, str4);
                }
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseSuccess(i, str4);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.c
    public void requestServerData(HashMap<String, String> hashMap, String str, boolean z, com.xunmeng.pinduoduo.effectservice.c.a<String> aVar) {
        ELogger logger = External.instance.logger();
        String str2 = f14570a;
        logger.i(str2, "requestServerData: url =%s, param=%s", str, hashMap);
        String b = this.b.b(hashMap.toString(), str);
        if (!TextUtils.isEmpty(b)) {
            if (aVar != null) {
                aVar.onResponseSuccess(CommandConfig.VIDEO_DUMP, b);
                ELogger logger2 = External.instance.logger();
                logger2.i(str2, "requestServerData() cachedResponse called with: param = [" + hashMap + "], url = [" + str + "], cachedResponse = [" + b + "]");
                if (CacheType.AYSNC_CACHE.enableCache()) {
                    c(hashMap, str, z, null);
                    return;
                }
                return;
            }
            return;
        }
        c(hashMap, str, z, aVar);
    }
}
