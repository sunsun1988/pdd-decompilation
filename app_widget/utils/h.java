package com.xunmeng.pinduoduo.app_widget.utils;

import android.app.PddActivityThread;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextUtils;
import android.widget.RemoteViews;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static RemoteViews a() {
        if (!i.o()) {
            return null;
        }
        String currentPackageName = PddActivityThread.currentPackageName();
        RemoteViews remoteViews = new RemoteViews(currentPackageName, (int) R.layout.pdd_res_0x7f0c0704);
        remoteViews.setImageViewBitmap(R.id.pdd_res_0x7f091f01, b(40.0f, j.p()));
        remoteViews.setImageViewBitmap(R.id.pdd_res_0x7f091efe, b(40.0f, j.q()));
        remoteViews.setImageViewBitmap(R.id.pdd_res_0x7f091eff, b(40.0f, j.r()));
        RemoteViews remoteViews2 = new RemoteViews(currentPackageName, (int) R.layout.app_widget_watermark_root);
        remoteViews2.addView(R.id.water_mark_root, remoteViews);
        return remoteViews2;
    }

    public static Bitmap b(float f, int i) {
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        Paint paint = new Paint();
        paint.setTextSize(f);
        paint.setColor(i);
        Path path = new Path();
        paint.getTextPath(e, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(e), 0.0f, f, path);
        Bitmap createBitmap = Bitmap.createBitmap(((int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, e)) + 1, ((int) (paint.getFontMetrics().bottom - paint.getFontMetrics().top)) + 1, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawPath(path, paint);
        return createBitmap;
    }
}
