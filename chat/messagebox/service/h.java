package com.xunmeng.pinduoduo.chat.messagebox.service;

import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static List<String> a() {
        if (b.a()) {
            List<String> c = b.b().c();
            if (!c.isEmpty()) {
                return c;
            }
        }
        return Arrays.asList("0", "1", "5", "6", "7");
    }
}
