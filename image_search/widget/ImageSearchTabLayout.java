package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.support.v4.view.u;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.android_ui.tablayout.TabLayout;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchTabLayout extends TabLayout {

    /* renamed from: a  reason: collision with root package name */
    Paint f16607a;
    Rect b;

    public ImageSearchTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void c(Canvas canvas) {
        int i = com.xunmeng.pinduoduo.app_search_common.b.a.s;
        int scrollX = getScrollX();
        int i2 = i + scrollX;
        this.f16607a.setShader(new LinearGradient(scrollX, 0.0f, i2, 0.0f, new int[]{-1, -1, 16777215}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP));
        this.b.set(scrollX, 0, i2, getHeight() - 1);
        canvas.drawRect(this.b, this.f16607a);
    }

    private void d(Canvas canvas) {
        int i = com.xunmeng.pinduoduo.app_search_common.b.a.s;
        int scrollX = (getScrollX() + getWidth()) - i;
        int i2 = i + scrollX;
        this.f16607a.setShader(new LinearGradient(scrollX, 0.0f, i2, 0.0f, new int[]{16777215, -1, -1}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
        this.b.set(scrollX, 0, i2, getHeight() - 1);
        canvas.drawRect(this.b, this.f16607a);
    }

    public ImageSearchTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16607a = new Paint(1);
        this.b = new Rect(0, 0, 0, 0);
        setOverScrollMode(2);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout
    protected int calculateScrollXForTab(int i, float f) {
        View view;
        int i2;
        int i3;
        int i4 = 0;
        if (getTabMode() != 0 || getWidth() == 0) {
            return 0;
        }
        View childAt = this.mTabStrip.getChildAt(i);
        int i5 = i + 1;
        if (i5 < this.mTabStrip.getChildCount()) {
            view = this.mTabStrip.getChildAt(i5);
        } else {
            view = null;
        }
        if (childAt != null) {
            i2 = childAt.getWidth();
        } else {
            i2 = 0;
        }
        if (view != null) {
            i3 = view.getWidth();
        } else {
            i3 = 0;
        }
        if (childAt != null) {
            i4 = childAt.getLeft();
        }
        int width = (i4 + (i2 / 2)) - (((getWidth() - getLeft()) - getPaddingLeft()) / 2);
        int i6 = (int) ((i2 + i3) * 0.5f * f);
        if (u.t(this) == 0) {
            return width + i6;
        }
        return width - i6;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getScrollX() > 0) {
            c(canvas);
        }
        if (this.mTabStrip.getWidth() > ((getWidth() - getPaddingLeft()) - getPaddingRight()) + getScrollX()) {
            d(canvas);
        }
    }
}
