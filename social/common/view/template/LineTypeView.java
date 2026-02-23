package com.xunmeng.pinduoduo.social.common.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LineTypeView extends FlexibleLinearLayout {
    private FlexibleView b;

    public LineTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(UniversalDetailConDef universalDetailConDef) {
        if (universalDetailConDef != null && universalDetailConDef.getHeight() > 0.0f) {
            int i = 0;
            setVisibility(0);
            a.C0344a as = getRender().as();
            String outerBgColor = universalDetailConDef.getOuterBgColor();
            int i2 = -1;
            if (!TextUtils.isEmpty(outerBgColor)) {
                i2 = com.xunmeng.pinduoduo.social.common.util.c.m(outerBgColor, -1);
            }
            as.f(i2);
            as.b(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopLeft())).c(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopRight())).d(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomLeft())).e(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomRight())).o();
            setPadding(ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingLeft()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingTop()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingRight()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingBottom()));
            String color = universalDetailConDef.getColor();
            if (!TextUtils.isEmpty(color)) {
                i = com.xunmeng.pinduoduo.social.common.util.c.m(color, com.xunmeng.pinduoduo.aop_defensor.h.a("#f8f8f8"));
            }
            this.b.getRender().as().f(i).o();
            this.b.getLayoutParams().height = ScreenUtil.dip2px(universalDetailConDef.getHeight());
            return;
        }
        setVisibility(8);
    }

    public LineTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0575, (ViewGroup) this, true));
    }

    private void c(View view) {
        this.b = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed5);
    }
}
