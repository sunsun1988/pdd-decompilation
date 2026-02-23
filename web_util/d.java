package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import java.security.SecureRandom;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    public static byte[] b(String str) {
        if (str == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
    }

    public static String d(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            return com.xunmeng.pinduoduo.basekit.commonutil.a.a(com.xunmeng.pinduoduo.secure_interface.d.a().e(bArr, bArr2));
        }
        return null;
    }

    public static byte[] e(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            return com.xunmeng.pinduoduo.secure_interface.d.a().d(com.xunmeng.pinduoduo.basekit.commonutil.a.b(str), bArr);
        }
        return null;
    }

    public static String f(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            return com.xunmeng.pinduoduo.basekit.commonutil.a.a(com.xunmeng.pinduoduo.secure_interface.d.a().f(bArr, bArr2));
        }
        return null;
    }

    public static byte[] a() {
        try {
            byte[] bArr = new byte[16];
            new SecureRandom(UUID.randomUUID().toString().getBytes()).nextBytes(bArr);
            return bArr;
        } catch (Exception e) {
            PLog.e("Pdd.WebSecurityUtils", e);
            return com.xunmeng.pinduoduo.basekit.commonutil.a.b("mvPYb4rCAhl2Np+D");
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return MD5Utils.digest(str);
    }
}
