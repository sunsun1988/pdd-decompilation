package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.as;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.viewholder.AbsLegoBuiltInHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.viewholder.LegoBuiltInCenterHolder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.viewholder.LegoBuiltInHolder;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a<AbsLegoBuiltInHolder> {
    private int u;
    private final Map<String, Integer> v = new HashMap();
    private final Map<Integer, Integer> w = new HashMap();

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a
    /* renamed from: j */
    public int e(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        String str = this.u + "_" + m(message) + "_" + message.getLstMessage().getTemplateName();
        if (!this.v.containsKey(str)) {
            int a2 = bVar.a();
            l.I(this.v, str, Integer.valueOf(a2));
            l.I(this.w, Integer.valueOf(a2), Integer.valueOf(m(message)));
        }
        return p.b((Integer) l.h(this.v, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int l(int i) {
        if (this.w.containsKey(Integer.valueOf(i))) {
            return p.b((Integer) l.h(this.w, Integer.valueOf(i)));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    public int m(Message message) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a a2 = b.a(this.u);
        if (a2 != null && a2.b()) {
            return 2;
        }
        return super.m(message);
    }

    public a(int i) {
        this.u = i;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected void o(as<AbsLegoBuiltInHolder> asVar, Message message, int i) {
        asVar.o().bindData(message, m(message), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    /* renamed from: t */
    public AbsLegoBuiltInHolder n(ViewGroup viewGroup, int i) {
        int l = l(i);
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (l == 2) {
            return new LegoBuiltInCenterHolder(this.f, from.inflate(R.layout.pdd_res_0x7f0c0132, viewGroup, false), this.u);
        }
        return new LegoBuiltInHolder(this.f, from.inflate(R.layout.pdd_res_0x7f0c0126, viewGroup, false), l, this.u);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a
    protected boolean q() {
        return false;
    }
}
