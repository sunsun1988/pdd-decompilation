package com.xunmeng.pinduoduo.friend.i;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static String a() {
        return e("pdd_my_friend_new_page_cache_key_" + com.aimi.android.common.auth.b.g());
    }

    public static String b() {
        return e("com.xunmeng.pinduoduo.contact.friends.cache." + com.aimi.android.common.auth.b.g());
    }

    public static String c(boolean z, boolean z2) {
        String str = "com.xunmeng.pinduoduo.application.cache.";
        if (z) {
            str = "com.xunmeng.pinduoduo.application.cache.active.";
        }
        if (z2) {
            str = str + "new.";
        }
        return e(str + com.aimi.android.common.auth.b.g());
    }

    public static <T> List<T> d(List<T> list, int i) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= i) {
            return list.subList(0, i);
        }
        return list;
    }

    private static String e(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return f(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.i(str));
        }
    }

    private static String f(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString) == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
