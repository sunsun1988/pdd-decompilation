package com.xunmeng.pinduoduo.social.mall.base.a;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.mall.entity.MallInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b extends c {
    protected final WeakReference<com.xunmeng.pinduoduo.social.mall.base.fragment.b.a> j;
    protected final WeakReference<PDDFragment> k;

    public com.xunmeng.pinduoduo.social.mall.base.fragment.b.a l() {
        return this.j.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.mall.base.a.c
    public PDDFragment m() {
        return this.k.get();
    }

    public void p(JSONObject jSONObject) {
        PLog.logI("Mall.BaseMallMomentAdapter", "handleLikeChange payload = " + JSONFormatUtils.toJson(jSONObject), "0");
        D(SectionEvent.obtain("EVENT_LIKE_CHANGE", jSONObject));
    }

    public void q(JSONObject jSONObject) {
        String str;
        String optString = jSONObject.optString("broadcast_sn");
        PLog.logI("Mall.BaseMallMomentAdapter", "handleCommentChange payload = " + JSONFormatUtils.toJson(jSONObject), "0");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        Iterator V = l.V(this.t);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.mall.a.h.a aVar = (com.xunmeng.pinduoduo.social.mall.a.h.a) V.next();
            if (aVar instanceof com.xunmeng.pinduoduo.social.mall.a.h.c) {
                MallMoment mallMoment = ((com.xunmeng.pinduoduo.social.mall.a.h.c) aVar).g;
                if (TextUtils.equals(mallMoment.getBroadcastSn(), optString)) {
                    MallInfo mallInfo = mallMoment.getMallInfo();
                    if (mallInfo != null) {
                        str = mallInfo.getMallId();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.social.mall.base.fragment.b.a l = l();
                    if (l != null) {
                        l.t(str, optString);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void r(MallMoment mallMoment) {
        PLog.logI("Mall.BaseMallMomentAdapter", "handleMomentChange broadcastSn = " + mallMoment.getBroadcastSn(), "0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("broadcast_sn", mallMoment.getBroadcastSn());
            jSONObject.put("new_mall_moment", mallMoment);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        D(SectionEvent.obtain("EVENT_MOMENT_CHANGE", jSONObject));
    }

    public b(com.xunmeng.pinduoduo.social.mall.a.e.c cVar, com.xunmeng.pinduoduo.social.mall.base.fragment.b.a aVar, PDDFragment pDDFragment) {
        super(cVar);
        this.j = new WeakReference<>(aVar);
        this.k = new WeakReference<>(pDDFragment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int n(com.xunmeng.pinduoduo.social.mall.a.h.c cVar) {
        cVar.b();
        this.t.add(cVar);
        this.u.add(cVar);
        l.I(this.v, cVar, new com.xunmeng.pinduoduo.social.mall.a.f.b(cVar, new com.xunmeng.pinduoduo.social.mall.a.g.a(this, cVar)));
        return cVar.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int o(com.xunmeng.pinduoduo.social.mall.a.h.a aVar) {
        aVar.b();
        this.t.add(aVar);
        return aVar.d();
    }
}
