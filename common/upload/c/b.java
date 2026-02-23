package com.xunmeng.pinduoduo.common.upload.c;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(java.io.File r17) {
        /*
            java.lang.String r1 = "0"
            java.lang.String r2 = ""
            boolean r0 = r17.isFile()
            r3 = 0
            if (r0 == 0) goto L84
            long r4 = r17.length()
            com.xunmeng.pinduoduo.common.upload.a.a r0 = com.xunmeng.pinduoduo.common.upload.a.a.o()
            long r6 = r0.y()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L1c
            goto L84
        L1c:
            long r4 = r17.length()
            r6 = 5242880(0x500000, double:2.590327E-317)
            long r4 = r4 / r6
            r0 = 1048576(0x100000, float:1.469368E-39)
            byte[] r6 = new byte[r0]
            r7 = 4194304(0x400000, float:5.877472E-39)
            byte[] r8 = new byte[r7]
            r9 = 1
            r10 = 0
            java.lang.String r11 = "MD5"
            java.security.MessageDigest r11 = java.security.MessageDigest.getInstance(r11)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            java.io.FileInputStream r12 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r13 = r17
            r12.<init>(r13)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L67
            r13 = 0
        L3c:
            long r14 = (long) r13
            int r16 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r16 >= 0) goto L50
            int r14 = r12.read(r6, r10, r0)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L7c
            r11.update(r6, r10, r14)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L7c
            r12.read(r8, r10, r7)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L7c
            int r13 = r13 + 1
            goto L3c
        L4e:
            r0 = move-exception
            goto L69
        L50:
            r12.close()     // Catch: java.io.IOException -> L53
        L53:
            byte[] r0 = r11.digest()
            java.lang.String r0 = c(r0)
            java.lang.Object[] r3 = new java.lang.Object[r9]
            r3[r10] = r0
            java.lang.String r4 = "\u0005\u00073eB\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r2, r4, r1, r3)
            return r0
        L65:
            r0 = move-exception
            goto L7e
        L67:
            r0 = move-exception
            r12 = r3
        L69:
            java.lang.String r4 = "\u0005\u00073eA\u0005\u0007%s"
            java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7c
            r5[r10] = r0     // Catch: java.lang.Throwable -> L7c
            com.xunmeng.core.log.Logger.logI(r2, r4, r1, r5)     // Catch: java.lang.Throwable -> L7c
            if (r12 == 0) goto L7b
            r12.close()     // Catch: java.io.IOException -> L7b
        L7b:
            return r3
        L7c:
            r0 = move-exception
            r3 = r12
        L7e:
            if (r3 == 0) goto L83
            r3.close()     // Catch: java.io.IOException -> L83
        L83:
            throw r0
        L84:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.b.b(java.io.File):java.lang.String");
    }

    public static String c(byte[] bArr) {
        try {
            StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
            if (bArr != null && bArr.length > 0) {
                for (byte b : bArr) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() < 2) {
                        sb.append(0);
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            }
            return null;
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073f0\u0005\u0007%s", "0", e.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.io.File r15) {
        /*
            long r0 = java.lang.System.currentTimeMillis()
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            boolean r2 = r15.isFile()
            r9 = 0
            java.lang.String r10 = "0"
            r11 = 1
            java.lang.String r12 = ""
            r13 = 0
            if (r2 == 0) goto L92
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.G(r15)
            if (r2 != 0) goto L1e
            goto L92
        L1e:
            long r6 = r15.length()
            r2 = 1048576(0x100000, float:1.469368E-39)
            byte[] r2 = new byte[r2]
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r4.<init>(r15)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
        L31:
            int r15 = r4.read(r2)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            if (r15 <= 0) goto L3b
            r3.update(r2, r13, r15)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            goto L31
        L3b:
            r4.close()     // Catch: java.io.IOException -> L3e
        L3e:
            byte[] r15 = r3.digest()
            java.lang.String r15 = c(r15)
            java.lang.String r2 = "verify_md5"
            r8.put(r2, r15)
            r2 = 10000(0x2710, float:1.4013E-41)
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r3 - r0
            java.lang.String r3 = "success"
            r4 = r0
            com.xunmeng.pinduoduo.common.upload.c.m.a(r2, r3, r4, r6, r8)
            java.lang.Object[] r0 = new java.lang.Object[r11]
            r0[r13] = r15
            java.lang.String r1 = "\u0005\u00073ep\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r12, r1, r10, r0)
            return r15
        L63:
            r15 = move-exception
            r9 = r4
            goto L8c
        L66:
            r15 = move-exception
            r14 = r4
            goto L6d
        L69:
            r15 = move-exception
            goto L8c
        L6b:
            r15 = move-exception
            r14 = r9
        L6d:
            java.lang.String r3 = r15.toString()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r15 = "\u0005\u00073e3\u0005\u0007%s"
            java.lang.Object[] r2 = new java.lang.Object[r11]     // Catch: java.lang.Throwable -> L8a
            r2[r13] = r3     // Catch: java.lang.Throwable -> L8a
            com.xunmeng.core.log.Logger.logI(r12, r15, r10, r2)     // Catch: java.lang.Throwable -> L8a
            r2 = 10002(0x2712, float:1.4016E-41)
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8a
            long r4 = r4 - r0
            com.xunmeng.pinduoduo.common.upload.c.m.a(r2, r3, r4, r6, r8)     // Catch: java.lang.Throwable -> L8a
            if (r14 == 0) goto L89
            r14.close()     // Catch: java.io.IOException -> L89
        L89:
            return r9
        L8a:
            r15 = move-exception
            r9 = r14
        L8c:
            if (r9 == 0) goto L91
            r9.close()     // Catch: java.io.IOException -> L91
        L91:
            throw r15
        L92:
            java.lang.String r3 = "file error"
            java.lang.Object[] r15 = new java.lang.Object[r11]
            r15[r13] = r3
            java.lang.String r2 = "\u0005\u00073dW\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r12, r2, r10, r15)
            r2 = 10001(0x2711, float:1.4014E-41)
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            r6 = 0
            com.xunmeng.pinduoduo.common.upload.c.m.a(r2, r3, r4, r6, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.c.b.a(java.io.File):java.lang.String");
    }
}
