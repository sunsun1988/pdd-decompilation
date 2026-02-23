package com.xunmeng.pinduoduo.notificationbox.utils;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static String c(String str, String str2, String str3, long j) {
        return b() + "/chat_msg_no_remind.html?msg_id=" + str + "&msg_type=" + str2 + "&model=" + str3 + "&tag_id=" + j;
    }

    public static String d() {
        return a() + "/api/lome/user/message/theme/query_all_tag_union_remind";
    }

    public static String e() {
        return a() + "/api/lome/user/message/theme/update_tag_status_union_remind";
    }

    public static String a() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }

    public static String b() {
        return com.xunmeng.pinduoduo.aj.a.a().c();
    }
}
