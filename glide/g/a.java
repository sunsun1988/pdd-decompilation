package com.xunmeng.pinduoduo.glide.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import com.bumptech.glide.load.engine.a.c;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends BitmapTransformation {

    /* renamed from: a  reason: collision with root package name */
    private final int f15564a;
    private final int b;
    private final Context c;

    @Override // com.bumptech.glide.load.Transformation
    public String getId() {
        return this.f15564a + "com.xunmeng.pinduoduo.glide.transformations.BlurTransformation" + this.b;
    }

    public a(Context context, int i, int i2) {
        super(context);
        this.c = context;
        this.f15564a = i;
        this.b = i2;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    protected Bitmap transform(c cVar, Bitmap bitmap, int i, int i2) {
        Bitmap.Config config;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.b;
        int i4 = width / i3;
        int i5 = height / i3;
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap e = cVar.e(i4, i5, config);
        if (e == null) {
            e = Bitmap.createBitmap(i4, i5, config);
        }
        Canvas canvas = new Canvas(e);
        int i6 = this.b;
        canvas.scale(1.0f / i6, 1.0f / i6);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            return com.xunmeng.pinduoduo.glide.g.a.b.a(this.c, e, this.f15564a);
        } catch (RSRuntimeException unused) {
            return com.xunmeng.pinduoduo.glide.g.a.a.a(e, this.f15564a, true);
        }
    }
}
