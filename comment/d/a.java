package com.xunmeng.pinduoduo.comment.d;

import android.text.TextUtils;
import com.aimi.android.common.auth.b;
import com.xunmeng.pinduoduo.comment_base.extension.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a(c cVar) {
        int i;
        String str = i() + "/api/engels/goods/summary?goods_id=" + cVar.c + "&pdduid=" + b.g();
        if (!TextUtils.isEmpty(cVar.d)) {
            str = str + "&order_sn=" + cVar.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str + "&is_show_timeline=1");
        sb.append("&source=");
        if (cVar.b) {
            i = 2;
        } else {
            i = 1;
        }
        sb.append(i);
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(cVar.f)) {
            sb2 = sb2 + "&require_id=" + cVar.f;
        }
        String str2 = sb2 + "&mode=" + cVar.e;
        if (!TextUtils.isEmpty(cVar.f13777a)) {
            return str2 + "&page_sn=" + cVar.f13777a;
        }
        return str2;
    }

    public static String b() {
        return i() + "/order/goods/review/append?pdduid=" + b.g();
    }

    public static String c() {
        return i() + "/v2/order/goods/review?pdduid=" + b.g();
    }

    public static String d(String str) {
        return i() + "/api/engels/review/my/order?order_sn=" + str;
    }

    public static String e() {
        return i() + "/api/barbera/usersize/save";
    }

    public static String f(String str, String str2, int i, boolean z) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("comment_result.html?review_id=");
        sb.append(str);
        sb.append("&goods_id=");
        sb.append(str2);
        sb.append("&publish_mode=");
        sb.append(i);
        sb.append("&sync=");
        if (z) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        sb.append(str3);
        return sb.toString();
    }

    public static String g(String str, String str2, int i, boolean z, String str3) {
        String str4;
        StringBuilder sb = new StringBuilder();
        sb.append("comment_result.html?review_id=");
        sb.append(str);
        sb.append("&goods_id=");
        sb.append(str2);
        sb.append("&publish_mode=");
        sb.append(i);
        sb.append("&sync=");
        if (z) {
            str4 = "1";
        } else {
            str4 = "0";
        }
        sb.append(str4);
        sb.append("&pay_after_use=");
        sb.append(str3);
        return sb.toString();
    }

    private static String i() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }

    public static String h() {
        return "comment_retention_dialog.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/comment_retention_dialog&lego_type=v8&review_source=1";
    }
}
