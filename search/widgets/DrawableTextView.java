package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DrawableTextView extends AppCompatTextView {
    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = getCompoundDrawables()[0];
        if (drawable != null) {
            setGravity(16);
            setMaxLines(1);
            int width = drawable.getBounds().width() + getCompoundDrawablePadding();
            canvas.save();
            int width2 = (getWidth() - (width + ((int) getPaint().measureText(l.l(getText().toString()))))) / 2;
            if (width2 > 0) {
                canvas.translate(width2, 0.0f);
            } else {
                canvas.translate(0.0f, 0.0f);
            }
        }
        super.onDraw(canvas);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
