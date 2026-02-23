package com.xunmeng.pinduoduo.mmkv;

import java.security.SecureRandom;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    private static SecureRandom b = new SecureRandom();

    public static int a(int i) {
        return b.nextInt(i);
    }
}
