package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.timeline.view.template.MomentsVerticalCardTypeView;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kn extends jx<com.xunmeng.pinduoduo.social.new_moments.a.ad> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a Z;
    private final MomentsVerticalCardTypeView ag;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l ah;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: aa */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ad adVar) {
        int i;
        String str;
        float f;
        if (com.android.efix.d.c(new Object[]{adVar}, this, Z, false, 23790).f1422a) {
            return;
        }
        super.e(adVar);
        UniversalDetailConDef universalDetailConDef = adVar.b;
        if (universalDetailConDef == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        Moment moment = adVar.f22316a;
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.ag.setCardTemplateCallback(new com.xunmeng.pinduoduo.social.common.view.template.a.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kn.1
            public static com.android.efix.a d;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void a(View view, String str2, int i2) {
                if (com.android.efix.d.c(new Object[]{view, str2, new Integer(i2)}, this, d, false, 23801).f1422a) {
                    return;
                }
                kn.this.T(view, str2, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void b(Context context, String str2) {
                if (com.android.efix.d.c(new Object[]{context, str2}, this, d, false, 23804).f1422a) {
                    return;
                }
                kn.this.X(context, str2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, d, false, 23805).f1422a) {
                    return;
                }
                kn.this.Y();
            }
        });
        float f2 = 0.59f;
        if (this.x != null && this.x.u()) {
            f2 = 0.56f;
        }
        this.ag.H(universalDetailConDef, moment, str, f2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ag.getLayoutParams();
        if (-1 != i) {
            f = i;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
        this.ah = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.ag).b(moment);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Z, false, 23811);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(ko.f24126a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23812);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kp

            /* renamed from: a  reason: collision with root package name */
            private final String f24127a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24127a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24127a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23813);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kq

            /* renamed from: a  reason: collision with root package name */
            private final String f24128a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24128a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24128a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23816);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kr

            /* renamed from: a  reason: collision with root package name */
            private final String f24129a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24129a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24129a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23817);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ks

            /* renamed from: a  reason: collision with root package name */
            private final String f24130a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24130a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24130a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23818);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kt

            /* renamed from: a  reason: collision with root package name */
            private final String f24131a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24131a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24131a = str;
            }
        }).j(null);
    }

    public kn(View view) {
        super(view);
        this.ag = (MomentsVerticalCardTypeView) view.findViewById(R.id.pdd_res_0x7f091da0);
    }
}
