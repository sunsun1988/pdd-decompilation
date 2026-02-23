package com.xunmeng.pinduoduo.popup.u;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private static final List<String> c;

    static {
        String str;
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        com.xunmeng.pinduoduo.apollo.a l = com.xunmeng.pinduoduo.apollo.a.l();
        if (com.xunmeng.pinduoduo.bridge.a.k()) {
            str = "[\"m.hutaojie.com/index.html\", \"m.hutaojie.com/portal.html\",\"m.hutaojie.com\", \"m.hutaojie.com/\", \"m.hutaojie.com/index_csr.html\",\"m.hutaojie.com/index_static.html\"]";
        } else {
            str = "[\"mobile.yangkeduo.com/index.html\", \"mobile.yangkeduo.com/portal.html\",\"mobile.yangkeduo.com\", \"mobile.yangkeduo.com/\", \"mobile.yangkeduo.com/index_csr.html\",\"mobile.yangkeduo.com/index_static.html\"]";
        }
        arrayList.addAll(JSONFormatUtils.fromJson2List(l.y("web.pdd_index_urls", str), String.class));
    }

    public static boolean b(String str) {
        return c.contains(a(com.xunmeng.pinduoduo.web_url_handler.a.a().f(str)));
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "null";
        }
        Uri a2 = r.a(str);
        return a2.getHost() + a2.getPath();
    }
}
