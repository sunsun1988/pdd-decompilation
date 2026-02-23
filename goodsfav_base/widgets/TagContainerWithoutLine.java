package com.xunmeng.pinduoduo.goodsfav_base.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TagContainerWithoutLine extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    int f16331a;

    public TagContainerWithoutLine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int childCount = getChildCount();
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                if (i5 >= childAt.getMeasuredWidth()) {
                    childAt.layout(i6, 0, childAt.getMeasuredWidth() + i6, childAt.getMeasuredHeight());
                    int measuredWidth = childAt.getMeasuredWidth() + this.f16331a;
                    i6 += measuredWidth;
                    i5 -= measuredWidth;
                } else {
                    l.T(childAt, 8);
                    post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.goodsfav_base.widgets.a

                        /* renamed from: a  reason: collision with root package name */
                        private final TagContainerWithoutLine f16332a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f16332a.requestLayout();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f16332a = this;
                        }
                    });
                }
            }
        }
    }

    public TagContainerWithoutLine(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dh, i, 0);
        if (obtainStyledAttributes != null) {
            this.f16331a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int childCount = getChildCount();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE);
        int size = View.MeasureSpec.getSize(i);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, makeMeasureSpec, i2);
                i6 = Math.max(i6, childAt.getMeasuredHeight());
                i5 |= childAt.getMeasuredState();
                if (i4 == 0) {
                    i3 = 0;
                } else {
                    i3 = this.f16331a;
                }
                int measuredWidth = i3 + childAt.getMeasuredWidth() + i4;
                if (measuredWidth <= size) {
                    i4 = measuredWidth;
                }
            }
        }
        setMeasuredDimension(resolveSizeAndState(Math.min(i4, size), i, i5), resolveSizeAndState(i6, i2, i5 << 16));
    }

    public int getGap() {
        return this.f16331a;
    }
}
