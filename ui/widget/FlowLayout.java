package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FlowLayout extends ViewGroup {
    private int mGravity;
    private final List<Integer> mLineHeights;
    private final List<Integer> mLineMargins;
    private final List<List<View>> mLines;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.gravity = -1;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gravity = -1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gravity = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        List list;
        int i10;
        int i11;
        FlowLayout flowLayout = this;
        flowLayout.mLines.clear();
        flowLayout.mLineHeights.clear();
        flowLayout.mLineMargins.clear();
        int width = getWidth();
        int height = getHeight();
        int paddingTop = getPaddingTop();
        ArrayList arrayList = new ArrayList();
        int i12 = flowLayout.mGravity & 7;
        if (i12 != 1) {
            if (i12 != 5) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
        } else {
            f = 0.5f;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i5 = 8;
            if (i13 >= getChildCount()) {
                break;
            }
            View childAt = flowLayout.getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + layoutParams.bottomMargin + layoutParams.topMargin;
                if (i15 + measuredWidth > width) {
                    flowLayout.mLineHeights.add(Integer.valueOf(i14));
                    flowLayout.mLines.add(arrayList);
                    flowLayout.mLineMargins.add(Integer.valueOf(((int) ((width - i15) * f)) + getPaddingLeft()));
                    paddingTop += i14;
                    arrayList = new ArrayList();
                    i14 = 0;
                    i15 = 0;
                }
                i15 += measuredWidth;
                i14 = Math.max(i14, measuredHeight);
                arrayList.add(childAt);
            }
            i13++;
        }
        flowLayout.mLineHeights.add(Integer.valueOf(i14));
        flowLayout.mLines.add(arrayList);
        flowLayout.mLineMargins.add(Integer.valueOf(((int) ((width - i15) * f)) + getPaddingLeft()));
        int i16 = paddingTop + i14;
        int i17 = flowLayout.mGravity & 112;
        if (i17 != 16) {
            if (i17 != 80) {
                i6 = 0;
            } else {
                i6 = height - i16;
            }
        } else {
            i6 = (height - i16) / 2;
        }
        int u = l.u(flowLayout.mLines);
        int paddingTop2 = getPaddingTop();
        int i18 = 0;
        while (i18 < u) {
            int b = p.b((Integer) l.y(flowLayout.mLineHeights, i18));
            List list2 = (List) l.y(flowLayout.mLines, i18);
            int b2 = p.b((Integer) l.y(flowLayout.mLineMargins, i18));
            int u2 = l.u(list2);
            int i19 = 0;
            while (i19 < u2) {
                View view = (View) l.y(list2, i19);
                if (view.getVisibility() == i5) {
                    i8 = u;
                    i9 = i15;
                    list = list2;
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                    if (layoutParams2.height == -1) {
                        if (layoutParams2.width == -1) {
                            i10 = i15;
                        } else if (layoutParams2.width >= 0) {
                            i10 = layoutParams2.width;
                        } else {
                            i10 = i15;
                            i11 = Integer.MIN_VALUE;
                            view.measure(View.MeasureSpec.makeMeasureSpec(i10, i11), View.MeasureSpec.makeMeasureSpec((b - layoutParams2.topMargin) - layoutParams2.bottomMargin, 1073741824));
                        }
                        i11 = 1073741824;
                        view.measure(View.MeasureSpec.makeMeasureSpec(i10, i11), View.MeasureSpec.makeMeasureSpec((b - layoutParams2.topMargin) - layoutParams2.bottomMargin, 1073741824));
                    }
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    if (Gravity.isVertical(layoutParams2.gravity)) {
                        int i20 = layoutParams2.gravity;
                        if (i20 != 16 && i20 != 17) {
                            if (i20 == 80) {
                                i7 = ((b - measuredHeight2) - layoutParams2.topMargin) - layoutParams2.bottomMargin;
                            }
                        } else {
                            i7 = (((b - measuredHeight2) - layoutParams2.topMargin) - layoutParams2.bottomMargin) / 2;
                        }
                        i8 = u;
                        i9 = i15;
                        list = list2;
                        view.layout(layoutParams2.leftMargin + b2, layoutParams2.topMargin + paddingTop2 + i7 + i6, b2 + measuredWidth2 + layoutParams2.leftMargin, measuredHeight2 + paddingTop2 + layoutParams2.topMargin + i7 + i6);
                        b2 += measuredWidth2 + layoutParams2.leftMargin + layoutParams2.rightMargin;
                    }
                    i7 = 0;
                    i8 = u;
                    i9 = i15;
                    list = list2;
                    view.layout(layoutParams2.leftMargin + b2, layoutParams2.topMargin + paddingTop2 + i7 + i6, b2 + measuredWidth2 + layoutParams2.leftMargin, measuredHeight2 + paddingTop2 + layoutParams2.topMargin + i7 + i6);
                    b2 += measuredWidth2 + layoutParams2.leftMargin + layoutParams2.rightMargin;
                }
                i19++;
                u = i8;
                list2 = list;
                i15 = i9;
                i5 = 8;
            }
            paddingTop2 += b;
            i18++;
            flowLayout = this;
            i5 = 8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ui.widget.FlowLayout.onMeasure(int, int):void");
    }

    public void setGravity(int i) {
        int i2;
        if (this.mGravity != i) {
            if ((8388615 & i) == 0) {
                if (isIcs()) {
                    i2 = 8388611;
                } else {
                    i2 = 3;
                }
                i |= i2;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.mGravity = i;
            requestLayout();
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        if (isIcs()) {
            i2 = 8388611;
        } else {
            i2 = 3;
        }
        this.mGravity = i2 | 48;
        this.mLines = new ArrayList();
        this.mLineHeights = new ArrayList();
        this.mLineMargins = new ArrayList();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams)) {
            return true;
        }
        return false;
    }

    private static boolean isIcs() {
        return true;
    }

    public int getGravity() {
        return this.mGravity;
    }
}
