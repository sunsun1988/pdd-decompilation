package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoWebContainerView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    protected boolean f16962a;
    public float b;
    private Bitmap c;

    private int getAlphaThresholdHex() {
        int i = (int) (this.b * 255.0f);
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public LegoWebContainerView(Context context) {
        super(context);
        this.f16962a = false;
        this.b = 0.0f;
    }

    public LegoWebContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16962a = false;
        this.b = 0.0f;
    }

    public LegoWebContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16962a = false;
        this.b = 0.0f;
    }

    private boolean d(View view, int i, int i2) {
        if (getAlphaThresholdHex() >= 255) {
            return true;
        }
        if (getAlphaThresholdHex() < 0) {
            return false;
        }
        try {
            Bitmap bitmap = this.c;
            if (bitmap == null) {
                this.c = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            } else {
                bitmap.eraseColor(0);
            }
            Canvas canvas = new Canvas(this.c);
            canvas.translate(-i, -i2);
            view.draw(canvas);
            if (Color.alpha(this.c.getPixel(0, 0)) <= getAlphaThresholdHex()) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 4) {
            this.f16962a = d(this, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f16962a;
    }

    public void setAlphaThreshold(float f) {
        this.b = f;
    }
}
