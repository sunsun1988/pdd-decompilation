package com.xunmeng.pinduoduo.effectservice_cimpl;

import com.xunmeng.pinduoduo.effect_plgx.EHttpCall;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.c.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectServiceCImpl implements com.xunmeng.pinduoduo.effectservice.c.b {

    /* renamed from: a  reason: collision with root package name */
    private final c f14568a = new a();

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long get240WhiteListBizId() {
        String configuration = External.instance.configuration().getConfiguration("effect_service.240_dense_model_live_bizid", null);
        if (External.instance.appTool().isHtj()) {
            long j = 30;
            if (configuration != null) {
                try {
                    j = Long.parseLong(configuration);
                } catch (Throwable unused) {
                    return 30L;
                }
            }
            ELogger logger = External.instance.logger();
            logger.d("effect.service_cimpl.EffectServiceCImpl", "get240WhiteListBizId() htj called " + j);
            return j;
        }
        long j2 = 5;
        if (configuration != null) {
            try {
                j2 = Long.parseLong(configuration);
            } catch (Throwable unused2) {
                return 5L;
            }
        }
        ELogger logger2 = External.instance.logger();
        logger2.d("effect.service_cimpl.EffectServiceCImpl", "get240WhiteListBizId() online called " + j2);
        return j2;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long get240WhiteListTestId() {
        String configuration = External.instance.configuration().getConfiguration("effect_service.240_dense_model_live_test_id", null);
        if (External.instance.appTool().isHtj()) {
            long j = 48;
            if (configuration != null) {
                try {
                    j = Long.parseLong(configuration);
                } catch (Throwable unused) {
                    return 48L;
                }
            }
            ELogger logger = External.instance.logger();
            logger.d("effect.service_cimpl.EffectServiceCImpl", "get240WhiteListTestId() htj called " + j);
            return j;
        }
        long j2 = 11;
        if (configuration != null) {
            try {
                j2 = Long.parseLong(configuration);
            } catch (Throwable unused2) {
                return 11L;
            }
        }
        ELogger logger2 = External.instance.logger();
        logger2.d("effect.service_cimpl.EffectServiceCImpl", "get240WhiteListTestId() online called " + j2);
        return j2;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getApi240WhiteListUrl() {
        return getApiDomain() + "/api/surfer/device/gray";
    }

    public String getApiEffectResourceUrl() {
        return getApiDomain() + "/api/dipper/material/materials";
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getApplicationId() {
        return External.instance.appTool().application().getPackageName();
    }

    public String getCacheDir() {
        return External.instance.storage().getFilesDir().getAbsolutePath();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long getChangeFaceAuthAbBizId() {
        if (External.instance.appTool().isHtj()) {
            return 22L;
        }
        return 5L;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long getChangeFaceAuthAbTestId() {
        if (External.instance.appTool().isHtj()) {
            return 31L;
        }
        return 13L;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long getChangeFaceAuthBizId() {
        External.instance.logger().d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthBizId() called");
        String configuration = External.instance.configuration().getConfiguration("effect_service.change_face_bizid", null);
        if (External.instance.appTool().isHtj()) {
            long j = 31;
            if (configuration != null) {
                try {
                    j = Long.parseLong(configuration);
                } catch (Throwable unused) {
                    ELogger logger = External.instance.logger();
                    logger.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthBizId() htj result 31");
                    return 31L;
                }
            }
            ELogger logger2 = External.instance.logger();
            logger2.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthBizId() htj called " + j);
            return j;
        }
        long j2 = 13;
        if (configuration != null) {
            try {
                j2 = Long.parseLong(configuration);
            } catch (Throwable unused2) {
                ELogger logger3 = External.instance.logger();
                logger3.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthBizId() online result 13");
                return 13L;
            }
        }
        ELogger logger4 = External.instance.logger();
        logger4.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthBizId() online called " + j2);
        return j2;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public long getChangeFaceAuthTestId() {
        External.instance.logger().d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthTestId() called");
        String configuration = External.instance.configuration().getConfiguration("effect_service.change_face_test_id", null);
        if (External.instance.appTool().isHtj()) {
            long j = 49;
            if (configuration != null) {
                try {
                    j = Long.parseLong(configuration);
                } catch (Throwable unused) {
                    ELogger logger = External.instance.logger();
                    logger.e("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthTestId() htj result 49");
                    return 49L;
                }
            }
            ELogger logger2 = External.instance.logger();
            logger2.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthTestId() htj called " + j);
            return j;
        }
        long j2 = 23;
        if (configuration != null) {
            try {
                j2 = Long.parseLong(configuration);
            } catch (Throwable unused2) {
                ELogger logger3 = External.instance.logger();
                logger3.e("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthTestId() online result 23");
                return 23L;
            }
        }
        ELogger logger4 = External.instance.logger();
        logger4.d("effect.service_cimpl.EffectServiceCImpl", "getChangeFaceAuthTestId() online called " + j2);
        return j2;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.c
    public void requestServerData(String str, String str2, boolean z, long j, final com.xunmeng.pinduoduo.effectservice.c.a<String> aVar) {
        External.instance.httpCall().requestServerData(str, str2, z, j, new EHttpCall.HttpCallback() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.EffectServiceCImpl.1
            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onFailure(Exception exc) {
                External.instance.logger().i("effect.service_cimpl.EffectServiceCImpl", "loadEffectTabList onFailure");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(-1, com.pushsdk.a.d);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseError(int i, String str3) {
                ELogger logger = External.instance.logger();
                logger.e("effect.service_cimpl.EffectServiceCImpl", "loadEffectTabList onResponseError() called with: code = [" + i + "], err = [" + str3 + "]");
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseError(i, str3);
                }
            }

            @Override // com.xunmeng.pinduoduo.effect_plgx.EHttpCall.HttpCallback
            public void onResponseSuccess(int i, String str3) {
                com.xunmeng.pinduoduo.effectservice.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onResponseSuccess(i, str3);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.c
    public void requestServerData(HashMap<String, String> hashMap, String str, boolean z, com.xunmeng.pinduoduo.effectservice.c.a<String> aVar) {
        this.f14568a.requestServerData(hashMap, str, z, aVar);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public boolean clearCacheForOnce() {
        return b.k();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getApiDomain() {
        if (com.xunmeng.pinduoduo.effectservice_cimpl.d.a.a()) {
            return "https://dipper-api.goodsth.a.test.pdd.net";
        }
        return External.instance.networkParam().getApiDomain();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getApiEffectResourceUrlWithoutAuth() {
        String apiDomain = getApiDomain();
        if (com.xunmeng.pinduoduo.effect.e_component.b.a.d("effect.draw_time_open")) {
            apiDomain = "https://dipper-api.goodsth.a.test.pdd.net";
        }
        return apiDomain + "/api/dipper/material/query";
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getApiEffectTabListUrl() {
        String apiDomain = getApiDomain();
        if (com.xunmeng.pinduoduo.effect.e_component.b.a.d("effect.draw_time_open")) {
            apiDomain = "https://dipper-api.goodsth.a.test.pdd.net";
        }
        return apiDomain + "/api/dipper/material/tabs";
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getBizTypeCachedEffectList(int i) {
        return b.j(i);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getCacheBizTypeResourceMap(int i) {
        return b.h(i);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public int getCacheChangeFaceAbResult() {
        return b.e();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public int getCacheChangeFaceResult() {
        return b.c();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public String getResourceMap() {
        return b.a();
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public void cacheChangeFaceAbResult(int i) {
        b.f(i);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public void cacheChangeFaceResult(int i) {
        b.d(i);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public void cacheResourceMap(String str) {
        b.b(str);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public void cacheBizTypeEffectList(int i, String str) {
        b.i(i, str);
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.b
    public void cacheBizTypeResourceMap(int i, String str) {
        b.g(i, str);
    }
}
