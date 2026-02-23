package com.xunmeng.pinduoduo.express.b;

import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.util.aq;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a(String str, String str2, String str3, BaseCallback baseCallback) {
        HashMap hashMap = new HashMap(8);
        l.K(hashMap, "pdduid", com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(str2)) {
            l.K(hashMap, "shipping_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            l.K(hashMap, "order_sn", str3);
        }
        l(a.g(), "POST", null, hashMap, baseCallback);
    }

    public static void b(String str, String str2, String str3, BaseCallback baseCallback) {
        HashMap hashMap = new HashMap(8);
        l.K(hashMap, "pdduid", com.aimi.android.common.auth.b.g());
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "tracking_number", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            l.K(hashMap, "shipping_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            l.K(hashMap, "entry_source", str3);
        }
        l(a.h(), "POST", null, hashMap, baseCallback);
    }

    public static void e(String str, Object obj, BaseCallback baseCallback) {
        l(str, "GET", obj, null, baseCallback);
    }

    public static void f(Map<String, String> map, boolean z, Object obj, BaseCallback baseCallback) {
        if (z) {
            l(a.j(), "POST", obj, map, baseCallback);
        } else {
            l(a.i(), "POST", obj, map, baseCallback);
        }
    }

    public static HashMap<String, String> g(String str, String str2) {
        HashMap<String, String> hashMap = new HashMap<>(3);
        l.K(hashMap, "order_sn", str);
        l.K(hashMap, Consts.PAGE_SOURCE, str2);
        return hashMap;
    }

    public static void k(String str, Object obj, BaseCallback baseCallback) {
        HashMap hashMap = new HashMap();
        l.K(hashMap, "order_sn", str);
        l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, GalerieService.APPID_C);
        l(a.n(), "POST", obj, hashMap, baseCallback);
    }

    public static void c(String str, Object obj, BaseCallback baseCallback) {
        l(a.e(str), "GET", obj, null, baseCallback);
    }

    public static void d(String str, Object obj, BaseCallback baseCallback) {
        l(a.d(str), "GET", obj, null, baseCallback);
    }

    public static void h(String str, String str2, Object obj, BaseCallback baseCallback) {
        l(a.k(), "POST", obj, g(str, str2), baseCallback);
    }

    public static void i(String str, String str2, Object obj, BaseCallback baseCallback) {
        l(a.l(str), "POST", obj, g(str, str2), baseCallback);
    }

    public static void j(String str, String str2, Object obj, BaseCallback baseCallback) {
        l(a.m(), "POST", obj, g(str, str2), baseCallback);
    }

    private static void l(String str, String str2, Object obj, Map<String, String> map, BaseCallback baseCallback) {
        HttpCall.Builder callback = HttpCall.get().method(str2).tag(obj).header(c.b()).callback(baseCallback);
        if (map != null && l.M(map) > 0) {
            if (l.R(str2, "GET")) {
                callback.url(str + "?" + aq.a(map)).build().execute();
                return;
            }
            callback.url(str).params(new JSONObject(map).toString()).build().execute();
            return;
        }
        callback.url(str).build().execute();
    }
}
