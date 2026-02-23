package com.xunmeng.pinduoduo.meepo.core.g;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static boolean b(String str, String str2) {
        String str3;
        int n = l.n(str, 47);
        if (n != -1) {
            str3 = i.b(str, 0, n);
        } else {
            str3 = null;
        }
        if (!TextUtils.isEmpty(str3) && !TextUtils.equals(r.a(str2).getHost(), str3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007405", "0");
            return false;
        }
        return a(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:34:0x009d, B:35:0x00a5, B:37:0x00ab, B:40:0x00c2), top: B:47:0x009d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r9, java.lang.String r10) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            r1 = 0
            if (r0 != 0) goto Ld8
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto Lf
            goto Ld8
        Lf:
            r0 = 63
            int r0 = r9.indexOf(r0)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = -1
            r4 = 1
            if (r0 == r3) goto L49
            int r3 = r0 + 1
            java.lang.String r3 = com.xunmeng.pinduoduo.aop_defensor.i.a(r9, r3)
            java.lang.String r9 = com.xunmeng.pinduoduo.aop_defensor.i.b(r9, r1, r0)
            java.lang.String r0 = "&"
            java.lang.String[] r0 = com.xunmeng.pinduoduo.aop_defensor.l.k(r3, r0)
            int r3 = r0.length
            r5 = 0
        L30:
            if (r5 >= r3) goto L49
            r6 = r0[r5]
            java.lang.String r7 = "="
            java.lang.String[] r6 = com.xunmeng.pinduoduo.aop_defensor.l.k(r6, r7)
            int r7 = r6.length
            r8 = 2
            if (r7 == r8) goto L3f
            goto L46
        L3f:
            r7 = r6[r1]
            r6 = r6[r4]
            com.xunmeng.pinduoduo.aop_defensor.l.I(r2, r7, r6)
        L46:
            int r5 = r5 + 1
            goto L30
        L49:
            android.net.Uri r9 = com.xunmeng.pinduoduo.aop_defensor.r.a(r9)
            java.lang.String r9 = r9.getPath()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 == 0) goto L58
            return r1
        L58:
            android.net.Uri r10 = com.xunmeng.pinduoduo.aop_defensor.r.a(r10)
            java.lang.String r0 = r10.getPath()
            if (r0 != 0) goto L63
            return r1
        L63:
            java.lang.String r3 = "/"
            boolean r5 = r0.startsWith(r3)
            if (r5 != 0) goto L7a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
        L7a:
            boolean r5 = r9.startsWith(r3)
            if (r5 != 0) goto L8f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r9)
            java.lang.String r9 = r5.toString()
        L8f:
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r0, r9)
            if (r9 != 0) goto L96
            return r1
        L96:
            int r9 = com.xunmeng.pinduoduo.aop_defensor.l.M(r2)
            if (r9 != 0) goto L9d
            return r4
        L9d:
            java.util.Set r9 = r2.entrySet()     // Catch: java.lang.Exception -> Ld0
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Exception -> Ld0
        La5:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Exception -> Ld0
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> Ld0
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Ld0
            java.lang.String r2 = r10.getQueryParameter(r2)     // Catch: java.lang.Exception -> Ld0
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Ld0
            if (r3 == 0) goto Lc2
            return r1
        Lc2:
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Ld0
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Ld0
            boolean r0 = java.util.regex.Pattern.matches(r0, r2)     // Catch: java.lang.Exception -> Ld0
            if (r0 != 0) goto La5
            return r1
        Lcf:
            return r4
        Ld0:
            r9 = move-exception
            java.lang.String r10 = "Web.UrlUtils"
            java.lang.String r0 = "param match error"
            com.xunmeng.core.log.Logger.w(r10, r0, r9)
        Ld8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.meepo.core.g.b.a(java.lang.String, java.lang.String):boolean");
    }

    public static String c(String str) {
        String path = r.a(str).getPath();
        if (path != null && path.startsWith("/")) {
            return i.a(path, 1);
        }
        return path;
    }

    public static boolean d(String str) {
        String c = c(str);
        if (!TextUtils.isEmpty(c) && c.contains("/")) {
            return true;
        }
        return false;
    }
}
