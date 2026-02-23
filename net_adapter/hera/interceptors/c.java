package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.net_interface.hera.b;
import okhttp3.Protocol;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements z {
    public static void c(long j, ah ahVar) {
        boolean z;
        boolean z2;
        if (ahVar != null) {
            try {
                if (ahVar.n() == null || !a(ahVar.n().j().j())) {
                    return;
                }
                long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Network.yak_timeinfo_sync_net_threshold", "1000"), 1000L);
                if (j > f) {
                    z = false;
                } else {
                    z = true;
                }
                long b = com.xunmeng.pinduoduo.net_interface.hera.b.a().b();
                if (j > b) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z && !z2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000749n\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(f), Long.valueOf(b), ahVar.n().j());
                    return;
                }
                String t = ahVar.t("yak-timeinfo");
                if (TextUtils.isEmpty(t)) {
                    return;
                }
                String[] split = t.split("\\|");
                if (split != null && split.length == 2) {
                    long f2 = com.xunmeng.pinduoduo.basekit.commonutil.b.f(split[0], -1L);
                    long f3 = com.xunmeng.pinduoduo.basekit.commonutil.b.f(split[1], -1L);
                    long j2 = (j - f3) / 2;
                    long j3 = f2 + j2 + f3;
                    if (f2 > 0 && f3 >= 0 && j3 > 0) {
                        if (z) {
                            d(j3, com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("Network.yak_timeinfo_try_sync_delta", "500"), 500L), ahVar.n().j().toString(), ahVar.o());
                        }
                        if (z2 && AbTest.instance().isFlowControl("ab_correct_time_with_ntp_service_5430", true)) {
                            e(j2, j3, com.xunmeng.pinduoduo.net_interface.hera.b.a().c(), ahVar.n().j().toString(), ahVar.o());
                            return;
                        }
                        return;
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u000749W\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(f2), Long.valueOf(f3), Long.valueOf(j3), ahVar.n().j(), ahVar.v());
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u000749V\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", t, ahVar.n().j(), ahVar.v());
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074a0\u0005\u0007%s", "0", Log.getStackTraceString(e));
            }
        }
    }

    private static synchronized void d(long j, long j2, String str, Protocol protocol) {
        synchronized (c.class) {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            long j3 = realLocalTimeV2 - j;
            if (Math.abs(j3) > j2) {
                TimeStamp.syncSvrTimeStamp(j);
                Logger.logI("ContainerNetworkInterceptor", "trySyncTimeStamp clientTime:%d, nowTime:%d, estimateCurTimeStamp:%d, trySyncDelta:%d, miss:%d, url:%s, protocol:%s", "0", Long.valueOf(System.currentTimeMillis()), Long.valueOf(realLocalTimeV2), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), str, protocol);
            } else {
                Logger.logI("ContainerNetworkInterceptor", "no need trySyncTimeStamp clientTime:%d, nowTime:%d, estimateCurTimeStamp:%d, trySyncDelta:%d, miss:%d, url:%s, protocol:%s", "0", Long.valueOf(System.currentTimeMillis()), Long.valueOf(realLocalTimeV2), Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), str, protocol);
            }
        }
    }

    private static synchronized void e(long j, long j2, long j3, String str, Protocol protocol) {
        synchronized (c.class) {
            b.a f = com.xunmeng.pinduoduo.net_interface.hera.b.a().f();
            if (Math.abs(f.f18302a - j2) <= j3 && j >= f.b && f.b >= 0) {
                Logger.logI("ContainerNetworkInterceptor", "no need trySyncTimeStampV2 clientTime:%d, nowTime:%d, estimateCurTimeStamp:%d, trySyncDelta:%d, miss:%d, url:%s, protocol:%s, maxTimeErrorRange:%s", "0", Long.valueOf(System.currentTimeMillis()), Long.valueOf(f.f18302a), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(f.f18302a - j2), str, protocol, Long.valueOf(j));
            }
            com.xunmeng.pinduoduo.net_interface.hera.b.a().d(j2, j);
            Logger.logI("ContainerNetworkInterceptor", "trySyncTimeStampV2 clientTime:%d, nowTime:%d, estimateCurTimeStamp:%d, trySyncDelta:%d, miss:%d, url:%s, protocol:%s, maxTimeErrorRange:%s", "0", Long.valueOf(System.currentTimeMillis()), Long.valueOf(f.f18302a), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(f.f18302a - j2), str, protocol, Long.valueOf(j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8 A[Catch: Exception -> 0x0163, TryCatch #1 {Exception -> 0x0163, blocks: (B:3:0x0017, B:5:0x002c, B:11:0x0037, B:16:0x0047, B:17:0x004e, B:19:0x0058, B:21:0x005e, B:23:0x0068, B:25:0x0072, B:27:0x0083, B:29:0x008a, B:36:0x00a2, B:38:0x00a8, B:47:0x00c5, B:51:0x00d7, B:52:0x00db, B:54:0x00e5, B:30:0x008f, B:32:0x0095, B:34:0x009b, B:40:0x00af, B:42:0x00b5, B:44:0x00bb), top: B:84:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5 A[Catch: Exception -> 0x0163, TryCatch #1 {Exception -> 0x0163, blocks: (B:3:0x0017, B:5:0x002c, B:11:0x0037, B:16:0x0047, B:17:0x004e, B:19:0x0058, B:21:0x005e, B:23:0x0068, B:25:0x0072, B:27:0x0083, B:29:0x008a, B:36:0x00a2, B:38:0x00a8, B:47:0x00c5, B:51:0x00d7, B:52:0x00db, B:54:0x00e5, B:30:0x008f, B:32:0x0095, B:34:0x009b, B:40:0x00af, B:42:0x00b5, B:44:0x00bb), top: B:84:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5 A[Catch: Exception -> 0x0163, TRY_LEAVE, TryCatch #1 {Exception -> 0x0163, blocks: (B:3:0x0017, B:5:0x002c, B:11:0x0037, B:16:0x0047, B:17:0x004e, B:19:0x0058, B:21:0x005e, B:23:0x0068, B:25:0x0072, B:27:0x0083, B:29:0x008a, B:36:0x00a2, B:38:0x00a8, B:47:0x00c5, B:51:0x00d7, B:52:0x00db, B:54:0x00e5, B:30:0x008f, B:32:0x0095, B:34:0x009b, B:40:0x00af, B:42:0x00b5, B:44:0x00bb), top: B:84:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110 A[Catch: Exception -> 0x0161, TryCatch #2 {Exception -> 0x0161, blocks: (B:56:0x0100, B:58:0x0110, B:61:0x012d, B:63:0x0153, B:60:0x0118), top: B:86:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0153 A[Catch: Exception -> 0x0161, TRY_LEAVE, TryCatch #2 {Exception -> 0x0161, blocks: (B:56:0x0100, B:58:0x0110, B:61:0x012d, B:63:0x0153, B:60:0x0118), top: B:86:0x0100 }] */
    @Override // okhttp3.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.ah b(okhttp3.z.a r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.net_adapter.hera.interceptors.c.b(okhttp3.z$a):okhttp3.ah");
    }

    public static boolean a(String str) {
        if (AbTest.instance().isFlowControl("ab_yak_timeinfo_sync_timestamp_enable_5150", true) && com.xunmeng.pinduoduo.net_adapter.hera.b.b().c(str)) {
            return true;
        }
        return false;
    }
}
