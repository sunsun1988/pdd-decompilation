package com.xunmeng.pinduoduo.msg_floating.a;

import android.app.PddActivityThread;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.msg_floating.data.DisplayControlData;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.msg_floating.ui.view.MeasuredDrawLayout;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final int u = Color.argb(3, 0, 255, 0);

    public static boolean o(FloatingData floatingData) {
        DisplayControlData popupInfo;
        return (floatingData == null || (popupInfo = floatingData.getPopupInfo()) == null || !popupInfo.needShowOnLocalDau()) ? false : true;
    }

    public static long b() {
        String a2 = com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_ares_cold_time_6720", "60000");
        Logger.logI("LFS.CommonUtil", "getFloatingViewFrequencyLimitTime: " + a2, "0");
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(a2, 60000L);
    }

    public static int i() {
        String B = com.xunmeng.pinduoduo.msg_floating.biz.c.B();
        try {
            if (!TextUtils.isEmpty(B)) {
                Logger.logI("LFS.CommonUtil", "current water mark color: " + B, "0");
                return Color.parseColor(B);
            }
        } catch (Exception unused) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000742T", "0");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000742U", "0");
        return u;
    }

    public static void j(final FloatingData floatingData) {
        com.xunmeng.pinduoduo.msg_base_resource.util.g.d("LFS#wakeupWhenScreenOn", new Runnable(floatingData) { // from class: com.xunmeng.pinduoduo.msg_floating.a.b

            /* renamed from: a  reason: collision with root package name */
            private final FloatingData f18181a;

            @Override // java.lang.Runnable
            public void run() {
                a.w(this.f18181a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18181a = floatingData;
            }
        });
    }

    public static Map<String, String> l(FloatingData floatingData) {
        HashMap hashMap = new HashMap();
        if (floatingData != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "res_id", floatingData.getAckId());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "impr_scene", floatingData.getImprScene());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "impr_type", floatingData.getImprType());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "biz_type", floatingData.getBizType());
        }
        return hashMap;
    }

    public static void m(int i, FloatingData floatingData, g.a aVar) {
        if (floatingData != null) {
            aVar.j(i);
            aVar.f(floatingData.getAckId());
            aVar.g(floatingData.getBizType());
            aVar.i(floatingData.getRequestId());
            aVar.h(floatingData.getResourceType());
        }
    }

    public static boolean q() {
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_dis_open_time_check_6860", false)) {
            return false;
        }
        Long r = r();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(p.c(r));
        int i = calendar.get(11);
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_mrs_open_a_limit_time_6860", "0"), 0);
        Logger.logI("LFS.CommonUtil", "iaolt: " + r + ", " + i + ", " + e, "0");
        if (e <= 0 || i < e) {
            return false;
        }
        return true;
    }

    public static boolean s() {
        int[] e;
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_dis_check_a_quota_6860", false) || (e = com.xunmeng.pinduoduo.market_ad_common.c.a.e()) == null || e.length != 2) {
            return false;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(e, 0);
        int g = com.xunmeng.pinduoduo.market_ad_common.c.a.g("ares");
        Logger.logI("LFS.CommonUtil", "iahq: " + b + "," + g, "0");
        if (b >= g) {
            return false;
        }
        return true;
    }

    private static boolean v() {
        boolean z;
        try {
            z = ((Boolean) AccessibilityManager.class.getMethod("isHighTextContrastEnabled", new Class[0]).invoke((AccessibilityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "accessibility"), new Object[0])).booleanValue();
        } catch (Throwable th) {
            Logger.e("LFS.CommonUtil", th);
            z = true;
        }
        Logger.logI("LFS.CommonUtil", "isHighContrastText: " + z, "0");
        return z;
    }

    public static int a(int i) {
        return (i * ScreenUtil.getDisplayWidth()) / 375;
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.permission.b.c.n(PddActivityThread.getApplication(), "OVERLAY");
    }

    public static String e(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = com.pushsdk.a.d;
        if (isEmpty) {
            return com.pushsdk.a.d;
        }
        int indexOf = str.indexOf("?");
        if (indexOf >= 0 && indexOf <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            try {
                str2 = str.substring(0, indexOf).replace(".html", com.pushsdk.a.d);
            } catch (Exception unused) {
            }
            Logger.logI("LFS.Util", "parsePageUrl: " + str2 + ", " + str, "0");
        }
        return str2;
    }

    public static void f(MeasuredDrawLayout measuredDrawLayout, Context context) {
        if (v() && com.xunmeng.pinduoduo.msg_floating.biz.c.p()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000741Z", "0");
            return;
        }
        try {
            ImageView imageView = new ImageView(context);
            imageView.setBackgroundColor(0);
            imageView.setClickable(false);
            imageView.setFocusable(false);
            String d = com.xunmeng.pinduoduo.msg_base_resource.util.a.d(com.xunmeng.pinduoduo.basekit.a.b.b().e().getBytes());
            if (TextUtils.isEmpty(d)) {
                d = com.xunmeng.pinduoduo.msg_base_resource.util.a.d("null".getBytes());
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742j", "0");
            measuredDrawLayout.setMeasureCallback(new m(measuredDrawLayout, imageView, d));
        } catch (Throwable th) {
            Logger.i("LFS.CommonUtil", "addWatermark fail: ", th);
        }
    }

    public static Bitmap g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        float dip2px = ScreenUtil.dip2px(14.0f);
        Paint paint = new Paint();
        paint.setTextSize(dip2px);
        paint.setColor(Color.argb(3, 0, 255, 0));
        paint.setFakeBoldText(true);
        Path path = new Path();
        paint.getTextPath(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 0.0f, dip2px, path);
        Bitmap createBitmap = Bitmap.createBitmap(((int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str)) + 1, ((int) (paint.getFontMetrics().bottom - paint.getFontMetrics().top)) + 1, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawPath(path, paint);
        return createBitmap;
    }

    public static Bitmap h(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!com.xunmeng.pinduoduo.msg_floating.biz.c.x()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742B", "0");
            return g(str);
        } else if (i > 0 && i2 > 0) {
            float dip2px = ScreenUtil.dip2px(22.0f);
            Paint paint = new Paint();
            paint.setTextSize(dip2px);
            paint.setColor(i());
            paint.setFakeBoldText(true);
            if (Build.VERSION.SDK_INT >= 21) {
                paint.setLetterSpacing(0.15f);
            }
            paint.setAntiAlias(true);
            Path path = new Path();
            paint.getTextPath(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 0.0f, dip2px, path);
            Bitmap createBitmap = Bitmap.createBitmap(((int) com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str)) + 30, ((int) (paint.getFontMetrics().bottom - paint.getFontMetrics().top)) + 30, Bitmap.Config.ARGB_8888);
            new Canvas(createBitmap).drawPath(path, paint);
            Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap2);
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setShader(new BitmapShader(createBitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT));
            canvas.drawRect(canvas.getClipBounds(), paint2);
            createBitmap.recycle();
            return createBitmap2;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742C", "0");
            return g(str);
        }
    }

    public static com.xunmeng.pinduoduo.market_ad_common.scheduler.g n(int i, FloatingData floatingData) {
        g.a q = com.xunmeng.pinduoduo.market_ad_common.scheduler.g.q();
        m(i, floatingData, q);
        return q.a();
    }

    public static boolean p() {
        if (AppUtils.z() == 2) {
            return true;
        }
        return false;
    }

    public static Long r() {
        boolean z;
        long realLocalTimeV2;
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.x("notification.use_local_time"))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            realLocalTimeV2 = System.currentTimeMillis();
        } else {
            realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        }
        return Long.valueOf(realLocalTimeV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(FloatingData floatingData) {
        if (!com.xunmeng.pinduoduo.msg_floating.biz.c.h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742V", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000742W", "0");
        if (floatingData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742X", "0");
        } else if (!floatingData.localValid()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742Y", "0");
        } else if (!floatingData.isValid()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742Z", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007430", "0");
        }
    }

    public static void k(FloatingData floatingData) {
        com.xunmeng.pinduoduo.msg_floating.data.a.b(floatingData);
    }

    public static String d() {
        return "1";
    }
}
