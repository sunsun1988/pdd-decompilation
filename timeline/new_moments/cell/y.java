package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class y extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.az> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24248a;
    private final ImageView Q;
    private final TextView R;
    private final View S;
    private final TextView T;
    private Moment U;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l V;
    private final View.OnClickListener W;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.az azVar) {
        if (com.android.efix.d.c(new Object[]{azVar}, this, f24248a, false, 23558).f1422a) {
            return;
        }
        Moment moment = azVar.f22316a;
        this.U = moment;
        if (moment == null) {
            return;
        }
        Moment.Event event = moment.getEvent();
        if (event != null) {
            String desc = event.getDesc();
            if (!TextUtils.isEmpty(desc)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, desc);
                this.T.setVisibility(0);
            } else {
                this.T.setVisibility(8);
            }
            String addition = event.getAddition();
            if (!TextUtils.isEmpty(addition)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.R, addition);
                this.R.setVisibility(0);
            } else {
                this.R.setVisibility(8);
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.getPicUrl()).j(com.pushsdk.a.d)).into(this.Q);
        }
        this.S.setOnClickListener(this.W);
        this.V = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.S).b(this.U);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24248a, false, 23563);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(aa.f23888a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24248a, false, 23564);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ae

            /* renamed from: a  reason: collision with root package name */
            private final String f23892a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f23892a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23892a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24248a, false, 23565);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.af

            /* renamed from: a  reason: collision with root package name */
            private final String f23893a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f23893a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23893a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24248a, false, 23583);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ag

            /* renamed from: a  reason: collision with root package name */
            private final String f23894a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f23894a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23894a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24248a, false, 23602);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ah

            /* renamed from: a  reason: collision with root package name */
            private final String f23895a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f23895a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23895a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24248a, false, 23621);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ai

            /* renamed from: a  reason: collision with root package name */
            private final String f23896a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f23896a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23896a = str;
            }
        }).j(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view) {
        String str;
        boolean z;
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.U != null) {
            if (this.y == null) {
                str = "-1";
            } else {
                str = this.y.g();
            }
            Moment.Event event = this.U.getEvent();
            if (event != null && !TextUtils.isEmpty(event.getForwardUrl())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(event.getForwardUrl());
                if (url2ForwardProps != null) {
                    if (TextUtils.equals(url2ForwardProps.getType(), "pdd_orders")) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            if (url2ForwardProps.getProps() != null) {
                                jSONObject.put("type", com.xunmeng.pinduoduo.aop_defensor.k.a(url2ForwardProps.getProps()).getInt("type"));
                            }
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                        url2ForwardProps.setProps(jSONObject.toString());
                    }
                    String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U.getGoods()).h(ak.f23898a).j(com.pushsdk.a.d);
                    Map<String, String> map = null;
                    if (!TextUtils.isEmpty((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(aj.f23897a).j(com.pushsdk.a.d)) || !com.xunmeng.pinduoduo.social.common.util.ci.ag()) {
                        map = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.U).pageElSn(685220).append("goods_id", str2).click().track();
                    }
                    com.xunmeng.pinduoduo.router.e.a(view.getContext(), url2ForwardProps, map);
                    if (L_() && !TextUtils.equals(str, "-1")) {
                        com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", str, String.valueOf(685220), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(al.f23899a).h(ab.f23889a).j(com.pushsdk.a.d), str2, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(ac.f23890a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(ad.f23891a).j(com.pushsdk.a.d));
                        return;
                    }
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.router.e.x((Activity) view.getContext(), 0);
        }
    }

    public y(View view) {
        super(view);
        this.W = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.z

            /* renamed from: a  reason: collision with root package name */
            private final y f24249a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24249a.P(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24249a = this;
            }
        };
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ac6);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f0916bc);
        this.S = view.findViewById(R.id.pdd_res_0x7f0913d5);
    }
}
