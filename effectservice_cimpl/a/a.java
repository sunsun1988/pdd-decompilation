package com.xunmeng.pinduoduo.effectservice_cimpl.a;

import android.text.TextUtils;
import android.util.LruCache;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.effectservice.c.a<com.xunmeng.pinduoduo.effectservice.entity.c> {
    private static final String c = g.a("EffectResponseCallbackWrapper");
    private static LruCache<String, com.xunmeng.pinduoduo.effectservice.entity.c> f = new LruCache<>(30);
    private String d;
    private com.xunmeng.pinduoduo.effectservice.c.a e;

    public boolean a() {
        if (!TextUtils.isEmpty(this.d)) {
            com.xunmeng.pinduoduo.effectservice.entity.c cVar = f.get(this.d);
            if (this.e != null && cVar != null) {
                External.instance.logger().i(c, "responseWithCache key=%s", this.d);
                this.e.onResponseSuccess(CommandConfig.VIDEO_DUMP, cVar);
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.a
    /* renamed from: b */
    public void onResponseSuccess(int i, com.xunmeng.pinduoduo.effectservice.entity.c cVar) {
        if (!TextUtils.isEmpty(this.d) && cVar != null && cVar.a() != null && cVar.a().a() != null) {
            f.put(this.d, cVar);
        }
        com.xunmeng.pinduoduo.effectservice.c.a aVar = this.e;
        if (aVar != null) {
            aVar.onResponseSuccess(i, cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice.c.a
    public void onResponseError(int i, String str) {
        com.xunmeng.pinduoduo.effectservice.c.a aVar = this.e;
        if (aVar != null) {
            aVar.onResponseError(i, str);
        }
    }

    public a(String str, com.xunmeng.pinduoduo.effectservice.c.a aVar) {
        this.d = str;
        this.e = aVar;
    }

    private a() {
    }
}
