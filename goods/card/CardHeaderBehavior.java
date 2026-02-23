package com.xunmeng.pinduoduo.goods.card;

import android.content.Context;
import android.support.design.widget.CoordinatorLayout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.android_ui.RoundedCornerFrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CardHeaderBehavior extends CoordinatorLayout.b<FlexibleConstraintLayout> {
    private int o;

    public static CardHeaderBehavior n(FlexibleConstraintLayout flexibleConstraintLayout) {
        ViewGroup.LayoutParams layoutParams = flexibleConstraintLayout.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.d)) {
            if (!NewAppConfig.debuggable()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073At", "0");
                return null;
            }
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.b p = ((CoordinatorLayout.d) layoutParams).p();
        if (!(p instanceof CardHeaderBehavior)) {
            if (!NewAppConfig.debuggable()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Au", "0");
                return null;
            }
            throw new IllegalArgumentException("The view is not associated with CardHeaderBehavior");
        }
        return (CardHeaderBehavior) p;
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    /* renamed from: i */
    public boolean f(CoordinatorLayout coordinatorLayout, FlexibleConstraintLayout flexibleConstraintLayout, View view) {
        flexibleConstraintLayout.setY((view.getY() + view.getTranslationY()) - this.o);
        return true;
    }

    public void j(int i) {
        this.o = i;
    }

    public CardHeaderBehavior() {
    }

    public CardHeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.b
    /* renamed from: g */
    public boolean d(CoordinatorLayout coordinatorLayout, FlexibleConstraintLayout flexibleConstraintLayout, View view) {
        return view instanceof RoundedCornerFrameLayout;
    }
}
