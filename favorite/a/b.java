package com.xunmeng.pinduoduo.favorite.a;

import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static String a(String str, String str2, String str3) {
        return b() + "/api/zenon/goods/unlike?goods_id=" + str + "&page_sn=" + str2 + "&page_sl_sn=" + str3;
    }

    private static String b() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }
}
