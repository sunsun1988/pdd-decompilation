package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsSingleLineTextView extends TextView {
    public GoodsSingleLineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setSingleLine();
        setEllipsize(null);
    }

    public GoodsSingleLineTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setSingleLine();
        setEllipsize(null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        CharSequence text = getText();
        if (text == null) {
            super.onDraw(canvas);
            return;
        }
        int d = com.xunmeng.pinduoduo.goods.util.v.d(text, this, getMeasuredWidth());
        if (d < com.xunmeng.pinduoduo.aop_defensor.l.t(text)) {
            text = com.xunmeng.pinduoduo.aop_defensor.i.c(text, 0, d);
        }
        canvas.drawText(text.toString(), getPaddingLeft(), getBaseline(), getPaint());
    }
}
