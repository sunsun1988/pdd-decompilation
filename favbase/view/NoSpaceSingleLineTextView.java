package com.xunmeng.pinduoduo.favbase.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NoSpaceSingleLineTextView extends AppCompatTextView {
    private Rect b;
    private TextPaint d;
    private TextView e;
    private String f;
    private boolean g;
    private boolean h;

    void a() {
        setMaxLines(1);
        this.e.setLines(1);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        String charSequence;
        canvas.translate(-this.b.left, 0.0f);
        if (this.g) {
            charSequence = this.f;
        } else {
            charSequence = getText().toString();
        }
        canvas.drawText(charSequence, 0.0f, -this.b.top, this.d);
    }

    public NoSpaceSingleLineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.e = new TextView(getContext());
    }

    public NoSpaceSingleLineTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Rect();
        this.e = new TextView(getContext());
        a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        TextPaint paint = getPaint();
        this.d = paint;
        paint.setTextSize(getTextSize());
        this.d.setColor(getCurrentTextColor());
        this.d.getTextBounds(getText().toString(), 0, l.m(getText().toString()), this.b);
        TextUtils.TruncateAt ellipsize = getEllipsize();
        this.g = false;
        if (!this.h && ellipsize != null && !ellipsize.equals(TextUtils.TruncateAt.MARQUEE)) {
            String charSequence = TextUtils.ellipsize(getText(), this.d, View.MeasureSpec.getSize(i), ellipsize).toString();
            this.f = charSequence;
            if (!l.R(charSequence, getText().toString())) {
                TextPaint textPaint = this.d;
                String str = this.f;
                textPaint.getTextBounds(str, 0, l.m(str), this.b);
                this.g = true;
            }
        }
        setMeasuredDimension(this.b.width(), this.b.height());
    }
}
