package com.xunmeng.pinduoduo.comment.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.view.View;
import com.android.efix.a;
import com.android.efix.d;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CornerView extends View {

    /* renamed from: a  reason: collision with root package name */
    public static a f13713a;
    Paint b;
    RectF c;
    Xfermode d;
    private final String e;

    public CornerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void f() {
        if (d.c(new Object[0], this, f13713a, false, 5720).f1422a) {
            return;
        }
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-65536);
        this.b.setTextSize(50.0f);
        this.c = new RectF(80.0f, 260.0f, 600.0f, 400.0f);
        this.d = new PorterDuffXfermode(PorterDuff.Mode.XOR);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, f13713a, false, 5723).f1422a) {
            return;
        }
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, width, height, null, 31);
        this.b.setColor(-14474461);
        canvas.drawRect(0.0f, 0.0f, width, height, this.b);
        this.b.setXfermode(this.d);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(-3355444);
        this.b.setAntiAlias(true);
        canvas.drawRoundRect(this.c, ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), this.b);
        this.b.setXfermode(null);
        canvas.restoreToCount(saveLayer);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f13713a, false, 5717).f1422a) {
            return;
        }
        super.onSizeChanged(i, i2, i3, i4);
        this.c.set(getLeft() - 0, getTop() - 0, getRight() - 0, getBottom() - 0);
    }

    public CornerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = "DrawViewTAG";
        f();
    }
}
