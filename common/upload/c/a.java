package com.xunmeng.pinduoduo.common.upload.c;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Boolean, java.lang.Long> a(java.io.File r17) {
        /*
            long r1 = java.lang.System.currentTimeMillis()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            boolean r0 = r17.isFile()
            r3 = 0
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            java.lang.String r11 = "0"
            java.lang.String r12 = ""
            r13 = 1
            r14 = 0
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r14)
            if (r0 == 0) goto Lb6
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.G(r17)
            if (r0 != 0) goto L27
            goto Lb6
        L27:
            long r7 = r17.length()
            r3 = 0
            r0 = 1048576(0x100000, float:1.469368E-39)
            byte[] r0 = new byte[r0]
            com.xunmeng.pinduoduo.common.upload.c.e r4 = new com.xunmeng.pinduoduo.common.upload.c.e
            r4.<init>()
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
            r6 = r17
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L86 java.lang.Exception -> L88
        L3c:
            int r3 = r5.read(r0)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            if (r3 <= 0) goto L46
            r4.a(r0, r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            goto L3c
        L46:
            r5.close()     // Catch: java.io.IOException -> L49
        L49:
            long r15 = r4.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r15)
            java.lang.String r3 = "verify_crc64"
            r9.put(r3, r0)
            r3 = 20000(0x4e20, float:2.8026E-41)
            long r4 = java.lang.System.currentTimeMillis()
            long r1 = r4 - r1
            java.lang.String r4 = "success"
            r5 = r1
            com.xunmeng.pinduoduo.common.upload.c.m.a(r3, r4, r5, r7, r9)
            java.lang.Object[] r0 = new java.lang.Object[r13]
            java.lang.Long r1 = java.lang.Long.valueOf(r15)
            r0[r14] = r1
            java.lang.String r1 = "\u0005\u00073dY\u0005\u0007%d"
            com.xunmeng.core.log.Logger.logI(r12, r1, r11, r0)
            android.util.Pair r0 = new android.util.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r13)
            java.lang.Long r2 = java.lang.Long.valueOf(r15)
            r0.<init>(r1, r2)
            return r0
        L7f:
            r0 = move-exception
            r3 = r5
            goto Lb0
        L82:
            r0 = move-exception
            r16 = r5
            goto L8b
        L86:
            r0 = move-exception
            goto Lb0
        L88:
            r0 = move-exception
            r16 = r3
        L8b:
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = "\u0005\u00073dy\u0005\u0007%s"
            java.lang.Object[] r3 = new java.lang.Object[r13]     // Catch: java.lang.Throwable -> Lad
            r3[r14] = r4     // Catch: java.lang.Throwable -> Lad
            com.xunmeng.core.log.Logger.logI(r12, r0, r11, r3)     // Catch: java.lang.Throwable -> Lad
            r3 = 20002(0x4e22, float:2.8029E-41)
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lad
            long r5 = r5 - r1
            com.xunmeng.pinduoduo.common.upload.c.m.a(r3, r4, r5, r7, r9)     // Catch: java.lang.Throwable -> Lad
            android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.Throwable -> Lad
            r0.<init>(r15, r10)     // Catch: java.lang.Throwable -> Lad
            if (r16 == 0) goto Lac
            r16.close()     // Catch: java.io.IOException -> Lac
        Lac:
            return r0
        Lad:
            r0 = move-exception
            r3 = r16
        Lb0:
            if (r3 == 0) goto Lb5
            r3.close()     // Catch: java.io.IOException -> Lb5
        Lb5:
            throw r0
        Lb6:
            java.lang.String r4 = "file error"
            java.lang.Object[] r0 = new java.lang.Object[r13]
            r0[r14] = r4
            java.lang.String r3 = "\u0005\u00073dx\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r12, r3, r11, r0)
            r3 = 20001(0x4e21, float:2.8027E-41)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r1
            r7 = 0
            com.xunmeng.pinduoduo.common.upload.c.m.a(r3, r4, r5, r7, r9)
            android.util.Pair r0 = new android.util.Pair
            r0.<init>(r15, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.a.a(java.io.File):android.util.Pair");
    }
}
