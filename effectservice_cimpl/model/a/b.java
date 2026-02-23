package com.xunmeng.pinduoduo.effectservice_cimpl.model.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.entity.EffectResource;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements c {
    private static final String c = g.a("RenderAlbilityInterceptor");

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c
    public boolean b(VideoEffectData videoEffectData) {
        EffectResource effectResource = videoEffectData.getEffectResource();
        if (effectResource != null) {
            Iterator V = l.V(effectResource.getRequireRenderAbility());
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!External.instance.dynamicFeatureManager().isSupportFeature(str)) {
                    ELogger logger = External.instance.logger();
                    String str2 = c;
                    logger.e(str2, "remove title = " + videoEffectData.getTitle());
                    return true;
                }
                ELogger logger2 = External.instance.logger();
                String str3 = c;
                logger2.i(str3, videoEffectData.getTitle() + "  support  " + str);
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c
    public boolean a() {
        return true;
    }
}
