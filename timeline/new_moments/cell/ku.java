package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.VideoTypeView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ku extends jx<com.xunmeng.pinduoduo.social.new_moments.a.al> {
    public static com.android.efix.a o;
    private final VideoTypeView q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.al alVar) {
        int i;
        float f;
        if (com.android.efix.d.c(new Object[]{alVar}, this, o, false, 23802).f1422a) {
            return;
        }
        super.e(alVar);
        UniversalDetailConDef universalDetailConDef = alVar.b;
        if (universalDetailConDef == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        if (-1 != i) {
            f = i;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
        this.q.a(universalDetailConDef, alVar.f22316a);
    }

    public ku(View view) {
        super(view);
        this.q = (VideoTypeView) view.findViewById(R.id.pdd_res_0x7f090f8a);
    }
}
