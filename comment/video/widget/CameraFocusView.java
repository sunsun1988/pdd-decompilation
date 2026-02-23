package com.xunmeng.pinduoduo.comment.video.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CameraFocusView extends View {
    private static final int g = ScreenUtil.dip2px(80.0f);
    private static final int h = ScreenUtil.dip2px(140.0f);
    private static final int i = ScreenUtil.dip2px(6.0f);
    private Paint j;
    private Paint k;
    private int l;
    private b m;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private class a implements Runnable {
        private final long b;
        private final Interpolator c;

        public a() {
            CameraFocusView.this.l = CameraFocusView.h;
            this.b = SystemClock.elapsedRealtime();
            this.c = new LinearInterpolator();
        }

        @Override // java.lang.Runnable
        public void run() {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.b;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073bY\u0005\u0007%s", "0", Long.valueOf(elapsedRealtime));
            if (elapsedRealtime >= 300) {
                if (CameraFocusView.this.m != null) {
                    CameraFocusView.this.m.e();
                    return;
                }
                return;
            }
            float interpolation = this.c.getInterpolation(((float) elapsedRealtime) / 300.0f);
            if (300 - elapsedRealtime >= 16) {
                CameraFocusView.this.l = (int) (CameraFocusView.h - (CameraFocusView.h * interpolation));
            }
            if (CameraFocusView.this.l < CameraFocusView.g) {
                CameraFocusView.this.l = CameraFocusView.g;
            }
            CameraFocusView.this.invalidate();
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "CameraFocusView#AnimRunnable#run", this, 16L);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void e();

        void f(int i);
    }

    private void n() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(-1);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(ScreenUtil.dip2px(1.0f));
        this.j.setAntiAlias(true);
        this.j.setAlpha(1000);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.k.setColor(-1);
        this.k.setStrokeWidth(ScreenUtil.dip2px(1.0f));
        this.k.setAntiAlias(true);
    }

    public CameraFocusView(Context context) {
        super(context);
        n();
    }

    public void a() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Comment, "CameraFocusView#exeAnimate", new a());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i2;
        int i3;
        super.onDraw(canvas);
        int i4 = this.l;
        canvas.drawRect(1.0f, 1.0f, i4, i4, this.j);
        float f = i4 / 2;
        int i5 = i;
        canvas.drawLine(0.0f, f, i5, f, this.k);
        canvas.drawLine(f, 0.0f, f, i5, this.k);
        canvas.drawLine(i2 - i5, f, this.l, f, this.k);
        canvas.drawLine(f, i3 - i5, f, this.l, this.k);
        b bVar = this.m;
        if (bVar != null) {
            bVar.f(this.l / 2);
        }
    }

    public void setListener(b bVar) {
        this.m = bVar;
    }
}
