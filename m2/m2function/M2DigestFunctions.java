package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;
import java.security.MessageDigest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class M2DigestFunctions {
    private static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static void b(com.xunmeng.el.v8.core.f fVar, DigestAlgorithm digestAlgorithm) throws Exception {
        ar.e(a(ar.n(0, fVar).aO(), digestAlgorithm), fVar);
    }

    private static String j(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = i;
            cArr[i2] = cArr2[(b >>> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum DigestAlgorithm {
        MD5("MD5"),
        SHA1("SHA-1"),
        SHA224("SHA-224"),
        SHA256("SHA-256"),
        SHA384("SHA-384"),
        SHA512("SHA-512");
        
        private String algorithm;

        DigestAlgorithm(String str) {
            this.algorithm = str;
        }

        public String getAlgorithm() {
            return this.algorithm;
        }
    }

    public static String a(String str, DigestAlgorithm digestAlgorithm) throws Exception {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(digestAlgorithm.getAlgorithm());
        messageDigest.update(str.getBytes());
        return j(messageDigest.digest()).toLowerCase();
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.MD5);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.SHA1);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.SHA224);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.SHA256);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.SHA384);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        b(fVar, DigestAlgorithm.SHA512);
    }
}
