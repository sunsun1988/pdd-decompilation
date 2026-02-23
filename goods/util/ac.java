package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac {
    public static void a(Context context, Map<String, String> map, Goods goods, String str) {
        if (context != null && goods != null) {
            String str2 = goods.goods_id;
            String str3 = goods.link_url;
            String str4 = goods.hd_thumb_url;
            String str5 = goods.hd_thumb_wm;
            if (TextUtils.isEmpty(str4)) {
                str4 = goods.thumb_url;
                str5 = goods.thumb_wm;
            }
            if (!TextUtils.isEmpty(str5)) {
                str4 = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str3)) {
                HashMap hashMap = new HashMap(4);
                if (str4 == null) {
                    str4 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "thumb_url", str4);
                if (str == null) {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_from", str);
                com.xunmeng.pinduoduo.router.e.a(context, RouterService.getInstance().url2ForwardProps(c(goods.link_url, hashMap)), map);
                return;
            }
            Postcard postcard = new Postcard();
            postcard.setGoods_id(str2);
            postcard.setThumb_url(str4);
            if (!TextUtils.isEmpty(str)) {
                postcard.setPage_from(str);
            }
            com.xunmeng.pinduoduo.router.e.p(context, str2, postcard, map);
        }
    }

    public static void b(Context context, Map<String, String> map, Goods goods) {
        a(context, map, goods, com.pushsdk.a.d);
    }

    public static String c(String str, Map<String, String> map) {
        String value;
        if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty()) {
            try {
                Uri parse = Uri.parse(str);
                Uri.Builder buildUpon = parse.buildUpon();
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        if (!TextUtils.isEmpty(key)) {
                            if (entry.getValue() == null) {
                                value = com.pushsdk.a.d;
                            } else {
                                value = entry.getValue();
                            }
                            if (queryParameterNames.contains(key)) {
                                if (TextUtils.isEmpty(parse.getQueryParameter(key))) {
                                    buildUpon.appendQueryParameter(key, value);
                                }
                            } else {
                                buildUpon.appendQueryParameter(key, value);
                            }
                        }
                    }
                }
                return buildUpon.toString();
            } catch (Exception e) {
                com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsRouterUtils#putQuery", e);
            }
        }
        return str;
    }
}
