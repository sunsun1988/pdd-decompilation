package com.xunmeng.pinduoduo.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class c extends BitmapTransformation {

    /* renamed from: a  reason: collision with root package name */
    private float f15537a;
    private float b;
    private final int c;

    public c(Context context, float f) {
        this(context, f, 0.0f);
    }

    private Bitmap d(com.bumptech.glide.load.engine.a.c cVar, Bitmap bitmap, int i, int i2) {
        Bitmap.Config config;
        int min;
        int min2;
        Bitmap e;
        RectF rectF;
        RectF rectF2;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        float f = this.b;
        if (f > 0.0f) {
            min = (int) (i - (f * 2.0f));
            min2 = (int) (i2 - (f * 2.0f));
            e = cVar.e(i, i2, config);
            if (e == null) {
                e = Bitmap.createBitmap(i, i2, config);
            }
        } else {
            min = Math.min(width, i);
            min2 = Math.min(height, i2);
            e = cVar.e(min, min2, config);
            if (e == null) {
                e = Bitmap.createBitmap(min, min2, config);
            }
        }
        Canvas canvas = new Canvas(e);
        Paint paint = new Paint();
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        if (width <= min && height <= min2) {
            if (this.b > 0.0f) {
                Matrix matrix = new Matrix();
                float f2 = (i - width) / 2.0f;
                float f3 = (i2 - height) / 2.0f;
                matrix.setTranslate(f2, f3);
                bitmapShader.setLocalMatrix(matrix);
                rectF2 = new RectF(f2, f3, (width + i) / 2.0f, (height + i2) / 2.0f);
            } else {
                Matrix matrix2 = new Matrix();
                float f4 = (min - width) / 2.0f;
                float f5 = (min2 - height) / 2.0f;
                matrix2.setTranslate(f4, f5);
                bitmapShader.setLocalMatrix(matrix2);
                rectF2 = new RectF(f4, f5, (min + width) / 2.0f, (min2 + height) / 2.0f);
            }
        } else {
            float f6 = min;
            float f7 = width;
            float f8 = min2;
            float f9 = height;
            float min3 = Math.min(f6 / f7, f8 / f9);
            Matrix matrix3 = new Matrix();
            if (this.b > 0.0f) {
                float f10 = f7 * min3;
                float f11 = f9 * min3;
                float f12 = (i - f10) / 2.0f;
                float f13 = (i2 - f11) / 2.0f;
                matrix3.setTranslate(f12, f13);
                matrix3.postScale(min3, min3, f12, f13);
                rectF = new RectF(f12, f13, f10 + f12, f11 + f13);
            } else {
                float f14 = f7 * min3;
                float f15 = f9 * min3;
                float f16 = (f6 - f14) / 2.0f;
                float f17 = (f8 - f15) / 2.0f;
                matrix3.setTranslate(f16, f17);
                matrix3.postScale(min3, min3, f16, f17);
                rectF = new RectF(f16, f17, f14 + f16, f15 + f17);
            }
            rectF2 = rectF;
            bitmapShader.setLocalMatrix(matrix3);
        }
        float f18 = this.f15537a;
        canvas.drawRoundRect(rectF2, f18, f18, paint);
        if (this.b > 0.0f) {
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setAntiAlias(true);
            paint2.setColor(this.c);
            paint2.setStrokeWidth(this.b);
            float f19 = this.b / 2.0f;
            RectF rectF3 = new RectF(f19, f19, i - f19, i2 - f19);
            float f20 = this.f15537a;
            canvas.drawRoundRect(rectF3, f20, f20, paint2);
        }
        return e;
    }

    @Override // com.bumptech.glide.load.Transformation
    public String getId() {
        return "RoundedImageTransform.com.xunmeng.pinduoduo.glide" + this.f15537a + this.b + this.c;
    }

    public c(Context context, float f, float f2) {
        this(context, f, f2, -2039584);
    }

    public c(Context context, float f, float f2, int i) {
        super(context);
        this.f15537a = 0.0f;
        this.b = 0.0f;
        this.f15537a = f;
        this.b = f2;
        this.c = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(com.bumptech.glide.load.engine.a.c cVar, Bitmap bitmap, int i, int i2) {
        return d(cVar, bitmap, i, i2);
    }
}
