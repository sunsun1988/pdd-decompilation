package com.xunmeng.pinduoduo.sku_checkout.checkout.c;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.checkout_core.data.address.AddressTipContent;
import com.xunmeng.pinduoduo.checkout_core.data.address.RichTextLabelVo;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.checkout_core.data.pay.j;
import com.xunmeng.pinduoduo.checkout_core.data.promotion.display.CanHiddenDisplayItem;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.j;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionVo;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionsVo;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21186a;

    public static List<com.xunmeng.pinduoduo.checkout_core.data.c.a> A(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12707);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        return bVar.x();
    }

    public static List<String> G(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12708);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getAllowedRegion();
    }

    public static String H(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12709);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.f)) {
            sb.append(bVar.f);
            sb.append(' ');
        }
        if (!TextUtils.isEmpty(bVar.g) && !TextUtils.equals(bVar.g, bVar.f)) {
            sb.append(bVar.g);
            sb.append(' ');
        }
        if (!TextUtils.isEmpty(bVar.h) && !TextUtils.equals(bVar.g, bVar.h)) {
            sb.append(bVar.h);
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String I(AddressEntity addressEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{addressEntity}, null, f21186a, true, 12710);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (addressEntity == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(addressEntity.getProvince())) {
            sb.append(addressEntity.getProvince());
            sb.append(' ');
        }
        if (!TextUtils.isEmpty(addressEntity.getCity()) && !TextUtils.equals(addressEntity.getCity(), addressEntity.getProvince())) {
            sb.append(addressEntity.getCity());
            sb.append(' ');
        }
        if (!TextUtils.isEmpty(addressEntity.getDistrict()) && !TextUtils.equals(addressEntity.getCity(), addressEntity.getDistrict())) {
            sb.append(addressEntity.getDistrict());
            sb.append(' ');
        }
        return sb.toString();
    }

    public static String J(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12711);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.i)) {
            sb.append(bVar.i);
        }
        return sb.toString();
    }

    public static String K(AddressEntity addressEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{addressEntity}, null, f21186a, true, 12712);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (addressEntity == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(addressEntity.getAddress())) {
            sb.append(addressEntity.getAddress());
        }
        return sb.toString();
    }

    public static String L(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12713);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(bVar.f)) {
            sb.append(bVar.f);
        }
        if (!TextUtils.isEmpty(bVar.g)) {
            sb.append(bVar.g);
        }
        if (!TextUtils.isEmpty(bVar.h)) {
            sb.append(bVar.h);
        }
        if (!TextUtils.isEmpty(bVar.i)) {
            sb.append(bVar.i);
        }
        return sb.toString();
    }

    public static List<com.xunmeng.pinduoduo.checkout_core.data.c.a> N(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12714);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        return bVar.v();
    }

    public static List<RichTextLabelVo.a> O(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12715);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(b.f21207a).h(c.f21208a).j(null);
    }

    public static List<AddressTipContent> P(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12716);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        return bVar.w();
    }

    public static boolean Q(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12717);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("1", bVar.q);
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k T(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12718);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.g();
    }

    public static List<DisplayItem> U(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12719);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.h();
    }

    public static List<DisplayItem> V(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12720);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.i();
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b W(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12721);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b) c.b;
        }
        return (com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(n.f21219a).h(y.f21230a).h(aj.f21196a).j(null);
    }

    public static boolean X(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12722);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a Y = Y(aVar);
        if (Y == null) {
            return false;
        }
        return Y.f21494a;
    }

    @Deprecated
    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b Z(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> k;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12723);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null || (k = aVar2.k()) == null || k.isEmpty()) {
            return null;
        }
        return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0);
    }

    public static boolean aA(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12748);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(o.f21220a).h(p.f21221a).j(false));
    }

    public static List<PayChannel> aB(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12749);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(q.f21222a).h(r.f21223a).j(null);
    }

    public static List<PayButtonContent> aC(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12750);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (bVar == null) {
            return null;
        }
        return bVar.aV();
    }

    public static List<PayButtonContent> aD(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12751);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (bVar == null) {
            return null;
        }
        return bVar.aX();
    }

    public static List<String> aE(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, null, f21186a, true, 12752);
        if (c.f1422a) {
            return (List) c.b;
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(s.f21224a).j(null);
        if (!(jsonElement instanceof JsonObject)) {
            return null;
        }
        try {
            JsonObject jsonObject = (JsonObject) jsonElement;
            if (z) {
                str = "replace_default_goods_detail_promotion_label_list";
            } else {
                str = "replace_goods_detail_promotion_label_list";
            }
            String asString = jsonObject.getAsJsonPrimitive(str).getAsString();
            if (TextUtils.isEmpty(asString)) {
                return null;
            }
            return JSONFormatUtils.fromJson2List(asString, String.class);
        } catch (Exception e) {
            Logger.e("CheckoutDataHelper", e);
            return null;
        }
    }

    public static boolean aF(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.google.gson.l asJsonPrimitive;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12753);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(t.f21225a).j(null);
        return (jsonElement instanceof JsonObject) && (asJsonPrimitive = ((JsonObject) jsonElement).getAsJsonPrimitive("sku_panel_prom_tag_exclusive")) != null && asJsonPrimitive.e() && asJsonPrimitive.getAsInt() == 1;
    }

    public static boolean aG(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12754);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(u.f21226a).j(null);
        if (!(jsonElement instanceof JsonObject)) {
            return false;
        }
        com.google.gson.l asJsonPrimitive = ((JsonObject) jsonElement).getAsJsonPrimitive("bd_support");
        if (asJsonPrimitive != null) {
            str = asJsonPrimitive.getAsString();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("gbs", str);
    }

    public static JsonElement aH(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12755);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        if (bVar == null || (aVar = bVar.m) == null) {
            return null;
        }
        final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.ax()).h(v.f21227a).h(w.f21228a).j(null);
        return (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(x.f21229a).h(z.f21231a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.c.aa

            /* renamed from: a  reason: collision with root package name */
            private final String f21187a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return a.aU(this.f21187a, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21187a = str;
            }
        }).h(ab.f21188a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c<String, JsonElement>() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.1
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            /* renamed from: a */
            public JsonElement apply(String str2) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("promotion_id", str2);
                return jsonObject;
            }
        }).j(null);
    }

    public static boolean aI(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12756);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(ac.f21189a).h(ad.f21190a).j(false));
    }

    public static List<PayGroupStatus.GroupContent> aK(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12757);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ae.f21191a).h(af.f21192a).h(ag.f21193a).j(null);
    }

    public static ConcentratedTransportationVo.DeliveryTypeInfoMap aL(ConcentratedTransportationVo.ConsoServiceProviderInfo consoServiceProviderInfo) {
        Map<String, ConcentratedTransportationVo.DeliveryTypeInfoMap> deliveryTypeInfoMap;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{consoServiceProviderInfo}, null, f21186a, true, 12758);
        if (c.f1422a) {
            return (ConcentratedTransportationVo.DeliveryTypeInfoMap) c.b;
        }
        if (consoServiceProviderInfo != null && consoServiceProviderInfo.getDeliveryTypeInfoMap() != null && (deliveryTypeInfoMap = consoServiceProviderInfo.getDeliveryTypeInfoMap()) != null && com.xunmeng.pinduoduo.aop_defensor.l.M(deliveryTypeInfoMap) > 0) {
            for (Map.Entry<String, ConcentratedTransportationVo.DeliveryTypeInfoMap> entry : deliveryTypeInfoMap.entrySet()) {
                if (entry.getValue() != null && entry.getValue().isHasSelected()) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }

    public static ConcentratedTransportationVo.RichContext aM(ConcentratedTransportationVo concentratedTransportationVo) {
        ConcentratedTransportationVo.DeliveryTypeInfoMap deliveryTypeInfoMap;
        Map map;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{concentratedTransportationVo}, null, f21186a, true, 12759);
        if (c.f1422a) {
            return (ConcentratedTransportationVo.RichContext) c.b;
        }
        if (concentratedTransportationVo != null) {
            deliveryTypeInfoMap = aL(concentratedTransportationVo.getConsoServiceProviderInfo());
        } else {
            deliveryTypeInfoMap = null;
        }
        if (deliveryTypeInfoMap == null || (map = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aX(concentratedTransportationVo)).h(ah.f21194a).j(null)) == null || map.isEmpty()) {
            return null;
        }
        return (ConcentratedTransportationVo.RichContext) aW(map, deliveryTypeInfoMap.getDeliveryType());
    }

    public static List<ConcentratedTransportationVo.RichContext> aN(ConcentratedTransportationVo concentratedTransportationVo) {
        ConcentratedTransportationVo.DeliveryTypeInfoMap deliveryTypeInfoMap;
        String str;
        ConcentratedTransportationVo.FreightDescribeV4 freightDescribeV4;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{concentratedTransportationVo}, null, f21186a, true, 12762);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (concentratedTransportationVo != null) {
            deliveryTypeInfoMap = aL(concentratedTransportationVo.getConsoServiceProviderInfo());
        } else {
            deliveryTypeInfoMap = null;
        }
        if (deliveryTypeInfoMap != null) {
            str = deliveryTypeInfoMap.getDeliveryType();
        } else {
            str = "not_selected_delivery_type";
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aY()) {
            Map map = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aX(concentratedTransportationVo)).h(am.f21199a).j(null);
            if (map != null && !map.isEmpty()) {
                freightDescribeV4 = (ConcentratedTransportationVo.FreightDescribeV4) aW(map, str);
            } else {
                freightDescribeV4 = null;
            }
            if (freightDescribeV4 != null && freightDescribeV4.getRichContexts() != null) {
                return freightDescribeV4.getRichContexts();
            }
        }
        Map map2 = (Map) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aX(concentratedTransportationVo)).h(an.f21200a).j(null);
        if (map2 == null || map2.isEmpty()) {
            return null;
        }
        return (List) aW(map2, str);
    }

    public static List<CanHiddenDisplayItem> aO(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12763);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getSideCarLabels();
    }

    public static JsonElement aQ(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12764);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        if (aVar == null || (jsonElement = aVar.X) == null || !jsonElement.isJsonObject()) {
            return null;
        }
        return jsonElement;
    }

    public static List<DisplayItem> aR(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12765);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return null;
        }
        return bVar.y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.checkout_core.data.pay.e aU(String str, List list) {
        if (str == null) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PayChannel payChannel = (PayChannel) V.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, payChannel.getChannel())) {
                return payChannel.getExtInfo();
            }
        }
        return null;
    }

    private static <T> T aW(Map<String, T> map, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, str}, null, f21186a, true, 12760);
        if (c.f1422a) {
            return (T) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Map.Entry<String, T> entry : map.entrySet()) {
            if (TextUtils.equals(entry.getKey(), str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    private static ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo aX(ConcentratedTransportationVo concentratedTransportationVo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{concentratedTransportationVo}, null, f21186a, true, 12761);
        if (c.f1422a) {
            return (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) c.b;
        }
        return (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(concentratedTransportationVo).h(ai.f21195a).h(ak.f21197a).h(al.f21198a).j(null);
    }

    public static List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> aa(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12724);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.k();
    }

    public static List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b> ab(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12725);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.l();
    }

    public static PlatformPromotionVo ac(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12726);
        if (c.f1422a) {
            return (PlatformPromotionVo) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        PlatformPromotionsVo platformPromotionsVo = aVar2.c;
        if (platformPromotionsVo != null) {
            return platformPromotionsVo.getPlatformPromotionVo();
        }
        com.xunmeng.pinduoduo.sku.n.u.K("CheckoutDataHelper#getPlatformCoupon#platformPromotionsVoIsNull");
        return aVar2.b;
    }

    public static JsonElement ad(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12727);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        PlatformPromotionVo ac = ac(aVar);
        if (ac == null) {
            return null;
        }
        return ac.getPromotionIdentityVo();
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.n ae(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12728);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.n) c.b;
        }
        return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.n) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(ao.f21201a).h(ap.f21202a).j(null);
    }

    public static PlatformPromotionVo af(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12729);
        if (c.f1422a) {
            return (PlatformPromotionVo) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        PlatformPromotionsVo platformPromotionsVo = aVar2.c;
        if (platformPromotionsVo != null) {
            return platformPromotionsVo.getOldForNewPlatformPromotionVo();
        }
        return aVar2.b;
    }

    public static List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.h> ah(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12730);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null || (aVar2 = aVar.s) == null) {
            return null;
        }
        return aVar2.j();
    }

    public static List<com.xunmeng.pinduoduo.checkout_core.data.b.a> ai(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12732);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null) {
            return null;
        }
        return aVar.Z();
    }

    public static String aj(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.j jVar;
        if (aVar == null || (jVar = aVar.n) == null) {
            return null;
        }
        return jVar.f13187a;
    }

    public static JsonObject ak(JsonElement jsonElement, JsonElement jsonElement2) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        Set<Map.Entry<String, JsonElement>> entrySet2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement, jsonElement2}, null, f21186a, true, 12733);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        if ((jsonElement instanceof JsonObject) && (entrySet2 = ((JsonObject) jsonElement).entrySet()) != null && !entrySet2.isEmpty()) {
            for (Map.Entry<String, JsonElement> entry : entrySet2) {
                if (entry != null) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
            }
        }
        if ((jsonElement2 instanceof JsonObject) && (entrySet = ((JsonObject) jsonElement2).entrySet()) != null && !entrySet.isEmpty()) {
            for (Map.Entry<String, JsonElement> entry2 : entrySet) {
                if (entry2 != null) {
                    jsonObject.add(entry2.getKey(), entry2.getValue());
                }
            }
        }
        return jsonObject;
    }

    public static String al(JsonElement jsonElement) {
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, null, f21186a, true, 12734);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (jsonElement != null && jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject().getAsJsonObject("extension")) != null && !asJsonObject.isJsonNull() && (jsonElement2 = asJsonObject.get("batch_sn")) != null && !jsonElement2.isJsonNull()) {
            return jsonElement2.getAsString();
        }
        return com.pushsdk.a.d;
    }

    public static String am(JsonElement jsonElement, String str) {
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement, str}, null, f21186a, true, 12735);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (jsonElement == null || !jsonElement.isJsonObject() || (asJsonObject = jsonElement.getAsJsonObject().getAsJsonObject("extension")) == null || asJsonObject.isJsonNull() || (jsonElement2 = asJsonObject.get(str)) == null || jsonElement2.isJsonNull()) {
            return null;
        }
        return jsonElement2.getAsString();
    }

    public static void an(JsonElement jsonElement, String str, String str2) {
        JsonObject asJsonObject;
        if (!com.android.efix.d.c(new Object[]{jsonElement, str, str2}, null, f21186a, true, 12736).f1422a && jsonElement != null && jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject().getAsJsonObject("extension")) != null && !asJsonObject.isJsonNull()) {
            asJsonObject.addProperty(str, str2);
        }
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.b ao(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12737);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.b) c.b;
        }
        return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.c.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(af(aVar)).h(aq.f21203a).h(ar.f21204a).j(null);
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.c ap(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12738);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.c) c.b;
        }
        PlatformPromotionVo af = af(aVar);
        if (af == null) {
            return null;
        }
        return af.getExtensionInPromotionIdentity();
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.c aq(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12739);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.c) c.b;
        }
        return (com.xunmeng.pinduoduo.checkout_core.data.c) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(as.f21205a).j(null);
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.a.a ar(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12740);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.checkout_core.data.a.a) c.b;
        }
        return (com.xunmeng.pinduoduo.checkout_core.data.a.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(d.f21209a).j(null);
    }

    public static SkuSection.HaiTaoAntiepidemic as(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aaVar}, null, f21186a, true, 12741);
        if (c.f1422a) {
            return (SkuSection.HaiTaoAntiepidemic) c.b;
        }
        SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(aaVar);
        if (g == null) {
            return null;
        }
        return g.getHaiTaoAntiepidemic();
    }

    public static String at(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.c cVar;
        if (aVar == null || (cVar = aVar.I) == null) {
            return null;
        }
        return cVar.b;
    }

    public static String au(JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, null, f21186a, true, 12742);
        if (c.f1422a) {
            return (String) c.b;
        }
        return am(jsonElement, "retrievable_promotion_jump_url");
    }

    public static JsonElement av(JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, null, f21186a, true, 12743);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        String am = am(jsonElement, "auto_take_info");
        if (TextUtils.isEmpty(am)) {
            return null;
        }
        try {
            return (JsonElement) JSONFormatUtils.fromJson(am, JsonElement.class);
        } catch (Exception e) {
            Logger.e("CheckoutDataHelper", e);
            return null;
        }
    }

    public static List<PayGroupStatus> aw(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12744);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(e.f21210a).h(f.f21211a).h(g.f21212a).j(null);
    }

    public static boolean ax(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21186a, true, 12745);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e eVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(h.f21213a).h(i.f21214a).j(null);
        return (eVar == null || eVar.k || !eVar.l) ? false : true;
    }

    public static j.b ay(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 23093);
        if (c.f1422a) {
            return (j.b) c.b;
        }
        return (j.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(j.f21215a).h(k.f21216a).j(null);
    }

    public static j.a az(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12747);
        if (c.f1422a) {
            return (j.a) c.b;
        }
        return (j.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(l.f21217a).h(m.f21218a).j(null);
    }

    public static String e(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12687);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getGoodsId();
    }

    public static long f(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12689);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return 0L;
        }
        long goodsNumber = goodVO.getGoodsNumber();
        if (goodsNumber < 0) {
            return 0L;
        }
        return goodsNumber;
    }

    public static long g(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        long limitNum;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12690);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return 0L;
        }
        if (goodVO.getLimitStatus() == 1) {
            limitNum = goodVO.getGoodsNumber();
        } else {
            limitNum = goodVO.getLimitNum();
        }
        if (limitNum <= 0) {
            return 1L;
        }
        return limitNum;
    }

    public static boolean i(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12691);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (aVar == null || (goodVO = aVar.l) == null || goodVO.getLimitStatus() != 1) ? false : true;
    }

    public static long j(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12692);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (aVar != null && (goodVO = aVar.l) != null) {
            return goodVO.getUnitPrice();
        }
        return 0L;
    }

    public static String k(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12695);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getStockContent();
    }

    public static int l(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12696);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int a2 = com.xunmeng.pinduoduo.util.r.a(R.color.pdd_res_0x7f060351, -65536);
        if (aVar != null && (goodVO = aVar.l) != null) {
            return com.xunmeng.pinduoduo.util.r.b(goodVO.getStockContentColor(), a2);
        }
        return a2;
    }

    public static String m(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12699);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getActivityId();
    }

    public static int n(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12700);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return 0;
        }
        return goodVO.getEventType();
    }

    public static String o(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12701);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getLimitMsg();
    }

    public static String p(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        GoodVO goodVO;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12703);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null || (goodVO = aVar.l) == null) {
            return null;
        }
        return goodVO.getCostTemplateId();
    }

    public static String q(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12704);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (aVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.checkout_core.data.f fVar = aVar.q;
        if (fVar != null) {
            String str = fVar.f13183a;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        GoodVO goodVO = aVar.l;
        if (goodVO != null) {
            String mallId = goodVO.getMallId();
            if (!TextUtils.isEmpty(mallId)) {
                return mallId;
            }
        }
        return null;
    }

    public static boolean s(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12705);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar == null) {
            return false;
        }
        return !TextUtils.isEmpty(E(aVar));
    }

    public static boolean t(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21186a, true, 12706);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar == null || (bVar = aVar.o) == null) {
            return false;
        }
        return bVar.u();
    }

    public static String B(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.j;
        }
        return null;
    }

    public static String C(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.g;
        }
        return null;
    }

    public static String D(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.m;
        }
        return null;
    }

    public static String E(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.f13174a;
        }
        return null;
    }

    public static String F(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.s;
        }
        return null;
    }

    public static String M(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.i;
        }
        return null;
    }

    public static String R(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.e eVar;
        if (aVar != null && (eVar = aVar.m) != null) {
            return eVar.f13182a;
        }
        return null;
    }

    public static long S(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.j jVar;
        if (aVar != null && (jVar = aVar.n) != null) {
            return jVar.f;
        }
        return 0L;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a Y(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a.a aVar3;
        if (aVar != null && (aVar2 = aVar.s) != null && (aVar3 = aVar2.d) != null) {
            return aVar3;
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.address.b aJ(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.O;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.entity.a.a aP(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.R;
    }

    public static String aS(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.t;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo aT(JsonElement jsonElement) {
        if (jsonElement != null && !jsonElement.isJsonNull() && (jsonElement instanceof JsonObject)) {
            return (ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo) JSONFormatUtils.fromJson(((JsonObject) jsonElement).getAsJsonObject("confirm_page_order_describe_info"), ConcentratedTransportationVo.ConfirmPageOrderDescribeInfo.class);
        }
        return null;
    }

    public static PlatformPromotionsVo ag(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2;
        if (aVar != null && (aVar2 = aVar.s) != null) {
            return aVar2.c;
        }
        return null;
    }

    public static long b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar != null) {
            return aVar.h;
        }
        return 0L;
    }

    public static GoodVO c(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar != null) {
            return aVar.l;
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.checkout_core.data.b d(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar != null) {
            return aVar.o;
        }
        return null;
    }

    public static long h(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.e eVar;
        if (aVar == null || (eVar = aVar.m) == null) {
            return 0L;
        }
        long j = eVar.g;
        if (j <= 0) {
            return 1L;
        }
        return j;
    }

    public static String r(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.j jVar;
        if (aVar != null && (jVar = aVar.n) != null) {
            return jVar.h;
        }
        return null;
    }

    public static String u(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.b;
        }
        return null;
    }

    public static String v(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.d;
        }
        return null;
    }

    public static String w(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.f;
        }
        return null;
    }

    public static String x(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.l;
        }
        return null;
    }

    public static String y(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.h;
        }
        return null;
    }

    public static String z(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.b bVar;
        if (aVar != null && (bVar = aVar.o) != null) {
            return bVar.n;
        }
        return null;
    }
}
