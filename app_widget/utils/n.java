package com.xunmeng.pinduoduo.app_widget.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class n {
    private static volatile long g;
    private static volatile boolean h;

    public static void a(JSONObject jSONObject, int i) {
        b(jSONObject, i, 0L, com.pushsdk.a.d);
    }

    public static void b(JSONObject jSONObject, int i, long j, String str) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("ext_info");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        try {
            optJSONObject.put("refresh_source", String.valueOf(i));
            jSONObject.put("ext_info", optJSONObject);
        } catch (Throwable th) {
            Logger.i("WidgetRefreshUtils", th);
        }
    }

    public static synchronized boolean c(int i) {
        synchronized (n.class) {
            if (h) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ku", "0");
                h = false;
                return true;
            } else if (i.i() && SystemClock.elapsedRealtime() - g <= j.c()) {
                Logger.logI("WidgetRefreshUtils", "refreshAll " + i + " fast return ", "0");
                return false;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072kU", "0");
                if (!f(i)) {
                    Logger.logI("WidgetRefreshUtils", "refreshAll " + i + " clock not permitted ", "0");
                    return false;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072kV", "0");
                g = SystemClock.elapsedRealtime();
                return true;
            }
        }
    }

    public static synchronized void d() {
        synchronized (n.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072l0", "0");
            h = true;
        }
    }

    private static int[] i() {
        String format = new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis()));
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(format, ":");
        if (k != null && k.length == 3) {
            int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(k[0], -1);
            int e2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(k[1], -1);
            int e3 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(k[2], -1);
            if (e < 0 || e2 < 0 || e3 < 0) {
                Logger.logI("WidgetRefreshUtils", "illegal time " + format, "0");
                return null;
            }
            return new int[]{e, e2, e3};
        }
        Logger.logI("WidgetRefreshUtils", "time illegal str " + format, "0");
        return null;
    }

    private static boolean j(int i, int i2, int i3, b bVar) {
        int i4 = (i * BotDateUtil.HOUR) + (i2 * 60) + i3;
        int nextInt = RandomUtils.getInstance().nextInt(100);
        if (nextInt <= bVar.d && i >= bVar.f8078a && i < bVar.b) {
            for (int i5 = bVar.f8078a; i5 <= bVar.b; i5++) {
                int i6 = i5 * BotDateUtil.HOUR;
                int i7 = i4 - i6;
                if (Math.abs(i7) <= bVar.c) {
                    Logger.logI("WidgetRefreshUtils", "drop ratio=" + bVar.d + " random=" + nextInt, "0");
                    return true;
                } else if (i7 < 0) {
                    return false;
                } else {
                    int i8 = i4 - (i6 + 1800);
                    if (Math.abs(i8) <= bVar.c) {
                        Logger.logI("WidgetRefreshUtils", "drop ratio=" + bVar.d + " random=" + nextInt, "0");
                        return true;
                    } else if (i8 < 0) {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public static boolean e() {
        int[] i = i();
        if (i == null) {
            return true;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.b(i, 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(i, 1);
        int b3 = com.xunmeng.pinduoduo.aop_defensor.l.b(i, 2);
        if (b2 != 0 && b2 != 30) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lt", "0");
            return true;
        }
        String e = j.e();
        if (TextUtils.isEmpty(e)) {
            e = "{\n\t\"delay_sec\": 20,\n\t\"range_sec\": 16,\n\t\"drop_ratio\": 90\n}";
        }
        c cVar = (c) JSONFormatUtils.fromJson(e, c.class);
        if (cVar == null) {
            Logger.logI("WidgetRefreshUtils", "illegal screen off config " + e, "0");
            return true;
        } else if (Math.abs(b3 - cVar.f8079a) > cVar.b || RandomUtils.getInstance().nextInt(100) > cVar.c) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean f(int i) {
        int[] i2;
        if (!i.n() || (i2 = i()) == null) {
            return true;
        }
        String d = j.d();
        if (TextUtils.isEmpty(d)) {
            d = "{\n\t\"hour_config\": [{\n\t\t\"start\": 4,\n\t\t\"end\": 10,\n\t\t\"range_sec\": 5,\n\t\t\"drop_ratio\": 50,\n\t\t\"source_list\": [2]\n\t}]\n}";
        }
        a aVar = (a) JSONFormatUtils.fromJson(d, a.class);
        if (aVar != null && aVar.f8077a != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.f8077a);
            while (V.hasNext()) {
                b bVar = (b) V.next();
                if (bVar != null && bVar.e != null && bVar.e.contains(Integer.valueOf(i)) && j(com.xunmeng.pinduoduo.aop_defensor.l.b(i2, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(i2, 1), com.xunmeng.pinduoduo.aop_defensor.l.b(i2, 2), bVar)) {
                    return false;
                }
            }
            return true;
        }
        Logger.logI("WidgetRefreshUtils", "illegal dropConfig " + d, "0");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("hour_config")

        /* renamed from: a  reason: collision with root package name */
        public List<b> f8077a;

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {
        @SerializedName(GestureAction.ACTION_START)

        /* renamed from: a  reason: collision with root package name */
        public int f8078a;
        @SerializedName(GestureAction.ACTION_END)
        public int b;
        @SerializedName("range_sec")
        public int c;
        @SerializedName("drop_ratio")
        public int d;
        @SerializedName("source_list")
        public List<Integer> e;

        private b() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class c {
        @SerializedName("delay_sec")

        /* renamed from: a  reason: collision with root package name */
        public int f8079a;
        @SerializedName("range_sec")
        public int b;
        @SerializedName("drop_ratio")
        public int c;

        private c() {
        }
    }
}
