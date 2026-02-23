package com.xunmeng.pinduoduo.pmm.sampling;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.pmm.PMMReport;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static final ConcurrentHashMap<String, Integer> f = new ConcurrentHashMap<>();
    private static final String g = UUID.randomUUID().toString();

    public static boolean b(int i) {
        if (h(null, "pid", "$DAY") < i) {
            return true;
        }
        return false;
    }

    public static boolean a(int i) {
        if (new Random().nextInt(10000) < i) {
            return true;
        }
        return false;
    }

    public static boolean c(int i) {
        if (h("custom", "pid", "$DAY") < i) {
            return true;
        }
        return false;
    }

    public static boolean d(int i) {
        if (h("global", "pid", "$DAY") < i) {
            return true;
        }
        return false;
    }

    private static int i(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        try {
            concurrentHashMap = f;
            num = (Integer) l.g(concurrentHashMap, str);
        } catch (Throwable th) {
            Logger.logW("PddReport.SamplingUtil", "getRandomValueFromCache throw " + th.toString(), "0");
        }
        if (num != null) {
            return num.intValue();
        }
        String digest = MD5Utils.digest(str.toUpperCase());
        if (!TextUtils.isEmpty(digest)) {
            int abs = Math.abs(digest.hashCode() % 10000);
            concurrentHashMap.put(str, Integer.valueOf(abs));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074pn\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(abs));
            return abs;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
        if (r1 == 1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
        if (r1 == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
        return l(com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil.FORMAT_DATE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0054, code lost:
        return l("yyyy-MM-WW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
        return l("yyyy-MM-dd-HH");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String k(java.lang.String r7) {
        /*
            java.lang.String r0 = ""
            boolean r1 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "yyyy-MM-dd"
            if (r1 == 0) goto Lf
            java.lang.String r7 = l(r2)     // Catch: java.lang.Throwable -> L5c
            return r7
        Lf:
            r1 = -1
            int r3 = r7.hashCode()     // Catch: java.lang.Throwable -> L5c
            r4 = 35470344(0x21d3c08, float:1.1551766E-37)
            r5 = 2
            r6 = 1
            if (r3 == r4) goto L3a
            r4 = 35907096(0x223e618, float:1.2041382E-37)
            if (r3 == r4) goto L30
            r4 = 1096745865(0x415f0389, float:13.938363)
            if (r3 == r4) goto L26
            goto L43
        L26:
            java.lang.String r3 = "$EMPTY"
            boolean r7 = r7.equals(r3)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L43
            r1 = 0
            goto L43
        L30:
            java.lang.String r3 = "$WEEK"
            boolean r7 = r7.equals(r3)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L43
            r1 = 2
            goto L43
        L3a:
            java.lang.String r3 = "$HOUR"
            boolean r7 = r7.equals(r3)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L43
            r1 = 1
        L43:
            if (r1 == 0) goto L5c
            if (r1 == r6) goto L55
            if (r1 == r5) goto L4e
            java.lang.String r7 = l(r2)     // Catch: java.lang.Throwable -> L5c
            return r7
        L4e:
            java.lang.String r7 = "yyyy-MM-WW"
            java.lang.String r7 = l(r7)     // Catch: java.lang.Throwable -> L5c
            return r7
        L55:
            java.lang.String r7 = "yyyy-MM-dd-HH"
            java.lang.String r7 = l(r7)     // Catch: java.lang.Throwable -> L5c
            return r7
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.pmm.sampling.f.k(java.lang.String):java.lang.String");
    }

    private static String l(String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(TimeStamp.getRealLocalTimeV2()));
    }

    public static boolean e(int i, String str, String str2, String str3) {
        if (h(str, str2, str3) < i) {
            return true;
        }
        return false;
    }

    private static int h(String str, String str2, String str3) {
        String str4;
        String j = j(str2);
        String k = k(str3);
        if (TextUtils.isEmpty(str)) {
            str4 = j + "#" + k;
        } else {
            str4 = j + "#" + k + "#" + str;
        }
        int i = i(str4);
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074oU\u0005\u0007%s\u0005\u0007%d", "0", str4, Integer.valueOf(i));
        return i;
    }

    private static String j(String str) {
        String pid = PMMReport.getInstance().getPid();
        String uid = PMMReport.getInstance().getUid();
        if (l.R(GroupMemberFTSPO.UID, str) || (l.R("uid&pid", str) && !TextUtils.isEmpty(uid))) {
            pid = uid;
        }
        if (TextUtils.isEmpty(pid)) {
            return g;
        }
        return pid;
    }
}
