package com.xunmeng.pinduoduo.review.constants;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b(String str, String str2, String str3, String str4, String str5) {
        return r() + "/api/engels/reviews/sku/review/list?page=" + str + "&size=" + str2 + "&sku_id=" + str3 + "&pdduid=" + str4 + "&goods_id=" + str5 + "&enable_order_anonym=1";
    }

    public static String c(String str) {
        return r() + "/reviews/" + str + "/info?enable_video=1&enable_group_review=1&enable_merge_outer=1";
    }

    public static String d(String str, Map<String, String> map) {
        return r() + "/reviews/" + str + "/list?" + s(map) + "&enable_order_anonym=1";
    }

    public static String e(String str, Map<String, String> map) {
        return r() + "/api/engels/reviews/picture?goods_id=" + str + "&" + s(map);
    }

    public static String f(Map<String, String> map) {
        return r() + "/api/engels/reviews/good/picture?" + s(map);
    }

    public static String g(String str, String str2) {
        return r() + "/api/engels/reviews/outer/positive/list?enable_merge_outer=1&goods_id=" + str + "&label_id=" + str2;
    }

    public static String h(String str, int i) {
        return r() + "/api/engels/reviews/anonymous?review_id=" + str + "&update_type=" + i + "&enable_order_anonym=1";
    }

    public static String i(boolean z, Map<String, String> map) {
        if (z && com.xunmeng.pinduoduo.review.c.a.j()) {
            return r() + "/api/selene/pgc/interact/goods/detail/favor?" + s(map);
        }
        return r() + "/api/engels/reviews/favor?" + s(map);
    }

    public static String j(boolean z, Map<String, String> map) {
        if (z && com.xunmeng.pinduoduo.review.c.a.j()) {
            return r() + "/api/selene/pgc/interact/goods/detail/unfavor?" + s(map);
        }
        return r() + "/api/engels/reviews/unfavor?" + s(map);
    }

    public static String k(Map<String, String> map) {
        return r() + "/api/engels/reviews/append/list?" + s(map);
    }

    public static String l() {
        return r() + "/api/engels/pgc/detail/v2";
    }

    public static String m() {
        return r() + "/api/engels/pgc/aggregate/detail";
    }

    public static String n() {
        return r() + "/api/engels/pgc/recommend/contents";
    }

    public static String o() {
        return r() + "/api/selene/expert/community/follow";
    }

    public static String p() {
        return r() + "/api/selene/expert/community/unfollow";
    }

    private static String s(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        if (map == null) {
            return sb.toString();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
            }
        }
        return sb.toString();
    }

    public static HashMap<String, String> a() {
        return c.b();
    }

    public static String q(String str, String str2) {
        if (!com.xunmeng.pinduoduo.review.c.a.b()) {
            return str;
        }
        if (TextUtils.isEmpty(str2)) {
            return str + "&query_source=1";
        }
        return str + "&query_source=" + str2;
    }

    private static String r() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }
}
