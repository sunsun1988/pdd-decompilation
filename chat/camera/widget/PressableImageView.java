package com.xunmeng.pinduoduo.chat.camera.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PressableImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private int f9757a;
    private float b;
    private int c;

    public PressableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d() {
        if (this.f9757a == 0) {
            int i = this.c;
            if (i != 0) {
                setColorFilter(i);
                return;
            }
            return;
        }
        float f = this.b;
        if (f != -1.0f) {
            setAlpha(f);
        }
    }

    private void e() {
        if (this.f9757a == 0) {
            setColorFilter(0);
        } else {
            setAlpha(1.0f);
        }
    }

    public PressableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9757a = 0;
        this.b = -1.0f;
        this.c = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.f6023cc);
        this.b = obtainStyledAttributes.getFloat(0, -1.0f);
        this.c = obtainStyledAttributes.getColor(1, 0);
        this.f9757a = obtainStyledAttributes.getInt(2, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                e();
            }
        } else {
            d();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAlphaValue(float f) {
        this.b = f;
    }

    public void setColorFilterValue(int i) {
        this.c = i;
    }

    public void setPressedMode(int i) {
        this.f9757a = i;
    }
}
