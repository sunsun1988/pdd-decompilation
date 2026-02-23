package com.xunmeng.pinduoduo.order.utils;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.order.entity.OrderItem;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae {
    public static void a(Context context, String str, int i, Map<String, String> map) {
        if (context != null && !TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(context, ("order.html?order_sn=" + str + "&type=" + i) + "&resource_version=" + com.xunmeng.pinduoduo.arch.vita.k.a().C("com.xunmeng.pinduoduo.remote.transactionNew"), map);
        }
    }

    public static void b(Context context, com.xunmeng.pinduoduo.api.order.b.a aVar) {
        if (context != null) {
            String str = aVar.b;
            String str2 = aVar.f6445a;
            String str3 = aVar.d;
            String str4 = aVar.c;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Uri.Builder appendQueryParameter = new Uri.Builder().path("comments.html").appendQueryParameter("order_sn", str2).appendQueryParameter("goods_id", str).appendQueryParameter("thumb_url", str3).appendQueryParameter("goods_name", str4).appendQueryParameter("ts", String.valueOf(System.currentTimeMillis()));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("order_sn", str2);
                    jSONObject.put("thumb_url", str3);
                    jSONObject.put("goods_id", str);
                    jSONObject.put("goods_name", str4);
                } catch (JSONException e) {
                    Logger.e("order.UINavigator", e);
                }
                RouterService.getInstance().builder(context, appendQueryParameter.toString()).s(jSONObject).r();
            }
        }
    }

    public static void c(Context context, OrderItem orderItem) {
        int i;
        String str;
        com.xunmeng.pinduoduo.order.entity.l lVar;
        if (orderItem.x != null && com.xunmeng.pinduoduo.aop_defensor.l.u(orderItem.x) > 0 && (lVar = (com.xunmeng.pinduoduo.order.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(orderItem.x, 0)) != null) {
            i = lVar.i;
        } else {
            i = -1;
        }
        if (c.z()) {
            Uri.Builder appendQueryParameter = com.xunmeng.pinduoduo.aop_defensor.r.a(f(orderItem.k, i)).buildUpon().appendQueryParameter("is_paid_order", "1");
            if (orderItem.d == null) {
                str = com.pushsdk.a.d;
            } else {
                str = orderItem.d;
            }
            String uri = appendQueryParameter.appendQueryParameter("order_sn", str).build().toString();
            Logger.logI("order.UINavigator", "builderUrl: " + uri, "0");
            RouterService.getInstance().go(context, uri, null);
            return;
        }
        RouterService.getInstance().go(context, f(orderItem.k, i), null);
    }

    public static void d(Context context, String str, String str2, int i, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("goods_id", str2);
            }
            jSONObject.put("sort_type", i);
        } catch (JSONException unused) {
        }
        RouterService.getInstance().builder(context, PageUrlJoint.pageUrlWithSuffix("mall_page.html") + "mall_id=" + str + "&ts=" + System.currentTimeMillis()).t(map).s(jSONObject).r();
    }

    private static String e(int i) {
        String configuration = Configuration.getInstance().getConfiguration("base.new_group_detail_page_list", "[{\"event_type\":1,\"page_url\":\"vns_group.html\"},{\"event_type\":7,\"page_url\":\"vns_group.html\"}]");
        if (TextUtils.isEmpty(configuration) || i == -1) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(configuration);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (i == jSONObject.optInt("event_type", -1)) {
                    return a.at(jSONObject, "page_url");
                }
            }
            return null;
        } catch (Exception e) {
            Logger.e("order.UINavigator", e);
            return null;
        }
    }

    private static String f(String str, int i) {
        String Q = a.Q(str);
        String e = e(i);
        if (!TextUtils.isEmpty(e)) {
            return a.R(str, e);
        }
        return Q;
    }
}
