package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class az extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bb> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23909a;
    private final TextWrapperView n;
    private final FlexibleTextView o;
    private final IconSVGView p;
    private final View.OnClickListener q;

    private void r(UniversalDetailConDef universalDetailConDef) {
        if (com.android.efix.d.c(new Object[]{universalDetailConDef}, this, f23909a, false, 23571).f1422a) {
            return;
        }
        this.n.setVisibility(0);
        this.n.b(universalDetailConDef);
        this.n.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.az.1
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 23573).f1422a && 9 == i && az.this.x != null) {
                    az.this.x.l((Moment) a.C0881a.a((com.xunmeng.pinduoduo.social.new_moments.a.bb) az.this.i).g(bc.f23913a).b(), 2);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23574).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.b(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23576).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str) {
                if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23577).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str, int i, Map map) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), map}, this, f, false, 23593);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i, map);
            }
        });
    }

    private void s(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f23909a, false, 23572).f1422a && !TextUtils.isEmpty(str)) {
            this.o.setText(str);
            this.o.setVisibility(0);
            this.p.setVisibility(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bb bbVar) {
        if (com.android.efix.d.c(new Object[]{bbVar}, this, f23909a, false, 23570).f1422a) {
            return;
        }
        Moment.AtGuide atGuide = bbVar.f;
        if (atGuide == null) {
            z(false);
            return;
        }
        z(true);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.p.setVisibility(8);
        String guideText = atGuide.getGuideText();
        UniversalDetailConDef inviteFooter = atGuide.getInviteFooter();
        if (inviteFooter != null) {
            r(inviteFooter);
        }
        if (!TextUtils.isEmpty(guideText)) {
            s(guideText);
        }
    }

    public az(View view) {
        super(view);
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ba

            /* renamed from: a  reason: collision with root package name */
            private final az f23911a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23911a.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23911a = this;
            }
        };
        this.q = onClickListener;
        this.n = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f090689);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09170a);
        this.o = flexibleTextView;
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(onClickListener);
        }
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0909b0);
        this.p = iconSVGView;
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Moment moment = (Moment) a.C0881a.a((com.xunmeng.pinduoduo.social.new_moments.a.bb) this.i).g(bb.f23912a).b();
        com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(2858014).click().track();
        if (this.x != null) {
            this.x.l(moment, 1);
        }
    }
}
