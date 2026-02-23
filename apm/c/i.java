package com.xunmeng.pinduoduo.apm.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0052: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:25:0x0052 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r6) {
        /*
            r0 = 0
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L25 java.lang.Exception -> L27
        Lb:
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L51
            if (r0 == 0) goto L1f
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L51
            if (r2 != 0) goto Lb
            java.lang.String r6 = r0.trim()     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L51
            r1.close()     // Catch: java.io.IOException -> L1e
        L1e:
            return r6
        L1f:
            r1.close()     // Catch: java.io.IOException -> L4e
            goto L4e
        L23:
            r0 = move-exception
            goto L2b
        L25:
            r6 = move-exception
            goto L53
        L27:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L2b:
            java.lang.String r2 = "SysFileParserUtil"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
            r3.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r4 = "readTrimString filePath: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L51
            r3.append(r6)     // Catch: java.lang.Throwable -> L51
            java.lang.String r6 = ", exception, e:"
            r3.append(r6)     // Catch: java.lang.Throwable -> L51
            r3.append(r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = "0"
            com.xunmeng.core.log.Logger.logE(r2, r6, r0)     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L4e
            goto L1f
        L4e:
            java.lang.String r6 = ""
            return r6
        L51:
            r6 = move-exception
            r0 = r1
        L53:
            if (r0 == 0) goto L58
            r0.close()     // Catch: java.io.IOException -> L58
        L58:
            goto L5a
        L59:
            throw r6
        L5a:
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.c.i.a(java.lang.String):java.lang.String");
    }

    public static long b(String str) {
        String a2 = a(str);
        if (TextUtils.isEmpty(a2)) {
            return -1L;
        }
        try {
            return Long.parseLong(a2);
        } catch (Exception e) {
            Logger.logE("SysFileParserUtil", "readLong filePath: " + str + ", exception, e:" + e, "0");
            return -1L;
        }
    }
}
