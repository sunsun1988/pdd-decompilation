package com.xunmeng.pinduoduo.process_stats.utils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private final String b;
    private final int[] c;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        r0.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        r3 = r3 + 1;
        r6 = r9.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        if (r3 <= (r6.length - 1)) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<long[]> a() {
        /*
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r9.b
            r1.<init>(r2)
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.G(r1)
            java.lang.String r3 = "0"
            java.lang.String r4 = ""
            if (r2 != 0) goto L1c
            java.lang.String r1 = "\u0005\u00074Bb"
            com.xunmeng.core.log.Logger.logI(r4, r1, r3)
            return r0
        L1c:
            boolean r1 = r1.isFile()
            if (r1 != 0) goto L28
            java.lang.String r1 = "\u0005\u00074Bc"
            com.xunmeng.core.log.Logger.logI(r4, r1, r3)
            return r0
        L28:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L8f
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = r9.b     // Catch: java.lang.Throwable -> L8f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L8f
            android.text.TextUtils$SimpleStringSplitter r2 = new android.text.TextUtils$SimpleStringSplitter     // Catch: java.lang.Throwable -> L85
            r3 = 32
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L85
            r3 = -1
            r4 = 0
            r5 = 0
        L3e:
            r6 = 0
        L3f:
            java.lang.String r7 = r1.readLine()     // Catch: java.lang.Throwable -> L85
            if (r7 == 0) goto L7e
            java.lang.String r8 = "cpu"
            boolean r8 = r7.startsWith(r8)     // Catch: java.lang.Throwable -> L85
            if (r8 == 0) goto L63
            if (r3 < 0) goto L52
            r0.add(r5)     // Catch: java.lang.Throwable -> L85
        L52:
            int r3 = r3 + 1
            int[] r6 = r9.c     // Catch: java.lang.Throwable -> L85
            int r7 = r6.length     // Catch: java.lang.Throwable -> L85
            int r7 = r7 + (-1)
            if (r3 <= r7) goto L5c
            goto L7e
        L5c:
            int r5 = com.xunmeng.pinduoduo.aop_defensor.l.b(r6, r3)     // Catch: java.lang.Throwable -> L85
            long[] r5 = new long[r5]     // Catch: java.lang.Throwable -> L85
            goto L3e
        L63:
            int[] r8 = r9.c     // Catch: java.lang.Throwable -> L85
            int r8 = com.xunmeng.pinduoduo.aop_defensor.l.b(r8, r3)     // Catch: java.lang.Throwable -> L85
            if (r6 >= r8) goto L3f
            r2.setString(r7)     // Catch: java.lang.Throwable -> L85
            r2.next()     // Catch: java.lang.Throwable -> L85
            java.lang.String r7 = r2.next()     // Catch: java.lang.Throwable -> L85
            long r7 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Throwable -> L85
            r5[r6] = r7     // Catch: java.lang.Throwable -> L85
            int r6 = r6 + 1
            goto L3f
        L7e:
            r0.add(r5)     // Catch: java.lang.Throwable -> L85
            r1.close()     // Catch: java.lang.Throwable -> L8f
            goto L95
        L85:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L8a
            goto L8e
        L8a:
            r1 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.addSuppressed(r2, r1)     // Catch: java.lang.Throwable -> L8f
        L8e:
            throw r2     // Catch: java.lang.Throwable -> L8f
        L8f:
            r1 = move-exception
            java.lang.String r2 = "KernelCpuUidFreqTimeReader"
            com.xunmeng.core.log.Logger.e(r2, r1)
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.process_stats.utils.a.a():java.util.List");
    }

    public a(int i, int[] iArr) {
        this.b = "/proc/" + i + "/time_in_state";
        this.c = iArr;
    }
}
