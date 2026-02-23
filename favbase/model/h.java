package com.xunmeng.pinduoduo.favbase.model;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static boolean a(String str) {
        return l.R("fav_list", str);
    }

    public static boolean b(String str) {
        return l.R("chat_list", str);
    }

    public static boolean c(String str) {
        return !b(str);
    }
}
