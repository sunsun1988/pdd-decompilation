package com.xunmeng.pinduoduo.order.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {
    public Activity b;

    /* renamed from: a  reason: collision with root package name */
    public PddHandler f18872a = HandlerBuilder.getMainHandler(ThreadBiz.Order);
    public int c = 0;
    private final int h = 100;
    public final Runnable d = new Runnable() { // from class: com.xunmeng.pinduoduo.order.utils.v.1
        @Override // java.lang.Runnable
        public void run() {
            Window window;
            View decorView;
            String str;
            int i;
            if (v.this.b == null || (window = v.this.b.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            v.g(v.this);
            Bitmap createBitmap = Bitmap.createBitmap(1, CommandConfig.VIDEO_DUMP, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            float f = (-decorView.getWidth()) / 4.0f;
            float f2 = -ScreenUtil.getStatusBarHeight(v.this.b);
            Logger.logI("OrderCheckScreenBlackUtil", "dx: " + f + ", dy: " + f2, "0");
            canvas.translate(f, f2);
            decorView.draw(canvas);
            int[] iArr = new int[CommandConfig.VIDEO_DUMP];
            try {
                createBitmap.getPixels(iArr, 0, 1, 0, 0, 1, CommandConfig.VIDEO_DUMP);
                str = "OrderCheckScreenBlackUtil";
            } catch (Exception e) {
                str = "OrderCheckScreenBlackUtil";
                Logger.logI(str, "getPixels exception: " + e, "0");
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 200; i3++) {
                int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3);
                Logger.logI(str, "pixels: " + i3 + ": " + b, "0");
                int alpha = Color.alpha(b);
                int red = Color.red(b);
                int green = Color.green(b);
                int blue = Color.blue(b);
                if (red == 0 && green == 0 && blue == 0 && alpha == 255) {
                    i = 1;
                } else {
                    i = 0;
                }
                i2 += i;
            }
            Logger.logI(str, "length: " + CommandConfig.VIDEO_DUMP + " ,blackPixelCount: " + i2 + ", count: " + v.this.c, "0");
            createBitmap.recycle();
            if (i2 == 200) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ha", "0");
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "position", "dx: " + f + ", dy: " + f2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "count", String.valueOf(v.this.c));
                z.n(hashMap, z.e, "从物流页返回出现“黑屏”");
            } else if (v.this.c >= 100) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074he", "0");
            } else {
                v.this.f18872a.postDelayed("OrderCheckScreenBlackUtil#CheckScreen", v.this.d, 100L);
            }
        }
    };

    static /* synthetic */ int g(v vVar) {
        int i = vVar.c;
        vVar.c = i + 1;
        return i;
    }

    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gD", "0");
        this.f18872a.removeCallbacks(this.d);
        this.c = 0;
        this.f18872a.postDelayed("OrderCheckScreenBlackUtil#CheckScreen", this.d, 100L);
    }

    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074gE", "0");
        this.f18872a.removeCallbacks(this.d);
    }
}
