package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudConfiguration;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallTagCloudLayout extends TagCloudLayout {
    private int c;
    private int d;
    private int e;
    private boolean f;

    private void i(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        if (getChildCount() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        this.mLineCount = i5;
        this.d = 0;
        int i7 = paddingLeft;
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i8 = Math.max(measuredHeight, i8);
                if (i7 + measuredWidth + paddingRight > i6) {
                    if (!h(i9)) {
                        paddingTop += this.mLineSpacing + i8;
                        this.mLineCount++;
                        i7 = paddingLeft;
                        i8 = measuredHeight;
                    } else {
                        return;
                    }
                }
                childAt.layout(i7, paddingTop, i7 + measuredWidth, measuredHeight + paddingTop);
                i7 += measuredWidth + this.mTagSpacing;
                this.d++;
            }
        }
    }

    public void a() {
        this.f = true;
    }

    public void setCurrentPos(int i) {
        this.f = false;
        this.e = i;
    }

    private void g(Context context, AttributeSet attributeSet, int i) {
        TagCloudConfiguration tagCloudConfiguration = new TagCloudConfiguration(context, attributeSet);
        this.mLineSpacing = tagCloudConfiguration.getLineSpacing();
        this.mTagSpacing = tagCloudConfiguration.getTagSpacing();
        this.mMaxLines = tagCloudConfiguration.getMaxLine();
        if (l.R("center", tagCloudConfiguration.getContentAlign())) {
            this.c = 1;
        } else if (l.R("right", tagCloudConfiguration.getContentAlign())) {
            this.c = 2;
        } else {
            this.c = 0;
        }
    }

    private boolean h(int i) {
        if (this.mLineCount >= this.mMaxLines && (this.f || i > this.e)) {
            return true;
        }
        return false;
    }

    private void j(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        LinkedList linkedList;
        int i6;
        int i7 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (getChildCount() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        this.mLineCount = i5;
        this.d = 0;
        SparseArray sparseArray = new SparseArray();
        int i8 = paddingLeft;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i9 = Math.max(measuredHeight, i9);
                if (i8 + measuredWidth + paddingRight > i7) {
                    if (h(i10)) {
                        break;
                    }
                    this.mLineCount++;
                    i8 = paddingLeft;
                    i9 = measuredHeight;
                }
                i8 += measuredWidth + this.mTagSpacing;
                LinkedList linkedList2 = (LinkedList) sparseArray.get(this.mLineCount);
                if (linkedList2 == null) {
                    linkedList2 = new LinkedList();
                    sparseArray.put(this.mLineCount - 1, linkedList2);
                }
                linkedList2.add(childAt);
                sparseArray.put(this.mLineCount, linkedList2);
                this.d++;
            }
        }
        for (int i11 = 0; i11 < this.mLineCount && (linkedList = (LinkedList) sparseArray.get(i11)) != null && !linkedList.isEmpty(); i11++) {
            int w = (l.w(linkedList) - 1) * this.mTagSpacing;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                w += ((View) it.next()).getMeasuredWidth();
            }
            if (z) {
                i6 = (i7 - w) / 2;
            } else {
                i6 = (i7 - w) - paddingRight;
            }
            int paddingTop = getPaddingTop() + ((this.mLineSpacing + i9) * i11);
            Iterator it2 = linkedList.iterator();
            int i12 = 0;
            int i13 = 0;
            while (it2.hasNext()) {
                View view = (View) it2.next();
                int i14 = (this.mTagSpacing * i12) + i6 + i13;
                view.layout(i14, paddingTop, view.getMeasuredWidth() + i14, paddingTop + i9);
                i13 += view.getMeasuredWidth();
                i12++;
            }
        }
    }

    public boolean b() {
        if (this.d == getChildCount()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = this.c;
        if (i5 != 1 && i5 != 2) {
            i(i, i2, i3, i4);
            return;
        }
        if (i5 == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        j(z2, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int resolveSize = resolveSize(0, i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        this.mLineCount = i3;
        int i4 = paddingLeft;
        int i5 = paddingTop;
        int i6 = 0;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            childAt.measure(getChildMeasureSpec(i, paddingLeft + paddingRight, layoutParams.width), getChildMeasureSpec(i2, paddingTop + paddingBottom, layoutParams.height));
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            i6 = Math.max(measuredHeight, i6);
            if (i4 + measuredWidth + paddingRight > resolveSize) {
                if (!h(i7)) {
                    i5 += this.mLineSpacing + i6;
                    this.mLineCount++;
                    i4 = paddingLeft;
                }
            } else {
                measuredHeight = i6;
            }
            i4 += measuredWidth + this.mTagSpacing;
            i6 = measuredHeight;
        }
        setMeasuredDimension(resolveSize, resolveSize(0 + i5 + i6 + paddingBottom, i2));
    }

    public MallTagCloudLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0;
        this.f = false;
        g(context, attributeSet, 0);
    }

    public MallTagCloudLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
        this.f = false;
        g(context, attributeSet, i);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout
    public int getLayoutChildCount() {
        return this.d;
    }
}
