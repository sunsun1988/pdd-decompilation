package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b;

import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.au;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.RoundedCornerConstraintLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends BaseShareViewHolder {
    private RoundedCornerConstraintLayout f;
    private FrameLayout g;
    private a h;
    private View i;
    private TextView j;
    private int k;

    private void L() {
        int e;
        FrameLayout frameLayout = this.g;
        if (frameLayout == null || this.k == (e = com.xunmeng.pinduoduo.chat.foundation.utils.c.e(frameLayout.getContext()))) {
            return;
        }
        com.xunmeng.pinduoduo.chat.foundation.utils.c.c(this.f);
        com.xunmeng.pinduoduo.chat.foundation.utils.c.c(this.g);
        this.k = e;
        this.h.b = e;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void D() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.h, x.f14093a);
    }

    public void b() {
        m.b.a(this.h).f(y.f14094a);
    }

    private void M(Message message) {
        if (au.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message)) && message.getLstMessage().isShowAuto()) {
            String showAutoHint = message.getLstMessage().getShowAutoHint();
            if (TextUtils.isEmpty(showAutoHint)) {
                showAutoHint = ImString.getString((int) R.string.app_chat_robot_reply);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, showAutoHint);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void C(View view, Message message, Boolean bool) {
        Integer num = (Integer) m.a.a(message).g(r.f14087a).g(s.f14088a).g(t.f14089a).g(u.f14090a).g(v.f14091a).g(w.f14092a).b();
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 1 && (view instanceof ConstraintLayout)) {
            view.setBackgroundResource(R.color.pdd_res_0x7f060089);
        }
    }

    public void a(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        boolean z;
        L();
        this.h.f(message, aVar);
        this.h.h(this.r);
        this.g.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b.q

            /* renamed from: a  reason: collision with root package name */
            private final p f14086a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14086a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14086a = this;
            }
        });
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a a2 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message));
        int i = 0;
        if (a2 != null && a2.d()) {
            z = true;
        } else {
            z = false;
        }
        RoundedCornerConstraintLayout roundedCornerConstraintLayout = this.f;
        if (this.r) {
            i = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#4d000000");
        } else if (!z) {
            i = -1;
        }
        roundedCornerConstraintLayout.setBackgroundColor(i);
        z(this.g, message, 2);
        M(message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            this.h.i();
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void t(View view) {
        super.t(view);
        this.f = (RoundedCornerConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09049a);
        this.g = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09072a);
        this.i = view.findViewById(R.id.pdd_res_0x7f090499);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f09193b);
        a aVar = new a();
        this.h = aVar;
        aVar.g(false);
        this.h.f14070a = this.g;
        this.h.e(this.g);
        L();
    }
}
