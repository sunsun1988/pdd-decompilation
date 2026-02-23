package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder.AbsLegoDynamicHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder.LegoDynamicCenterHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.viewholder.LegoDynamicHolder;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<AbsLegoDynamicHolder> {
    private Map<String, Integer> x = new HashMap();
    private Map<Integer, Integer> y = new HashMap();
    private LegoCardContext z = new LegoCardContext();
    private int A = 0;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int l(int i) {
        if (this.y.containsKey(Integer.valueOf(i))) {
            return p.b((Integer) l.h(this.y, Integer.valueOf(i)));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public AbsLegoDynamicHolder n(ViewGroup viewGroup, int i) {
        this.z.clickAction = this;
        this.z.selfUid = this.f.pageProps.selfUserId;
        this.z.fragment = this.f.pageProps.fragment;
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int l = l(i);
        if (l(i) == 2) {
            return new LegoDynamicCenterHolder(this.f, from.inflate(R.layout.pdd_res_0x7f0c0132, viewGroup, false), l, this.z);
        }
        return new LegoDynamicHolder(this.f, from.inflate(R.layout.pdd_res_0x7f0c0126, viewGroup, false), l, this.z);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: j */
    public int e(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        String str = com.pushsdk.a.d + message.getType() + "_" + m(message) + "_" + message.getLstMessage().getTemplateName() + "_" + ((String) m.b.a(message).g(b.f12533a).g(c.f12534a).g(d.f12535a).g(e.f12536a).g(f.f12537a).g(g.f12538a).c(com.pushsdk.a.d));
        if (!this.x.containsKey(str)) {
            int a2 = bVar.a();
            l.I(this.x, str, Integer.valueOf(a2));
            l.I(this.y, Integer.valueOf(a2), Integer.valueOf(m(message)));
        }
        return p.b((Integer) l.h(this.x, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        int b = p.b((Integer) m.a.a(message).g(h.f12539a).g(i.f12540a).g(j.f12541a).g(k.f12542a).c(0));
        this.A = b;
        if (b == 1) {
            return 2;
        }
        return super.m(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<AbsLegoDynamicHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, asVar.p(), m(message));
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected boolean q() {
        return false;
    }
}
