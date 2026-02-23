package com.xunmeng.pinduoduo.review.widget;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShaderTextView extends AppCompatTextView {
    private LinearGradient b;
    private Matrix d;

    public void a() {
        LinearGradient linearGradient;
        TextPaint paint = getPaint();
        if (canScrollVertically(1)) {
            linearGradient = this.b;
        } else {
            linearGradient = null;
        }
        paint.setShader(linearGradient);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        LinearGradient linearGradient;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.d == null) {
            this.d = new Matrix();
        }
        this.d.setTranslate(0.0f, getScrollY());
        LinearGradient linearGradient2 = this.b;
        if (linearGradient2 != null) {
            linearGradient2.setLocalMatrix(this.d);
        }
        TextPaint paint = getPaint();
        if (canScrollVertically(1)) {
            linearGradient = this.b;
        } else {
            linearGradient = null;
        }
        paint.setShader(linearGradient);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onSizeChanged(i, i2, i3, i4);
        if (i4 == 0 && (measuredHeight = getMeasuredHeight()) > 0) {
            this.b = new LinearGradient(0.0f, measuredHeight / 2, 0.0f, measuredHeight, new int[]{-1, 16777215}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            a();
        }
    }

    public ShaderTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ShaderTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
    }
}
