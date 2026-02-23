package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ib extends hp<com.xunmeng.pinduoduo.social.new_moments.a.y> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24067a;
    private final ImageView Q;
    private final View R;
    private final TextView S;
    private final TextView T;
    private Moment U;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l V;

    private void W(Moment.TextStyle textStyle, Moment.TextStyle textStyle2) {
        if (com.android.efix.d.c(new Object[]{textStyle, textStyle2}, this, f24067a, false, 23735).f1422a) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textStyle2).h(ih.f24073a).j(null);
        if (!TextUtils.isEmpty((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textStyle).h(id.f24069a).j(null)) && !TextUtils.isEmpty(str)) {
            this.S.setMaxLines(1);
            this.T.setMaxLines(1);
            return;
        }
        this.S.setMaxLines(2);
        this.T.setMaxLines(2);
    }

    private void X(TextView textView, Moment.TextStyle textStyle) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{textView, textStyle}, this, f24067a, false, 23738).f1422a) {
            return;
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textStyle).h(ii.f24074a).j(null);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textStyle).h(ij.f24075a).j("#151516");
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(textStyle).h(ik.f24076a).j(15));
        if (TextUtils.isEmpty(str)) {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setTextSize(1, b);
        textView.setTextColor(com.xunmeng.pinduoduo.social.common.util.m.a(str2, -15395562));
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.y yVar) {
        if (com.android.efix.d.c(new Object[]{yVar}, this, f24067a, false, 23734).f1422a) {
            return;
        }
        Moment moment = yVar.f22316a;
        this.U = moment;
        if (moment == null) {
            return;
        }
        Moment.TemplateShare templateShare = moment.getTemplateShare();
        if (templateShare != null) {
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(templateShare.getThumbUrl()).j(com.pushsdk.a.d)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.Q);
            W(templateShare.getTitle(), templateShare.getSubTitle());
            X(this.S, templateShare.getTitle());
            X(this.T, templateShare.getSubTitle());
        }
        this.V = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.R).b(this.U);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24067a, false, 17124);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(il.f24077a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24067a, false, 17125);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.im

            /* renamed from: a  reason: collision with root package name */
            private final String f24078a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24078a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24078a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24067a, false, 17126);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.in

            /* renamed from: a  reason: collision with root package name */
            private final String f24079a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24079a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24079a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24067a, false, 17127);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.io

            /* renamed from: a  reason: collision with root package name */
            private final String f24080a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24080a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24080a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24067a, false, 17128);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ie

            /* renamed from: a  reason: collision with root package name */
            private final String f24070a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24070a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24070a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24067a, false, 17129);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.if

            /* renamed from: a  reason: collision with root package name */
            private final String f24071a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24071a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24071a = str;
            }
        }).j(null);
    }

    public ib(final View view) {
        super(view);
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b03);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e7d);
        this.R = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ic

                /* renamed from: a  reason: collision with root package name */
                private final ib f24068a;
                private final View b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f24068a.P(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24068a = this;
                    this.b = view;
                }
            });
        }
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f091954);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f091953);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view, View view2) {
        Moment moment;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (moment = this.U) != null) {
            RouterService.getInstance().go(view.getContext(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getTemplateShare()).h(ig.f24072a).j(com.pushsdk.a.d), com.xunmeng.pinduoduo.social.common.util.h.c(view2.getContext(), this.U).pageElSn(2200985).click().track());
        }
    }
}
