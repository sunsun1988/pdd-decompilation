package com.xunmeng.pinduoduo.order.utils.a;

import com.aimi.android.common.auth.b;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.router.Router;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static ILegoModuleService t = (ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class);

    private static com.xunmeng.pinduoduo.mmkv.a u() {
        return com.xunmeng.pinduoduo.ag.a.f("app_order", "Order");
    }

    public static String a() {
        return u().getString("ORDER_AD_BANNER_INFO_CACHE_NEW", com.pushsdk.a.d);
    }

    public static void b(String str) {
        u().putString("ORDER_AD_BANNER_INFO_CACHE_NEW", str);
    }

    public static void c(Set<String> set) {
        u().putStringSet("ORDER_CLOSE_BUBBLE_ID", set);
    }

    public static Set<String> d() {
        return u().getStringSet("ORDER_CLOSE_BUBBLE_ID", new HashSet());
    }

    public static String e(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        return u.b("ORDER_SIMILAR_REC_" + str);
    }

    public static void f(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        u.remove("ORDER_SIMILAR_REC_" + str);
    }

    public static void g(String str) {
        u().putString("ORDER_SEARCH_HISTORY_LIST", str);
    }

    public static String h() {
        return u().getString("ORDER_SEARCH_HISTORY_LIST", com.pushsdk.a.d);
    }

    public static String i(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        return u.getString("order_tabs_element?pdduid=" + b.g() + "&orderType=" + str, com.pushsdk.a.d);
    }

    public static void j(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        u.putString("order_tabs_element?pdduid=" + b.g() + "&orderType=" + str, str2);
    }

    public static String k(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        return u.getString(str + "_HASH", com.pushsdk.a.d);
    }

    public static void l(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        u.putString(str + "_HASH", str2);
    }

    public static void m(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        u.putString(str + "_HASH", com.pushsdk.a.d);
    }

    public static String n(String str) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        String string = u.getString(str + "_TEMPLATE", com.pushsdk.a.d);
        if (t.isM1Template(string)) {
            m(str);
            return com.pushsdk.a.d;
        }
        return string;
    }

    public static void o(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a u = u();
        u.putString(str + "_TEMPLATE", str2);
    }

    public static long p() {
        return u().getLong("ORDER_CAN_SHOW_LEGO_TIME", 0L);
    }

    public static void q(long j) {
        u().putLong("ORDER_CAN_SHOW_LEGO_TIME", j);
    }

    public static int r() {
        return u().getInt("ORDER_CLOSE_LEGO_COUNT", 0);
    }

    public static void s(int i) {
        u().putInt("ORDER_CLOSE_LEGO_COUNT", i);
    }
}
