package com.xunmeng.pinduoduo.app_favorite_mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LimitedHLinearLayout extends LinearLayout {
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        TextView textView;
        CharSequence text;
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        boolean z2 = true;
        if (getOrientation() == 0) {
            int i7 = 0;
            int i8 = 0;
            while (true) {
                if (i7 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    if ((childAt instanceof TextView) && (text = (textView = (TextView) childAt).getText()) != null) {
                        int measureText = (int) textView.getPaint().measureText(text.toString());
                        if (measureText > measuredWidth2) {
                            measuredWidth2 = measureText;
                        }
                        measuredWidth2 = Math.max(measureText, measuredWidth2);
                    }
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                    if (i7 == getChildCount() - 1) {
                        i6 = 0;
                    } else {
                        i6 = layoutParams.rightMargin;
                    }
                    i8 += layoutParams.leftMargin + measuredWidth2 + i6;
                    if (i8 >= measuredWidth) {
                        childCount = i7;
                        break;
                    }
                }
                i7++;
            }
        }
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2.getVisibility() != 8) {
                if ((childAt2 instanceof TextView) && z2) {
                    l.T(childAt2, 0);
                    z2 = false;
                } else {
                    if (i9 < childCount) {
                        i5 = 0;
                    } else {
                        i5 = 4;
                    }
                    l.T(childAt2, i5);
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public LimitedHLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LimitedHLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
