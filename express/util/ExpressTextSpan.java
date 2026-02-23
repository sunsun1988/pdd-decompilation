package com.xunmeng.pinduoduo.express.util;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.xunmeng.android_ui.spans.SimpleTextSpan;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ExpressTextSpan extends SimpleTextSpan {
    @Override // com.xunmeng.android_ui.spans.SimpleTextSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (this.mPaint == null) {
            this.mPaint = paint;
        }
        double d = i4;
        double descent = this.mPaint.descent();
        Double.isNaN(descent);
        Double.isNaN(d);
        canvas.drawText(charSequence, i, i2, f, (float) (d + ((descent * 1.0d) / 3.0d)), this.mPaint);
    }

    public ExpressTextSpan(float f, float f2, Paint.Align align) {
        super(f, f2, align);
    }
}
