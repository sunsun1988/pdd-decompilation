package com.xunmeng.pinduoduo.resident_notification.view_parser;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.f("ImageCacheUtils", "CS");

    static {
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(String str) {
        if (!i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074CJ", "0");
            return false;
        }
        String g = g(str);
        if (TextUtils.isEmpty(g)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074CS", "0");
            return false;
        }
        try {
            boolean exists = new File(g).exists();
            Logger.logD("Pdd.ImageCacheUtils", "check img, cached: " + exists + ", url: " + str, "0");
            return exists;
        } catch (Exception e) {
            Logger.logE("Pdd.ImageCacheUtils", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap c(String str) {
        FileInputStream fileInputStream;
        boolean z;
        Closeable closeable = null;
        if (!i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dd", "0");
            return null;
        }
        String g = g(str);
        try {
            if (TextUtils.isEmpty(g)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074CS", "0");
                return null;
            }
            try {
                fileInputStream = new FileInputStream(g);
            } catch (Exception e) {
                e = e;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                com.aimi.android.common.util.g.d(closeable);
                throw th;
            }
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream);
                StringBuilder sb = new StringBuilder();
                sb.append("get img, cached: ");
                if (decodeStream != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(", url: ");
                sb.append(str);
                Logger.logD("Pdd.ImageCacheUtils", sb.toString(), "0");
                com.aimi.android.common.util.g.d(fileInputStream);
                return decodeStream;
            } catch (Exception e2) {
                e = e2;
                Logger.logE("Pdd.ImageCacheUtils", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                com.aimi.android.common.util.g.d(fileInputStream);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable = com.pushsdk.a.d;
        }
    }

    private static long f(String str) {
        String b = d.b(str);
        if (TextUtils.isEmpty(b)) {
            return -1L;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(b, "::");
        if (k.length != 2) {
            return -1L;
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(k[1], -1L);
    }

    private static String g(String str) {
        String b = d.b(str);
        if (TextUtils.isEmpty(b)) {
            return com.pushsdk.a.d;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(b, "::");
        if (k.length != 2) {
            return com.pushsdk.a.d;
        }
        return k[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2) {
        if (!i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Cg", "0");
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.mmkv.a aVar = d;
            aVar.putString(str, str2 + "::" + h());
            Logger.logI("Pdd.ImageCacheUtils", "save img, url:" + str + ", file: " + str2, "0");
        } else {
            Logger.logI("Pdd.ImageCacheUtils", "save failed due to invalid params, url: " + str + ", file" + str2, "0");
        }
    }

    private static void e() {
        if (!i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dp", "0");
            return;
        }
        long j = d.getLong("last_clear_timestamp", 0L);
        if (j != 0 && h() - j < 86400000) {
            Logger.logI("Pdd.ImageCacheUtils", "last clear time: " + DateUtil.getOrderTime(j), "0");
            return;
        }
        d.putLong("last_clear_timestamp", h());
        String[] i = d.i();
        if (i != null && i.length >= 1) {
            for (String str : i) {
                long f = f(str);
                if (f != -1 && h() - f > 604800000) {
                    Logger.logI("Pdd.ImageCacheUtils", "clear, save time: " + DateUtil.getOrderTime(f) + ", url: " + str, "0");
                    d.remove(str);
                }
            }
        }
    }

    private static long h() {
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.x("notification.use_local_time"))) {
            return System.currentTimeMillis();
        }
        return TimeStamp.getRealLocalTimeV2();
    }

    private static boolean i() {
        return AbTest.instance().isFlowControl("ab_use_glide_cache_5630", true);
    }
}
