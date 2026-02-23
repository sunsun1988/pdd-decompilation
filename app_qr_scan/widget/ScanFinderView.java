package com.xunmeng.pinduoduo.app_qr_scan.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ScanFinderView extends View {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7760a;
    private static final int b;
    private static final int c;
    private static final int d;
    private static final int e;
    private Paint f;
    private Rect g;
    private TextPaint h;

    public ScanFinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static {
        int dip2px = ScreenUtil.dip2px(20.0f);
        f7760a = dip2px;
        int dip2px2 = ScreenUtil.dip2px(4.0f);
        b = dip2px2;
        int i = dip2px2 / 2;
        c = i;
        d = i / 2;
        e = dip2px - i;
    }

    private void i(Canvas canvas) {
        int i;
        float f = this.g.left;
        float f2 = this.g.top + d;
        int i2 = c;
        canvas.drawRect(f, f2, i2, this.g.bottom - i, this.f);
        canvas.drawRect(this.g.left + i, this.g.top, this.g.right - i, i2, this.f);
        canvas.drawRect(this.g.right - i2, this.g.top + i, this.g.right, this.g.bottom - i, this.f);
        canvas.drawRect(this.g.left + i, this.g.bottom - i2, this.g.right - i, this.g.bottom, this.f);
        int i3 = this.g.top;
        int i4 = e;
        canvas.drawText("\ue7e6", this.g.left, i3 + i4, this.h);
        int i5 = this.g.right;
        int i6 = f7760a;
        canvas.drawText("\ue7e5", i5 - i6, this.g.top + i4, this.h);
        canvas.drawText("\ue7e3", this.g.left, (this.g.bottom - i2) - ScreenUtil.dip2px(1.0f), this.h);
        canvas.drawText("\ue7e4", this.g.right - i6, (this.g.bottom - i2) - ScreenUtil.dip2px(1.0f), this.h);
    }

    public ScanFinderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = new Rect();
        IconView iconView = new IconView(getContext());
        iconView.setTextSize(1, 20.0f);
        TextPaint paint = iconView.getPaint();
        this.h = paint;
        paint.setColor(-1);
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setColor(h.a("#80000000"));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.g.set(0, 0, getWidth(), getHeight());
        i(canvas);
    }
}
