package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TagsContainer extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f16248a;
    private int b;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void r(int i);
    }

    public TagsContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
    }

    public TagsContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = -1;
    }

    public int getVisibleChildCount() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i6 = -1;
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams != null) {
                    i5 = layoutParams.leftMargin + layoutParams.rightMargin;
                } else {
                    i5 = 0;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i5 + i7;
                int i9 = this.b;
                if (i9 > 0) {
                    if (measuredWidth2 >= measuredWidth && i7 + i9 > measuredWidth) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 8);
                        i7 = measuredWidth2;
                    }
                    i6 = i8;
                    i7 = measuredWidth2;
                } else {
                    if (measuredWidth2 >= measuredWidth) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 8);
                        i7 = measuredWidth2;
                    }
                    i6 = i8;
                    i7 = measuredWidth2;
                }
            }
        }
        a aVar = this.f16248a;
        if (aVar != null) {
            aVar.r(i6 + 1);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setLastChildMinWidth(int i) {
        this.b = i;
    }

    public void setListener(a aVar) {
        this.f16248a = aVar;
    }
}
