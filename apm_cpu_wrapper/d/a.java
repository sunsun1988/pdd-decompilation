package com.xunmeng.pinduoduo.apm_cpu_wrapper.d;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a A[Catch: Exception -> 0x0086, TryCatch #7 {Exception -> 0x0086, blocks: (B:45:0x0082, B:49:0x008a, B:51:0x008f), top: B:59:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f A[Catch: Exception -> 0x0086, TRY_LEAVE, TryCatch #7 {Exception -> 0x0086, blocks: (B:45:0x0082, B:49:0x008a, B:51:0x008f), top: B:59:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.io.File r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "Pdd.CpuFileUtil"
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L57
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L53 java.lang.Exception -> L57
            if (r6 != 0) goto L10
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            goto L15
        L10:
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            r5.<init>(r2, r6)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
        L15:
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L44
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L44
            java.lang.String r1 = r6.readLine()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L38
            r6.close()     // Catch: java.lang.Exception -> L28
            r5.close()     // Catch: java.lang.Exception -> L28
            r2.close()     // Catch: java.lang.Exception -> L28
            goto L30
        L28:
            r5 = move-exception
            java.lang.String r5 = r5.getMessage()
            android.util.Log.e(r0, r5)
        L30:
            return r1
        L31:
            r1 = move-exception
            r4 = r6
            r6 = r5
            r5 = r1
            r1 = r4
            goto L80
        L38:
            r3 = move-exception
            r4 = r6
            r6 = r5
            r5 = r3
            r3 = r2
            r2 = r4
            goto L5b
        L3f:
            r6 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
            goto L80
        L44:
            r6 = move-exception
            r3 = r2
            r2 = r1
            r4 = r6
            r6 = r5
            r5 = r4
            goto L5b
        L4b:
            r5 = move-exception
            r6 = r1
            goto L80
        L4e:
            r5 = move-exception
            r6 = r1
            r3 = r2
            r2 = r6
            goto L5b
        L53:
            r5 = move-exception
            r6 = r1
            r2 = r6
            goto L80
        L57:
            r5 = move-exception
            r6 = r1
            r2 = r6
            r3 = r2
        L5b:
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L7d
            android.util.Log.e(r0, r5)     // Catch: java.lang.Throwable -> L7d
            if (r2 == 0) goto L6a
            r2.close()     // Catch: java.lang.Exception -> L68
            goto L6a
        L68:
            r5 = move-exception
            goto L75
        L6a:
            if (r6 == 0) goto L6f
            r6.close()     // Catch: java.lang.Exception -> L68
        L6f:
            if (r3 == 0) goto L7c
            r3.close()     // Catch: java.lang.Exception -> L68
            goto L7c
        L75:
            java.lang.String r5 = r5.getMessage()
            android.util.Log.e(r0, r5)
        L7c:
            return r1
        L7d:
            r5 = move-exception
            r1 = r2
            r2 = r3
        L80:
            if (r1 == 0) goto L88
            r1.close()     // Catch: java.lang.Exception -> L86
            goto L88
        L86:
            r6 = move-exception
            goto L93
        L88:
            if (r6 == 0) goto L8d
            r6.close()     // Catch: java.lang.Exception -> L86
        L8d:
            if (r2 == 0) goto L9a
            r2.close()     // Catch: java.lang.Exception -> L86
            goto L9a
        L93:
            java.lang.String r6 = r6.getMessage()
            android.util.Log.e(r0, r6)
        L9a:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm_cpu_wrapper.d.a.a(java.io.File, java.lang.String):java.lang.String");
    }
}
