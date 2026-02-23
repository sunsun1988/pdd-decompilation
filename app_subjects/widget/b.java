package com.xunmeng.pinduoduo.app_subjects.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private Paint f7967a = new Paint(1);
    private float b = 0.075f;
    private Rect c = new Rect();

    public b(int i) {
        this.f7967a.setColor(i);
        this.f7967a.setStyle(Paint.Style.FILL);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.c.set(0, (int) (height * (1.0f - this.b)), width, height);
        canvas.drawRect(this.c, this.f7967a);
        setBounds(0, 0, width, height);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }
}
