package com.xunmeng.pinduoduo.timeline.service;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class di {
    private static String aH = "pxq_replace_like_with_flower";

    public static void A(String str, int i) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putInt("MOMENTS_INTERACTION_QUICK_COMMENT_STATE_" + com.aimi.android.common.auth.b.g() + str, i);
    }

    public static int B(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getInt("MOMENTS_INTERACTION_QUICK_COMMENT_STATE_" + com.aimi.android.common.auth.b.g() + str, 1);
    }

    public static void C(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putBoolean("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_CLICKED" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean D() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getBoolean("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_CLICKED" + com.aimi.android.common.auth.b.g(), false);
    }

    public static int E() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getInt("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_IMPR_COUNT" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void F(int i) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putInt("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_IMPR_COUNT" + com.aimi.android.common.auth.b.g(), i);
    }

    public static long G() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getLong("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_IMPR_TIMESTAMP" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void H(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putLong("MOMENTS_UGC_CELL_STAR_FRIEND_GUIDE_IMPR_TIMESTAMP" + com.aimi.android.common.auth.b.g(), j);
    }

    public static String I() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getString("MOMENTS_LAST_ENTRY_HISTORY_INFO" + com.aimi.android.common.auth.b.g(), com.pushsdk.a.d);
    }

    public static void J(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        String str2 = "MOMENTS_LAST_ENTRY_HISTORY_INFO" + com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        f.putString(str2, str);
    }

    public static long K() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getLong("MOMENTS_LIKE_GUIDE_POPUP_TIP_LAST_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void L(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putLong("MOMENTS_LIKE_GUIDE_POPUP_TIP_LAST_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static int M() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        return f.getInt("MOMENTS_LIKE_GUIDE_POPUP_TIP_SHOW_COUNT_" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void N(int i) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putLong("MOMENTS_LIKE_GUIDE_POPUP_TIP_SHOW_COUNT_" + com.aimi.android.common.auth.b.g(), i);
    }

    public static String O(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getString("MOMENTS_STAR_FRIEND_ADD_TIP_QUOTE_COMMENT_" + com.aimi.android.common.auth.b.g() + "_" + str, com.pushsdk.a.d);
    }

    public static void P(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putString("MOMENTS_STAR_FRIEND_ADD_TIP_QUOTE_COMMENT_" + com.aimi.android.common.auth.b.g() + "_" + str, str2);
    }

    public static boolean Q(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getBoolean("MOMENTS_STAR_FRIEND_ADD_TIP_HAS_SHOWN_" + com.aimi.android.common.auth.b.g() + "_" + str, false);
    }

    public static void R(String str, boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putBoolean("MOMENTS_STAR_FRIEND_ADD_TIP_HAS_SHOWN_" + com.aimi.android.common.auth.b.g() + "_" + str, z);
    }

    public static String S(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getString("MOMENTS_STAR_FRIEND_ADD_TIP_ENTER_BROWSER_" + com.aimi.android.common.auth.b.g() + "_" + str, com.pushsdk.a.d);
    }

    public static void T(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putString("MOMENTS_STAR_FRIEND_ADD_TIP_ENTER_BROWSER_" + com.aimi.android.common.auth.b.g() + "_" + str, str2);
    }

    public static String U(String str) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getString("MOMENTS_STAR_FRIEND_ADD_TIP_ENTER_PROFILE_" + com.aimi.android.common.auth.b.g() + "_" + str, com.pushsdk.a.d);
    }

    public static void V(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putString("MOMENTS_STAR_FRIEND_ADD_TIP_ENTER_PROFILE_" + com.aimi.android.common.auth.b.g() + "_" + str, str2);
    }

    public static com.xunmeng.pinduoduo.mmkv.a a() {
        return new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
    }

    public static long b() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_DOT_SAVE_TIME" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void c(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_DOT_SAVE_TIME" + com.aimi.android.common.auth.b.g(), j);
    }

    public static boolean d() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getBoolean("MOMENTS_TIMELINE_GUIDE_SHOW_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void e(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putBoolean("MOMENTS_TIMELINE_GUIDE_SHOW_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static void h(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putBoolean("MOMENTS_LIST_PAGE_CACHE_EXIST_NEW_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean i() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getBoolean("MOMENTS_LIST_PAGE_CACHE_EXIST_NEW_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void j(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_LAST_SCENE_REFRESH_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long k() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_LAST_SCENE_REFRESH_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static long l() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_LAST_SCENE_RETURN_FROM_BACKGROUND_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void m(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_LAST_SCENE_RETURN_FROM_BACKGROUND_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long n() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_LAST_SCENE_PAGE_BACK_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void o(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_LAST_SCENE_PAGE_BACK_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long p() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_LAST_UPDATE_COUNT_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void q(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_LAST_UPDATE_COUNT_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long r() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_RED_ENVELOPE_GUIDE_POPUP_TIP_LAST_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void s(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_RED_ENVELOPE_GUIDE_POPUP_TIP_LAST_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static int t() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getInt("MOMENTS_RED_ENVELOPE_GUIDE_POPUP_TIP_SHOW_COUNT_" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void u(int i) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_RED_ENVELOPE_GUIDE_POPUP_TIP_SHOW_COUNT_" + com.aimi.android.common.auth.b.g(), i);
    }

    public static long v() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getLong("MOMENTS_LAST_SHOW_RED_PACKET_PAYMENT_TIP" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void w(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putLong("MOMENTS_LAST_SHOW_RED_PACKET_PAYMENT_TIP" + com.aimi.android.common.auth.b.g(), j);
    }

    public static boolean x() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        return f.getBoolean("MOMENTS_DOUBLE_UP_GUIDE_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void y(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").f();
        f.putBoolean("MOMENTS_DOUBLE_UP_GUIDE_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static void z(long j) {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "pdd_timeline").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putLong("MOMENT_TL_PAGE_LAST_VISIT_TIME" + com.aimi.android.common.auth.b.g(), j);
    }

    public static void W(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putString("MOMENTS_MYSELF_BROADCAST_AT_FRIENDS_LABEL_ID_LIST_V2_" + com.aimi.android.common.auth.b.g(), str);
    }

    public static String X() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getString("MOMENTS_MYSELF_BROADCAST_AT_FRIENDS_LABEL_ID_LIST_V2_" + com.aimi.android.common.auth.b.g(), com.pushsdk.a.d);
    }

    public static void Y(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_MYSELF_BROADCAST_AT_FRIENDS_LABEL_ID_SHOW_TIMESTAMP_V2_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long Z() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_MYSELF_BROADCAST_AT_FRIENDS_LABEL_ID_SHOW_TIMESTAMP_V2_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static int aA(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getInt("MOMENTS_INTERACTION_QUICK_COMMENT_STATE_V2_" + com.aimi.android.common.auth.b.g() + str, 1);
    }

    public static void aB(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putBoolean("MOMENT_UPDATE_MALL_EDUCATION_NNIPOPUP_AROUSED_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean aC() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getBoolean("MOMENT_UPDATE_MALL_EDUCATION_NNIPOPUP_AROUSED_" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void aD(Set<String> set) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putStringSet("MOMENTS_LOTTERY_CELL_GIF_LAST_SHOW_SET_" + com.aimi.android.common.auth.b.g(), set);
    }

    public static Set<String> aE() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getStringSet("MOMENTS_LOTTERY_CELL_GIF_LAST_SHOW_SET_" + com.aimi.android.common.auth.b.g(), new HashSet());
    }

    public static void aF(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_LOTTERY_CELL_GIF_LAST_SHOW_DATE_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long aG() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_LOTTERY_CELL_GIF_LAST_SHOW_DATE_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void aa(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_GUIDE_STAR_FRIEND_INSERT_CELL_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long ab() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_GUIDE_STAR_FRIEND_INSERT_CELL_CLOSE_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void ac(int i) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putInt("MOMENTS_GUIDE_STAR_FRIEND_ALREADY_SHOW_TIMES_TODAY_" + com.aimi.android.common.auth.b.g(), i);
    }

    public static int ad() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getInt("MOMENTS_GUIDE_STAR_FRIEND_ALREADY_SHOW_TIMES_TODAY_" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void ae(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_GUIDE_STAR_FRIEND_LAST_SHOW_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long af() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_GUIDE_STAR_FRIEND_LAST_SHOW_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void ag(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putString("MOMENTS_GUIDE_STAR_FRIEND_LAST_SHOW_SCID_" + com.aimi.android.common.auth.b.g(), str);
    }

    public static String ah() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getString("MOMENTS_GUIDE_STAR_FRIEND_LAST_SHOW_SCID_" + com.aimi.android.common.auth.b.g(), com.pushsdk.a.d);
    }

    public static void ai(int i) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putInt("MOMENT_DEDUCT_TYPE" + com.aimi.android.common.auth.b.g(), i);
    }

    public static int aj() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.d("MOMENT_DEDUCT_TYPE" + com.aimi.android.common.auth.b.g());
    }

    public static void ak(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putBoolean("MOMENT_DEDUCT_TYPE_EXISTED" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean al() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getBoolean("MOMENT_DEDUCT_TYPE_EXISTED" + com.aimi.android.common.auth.b.g(), false);
    }

    public static void am(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putString("MOMENTS_LEGO_TEMPLATE_CONTENT_DATA_" + str, str2);
    }

    public static String an(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getString("MOMENTS_LEGO_TEMPLATE_CONTENT_DATA_" + str, com.pushsdk.a.d);
    }

    public static void ao(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putString("MOMENTS_LEGO_TEMPLATE_HASH_DATA_" + str, str2);
    }

    public static String ap(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getString("MOMENTS_LEGO_TEMPLATE_HASH_DATA_" + str, com.pushsdk.a.d);
    }

    public static void aq(int i) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putInt("MOMENTS_MSG_BUBBLE_CONTINUALLY_IMPL_DAY_" + com.aimi.android.common.auth.b.g(), i);
    }

    public static int ar() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getInt("MOMENTS_MSG_BUBBLE_CONTINUALLY_IMPL_DAY_" + com.aimi.android.common.auth.b.g(), 0);
    }

    public static void as(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_MSG_BUBBLE_LAST_IMPL_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long at() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_MSG_BUBBLE_LAST_IMPL_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void au(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_MSG_BUBBLE_LAST_CLICK_TIME_" + com.aimi.android.common.auth.b.g(), j);
    }

    public static long av() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getLong("MOMENTS_MSG_BUBBLE_LAST_CLICK_TIME_" + com.aimi.android.common.auth.b.g(), 0L);
    }

    public static void aw(long j) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putLong("MOMENTS_RED_DETAIL_OPEN_ANIMATION_TIMESTAMP" + com.aimi.android.common.auth.b.g(), j);
    }

    public static String ax(String str) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getString("MOMENTS_INTERACTION_QUICK_COMMENT_APPLICATION_PASSED_NEW_STYLE_TL_" + com.aimi.android.common.auth.b.g() + "_" + str, com.pushsdk.a.d);
    }

    public static void ay(String str, String str2) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putString("MOMENTS_INTERACTION_QUICK_COMMENT_APPLICATION_PASSED_NEW_STYLE_TL_" + com.aimi.android.common.auth.b.g() + "_" + str, str2);
    }

    public static void az(String str, int i) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putInt("MOMENTS_INTERACTION_QUICK_COMMENT_STATE_V2_" + com.aimi.android.common.auth.b.g() + str, i);
    }

    public static void f(boolean z) {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        a2.putBoolean("MOMENTS_LIST_PAGE_VISITED_" + com.aimi.android.common.auth.b.g(), z);
    }

    public static boolean g() {
        com.xunmeng.pinduoduo.mmkv.a a2 = a();
        return a2.getBoolean("MOMENTS_LIST_PAGE_VISITED_" + com.aimi.android.common.auth.b.g(), false);
    }
}
