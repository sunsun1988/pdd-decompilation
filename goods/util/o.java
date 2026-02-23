package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.GroupEntity;
import com.xunmeng.pinduoduo.entity.MallInfo;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    public static void a(Context context, com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        MallInfo mallInfo;
        if (context != null && aaVar != null) {
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", aaVar.u());
            GoodsMallEntity p = ab.p(aaVar);
            if (p == null) {
                mallInfo = null;
            } else {
                mallInfo = p.toMallInfo();
            }
            b(context, aaVar, mallInfo, hashMap);
        }
    }

    public static void b(Context context, com.xunmeng.pinduoduo.goods.model.aa aaVar, MallInfo mallInfo, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        if (context == null) {
            return;
        }
        if (mallInfo != null) {
            str = mallInfo.mall_id;
        } else {
            str = com.pushsdk.a.d;
        }
        GoodsResponse a2 = ab.a(aaVar);
        if (TextUtils.isEmpty(str) && a2 != null) {
            str = a2.getMall_id();
            if (mallInfo == null) {
                mallInfo = new MallInfo();
                mallInfo.mall_id = str;
            }
        }
        if (a2 != null) {
            GoodsMallEntity p = ab.p(aaVar);
            if (p != null) {
                str3 = p.getGlobalMallSn();
                str2 = p.getChatMid();
            } else {
                str2 = com.pushsdk.a.d;
                str3 = str2;
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = a2.getMall_sn();
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = a2.getChat_mid();
            }
        } else {
            str2 = com.pushsdk.a.d;
            str3 = str2;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Fi", "0");
            return;
        }
        boolean e = NewAppConfig.e();
        if (!TextUtils.isEmpty(str)) {
            str4 = PageUrlJoint.chat("chat", str);
        } else {
            str4 = PageUrlJoint.pageUrlWithSuffix("chat_detail.html") + "ts=" + System.currentTimeMillis();
        }
        if (!TextUtils.isEmpty(str2)) {
            str4 = com.xunmeng.pinduoduo.aop_defensor.r.a(str4).buildUpon().appendQueryParameter("chat_mid", str2).build().toString();
        }
        if (!TextUtils.isEmpty(str3)) {
            str4 = com.xunmeng.pinduoduo.aop_defensor.r.a(str4).buildUpon().appendQueryParameter("mall_sn", str3).build().toString();
        }
        JSONObject c = c(aaVar, mallInfo, d(aaVar), e, str2);
        if (e) {
            ForwardProps forwardProps = new ForwardProps(e(str4, JSONFormatUtils.json2Map(c)));
            forwardProps.setType("chat");
            u.b(context, forwardProps, map);
            return;
        }
        ForwardProps forwardProps2 = new ForwardProps(str4);
        forwardProps2.setType("chat");
        if (c != null) {
            forwardProps2.setProps(c.toString());
        }
        u.b(context, forwardProps2, map);
    }

    private static String d(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        if (!(aaVar instanceof com.xunmeng.pinduoduo.goods.model.m)) {
            return com.pushsdk.a.d;
        }
        List<GoodsEntity.GalleryEntity> d = ((com.xunmeng.pinduoduo.goods.model.m) aaVar).L.d();
        if (d.isEmpty() || com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0) == null) {
            return com.pushsdk.a.d;
        }
        return ((GoodsEntity.GalleryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0)).getUrl();
    }

    private static String e(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append("&");
                String encode = Uri.encode(entry.getValue());
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(encode);
            }
        }
        return sb.toString();
    }

    private static JSONObject c(com.xunmeng.pinduoduo.goods.model.aa aaVar, MallInfo mallInfo, String str, boolean z, String str2) {
        String n;
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("goods_id", a2.getGoods_id());
            jSONObject2.put("goods_name", a2.getGoods_name());
            jSONObject2.put("goods_thumb_url", a2.getThumb_url());
            jSONObject2.put("cat_id_1", a2.getCat_id_1());
            Postcard s = aaVar.s();
            if (s != null && !TextUtils.isEmpty(s.getPage_from())) {
                jSONObject2.put("goods_page_from", s.getPage_from());
            }
            if (k.f(aaVar, 25)) {
                n = SourceReFormat.regularFormatPrice(a2.getOld_max_on_sale_group_price());
            } else {
                n = ag.n(a2, aaVar.i(), 100);
            }
            jSONObject2.put("goods_price", n);
            int i = 0;
            GroupEntity j = aaVar.j(false);
            if (j != null) {
                i = j.getCustomer_num();
            }
            jSONObject2.put("customer_number", i);
            if (mallInfo != null) {
                jSONObject2.put("mall_id", mallInfo.mall_id);
                jSONObject2.put("mall_avatar", mallInfo.logo);
                jSONObject2.put("mall_name", mallInfo.mall_name);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("chat_mid", str2);
            }
            jSONObject2.put("from", "goods");
            if (str != null) {
                jSONObject2.put("hd_image_url", str);
            }
            if (z) {
                return jSONObject2;
            }
            return new JSONObject().put("chat", jSONObject2);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsCustomerUtils#createChatJson", e);
            return jSONObject;
        }
    }
}
