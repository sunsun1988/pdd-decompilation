package com.xunmeng.pinduoduo.basekit.util;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
        if (r2 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            r2.write(r3)     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
            r2.finish()     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
            byte[] r0 = r1.toByteArray()     // Catch: java.io.IOException -> L1c java.lang.Throwable -> L29
        L18:
            r2.close()     // Catch: java.io.IOException -> L28
            goto L28
        L1c:
            r3 = move-exception
            goto L22
        L1e:
            r3 = move-exception
            goto L2b
        L20:
            r3 = move-exception
            r2 = r0
        L22:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r3)     // Catch: java.lang.Throwable -> L29
            if (r2 == 0) goto L28
            goto L18
        L28:
            return r0
        L29:
            r3 = move-exception
            r0 = r2
        L2b:
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.io.IOException -> L30
        L30:
            goto L32
        L31:
            throw r3
        L32:
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.util.j.a(byte[]):byte[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
        if (r1 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] b(byte[] r8) {
        /*
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            java.util.zip.GZIPInputStream r8 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L35
            r1.<init>()     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L35
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r2]     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L4e
        L17:
            r4 = 0
            int r5 = r8.read(r3, r4, r2)     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L4e
            r6 = -1
            if (r5 == r6) goto L23
            r1.write(r3, r4, r5)     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L4e
            goto L17
        L23:
            byte[] r0 = r1.toByteArray()     // Catch: java.io.IOException -> L2e java.lang.Throwable -> L4e
            r8.close()     // Catch: java.io.IOException -> L2a
        L2a:
            r1.close()     // Catch: java.io.IOException -> L4d
            goto L4d
        L2e:
            r2 = move-exception
            goto L40
        L30:
            r1 = move-exception
            r7 = r1
            r1 = r0
            r0 = r7
            goto L4f
        L35:
            r2 = move-exception
            r1 = r0
            goto L40
        L38:
            r8 = move-exception
            r1 = r0
            r0 = r8
            r8 = r1
            goto L4f
        L3d:
            r2 = move-exception
            r8 = r0
            r1 = r8
        L40:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)     // Catch: java.lang.Throwable -> L4e
            if (r8 == 0) goto L4a
            r8.close()     // Catch: java.io.IOException -> L49
            goto L4a
        L49:
        L4a:
            if (r1 == 0) goto L4d
            goto L2a
        L4d:
            return r0
        L4e:
            r0 = move-exception
        L4f:
            if (r8 == 0) goto L56
            r8.close()     // Catch: java.io.IOException -> L55
            goto L56
        L55:
        L56:
            if (r1 == 0) goto L5b
            r1.close()     // Catch: java.io.IOException -> L5b
        L5b:
            goto L5d
        L5c:
            throw r0
        L5d:
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.util.j.b(byte[]):byte[]");
    }
}
