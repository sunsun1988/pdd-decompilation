package com.xunmeng.pinduoduo.personal_center.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    private static volatile com.xunmeng.pinduoduo.mmkv.a A;

    private static com.xunmeng.pinduoduo.mmkv.a B() {
        if (A == null) {
            synchronized (l.class) {
                if (A == null) {
                    A = new MMKVCompat.a(MMKVModuleSource.Personal, "app_personal").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
                }
            }
        }
        return A;
    }

    public static void a() {
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal");
        SharedPreferences.Editor remove = f.remove("last_show_wallet_" + com.aimi.android.common.auth.b.o());
        SharedPreferences.Editor remove2 = remove.remove("last_has_show_wallet_" + com.aimi.android.common.auth.b.g());
        SharedPreferences.Editor remove3 = remove2.remove("k_icon_cache_" + com.aimi.android.common.auth.b.o());
        SharedPreferences.Editor remove4 = remove3.remove("personal_header_intro_cache_" + com.aimi.android.common.auth.b.o());
        remove4.remove("last_is_show_month_card_" + com.aimi.android.common.auth.b.o());
    }

    public static void b() {
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal");
        f.remove("last_show_wallet_" + com.aimi.android.common.auth.b.g());
    }

    public static void c(com.xunmeng.pinduoduo.personal_center.entity.a aVar) {
        if (aVar != null) {
            com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").putString("cache_strategy_by_time_" + com.aimi.android.common.auth.b.g(), JSONFormatUtils.toJson(aVar));
        }
    }

    public static com.xunmeng.pinduoduo.personal_center.entity.a d() {
        String b = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").b("cache_strategy_by_time_" + com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(b)) {
            return (com.xunmeng.pinduoduo.personal_center.entity.a) JSONFormatUtils.fromJson(b, com.xunmeng.pinduoduo.personal_center.entity.a.class);
        }
        return null;
    }

    public static void e(boolean z) {
        com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").putBoolean("last_is_show_month_card_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean f() {
        return com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").getBoolean("last_is_show_month_card_" + com.aimi.android.common.auth.b.g(), true);
    }

    public static void g(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal");
        f.putBoolean("last_has_show_wallet_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean h() {
        com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal");
        return f.getBoolean("last_has_show_wallet_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static com.xunmeng.pinduoduo.personal_center.entity.f i() {
        String b = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").b("k_icon_cache_" + com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(b)) {
            return (com.xunmeng.pinduoduo.personal_center.entity.f) JSONFormatUtils.fromJson(b, com.xunmeng.pinduoduo.personal_center.entity.f.class);
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.personal_center.entity.g j() {
        String b = B().b("k_icon_data_v2_cache_" + com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(b)) {
            return (com.xunmeng.pinduoduo.personal_center.entity.g) JSONFormatUtils.fromJson(b, com.xunmeng.pinduoduo.personal_center.entity.g.class);
        }
        return null;
    }

    public static void k(com.xunmeng.pinduoduo.personal_center.entity.g gVar) {
        B().putString("k_icon_data_v2_cache_" + com.aimi.android.common.auth.b.g(), JSONFormatUtils.toJson(gVar));
    }

    public static void l(com.xunmeng.pinduoduo.personal_center.entity.j jVar) {
        B().putString("k_module_list_map_" + com.aimi.android.common.auth.b.g(), JSONFormatUtils.toJson(jVar));
    }

    public static com.xunmeng.pinduoduo.personal_center.entity.j m() {
        String b = B().b("k_module_list_map_" + com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(b)) {
            return (com.xunmeng.pinduoduo.personal_center.entity.j) JSONFormatUtils.fromJson(b, com.xunmeng.pinduoduo.personal_center.entity.j.class);
        }
        return null;
    }

    public static void n(com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        if (fVar != null) {
            com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").putString("k_icon_cache_" + com.aimi.android.common.auth.b.g(), JSONFormatUtils.toJson(fVar));
        }
    }

    public static void o(IntroInfo introInfo, boolean z) {
        String json;
        if ((introInfo != null || z) && com.aimi.android.common.auth.b.K()) {
            String str = "personal_header_intro_cache_" + com.aimi.android.common.auth.b.g();
            com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal");
            if (introInfo == null) {
                json = com.pushsdk.a.d;
            } else {
                json = JSONFormatUtils.toJson(introInfo);
            }
            f.putString(str, json);
        }
    }

    public static void q(long j) {
        com.xunmeng.pinduoduo.mmkv.a o = MMKVCompat.o(MMKVModuleSource.Personal, "app_personal");
        o.putLong("show_comment_tip_time_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long r() {
        com.xunmeng.pinduoduo.mmkv.a o = MMKVCompat.o(MMKVModuleSource.Personal, "app_personal");
        return o.e("show_comment_tip_time_" + com.aimi.android.common.auth.b.g());
    }

    public static long s() {
        com.xunmeng.pinduoduo.mmkv.a o = MMKVCompat.o(MMKVModuleSource.Personal, "app_personal");
        return o.e("show_fav_bubble_tip_time_" + com.aimi.android.common.auth.b.g());
    }

    public static void t(long j) {
        com.xunmeng.pinduoduo.mmkv.a o = MMKVCompat.o(MMKVModuleSource.Personal, "app_personal");
        o.putLong("show_fav_bubble_tip_time_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static IntroInfo p() {
        if (com.aimi.android.common.auth.b.K()) {
            String b = com.xunmeng.pinduoduo.ag.a.f("app_personal", "Personal").b("personal_header_intro_cache_" + com.aimi.android.common.auth.b.g());
            if (!TextUtils.isEmpty(b)) {
                return (IntroInfo) JSONFormatUtils.fromJson(b, IntroInfo.class);
            }
            return null;
        }
        return null;
    }

    public static void u(int i) {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        B.putInt("show_compress_zone_config_" + com.aimi.android.common.auth.b.g(), i);
    }

    public static int v() {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        return B.d("show_compress_zone_config_" + com.aimi.android.common.auth.b.g());
    }

    public static long w() {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        return B.e("key_show_more_goods_bubble_millseconds_" + com.aimi.android.common.auth.b.g());
    }

    public static void x(long j) {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        B.putLong("key_show_more_goods_bubble_millseconds_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static int y() {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        return B.getInt("key_show_more_goods_bubble_times_" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void z(int i) {
        com.xunmeng.pinduoduo.mmkv.a B = B();
        B.putInt("key_show_more_goods_bubble_times_" + com.aimi.android.common.auth.b.g(), i);
    }
}
