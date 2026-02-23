package com.xunmeng.pinduoduo.ui.widget.rich;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.a.e;
import com.bumptech.glide.request.target.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CenterLocalAndNetImageSpan extends ReplacementSpan {
    private WeakReference<TextView> attachedView;
    private BitmapDrawable drawable;
    private int drawableHeight;
    private int drawableWidth;
    private int leftMargin = 0;
    private int rightMargin = 0;

    private void createDrawable(Bitmap bitmap, View view) {
        BitmapDrawable bitmapDrawable = this.drawable;
        if (bitmapDrawable != null && bitmapDrawable.getBitmap() != null) {
            this.drawable.getBitmap().recycle();
        }
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(view.getResources(), bitmap);
        this.drawable = bitmapDrawable2;
        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), this.drawable.getIntrinsicHeight());
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        BitmapDrawable bitmapDrawable = this.drawable;
        if (bitmapDrawable == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        float f3 = ((((fontMetrics.ascent + f2) + fontMetrics.descent) + f2) / 2.0f) - (bitmapDrawable.getBounds().bottom / 2.0f);
        float f4 = f3 - ((f3 - (((((fontMetrics.bottom + f2) + fontMetrics.top) + f2) / 2.0f) - (bitmapDrawable.getBounds().bottom / 2.0f))) / 2.0f);
        canvas.save();
        canvas.translate(f + this.leftMargin, f4);
        bitmapDrawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        BitmapDrawable bitmapDrawable = this.drawable;
        if (bitmapDrawable == null) {
            return 0;
        }
        Rect bounds = bitmapDrawable.getBounds();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = -bounds.bottom;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right + this.leftMargin + this.rightMargin;
    }

    public void setMargin(int i, int i2) {
        this.leftMargin = i;
        this.rightMargin = i2;
    }

    public CenterLocalAndNetImageSpan(TextView textView, String str, int i, int i2, float f) {
        this.attachedView = new WeakReference<>(textView);
        this.drawableWidth = i;
        this.drawableHeight = i2;
        if (f > 0.0f) {
            textView.setTextSize(0, f);
        }
        createDrawable(Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888), textView);
        String scheme = r.a(str).getScheme();
        if (!l.R("http", scheme) && !l.R("https", scheme)) {
            bitmapTransform(BitmapFactory.decodeResource(textView.getResources(), textView.getResources().getIdentifier(str, "drawable", l.F(textView.getContext()))));
            return;
        }
        GlideUtils.with(textView.getContext()).load(str).asBitmap().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(new h<Bitmap>() { // from class: com.xunmeng.pinduoduo.ui.widget.rich.CenterLocalAndNetImageSpan.1
            @Override // com.bumptech.glide.request.target.Target
            public void onResourceReady(Bitmap bitmap, e eVar) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    CenterLocalAndNetImageSpan.this.bitmapTransform(bitmap);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bitmapTransform(Bitmap bitmap) {
        TextView textView;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            Matrix matrix = new Matrix();
            matrix.postScale((this.drawableWidth + 0.0f) / width, (this.drawableHeight + 0.0f) / height);
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
            if (createBitmap == null || (textView = this.attachedView.get()) == null) {
                return;
            }
            createDrawable(createBitmap, textView);
            textView.postInvalidate();
        }
    }
}
