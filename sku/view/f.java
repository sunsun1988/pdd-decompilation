package com.xunmeng.pinduoduo.sku.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.view.View;
import com.xunmeng.core.log.Logger;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends DynamicDrawableSpan implements com.xunmeng.pinduoduo.goods.v.b {
    public int b = 0;
    private WeakReference<Context> c;
    private int d;
    private int e;
    private boolean f;
    private View.OnClickListener g;
    private int h;
    private int i;

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Resources resources;
        int i;
        int i2;
        Context context = this.c.get();
        Drawable drawable = null;
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        try {
            if (this.f) {
                i = this.e;
            } else {
                i = this.d;
            }
            drawable = resources.getDrawable(i);
            if (drawable != null) {
                int i3 = this.h;
                if (i3 > 0 && (i2 = this.i) > 0) {
                    drawable.setBounds(0, 0, i3, i2);
                } else {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
            }
        } catch (Exception e) {
            Logger.e("SkuImageSpan, getDrawable() e = ", e);
            int i4 = com.xunmeng.pinduoduo.goods.util.a.f16196a;
            com.xunmeng.pinduoduo.goods.util.a.d(i4, "SkuImageSpan#getDrawable", com.pushsdk.a.d + e);
        }
        return drawable;
    }

    @Override // com.xunmeng.pinduoduo.goods.v.b
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public f(Context context, int i, int i2, int i3, int i4, View.OnClickListener onClickListener) {
        this.h = -1;
        this.i = -1;
        this.c = new WeakReference<>(context);
        this.d = i;
        this.e = i2;
        this.g = onClickListener;
        this.h = i3;
        this.i = i4;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.save();
        canvas.translate(f, (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2)) + this.b);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.xunmeng.pinduoduo.goods.v.b
    public void a(boolean z) {
        this.f = z;
    }
}
