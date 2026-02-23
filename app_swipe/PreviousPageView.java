package com.xunmeng.pinduoduo.app_swipe;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PreviousPageView extends View {

    /* renamed from: a  reason: collision with root package name */
    int f7968a;
    private Activity c;
    private Bitmap d;
    private Paint e;

    public boolean b(View view) {
        Bitmap p;
        if (view == null) {
            this.d = null;
            this.e = null;
            return false;
        }
        Activity activity = this.c;
        if ((activity instanceof com.xunmeng.pinduoduo.app_swipe.a.c) && (p = ((com.xunmeng.pinduoduo.app_swipe.a.c) activity).p()) != null) {
            try {
                this.d = Bitmap.createBitmap(p, 0, this.f7968a, p.getWidth(), p.getHeight() - this.f7968a, (Matrix) null, true);
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072id\u0005\u0007%s", "0", l.r(th));
            }
        } else {
            view.setDrawingCacheEnabled(true);
            try {
                Bitmap drawingCache = view.getDrawingCache();
                this.d = Bitmap.createBitmap(drawingCache, 0, this.f7968a, drawingCache.getWidth(), drawingCache.getHeight() - this.f7968a, (Matrix) null, true);
                view.setDrawingCacheEnabled(false);
            } catch (Throwable th2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072ip\u0005\u0007%s", "0", l.r(th2));
                view.setDrawingCacheEnabled(false);
                this.d = null;
                this.e = null;
                return false;
            }
        }
        if (this.d == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072iI", "0");
            return false;
        }
        invalidate();
        return true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.e);
        }
    }

    public PreviousPageView(Activity activity) {
        super(activity);
        this.c = activity;
        this.e = new Paint();
    }

    public void setHeight(int i) {
        this.f7968a = i;
    }
}
