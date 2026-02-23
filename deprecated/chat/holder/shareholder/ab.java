package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab extends BaseShareViewHolder implements View.OnAttachStateChangeListener, com.xunmeng.pinduoduo.chat.biz.c.m {
    private ViewGroup ab;
    private View ac;
    private TextView ad;
    private ImageView ae;
    private TextView af;
    private View ag;
    private View ah;
    private ImageView ai;
    private ImageView aj;
    private long Z = 0;
    private final com.xunmeng.pinduoduo.chat.biz.c.a aa = new com.xunmeng.pinduoduo.chat.biz.c.a();
    private boolean ak = false;
    private boolean al = false;

    public void f() {
        this.al = false;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ab, bb.f14097a);
    }

    public void g() {
        this.al = true;
        this.aa.i(false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.ak = true;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ab, bd.f14099a);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.ak = false;
        this.aa.i(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ClickAction R(JsonObject jsonObject) {
        return (ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject, ClickAction.class);
    }

    private void am(final Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, final ClickAction clickAction) {
        if (clickAction != null && !com.xunmeng.pinduoduo.util.aa.a()) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(message, clickAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.ba

                /* renamed from: a  reason: collision with root package name */
                private final Message f14096a;
                private final ClickAction b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a) obj).b(this.f14096a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14096a = message;
                    this.b = clickAction;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.c.m
    public void a(long j) {
        if (j == this.Z) {
            if (this.ak && !this.al) {
                if (this.aa.e) {
                    this.aa.h();
                    return;
                }
                this.aa.f(this.ab);
                this.aa.f9072a = this.aj;
                this.aa.g();
                return;
            }
            this.aa.i(!this.al);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.c.m
    public void b(long j) {
        if (j == this.Z) {
            this.aa.i(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.c.m
    public boolean c(long j) {
        return this.aa.k();
    }

    public void h() {
        this.aa.j();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ab, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bc

            /* renamed from: a  reason: collision with root package name */
            private final ab f14098a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f14098a.j((ViewGroup) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14098a = this;
            }
        });
    }

    public void d(View view) {
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f09074a);
        this.ab = viewGroup;
        viewGroup.addOnAttachStateChangeListener(this);
        this.ai = (ImageView) view.findViewById(R.id.pdd_res_0x7f091c50);
        this.aj = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c6e);
        this.ac = view.findViewById(R.id.pdd_res_0x7f0904ce);
        this.ad = (TextView) view.findViewById(R.id.pdd_res_0x7f0918d4);
        this.ae = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ac7);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f0918d5);
        this.ag = view.findViewById(R.id.pdd_res_0x7f090729);
        this.ah = view.findViewById(R.id.pdd_res_0x7f09075f);
    }

    public void e(final Message message, int i, final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        this.Z = com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId());
        String str = (String) m.b.a(message).g(ac.f14045a).g(ad.f14046a).g(ao.f14057a).g(az.f14068a).b();
        String str2 = (String) m.b.a(message).g(be.f14100a).g(bf.f14101a).g(bg.f14102a).g(bh.f14103a).b();
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ad, str);
            GlideUtils.with(this.ae.getContext()).load("https://img.pddpic.com/a/chat-lego/242f1a29-2730-4d0b-bbe1-4b80874bad93.png.slim.png").into(this.ae);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ac, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ac, 8);
        }
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, str2);
            this.af.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ah, 0);
        } else {
            this.af.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ag, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.ah, 8);
        }
        JsonObject jsonObject = (JsonObject) m.b.a(message).g(bi.f14104a).g(bj.f14105a).g(ae.f14047a).g(af.f14048a).b();
        final ClickAction clickAction = (ClickAction) m.b.a(message).g(am.f14055a).g(an.f14056a).g(ap.f14058a).g(aq.f14059a).g(ar.f14060a).b();
        GlideUtils.with(this.ai.getContext()).load((String) m.b.a(jsonObject).g(ak.f14053a).g(al.f14054a).b()).into(this.ai);
        GlideUtils.with(this.aj.getContext()).load("https://img.pddpic.com/a/chat-lego/4ebe4609-1e06-4da7-9e07-096372c3522a.png.slim.png").into(this.aj);
        this.ab.setOnClickListener(new View.OnClickListener(this, message, aVar, clickAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.as

            /* renamed from: a  reason: collision with root package name */
            private final ab f14061a;
            private final Message b;
            private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a c;
            private final ClickAction d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14061a.Q(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14061a = this;
                this.b = message;
                this.c = aVar;
                this.d = clickAction;
            }
        });
        this.ai.setOnClickListener(new View.OnClickListener(this, message, aVar, clickAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.at

            /* renamed from: a  reason: collision with root package name */
            private final ab f14062a;
            private final Message b;
            private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a c;
            private final ClickAction d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14062a.P(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14062a = this;
                this.b = message;
                this.c = aVar;
                this.d = clickAction;
            }
        });
        this.aj.setOnClickListener(new View.OnClickListener(this, message, aVar, clickAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.au

            /* renamed from: a  reason: collision with root package name */
            private final ab f14063a;
            private final Message b;
            private final com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a c;
            private final ClickAction d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f14063a.O(this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14063a = this;
                this.b = message;
                this.c = aVar;
                this.d = clickAction;
            }
        });
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(jsonObject).g(av.f14064a).g(aw.f14065a).c(1));
        int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(jsonObject).g(ax.f14066a).g(ay.f14067a).c(1));
        this.aa.c = (String) m.b.a(jsonObject).g(ag.f14049a).g(ah.f14050a).b();
        this.aa.b = (String) m.b.a(jsonObject).g(ai.f14051a).g(aj.f14052a).b();
        com.xunmeng.pinduoduo.chat.biz.c.a aVar2 = this.aa;
        if (b2 == 1) {
            z = true;
        }
        aVar2.d = z;
        if (b == 1) {
            com.xunmeng.pinduoduo.chat.biz.c.l.c().d(com.xunmeng.pinduoduo.aop_defensor.l.q(this.ab.getContext()), this.Z, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.chat.biz.c.l.c().f(com.xunmeng.pinduoduo.aop_defensor.l.q(viewGroup.getContext()));
        viewGroup.removeOnAttachStateChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, ClickAction clickAction, View view) {
        am(message, aVar, clickAction);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, ClickAction clickAction, View view) {
        am(message, aVar, clickAction);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, ClickAction clickAction, View view) {
        am(message, aVar, clickAction);
    }
}
