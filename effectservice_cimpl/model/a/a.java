package com.xunmeng.pinduoduo.effectservice_cimpl.model.a;

import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.entity.EffectResource;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import com.xunmeng.pinduoduo.effectservice_cimpl.service.DefaultEffectService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {
    private static final String c = g.a("PreloadResourceInterceptor");
    private final boolean d = External.instance.ab().isFlowControl("ab_effect_open_res_predownload_6460", true);
    private final com.xunmeng.pinduoduo.effectservice.service.b e = new DefaultEffectService();

    private ELogger f() {
        return External.instance.logger();
    }

    private boolean g(long j) {
        if (j > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c
    public boolean b(VideoEffectData videoEffectData) {
        EffectResource effectResource = videoEffectData.getEffectResource();
        if (effectResource != null && effectResource.isNeedDownload()) {
            long expiredTime = effectResource.getExpiredTime();
            if (g(expiredTime)) {
                if (expiredTime > System.currentTimeMillis()) {
                    ELogger f = f();
                    String str = c;
                    f.i(str, "isOpenResPreDownload  success = [" + videoEffectData.getTitle() + "]      [" + videoEffectData.getResourceUrl() + "]");
                    this.e.loadResource(videoEffectData.getResourceUrl(), videoEffectData.getTabId(), videoEffectData.getId(), null);
                    return false;
                }
                ELogger f2 = f();
                String str2 = c;
                f2.e(str2, "isOpenResPreDownload fail = [" + videoEffectData.getTitle() + "]   has expired ");
                return false;
            }
            ELogger f3 = f();
            String str3 = c;
            f3.i(str3, "isOpenResPreDownload success has no expired = [" + videoEffectData.getTitle() + "]      [" + videoEffectData.getResourceUrl() + "]");
            this.e.loadResource(videoEffectData.getResourceUrl(), videoEffectData.getTabId(), videoEffectData.getId(), null);
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c
    public boolean a() {
        return this.d;
    }
}
