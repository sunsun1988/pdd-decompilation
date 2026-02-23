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
/* loaded from: classes4.dex */
public class d extends BitmapTransformation {

    /* renamed from: a  reason: collision with root package name */
    private float f15551a;
    private float b;
    private final int c;

    public d(Context context, float f) {
        this(context, f, 0.0f);
    }

    private Bitmap d(com.bumptech.glide.load.engine.a.c cVar, Bitmap bitmap, int i, int i2) {
        Bitmap.Config config;
        RectF rectF;
        float f;
        float f2;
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
        float f3 = i;
        float f4 = this.b;
        int i3 = (int) (f3 - (f4 * 2.0f));
        float f5 = i2;
        int i4 = (int) (f5 - (f4 * 2.0f));
        Bitmap e = cVar.e(i, i2, config);
        if (e == null) {
            e = Bitmap.createBitmap(i, i2, config);
        }
        Canvas canvas = new Canvas(e);
        Paint paint = new Paint();
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        if (width <= i3 && height <= i4) {
            float f6 = width;
            float f7 = height;
            float max = Math.max(i3 / f6, i4 / f7);
            Matrix matrix = new Matrix();
            float f8 = f6 * max;
            float f9 = f7 * max;
            float f10 = f3 - f8;
            if (f10 > 0.0f) {
                f = f10 / 2.0f;
            } else {
                f = 0.0f;
            }
            float f11 = f5 - f9;
            if (f11 > 0.0f) {
                f2 = f11 / 2.0f;
            } else {
                f2 = 0.0f;
            }
            matrix.setTranslate(f, f2);
            matrix.postScale(max, max, f, f2);
            bitmapShader.setLocalMatrix(matrix);
            rectF = new RectF(f, f2, (f8 + f3) / 2.0f, (f9 + f5) / 2.0f);
        } else {
            float f12 = width;
            float f13 = height;
            float max2 = Math.max(i3 / f12, i4 / f13);
            Matrix matrix2 = new Matrix();
            float f14 = f12 * max2;
            float f15 = f13 * max2;
            float f16 = (f3 - f14) / 2.0f;
            float f17 = (f5 - f15) / 2.0f;
            matrix2.setTranslate(f16, f17);
            matrix2.postScale(max2, max2, f16, f17);
            bitmapShader.setLocalMatrix(matrix2);
            rectF = new RectF(f16, f17, f14 + f16, f15 + f17);
        }
        float f18 = this.f15551a;
        canvas.drawRoundRect(rectF, f18, f18, paint);
        if (this.b > 0.0f) {
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setAntiAlias(true);
            paint2.setColor(this.c);
            paint2.setStrokeWidth(this.b);
            float f19 = this.b / 2.0f;
            RectF rectF2 = new RectF(f19, f19, f3 - f19, f5 - f19);
            float f20 = this.f15551a;
            canvas.drawRoundRect(rectF2, f20, f20, paint2);
        }
        return e;
    }

    @Override // com.bumptech.glide.load.Transformation
    public String getId() {
        return "RoundedImageTransform2.com.xunmeng.pinduoduo.glide" + this.f15551a + this.b + this.c;
    }

    public d(Context context, float f, float f2) {
        this(context, f, f2, -2039584);
    }

    public d(Context context, float f, float f2, int i) {
        super(context);
        this.f15551a = 0.0f;
        this.b = 0.0f;
        this.f15551a = f;
        this.b = f2;
        this.c = i;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(com.bumptech.glide.load.engine.a.c cVar, Bitmap bitmap, int i, int i2) {
        return d(cVar, bitmap, i, i2);
    }
}
