package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PressAlphaLinearLayout extends LinearLayout {
    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        int i = 0;
        if (z) {
            while (i < getChildCount()) {
                getChildAt(i).setAlpha(0.7f);
                i++;
            }
            return;
        }
        while (i < getChildCount()) {
            getChildAt(i).setAlpha(1.0f);
            i++;
        }
    }

    public PressAlphaLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PressAlphaLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
