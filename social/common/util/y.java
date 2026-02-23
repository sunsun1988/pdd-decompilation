package com.xunmeng.pinduoduo.social.common.util;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class y {
    public static boolean A() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getBoolean("MOMENTS_HIT_ALGO_ENTRANCE_GREY_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void B(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putBoolean("MOMENTS_HIT_ALGO_ENTRANCE_GREY_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean C() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getBoolean("MOMENTS_SHOW_NEW_RECOMMEND_FEED_STYLE_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void D(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putBoolean("MOMENTS_SHOW_NEW_RECOMMEND_FEED_STYLE_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static void a(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putString("topic_launch_out_id_" + com.aimi.android.common.auth.b.g(), str);
    }

    public static String b() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getString("topic_launch_out_id_" + com.aimi.android.common.auth.b.g(), com.pushsdk.a.d);
    }

    public static void c(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putBoolean("topic_launch_risk_warning_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean d() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getBoolean("topic_launch_risk_warning_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void e(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putBoolean("contact_friends_enable_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean f() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getBoolean("contact_friends_enable_" + com.aimi.android.common.auth.b.g(), true);
    }

    public static void g(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putBoolean("contact_friends_check_read_note_cell_clicked_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean h() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getBoolean("contact_friends_check_read_note_cell_clicked_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void i(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putBoolean("MOMENTS_NOTIFICATION_SETTING_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static int j() {
        return new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f().getInt("MOMENTS_KEY_BORD_HEIGHT", 0);
    }

    public static void k(int i) {
        new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f().putInt("MOMENTS_KEY_BORD_HEIGHT", i);
    }

    public static void l(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        f.putBoolean("MOMENTS_MEDIA_BROWSER_THUMB_UP_GUIDE" + str + com.aimi.android.common.auth.b.g(), true);
    }

    public static boolean m(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
        return f.getBoolean("MOMENTS_MEDIA_BROWSER_THUMB_UP_GUIDE" + str + com.aimi.android.common.auth.b.g(), false);
    }

    public static com.xunmeng.pinduoduo.mmkv.a n(String str) {
        return new MMKVCompat.a(MMKVModuleSource.PXQ, str).a(MMKVCompat.ProcessMode.onlyMainProcess).e().f();
    }

    public static long o() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getLong("MOMENTS_NOTIFICATION_GUIDE_LAST_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void p(long j) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putLong("MOMENTS_NOTIFICATION_GUIDE_LAST_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static boolean q() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getBoolean("MOMENTS_REMOVE_PXQ_HOME_PAGE_CACHE_REQUIRED_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void r(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putBoolean("MOMENTS_REMOVE_PXQ_HOME_PAGE_CACHE_REQUIRED_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean s() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getBoolean("MOMENTS_REMOVE_PXQ_HOME_PAGE_CACHE_WITH_SOURCE_REQUIRED_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void t(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putBoolean("MOMENTS_REMOVE_PXQ_HOME_PAGE_CACHE_WITH_SOURCE_REQUIRED_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static long u() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getLong("MOMENTS_REMIND_LIST_SHOW_REC_STAR_FRIENDS_CELL_LAST_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void v(long j) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putLong("MOMENTS_REMIND_LIST_SHOW_REC_STAR_FRIENDS_CELL_LAST_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long w() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getLong("MOMENTS_REMIND_LIST_SHOW_REC_STAR_FRIENDS_CELL_LAST_IMPR_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void x(long j) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putLong("MOMENTS_REMIND_LIST_SHOW_REC_STAR_FRIENDS_CELL_LAST_IMPR_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static boolean y() {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        return n.getBoolean("MOMENTS_HIDE_PXQ_ENTRANCE_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void z(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a n = n("app_social_common");
        n.putBoolean("MOMENTS_HIDE_PXQ_ENTRANCE_" + com.aimi.android.common.auth.b.g(), z);
    }
}
