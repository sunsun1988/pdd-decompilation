package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard;

import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.LegoCardContext;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.props.LegoCardProps;
import com.xunmeng.pinduoduo.widget.RoundedCornerConstraintLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj extends BaseShareViewHolder {
    private RoundedCornerConstraintLayout P;
    private FrameLayout Q;
    private a R;
    private a S;
    private LegoCardContext T;
    private LegoCardProps U;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.e V;

    private void W(Message message, int i) {
        int i2;
        this.R.h = this.T.selfUid;
        this.R.n(message, this.T.clickAction);
        this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.az

            /* renamed from: a  reason: collision with root package name */
            private final aj f14236a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14236a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14236a = this;
            }
        });
        this.R.p(this.r);
        RoundedCornerConstraintLayout roundedCornerConstraintLayout = this.P;
        if (this.r) {
            i2 = com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#4d000000");
        } else {
            i2 = -1;
        }
        roundedCornerConstraintLayout.setBackgroundColor(i2);
        C(this.P, message, null);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void D() {
        this.R.s();
    }

    public void b(Message message, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.S == null) {
            a aVar = new a(5);
            this.S = aVar;
            aVar.c = this.Q;
            this.S.k(viewGroup);
        }
        if (TextUtils.isEmpty((String) m.b.a(message).g(ak.f14221a).g(al.f14222a).g(at.f14230a).g(au.f14231a).g(av.f14232a).g(aw.f14233a).c(com.pushsdk.a.d))) {
            viewGroup.setVisibility(8);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_lego_attach_render_empty_5900", true)) {
                return;
            }
        } else {
            viewGroup.setVisibility(0);
        }
        this.S.m(false);
        this.S.e = this.U;
        this.S.f = this.T;
        this.S.g = this.V;
        this.S.h = (String) m.b.a(this.T).g(ax.f14234a).b();
        this.S.n(message, (com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) m.b.a(this.T).g(ay.f14235a).b());
    }

    public void c(LegoCardProps legoCardProps) {
        this.U = legoCardProps;
        this.R.e = legoCardProps;
    }

    public void d(LegoCardContext legoCardContext) {
        this.T = legoCardContext;
        this.R.f = legoCardContext;
    }

    public void e(final com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eVar) {
        this.V = eVar;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.R, new com.xunmeng.pinduoduo.chat.api.foundation.c(eVar) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.ar

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.e f14228a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((a) obj).g = this.f14228a;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14228a = eVar;
            }
        });
    }

    public void f() {
        m.b.a(this.R).f(as.f14229a);
    }

    public void g() {
        a aVar = this.R;
        if (aVar != null) {
            aVar.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void C(View view, Message message, Boolean bool) {
        Integer num = (Integer) m.a.a(message).g(ba.f14238a).g(am.f14223a).g(an.f14224a).g(ao.f14225a).g(ap.f14226a).g(aq.f14227a).b();
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 1 && (view instanceof ConstraintLayout)) {
            view.setBackgroundResource(R.color.pdd_res_0x7f060089);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            this.R.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        super.u(view, i);
        this.P = (RoundedCornerConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09049a);
        this.Q = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09072a);
        com.xunmeng.pinduoduo.chat.foundation.utils.c.c(this.P);
        com.xunmeng.pinduoduo.chat.foundation.utils.c.c(this.Q);
        a aVar = new a(1);
        this.R = aVar;
        aVar.m(false);
        this.R.c = this.Q;
        this.R.k(this.Q);
    }

    public void a(Message message, int i) {
        W(message, i);
    }
}
