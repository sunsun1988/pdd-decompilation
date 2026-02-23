package com.xunmeng.pinduoduo.image_crop.crop;

import android.content.Context;
import android.graphics.Paint;
import android.util.TypedValue;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static Paint b(Context context) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAlpha(TDnsSourceType.kDSourceSession);
        paint.setStrokeWidth(TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics()));
        return paint;
    }

    public static Paint c(Context context) {
        Paint paint = new Paint();
        paint.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#4D000000"));
        return paint;
    }

    public static Paint a(Context context) {
        float applyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAlpha(TDnsSourceType.kDSourceSession);
        paint.setStrokeWidth(applyDimension);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static Paint d(Context context) {
        float applyDimension = TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics());
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStrokeWidth(applyDimension);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static float e() {
        return 4.0f;
    }

    public static float f() {
        return 1.0f;
    }
}
