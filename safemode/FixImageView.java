package com.xunmeng.pinduoduo.safemode;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FixImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private int f20073a;
    private float b;
    private Paint c;
    private RectF d;
    private int e;
    private int f;
    private int g;
    private int h;

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        int i = this.f20073a;
        if (i != 0 && i != 2) {
            int width = getWidth() / 2;
            int i2 = this.h - this.g;
            if (this.c == null) {
                this.c = new Paint();
                float f = width - i2;
                float f2 = width + i2;
                this.d = new RectF(f, f, f2, f2);
            }
            this.c.setColor(this.e);
            this.c.setStyle(Paint.Style.STROKE);
            this.c.setStrokeWidth(this.g);
            this.c.setAntiAlias(true);
            this.c.setStrokeCap(Paint.Cap.ROUND);
            float f3 = width;
            canvas.drawCircle(f3, f3, i2, this.c);
            this.c.setColor(this.f);
            canvas.drawArc(this.d, 270.0f, (this.b / 100.0f) * 360.0f, false, this.c);
            return;
        }
        super.onDraw(canvas);
    }

    public void setFixMode(int i) {
        this.f20073a = i;
        postInvalidate();
    }

    public void setPercent(float f) {
        this.b = f;
        postInvalidate();
    }

    public FixImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20073a = 0;
        this.b = 0.0f;
        this.e = com.xunmeng.pinduoduo.aop_defensor.h.a("#fafafa");
        this.f = com.xunmeng.pinduoduo.aop_defensor.h.a("#37ba38");
        this.g = 24;
        this.h = CommandConfig.VIDEO_DUMP;
        i(context);
    }

    public FixImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20073a = 0;
        this.b = 0.0f;
        this.e = com.xunmeng.pinduoduo.aop_defensor.h.a("#fafafa");
        this.f = com.xunmeng.pinduoduo.aop_defensor.h.a("#37ba38");
        this.g = 24;
        this.h = CommandConfig.VIDEO_DUMP;
        i(context);
    }

    private void i(Context context) {
        this.g = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08018d);
        this.h = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08018c);
    }

    public int getFixMode() {
        return this.f20073a;
    }

    public void setRadius(int i) {
        this.h = i;
    }
}
