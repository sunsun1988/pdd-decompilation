package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SocialStrokeButton extends FlexibleTextView {
    public SocialStrokeButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SocialStrokeButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int dip2px;
        getRender().aN().a(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060226)).b(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060221)).c();
        a.C0344a j = getRender().as().f(0).j(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060208));
        if (isInEditMode()) {
            dip2px = 1;
        } else {
            dip2px = ScreenUtil.dip2px(0.5f);
        }
        j.i(dip2px).h(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060226)).l(isInEditMode() ? 1 : ScreenUtil.dip2px(0.5f)).k(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060226)).a(isInEditMode() ? 4.0f : ScreenUtil.dip2px(4.0f)).o();
    }
}
