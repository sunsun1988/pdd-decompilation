package com.xunmeng.pinduoduo.app_dynamic_view.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TemplateLoadingView extends View {

    /* renamed from: a  reason: collision with root package name */
    private Paint f7290a;
    private Paint b;

    private void c(Context context) {
        this.b.setColor(-1);
        this.f7290a.setColor(-263173);
    }

    public TemplateLoadingView(Context context) {
        super(context);
        this.f7290a = new Paint();
        this.b = new Paint();
        c(context);
    }

    public TemplateLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7290a = new Paint();
        this.b = new Paint();
        c(context);
    }

    public TemplateLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7290a = new Paint();
        this.b = new Paint();
        c(context);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, f, this.f7290a);
        canvas.drawRect(0.0f, f, f, height, this.b);
    }
}
