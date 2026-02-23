package com.xunmeng.pinduoduo.app_apm_page.apm.page;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (l.R("mall", str)) {
            return "10039";
        }
        if (l.R("goods_detail", str)) {
            return "10014";
        }
        if (l.R("order_checkout", str)) {
            return "10004";
        }
        if (l.R("personal", str)) {
            return "10001";
        }
        if (l.R("my_order", str)) {
            return "10032";
        }
        if (l.R("comments", str)) {
            return "10022";
        }
        if (!l.R("goods_comments", str)) {
            return null;
        }
        return "10058";
    }
}
