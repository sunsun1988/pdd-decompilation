package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.timeline.view.template.MomentsHorizontalCardTypeView;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class jy extends jx<com.xunmeng.pinduoduo.social.new_moments.a.ad> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a Z;
    private final MomentsHorizontalCardTypeView ag;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l ah;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: aa */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ad adVar) {
        int i;
        String str;
        float f;
        if (com.android.efix.d.c(new Object[]{adVar}, this, Z, false, 23765).f1422a) {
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
        this.ag.setCardTemplateCallback(new com.xunmeng.pinduoduo.social.common.view.template.a.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.jy.1
            public static com.android.efix.a d;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void a(View view, String str2, int i2) {
                if (com.android.efix.d.c(new Object[]{view, str2, new Integer(i2)}, this, d, false, 23769).f1422a) {
                    return;
                }
                jy.this.T(view, str2, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void b(Context context, String str2) {
                if (com.android.efix.d.c(new Object[]{context, str2}, this, d, false, 23772).f1422a) {
                    return;
                }
                jy.this.X(context, str2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.a.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, d, false, 23773).f1422a) {
                    return;
                }
                jy.this.Y();
            }
        });
        this.ag.x(universalDetailConDef, moment, str);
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
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Z, false, 23767);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(jz.f24116a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23775);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ka

            /* renamed from: a  reason: collision with root package name */
            private final String f24118a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24118a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24118a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23778);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kb

            /* renamed from: a  reason: collision with root package name */
            private final String f24119a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24119a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24119a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23796);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kc

            /* renamed from: a  reason: collision with root package name */
            private final String f24120a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24120a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24120a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23798);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kd

            /* renamed from: a  reason: collision with root package name */
            private final String f24121a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24121a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24121a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Z, false, 23799);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ah).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ke

            /* renamed from: a  reason: collision with root package name */
            private final String f24122a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24122a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24122a = str;
            }
        }).j(null);
    }

    public jy(View view) {
        super(view);
        this.ag = (MomentsHorizontalCardTypeView) view.findViewById(R.id.pdd_res_0x7f091420);
    }
}
