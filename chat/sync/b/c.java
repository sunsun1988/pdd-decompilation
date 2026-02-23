package com.xunmeng.pinduoduo.chat.sync.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static boolean a(String str, String str2) {
        com.xunmeng.pinduoduo.apollo.a l = com.xunmeng.pinduoduo.apollo.a.l();
        if (l.s("disable_downgrade_" + str + str2, false)) {
            return false;
        }
        com.xunmeng.pinduoduo.apollo.a l2 = com.xunmeng.pinduoduo.apollo.a.l();
        if (!l2.s("enable_downgrade_" + str + str2, false)) {
            return false;
        }
        return true;
    }
}
