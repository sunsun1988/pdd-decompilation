package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.timeline.view.template.MomentsImgsTypeView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kf extends jx<com.xunmeng.pinduoduo.social.new_moments.a.ag> {
    public static com.android.efix.a o;
    private final MomentsImgsTypeView q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ag agVar) {
        int i;
        float f;
        if (com.android.efix.d.c(new Object[]{agVar}, this, o, false, 23774).f1422a) {
            return;
        }
        super.e(agVar);
        UniversalDetailConDef universalDetailConDef = agVar.b;
        if (universalDetailConDef == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        this.q.m(universalDetailConDef, agVar.f22316a);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        if (-1 != i) {
            f = i;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
    }

    public kf(View view) {
        super(view);
        this.q = (MomentsImgsTypeView) view.findViewById(R.id.pdd_res_0x7f090f87);
    }
}
