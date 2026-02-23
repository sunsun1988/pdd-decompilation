package com.xunmeng.pinduoduo.goods.m.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16042a;

    public static void b(String str, long j, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), str2}, null, f16042a, true, 7898).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(2);
        l.I(hashMap, "lego_render_time", Long.valueOf(j));
        l.I(hashMap2, "lego_scene", str);
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap2, "lego_section_id", str2);
        }
        i(70186, hashMap2, hashMap);
        Logger.logI("GoodsDetail.PmmCustomReport", "[lego_scene]:" + str + ";[lego_render_time]:" + j, "0");
    }

    public static void c(String str, long j) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j)}, null, f16042a, true, 7905).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(2);
        l.I(hashMap, "render_time", Long.valueOf(j));
        l.I(hashMap2, BaseFragment.EXTRA_KEY_SCENE, str);
        i(70185, hashMap2, hashMap);
        Logger.logI("GoodsDetail.PmmCustomReport", "[scene]:" + str + ";[render_time]:" + j, "0");
    }

    public static void d(String str, Map<String, Long> map) {
        if (com.android.efix.d.c(new Object[]{str, map}, null, f16042a, true, 7909).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(2);
        l.I(hashMap2, BaseFragment.EXTRA_KEY_SCENE, str);
        hashMap.putAll(map);
        i(70185, hashMap2, hashMap);
    }

    public static void e(String str, boolean z) {
        long j;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f16042a, true, 7912).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(4);
        l.I(hashMap2, "preload_hit_cache2", "v2");
        if (!TextUtils.isEmpty(str)) {
            l.I(hashMap2, "resource_type", str);
        } else {
            l.I(hashMap2, "resource_type", "empty");
        }
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        l.I(hashMap, "combine", Long.valueOf(j));
        i(70181, hashMap2, hashMap);
        Logger.logI("GoodsDetail.PmmCustomReport", "[scene]:preload_hit_cache2;[resource_type]:" + str, "0");
    }

    public static void g(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f16042a, true, 7920).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        HashMap hashMap2 = new HashMap(1);
        l.I(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        l.I(hashMap, "goods_id", str2);
        i(90143, hashMap, hashMap2);
    }

    public static void h(Map<String, String> map, Map<String, Long> map2) {
        if (com.android.efix.d.c(new Object[]{map, map2}, null, f16042a, true, 7925).f1422a) {
            return;
        }
        ITracker.PMMReport().customReport(new c.a().q(90194L).l(map).o(map2).v());
    }

    private static void i(int i, Map<String, String> map, Map<String, Long> map2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), map, map2}, null, f16042a, true, 7923).f1422a) {
            return;
        }
        ITracker.PMMReport().customReport(new c.a().q(i).n(map).o(map2).v());
    }

    public static void f(String str, long j, int i, String str2, String str3, String str4, boolean z, String str5) {
        if (com.android.efix.d.c(new Object[]{str, new Long(j), new Integer(i), str2, str3, str4, new Byte(z ? (byte) 1 : (byte) 0), str5}, null, f16042a, true, 7917).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        HashMap hashMap2 = new HashMap(4);
        l.I(hashMap, "hit_pic_cache", Long.valueOf(j));
        l.I(hashMap2, BaseFragment.EXTRA_KEY_SCENE, str);
        l.I(hashMap2, "thumb_from_h5", String.valueOf(i));
        l.I(hashMap2, "refer_page", str2);
        l.I(hashMap2, "refer_page_name", str3);
        l.I(hashMap2, "refer_page_sn", str4);
        l.I(hashMap2, "is_card_style", String.valueOf(z));
        l.I(hashMap2, "cardScene", str5);
        i(70187, hashMap2, hashMap);
    }
}
