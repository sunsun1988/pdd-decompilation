package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cc extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bk> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23939a;
    private final TextWrapperView l;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar) {
        Moment moment;
        int i;
        float f;
        if (com.android.efix.d.c(new Object[]{bkVar}, this, f23939a, false, 23619).f1422a || (moment = bkVar.f22316a) == null) {
            return;
        }
        UniversalDetailConDef topText = moment.getTopText();
        if (topText == null) {
            this.l.setVisibility(8);
            return;
        }
        this.l.d(topText, com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(cd.f23940a).j(null));
        this.l.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cc.1
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, f, false, 23624).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.a(this, i2);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                if (!com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23620).f1422a && cc.this.x != null) {
                    cc.this.x.m(obj);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 23632).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.c(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str) {
                if (com.android.efix.d.c(new Object[]{textView, str}, this, f, false, 23640).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str, int i2, Map map) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i2), map}, this, f, false, 23647);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str, i2, map);
            }
        });
        Integer marginTop = topText.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.l.getLayoutParams();
        if (-1 != i) {
            f = i;
        } else {
            f = 8.0f;
        }
        layoutParams.topMargin = ScreenUtil.dip2px(f);
    }

    public cc(View view) {
        super(view);
        this.l = (TextWrapperView) view.findViewById(R.id.pdd_res_0x7f09170c);
    }
}
