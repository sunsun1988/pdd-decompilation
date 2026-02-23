package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.LineTypeView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kg extends jx<com.xunmeng.pinduoduo.social.new_moments.a.ah> {
    public static com.android.efix.a o;
    private final LineTypeView q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.jx, com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ah ahVar) {
        int i;
        float f;
        if (com.android.efix.d.c(new Object[]{ahVar}, this, o, false, 23776).f1422a) {
            return;
        }
        super.e(ahVar);
        UniversalDetailConDef universalDetailConDef = ahVar.b;
        if (universalDetailConDef == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
        } else {
            i = -1;
        }
        this.q.a(universalDetailConDef);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        if (-1 != i) {
            f = i;
        } else {
            f = 0.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
    }

    public kg(View view) {
        super(view);
        this.q = (LineTypeView) view.findViewById(R.id.pdd_res_0x7f090f88);
    }
}
