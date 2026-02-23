package com.xunmeng.pinduoduo.search.s;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.search.fragment.EventTrackInfoModel;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20402a;

    public static void b(Context context, String str, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, str, map}, null, f20402a, true, 22831).f1422a) {
            return;
        }
        RouterService.getInstance().go(context, str, i(context, map));
    }

    public static void c(Context context, ForwardProps forwardProps, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, forwardProps, map}, null, f20402a, true, 22832).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.router.e.c(context, forwardProps, i(context, map), null, false);
    }

    public static void d(Context context, Goods goods, Postcard postcard, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, goods, postcard, map}, null, f20402a, true, 22833).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.router.e.r(context, goods, postcard, i(context, map));
    }

    public static void e(Context context, String str, Postcard postcard, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, str, postcard, map}, null, f20402a, true, 22834).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.router.e.p(context, str, postcard, i(context, map));
    }

    public static void f(Activity activity, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{activity, map}, null, f20402a, true, 22835).f1422a || activity == null) {
            return;
        }
        com.xunmeng.pinduoduo.image_search.api.a.c.c(activity, i(activity, map), ((MainSearchViewModel) ViewModelProviders.of((FragmentActivity) activity).get(MainSearchViewModel.class)).i());
    }

    public static void g(Context context, String str, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, str, map}, null, f20402a, true, 22837).f1422a) {
            return;
        }
        h(context, str, null, map, true);
    }

    public static void h(Context context, String str, JSONObject jSONObject, Map<String, String> map, boolean z) {
        ForwardProps url2ForwardProps;
        String props;
        if (com.android.efix.d.c(new Object[]{context, str, jSONObject, map, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20402a, true, 22838).f1422a || context == null || TextUtils.isEmpty(str) || (url2ForwardProps = RouterService.getInstance().url2ForwardProps(str)) == null) {
            return;
        }
        if (jSONObject != null) {
            try {
                if (TextUtils.isEmpty(url2ForwardProps.getProps())) {
                    props = "{}";
                } else {
                    props = url2ForwardProps.getProps();
                }
                JSONObject jSONObject2 = new JSONObject(props);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
                url2ForwardProps.setProps(jSONObject2.toString());
            } catch (Exception e) {
                PLog.logI("SearchPageJumpUtils", "routeUrl=" + str + "&error" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
        c(context, url2ForwardProps, i(context, map));
        if (!z && (context instanceof BaseActivity)) {
            ((BaseActivity) context).overridePendingTransition(0, 0);
        }
    }

    public static Map<String, String> i(Context context, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, map}, null, f20402a, true, 22840);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (context instanceof FragmentActivity) {
            EventTrackInfoModel eventTrackInfoModel = (EventTrackInfoModel) ViewModelProviders.of((FragmentActivity) context).get(EventTrackInfoModel.class);
            if (!TextUtils.isEmpty(eventTrackInfoModel.m())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_rn", eventTrackInfoModel.m());
            }
        }
        return map;
    }

    public static String j(BaseFragment baseFragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment}, null, f20402a, true, 22841);
        if (c.f1422a) {
            return (String) c.b;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(baseFragment.getReferPageContext(), "refer_page_sn");
        if (h instanceof String) {
            return (String) h;
        }
        return "others";
    }

    public static String k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f20402a, true, 22842);
        if (c.f1422a) {
            return (String) c.b;
        }
        ForwardProps l = l(str, "search", "search_result.html");
        if (l != null && !TextUtils.isEmpty(l.getProps())) {
            try {
                return com.xunmeng.pinduoduo.aop_defensor.k.a(l.getProps()).optString("search_key");
            } catch (JSONException e) {
                PLog.logE("SearchPageJumpUtils", e.getMessage(), "0");
            }
        }
        return null;
    }

    public static ForwardProps l(String str, String str2, String str3) {
        ForwardProps url2ForwardProps;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, null, f20402a, true, 22844);
        if (c.f1422a) {
            return (ForwardProps) c.b;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (url2ForwardProps = RouterService.getInstance().url2ForwardProps(str)) == null) {
            return null;
        }
        String url = url2ForwardProps.getUrl();
        if ((url == null || !url.startsWith(str3)) && !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, url2ForwardProps.getType())) {
            return null;
        }
        return url2ForwardProps;
    }

    public static String m(String str, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, null, f20402a, true, 22845);
        if (c.f1422a) {
            return (String) c.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, "10203");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_met", "title_same_search");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_key", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "options", 1023);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "similar_img_url", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "detail_gid", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "trans_params", JSONFormatUtils.toJson(hashMap2));
        return com.xunmeng.pinduoduo.web_url_handler.b.a.s("search_result.html", hashMap);
    }
}
