package com.xunmeng.pinduoduo.sharecomment.b;

import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b(String str, String str2) {
        return e() + "/api/engels/reviews/share/wechat/confirm?review_id=" + str + "&goods_id=" + str2;
    }

    public static String c(String str, String str2, int i, int i2, String str3) {
        return e() + "/api/engels/share/friends/list?goods_id=" + str + "&order_sn=" + str2 + "&offset=" + i + "&size=" + i2 + "&from=0&scene=" + str3;
    }

    public static String d(String str, String str2, String str3, String str4, String str5) {
        return e() + "/api/engels/share/friends/invite?invite_uin=" + str + "&group_order_id=" + str2 + "&scene=" + str3 + "&goods_id=" + str4 + "&order_sn=" + str5;
    }

    public static HashMap<String, String> a() {
        return c.b();
    }

    private static String e() {
        return b.a(NewBaseApplication.getContext());
    }
}
