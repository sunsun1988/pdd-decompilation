package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.FoldingConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends Trackable<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> {
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ FoldingConversation b(Object obj) {
        if (obj instanceof FoldingConversation) {
            return (FoldingConversation) obj;
        }
        return null;
    }

    public void a(BaseFragment baseFragment) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072VU", "0");
        if (baseFragment == null) {
            return;
        }
        EventTrackSafetyUtils.with(baseFragment.getContext()).pageElSn(7884723).impr().track();
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(this.c).g(f.f10305a).g(g.f10306a).g(h.f10307a).c(0)) > 0) {
            EventTrackSafetyUtils.with(baseFragment.getContext()).pageElSn(7884724).impr().track();
        }
    }

    public e(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar) {
        super(eVar);
        this.c = eVar;
    }
}
