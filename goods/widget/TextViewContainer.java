package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TextViewContainer extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private Rect f16249a;
    private Rect b;
    private int c;
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int e(android.widget.TextView r8) {
        /*
            r7 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 16
            if (r0 < r2) goto L15
            int r0 = r8.getMaxLines()
            int r2 = r8.getLineCount()
            int r0 = java.lang.Math.min(r0, r2)
            int r0 = r0 - r1
            goto L16
        L15:
            r0 = -1
        L16:
            int r2 = r8.getLineCount()
            int r2 = r2 - r1
            android.text.Layout r3 = r8.getLayout()
            r4 = 0
            if (r0 < 0) goto L62
            if (r3 == 0) goto L62
            android.graphics.Rect r5 = r7.f16249a
            int r0 = r8.getLineBounds(r0, r5)
            android.graphics.Rect r5 = r7.b
            r8.getLineBounds(r2, r5)
            int r2 = r8.getPaddingTop()
            int r5 = r8.getPaddingBottom()
            int r2 = r2 + r5
            int r5 = r8.getMeasuredHeight()
            android.text.Layout r8 = r8.getLayout()
            int r8 = r8.getHeight()
            int r8 = r8 + r2
            android.graphics.Rect r2 = r7.b
            int r2 = r2.bottom
            android.graphics.Rect r6 = r7.f16249a
            int r6 = r6.bottom
            int r2 = r2 - r6
            int r8 = r8 - r2
            if (r5 != r8) goto L62
            android.graphics.Rect r8 = r7.f16249a
            int r8 = r8.bottom
            android.text.TextPaint r2 = r3.getPaint()
            android.graphics.Paint$FontMetricsInt r2 = r2.getFontMetricsInt()
            int r2 = r2.descent
            int r0 = r0 + r2
            int r8 = r8 - r0
            goto L63
        L62:
            r8 = 0
        L63:
            int r0 = r7.c
            if (r0 == r8) goto L68
            goto L69
        L68:
            r1 = 0
        L69:
            r7.c = r8
            if (r1 == 0) goto L74
            com.xunmeng.pinduoduo.goods.widget.TextViewContainer$a r0 = r7.d
            if (r0 == 0) goto L74
            r0.a(r8)
        L74:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.widget.TextViewContainer.e(android.widget.TextView):int");
    }

    public TextViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16249a = new Rect();
        this.b = new Rect();
        this.c = 0;
    }

    public TextViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16249a = new Rect();
        this.b = new Rect();
        this.c = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getChildCount() < 1) {
            return;
        }
        getChildAt(0).layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (getChildCount() < 1) {
            super.onMeasure(i, i2);
        }
        View childAt = getChildAt(0);
        if (childAt instanceof TextView) {
            childAt.measure(i, i2);
            setMeasuredDimension(childAt.getMeasuredWidth(), childAt.getMeasuredHeight() - e((TextView) childAt));
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setOnLastLineSpacingExtraChangeListener(a aVar) {
        this.d = aVar;
    }

    public int getLastLineSpacingExtra() {
        return this.c;
    }
}
