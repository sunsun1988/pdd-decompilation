package com.xunmeng.pinduoduo.lego.v8.b;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static int a(int i, Long l, String str, boolean z) {
        int hashCode;
        if (l == null) {
            return -1;
        }
        try {
            String a2 = e.a(str + l);
            if (z) {
                hashCode = a2.toUpperCase().hashCode();
            } else {
                hashCode = a2.hashCode();
            }
            int i2 = hashCode % i;
            if (i2 < 0) {
                return i2 + i;
            }
            return i2;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean b(Long l, int i, int i2, int i3) {
        if (i == -1 || l == null) {
            return false;
        }
        return p.c(l) != 0 ? i2 <= i && i <= i3 : i2 == 0 && i3 == 100;
    }
}
