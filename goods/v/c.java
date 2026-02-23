package com.xunmeng.pinduoduo.goods.v;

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
/* loaded from: classes4.dex */
public class c extends DynamicDrawableSpan implements b {
    private WeakReference<Context> b;
    private int c;
    private int d;
    private boolean e;
    private View.OnClickListener f;

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Resources resources;
        int i;
        Context context = this.b.get();
        Drawable drawable = null;
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        try {
            if (this.e) {
                i = this.d;
            } else {
                i = this.c;
            }
            drawable = resources.getDrawable(i);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        } catch (Exception e) {
            Logger.e("ImageCenterSpan, getDrawable() e = ", e);
            int i2 = com.xunmeng.pinduoduo.goods.util.a.f16196a;
            com.xunmeng.pinduoduo.goods.util.a.d(i2, "ImageCenterSpan#getDrawable", com.pushsdk.a.d + e);
        }
        return drawable;
    }

    @Override // com.xunmeng.pinduoduo.goods.v.b
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public c(Context context, int i, int i2, View.OnClickListener onClickListener) {
        this.b = new WeakReference<>(context);
        this.c = i;
        this.d = i2;
        this.f = onClickListener;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.save();
        canvas.translate(f, ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.xunmeng.pinduoduo.goods.v.b
    public void a(boolean z) {
        this.e = z;
    }
}
