package com.xunmeng.pinduoduo.chat.foundation.utils;

import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class au {
    private static List<Integer> c;
    private static List<Integer> d = Arrays.asList(1, 53);

    public static boolean a(int i) {
        if (d.contains(Integer.valueOf(i))) {
            return false;
        }
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(c)) {
            c = com.xunmeng.pinduoduo.chat.api.foundation.f.g(com.xunmeng.pinduoduo.apollo.a.l().y("chat.show_auto_type", com.pushsdk.a.d), Integer.class);
        }
        if (com.xunmeng.pinduoduo.chat.base.c.b.b(c)) {
            c = Arrays.asList(48, 10003, 19, 14, 1, 6, 56, 0, 2);
        }
        return c.contains(Integer.valueOf(i));
    }

    public static boolean b(int i) {
        if (i != 64 && !com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.d(i)) {
            return false;
        }
        return true;
    }
}
