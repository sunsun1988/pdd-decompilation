package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.j;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsTransmission;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.CreateOrderRequest;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.j;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionsVo;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21165a;

    public static CreateOrderRequest A(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, int i) {
        JsonElement jsonElement;
        JsonElement k;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dVar, bVar, new Integer(i)}, null, f21165a, true, 12551);
        if (c.f1422a) {
            return (CreateOrderRequest) c.b;
        }
        CreateOrderRequest createOrderRequest = new CreateOrderRequest();
        createOrderRequest.setPayAppId(bc.j(bVar));
        createOrderRequest.setGroupId(bVar.f);
        createOrderRequest.setGoods(bVar.d, bVar.e, bVar.i);
        String E = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.E(bVar.m);
        String str = "0";
        if (TextUtils.isEmpty(E)) {
            E = "0";
        }
        createOrderRequest.setAddressId(E);
        String F = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.F(bVar.m);
        if (!TextUtils.isEmpty(F)) {
            str = F;
        }
        createOrderRequest.setAddressSnapshotId(str);
        createOrderRequest.setPageFrom(bVar.aI());
        createOrderRequest.setActivityId(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.m(bVar.m));
        createOrderRequest.setServiceField(cy.h(bVar));
        if ((i == 0 || i != 1) ? true : true) {
            createOrderRequest.setGroupOrderId(bVar.h);
        }
        com.xunmeng.pinduoduo.sku_checkout.entity.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.entity.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(m.f21172a).h(n.f21173a).j(null)).h(o.f21174a).j(null);
        if (bVar2 != null && bVar2.p(bVar)) {
            JsonElement h = bVar2.h();
            if (h instanceof JsonObject) {
                ((JsonObject) h).addProperty("mall_id", bVar2.g());
                createOrderRequest.addPromotion(h);
            }
        }
        if (bVar2 != null) {
            PlatformPromotionsVo platformPromotionsVo = bVar2.f;
            if (platformPromotionsVo != null) {
                createOrderRequest.setPlatPromotions(platformPromotionsVo.getUsablePlatformPromotionIdentityList());
            } else if (bVar2.s() && (k = bVar2.k()) != null && !k.isJsonNull()) {
                createOrderRequest.setPlatPromotion(k);
            }
        }
        com.google.gson.g gVar = new com.google.gson.g();
        List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.h> ah = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ah(bVar.m);
        if (ah != null && !ah.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(ah);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.h hVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.h) V.next();
                if (hVar != null) {
                    long j = hVar.f21513a;
                    List<com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.g> b = hVar.b();
                    if (b != null && !b.isEmpty()) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
                        while (V2.hasNext()) {
                            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.g gVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.g) V2.next();
                            if (gVar2 != null && (jsonElement = gVar2.f21512a) != null && jsonElement.isJsonObject()) {
                                try {
                                    JsonObject asJsonObject = new com.google.gson.k().a(jsonElement.toString()).getAsJsonObject();
                                    asJsonObject.addProperty("mall_id", Long.valueOf(j));
                                    gVar.d(asJsonObject);
                                } catch (JsonSyntaxException e) {
                                    Logger.e("app_checkout_biz", e);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (gVar.f() > 0) {
            createOrderRequest.setGoodsPromotionList(gVar);
        }
        createOrderRequest.setSourceType(B(dVar, createOrderRequest, bVar, i));
        createOrderRequest.setSourceChannel(bVar.K);
        createOrderRequest.setDuoduoType(bVar.az());
        createOrderRequest.setAwardType(String.valueOf(bVar.aB()));
        createOrderRequest.setBizType(String.valueOf(bVar.aA()));
        createOrderRequest.setBuyerMemo(bVar.aC());
        createOrderRequest.setAttributeField(am(bVar));
        return createOrderRequest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
        if (android.text.TextUtils.isEmpty(r9.getGroupOrderId()) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int B(com.xunmeng.pinduoduo.sku_checkout.d.d r8, com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.CreateOrderRequest r9, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b r10, int r11) {
        /*
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r8
            r2 = 1
            r0[r2] = r9
            r3 = 2
            r0[r3] = r10
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r11)
            r5 = 3
            r0[r5] = r4
            com.android.efix.a r4 = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.f21165a
            r6 = 0
            r7 = 12558(0x310e, float:1.7598E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r6, r4, r2, r7)
            boolean r4 = r0.f1422a
            if (r4 == 0) goto L2a
            java.lang.Object r8 = r0.b
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            return r8
        L2a:
            r0 = 7
            if (r11 == 0) goto L2e
            goto L65
        L2e:
            boolean r11 = an(r10)
            if (r11 != 0) goto L64
            int r11 = r10.aH()
            if (r11 != r2) goto L3b
            goto L64
        L3b:
            int r11 = r10.aH()
            if (r11 != r3) goto L43
            r1 = 6
            goto L65
        L43:
            int r11 = r10.aH()
            if (r11 != r5) goto L4b
        L49:
            r1 = 2
            goto L65
        L4b:
            boolean r11 = ao(r10)
            if (r11 == 0) goto L53
            r1 = 7
            goto L65
        L53:
            boolean r11 = com.xunmeng.pinduoduo.sku_checkout.i.a.cn()
            if (r11 == 0) goto L65
            java.lang.String r11 = r9.getGroupOrderId()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 != 0) goto L65
            goto L49
        L64:
            r1 = 5
        L65:
            java.lang.String r11 = "source_type"
            java.lang.String r8 = r8.Y(r11)
            boolean r11 = com.xunmeng.pinduoduo.sku.a.a.p()
            if (r11 == 0) goto L7e
            boolean r11 = android.text.TextUtils.isEmpty(r8)
            if (r11 != 0) goto L7e
            int r8 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r8)
            if (r8 == 0) goto L7e
            r1 = r8
        L7e:
            java.lang.String r8 = r10.c
            java.lang.String r11 = r10.d
            boolean r8 = android.text.TextUtils.equals(r8, r11)
            boolean r10 = r10.k
            if (r10 == 0) goto Laa
            if (r8 != 0) goto Laa
            if (r1 == 0) goto Laa
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "穿越场景 goodId不同 type不为0  直接免拼 ："
            r8.append(r10)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.String r10 = "app_checkout_biz"
            com.xunmeng.pinduoduo.sku.n.r.b(r10, r8)
            java.lang.String r8 = ""
            r9.setGroupOrderId(r8)
            goto Lab
        Laa:
            r0 = r1
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.B(com.xunmeng.pinduoduo.sku_checkout.d.d, com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.CreateOrderRequest, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b, int):int");
    }

    public static Map<String, String> C(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12566);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        if (bVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", bVar.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_id", bVar.e);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "group_id", bVar.f);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "group_order_id", bVar.h);
        }
        return hashMap;
    }

    public static boolean D(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12567);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("DIRECT_MAIL", E(bVar));
    }

    public static String E(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12568);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ah.f21087a).h(ai.f21088a).h(aj.f21089a).h(ak.f21090a).j(null);
    }

    public static String F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f21165a, true, 12569);
        if (c.f1422a) {
            return (String) c.b;
        }
        return String.valueOf(com.xunmeng.pinduoduo.pay_core.a.d());
    }

    public static boolean I(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f21165a, true, 12571);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ScreenUtil.getDisplayWidth(context) <= com.xunmeng.pinduoduo.sku_checkout.i.c.d() && ScreenUtil.getDisplayHeight(context) <= com.xunmeng.pinduoduo.sku_checkout.i.c.c();
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a J(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku.oldForNew.a aVar) {
        a.C0860a c0860a = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar, aVar}, null, f21165a, true, 12572);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar2 = bVar.B;
        if (aVar2 == null || bVar.k) {
            if (aVar2 != null && bVar.k) {
                c0860a = aVar2.b;
            }
            aVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a(aVar);
            aVar2.b = c0860a;
        }
        if (z && bVar.aF() > 0) {
            aVar2.j(bVar.aF());
        } else {
            aVar2.g = false;
        }
        return aVar2;
    }

    public static List<com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a> K(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12574);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(al.f21091a).h(am.f21092a).h(an.f21093a).j(null);
    }

    public static long L(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12576);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (bVar == null) {
            return 0L;
        }
        com.xunmeng.pinduoduo.checkout_core.data.h hVar = (com.xunmeng.pinduoduo.checkout_core.data.h) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.ax()).h(ao.f21094a).j(null);
        if (hVar != null) {
            return hVar.b;
        }
        return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.b(bVar.m);
    }

    public static void M(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2;
        if (com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12578).f1422a || (bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(aq.f21096a).h(ar.f21097a).j(null)) == null) {
            return;
        }
        bVar2.h = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aH(bVar);
    }

    public static String N(SkuEntity skuEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuEntity}, null, f21165a, true, 12582);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (skuEntity == null) {
            return com.pushsdk.a.d;
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(skuEntity).h(as.f21098a).h(at.f21099a).j(null);
        if (jsonElement instanceof JsonObject) {
            try {
                String asString = ((JsonObject) jsonElement).getAsJsonPrimitive("detail_id").getAsString();
                if (asString == null) {
                    return com.pushsdk.a.d;
                }
                return asString;
            } catch (Exception e) {
                Logger.logE("app_checkout_biz", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
        return com.pushsdk.a.d;
    }

    public static int O(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        int au;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12584);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (bVar == null || (au = (int) bVar.au("sku_font_size", 14)) <= 0) {
            return 14;
        }
        return au;
    }

    public static boolean P(com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.f fVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fVar}, null, f21165a, true, 23048);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (fVar == null || TextUtils.isEmpty(fVar.f21302a) || fVar.b == 0 || fVar.c == 0) ? false : true;
    }

    private static void Q(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, boolean z) {
        String str;
        if (com.android.efix.d.c(new Object[]{dVar, bVar, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21165a, true, 12431).f1422a) {
            return;
        }
        if (z) {
            str = "morgan渲染更新数据";
        } else {
            str = "morgan刷新更新数据";
        }
        com.xunmeng.pinduoduo.sku.n.r.b("app_checkout_biz", str);
        bVar.m = aVar;
        bVar.i = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.f(aVar);
        bVar.f = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.R(aVar);
        bVar.g = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.S(aVar);
        bVar.p = a.b(bVar);
        bVar.N = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aG(aVar);
        if (z) {
            bVar.q = az.a(bVar);
        } else {
            bVar.q = az.b(bVar, bVar.q);
        }
        if (z) {
            bVar.U = false;
        }
        if (z) {
            bVar.s = bc.b(bVar);
            bVar.t = bc.c(bVar);
        } else {
            bc.d(bVar, aVar);
            bc.e(bVar);
        }
        if (z) {
            bVar.r = co.a(bVar);
        } else {
            co.b(bVar, aVar);
        }
        bVar.D = co.d(dVar, bVar);
        bVar.A = bc.A(bVar);
        if (z) {
            bVar.H = 200L;
            bVar.F = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.e();
        }
        x(bVar, bVar.at("cure_ncov", -1L));
        if (aVar != null) {
            v(bVar, aVar.c);
            w(bVar, aVar.d);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bw() || z) {
            bVar.x = d.a(bVar.m);
        }
        bVar.y = d.b(bVar.m);
        co.c(bVar, aVar);
        bVar.z = de.a(bVar.m);
        bVar.u = cy.b(bVar.m);
        bVar.v = cy.c(bVar.m);
        bVar.w = cy.d(bVar.m);
        U(z, bVar, aVar);
        V(bVar, aVar);
        X(aVar);
        boolean B = com.xunmeng.pinduoduo.sku_checkout.i.a.B();
        boolean C = com.xunmeng.pinduoduo.sku_checkout.i.a.C();
        if (B || C) {
            h(bVar, aVar, B, C);
        }
        T(z, bVar, aVar);
        bVar.Y = bVar.as("product_bg_image");
        S(dVar, bVar);
        bVar.E = R(aVar);
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e R(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12433);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e) c.b;
        }
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(h.f21167a).h(i.f21168a).j(null);
        if (list == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e eVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.e();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            e.a aVar2 = new e.a();
            aVar2.b(((com.xunmeng.pinduoduo.checkout_core.data.pay.g) V.next()).b());
            arrayList.add(aVar2);
        }
        eVar.b(arrayList);
        return eVar;
    }

    private static void S(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{dVar, bVar}, null, f21165a, true, 12435).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.bS()) {
            return;
        }
        int O = O(bVar);
        for (Map.Entry<String, List<SkuItem>> entry : dVar.t().entrySet()) {
            List<SkuItem> value = entry.getValue();
            if (value != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(value);
                while (V.hasNext()) {
                    ((SkuItem) V.next()).fontSize = O;
                }
            }
        }
    }

    private static void T(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar, aVar}, null, f21165a, true, 12439).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.j) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(t.f21179a).j(null);
        com.xunmeng.pinduoduo.checkout_core.data.pay.f fVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.f) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jVar).h(ae.f21084a).j(null);
        com.xunmeng.pinduoduo.checkout_core.data.pay.c cVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.c) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jVar).h(ap.f21095a).j(null);
        if (z && cVar != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.f fVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.f();
            fVar2.f21302a = cVar.f13192a;
            fVar2.c = cVar.c;
            fVar2.b = cVar.b;
            bVar.aa = fVar2;
        }
        if (fVar == null) {
            bVar.V = true;
            bVar.aW(null);
            bVar.aY(null);
            return;
        }
        if (fVar.f13197a) {
            bVar.aW(fVar.b());
            bVar.aY(fVar.c());
        }
        bVar.V = fVar.f13197a;
    }

    private static void U(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), bVar, aVar}, null, f21165a, true, 23019).f1422a && bVar != null && aVar != null && !TextUtils.equals("41", bVar.K)) {
            com.xunmeng.pinduoduo.sku.oldForNew.a aVar2 = aVar.N;
            if (aVar2 != null) {
                bVar.B = J(z, bVar, aVar2);
            } else {
                bVar.B = null;
            }
        }
    }

    private static void V(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (!com.android.efix.d.c(new Object[]{bVar, aVar}, null, f21165a, true, 12437).f1422a && bVar != null && aVar != null) {
            List<com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a> K = K(aVar);
            com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar2 = bVar.C;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.k() && K != null) {
                if (aVar2 == null) {
                    aVar2 = new com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a(K);
                }
                aVar2.f(K);
                aVar2.c = true;
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.aH()) {
                    W(aVar2);
                }
                bVar.C = aVar2;
            } else if (aVar2 != null) {
                aVar2.d().clear();
            }
        }
    }

    private static void W(com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12445).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.d());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a aVar2 = (com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a) V.next();
            if (aVar2 != null && aVar2.f13207a && aVar.c) {
                aVar.c = false;
                aVar.f13210a = aVar2.b;
                return;
            }
        }
    }

    private static void X(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        j.b ay;
        if (com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12448).f1422a || (ay = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ay(aVar)) == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku.c.c cVar = new com.xunmeng.pinduoduo.sku.c.c();
        cVar.f20910a = ay.f13204a;
        cVar.b = ay.b;
        com.xunmeng.pinduoduo.sku.n.s.b().putString("PAY_LEGO_BUNDLE_TEMPLATE_ENTITY", JSONFormatUtils.toJson(cVar));
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a Z(com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dVar}, null, f21165a, true, 12456);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = dVar.e.m;
        SkuEntity y = dVar.y();
        if (aVar != null && y != null) {
            com.xunmeng.pinduoduo.checkout_core.data.j jVar = aVar.n;
            if (jVar != null) {
                jVar.f13187a = y.getSku_id();
            }
            aVar.j = com.pushsdk.a.d;
        }
        return aVar;
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aa(com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        List<DisplayItem> h;
        String str;
        String str2;
        long group_price;
        String str3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dVar}, null, f21165a, true, 12458);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = dVar.e.m;
        com.xunmeng.pinduoduo.goods.model.aa aaVar = dVar.h;
        SkuEntity y = dVar.y();
        if (aVar != null && aaVar != null && y != null) {
            com.xunmeng.pinduoduo.checkout_core.data.j jVar = aVar.n;
            if (jVar != null) {
                jVar.f13187a = y.getSku_id();
            }
            boolean z = dVar.d;
            GoodVO goodVO = aVar.l;
            if (goodVO != null) {
                goodVO.setGoodsNumber(dVar.e.i);
                if (z) {
                    group_price = y.getNormal_price();
                } else {
                    group_price = y.getGroup_price();
                }
                goodVO.setUnitPrice(group_price);
                if (z) {
                    str3 = y.getQuantityTip();
                } else if (y.getGroupTipType() == 1) {
                    str3 = y.getGroupTip();
                } else {
                    str3 = null;
                }
                goodVO.setStockContent(str3);
                goodVO.setGoodsAmountLabels(null);
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.a aVar2 = aVar.s;
            if (aVar2 != null && (h = aVar2.h()) != null && !h.isEmpty() && com.xunmeng.pinduoduo.aop_defensor.l.y(h, 0) != null) {
                if (z) {
                    str = y.getQuantityTip();
                } else if (y.getGroupTipType() == 3) {
                    str = y.getGroupTip();
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    DisplayItem displayItem = (DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(h, 0);
                    if (z) {
                        str2 = y.getQuantityTip();
                    } else if (y.getGroupTipType() == 3) {
                        str2 = y.getGroupTip();
                    } else {
                        str2 = null;
                    }
                    displayItem.setText(str2);
                    for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(h); i++) {
                        ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(h, i)).setText(com.pushsdk.a.d);
                    }
                } else {
                    h.clear();
                }
            }
            aVar.j = com.pushsdk.a.d;
            com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar2 = aVar.t;
            if (jVar2 != null) {
                List<PayChannel> h2 = jVar2.h();
                if (h2 != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h2);
                    while (V.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        PayButtonContent payButtonContent = new PayButtonContent();
                        payButtonContent.setText(ImString.getString((int) R.string.app_sku_checkout_window_default_bottom));
                        arrayList.add(payButtonContent);
                        ((PayChannel) V.next()).setButtonContent(arrayList);
                    }
                }
                jVar2.p(null);
            }
        }
        return aVar;
    }

    private static void ab(ArrayList<com.xunmeng.pinduoduo.sku_service.entity.i> arrayList, final int i, final CharSequence charSequence, final Boolean bool) {
        if (com.android.efix.d.c(new Object[]{arrayList, new Integer(i), charSequence, bool}, null, f21165a, true, 12468).f1422a || TextUtils.isEmpty(charSequence)) {
            return;
        }
        arrayList.add(new com.xunmeng.pinduoduo.sku_service.entity.i() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21166a;

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public int getIconHeight() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12501);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.e(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public String getIconString() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12500);
                if (c.f1422a) {
                    return (String) c.b;
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.d(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public int getIconWidth() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12503);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.f(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public Boolean getImgRound() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12506);
                if (c.f1422a) {
                    return (Boolean) c.b;
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.h(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public List getMargins() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12508);
                if (c.f1422a) {
                    return (List) c.b;
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.i(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public String getRichBgColor() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12497);
                if (c.f1422a) {
                    return (String) c.b;
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.c(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public String getRichStyle() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12496);
                if (c.f1422a) {
                    return (String) c.b;
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.b(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public String getRichTxt() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12492);
                if (c.f1422a) {
                    return (String) c.b;
                }
                return String.valueOf(charSequence);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public int getRichType() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12494);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.a(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public int getRichVerticalOffset() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21166a, false, 12510);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                return com.xunmeng.pinduoduo.sku_service.entity.j.j(this);
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public Boolean getBold() {
                return bool;
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public String getRichColor() {
                return null;
            }

            @Override // com.xunmeng.pinduoduo.sku_service.entity.i
            public int getRichTxtSize() {
                return i;
            }
        });
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a ac(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, aVar2}, null, f21165a, true, 12470);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c.b;
        }
        if (aVar == null) {
            return aVar2;
        }
        if (aVar2 == null) {
            return aVar;
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.F()) {
            aVar2.o = aVar.o;
        }
        aVar2.y = aVar.y;
        aVar2.A = aVar.A;
        aVar2.F = aVar.F;
        aVar2.Q = aVar.Q;
        ad(aVar2, aVar);
        return aVar2;
    }

    private static void ad(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2) {
        if (com.android.efix.d.c(new Object[]{aVar, aVar2}, null, f21165a, true, 12473).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar = aVar.t;
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar2 = aVar2.t;
        if (jVar != null && jVar2 != null) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.t() && jVar2.h() != null && jVar.h() != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(jVar2.h());
                while (V.hasNext()) {
                    PayChannel payChannel = (PayChannel) V.next();
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(jVar.h());
                    while (V2.hasNext()) {
                        PayChannel payChannel2 = (PayChannel) V2.next();
                        if (TextUtils.equals(payChannel.getChannel(), payChannel2.getChannel())) {
                            payChannel.setSkuContent(payChannel2.getSkuContent());
                        }
                    }
                }
            }
            jVar.i(jVar2.h());
            jVar.k(jVar2.j());
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.p() && com.xunmeng.pinduoduo.sku_checkout.i.a.L()) {
                if (jVar2.j() == null || jVar2.j().isEmpty()) {
                    jVar.m(jVar2.l());
                }
            }
        }
    }

    private static void ae(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, null, f21165a, true, 12499).f1422a) {
            return;
        }
        bVar2.q = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ay.f21104a).h(j.f21169a).j(null);
    }

    private static void af(com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g gVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        if (com.android.efix.d.c(new Object[]{gVar, bVar}, null, f21165a, true, 12504).f1422a) {
            return;
        }
        bVar.r = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(gVar).h(k.f21170a).j(null);
    }

    private static void ag(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2;
        String str = null;
        if (com.android.efix.d.c(new Object[]{aVar, bVar}, null, f21165a, true, 12507).f1422a || aVar == null || (bVar2 = aVar.f21279a) == null || bVar2.i) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        JsonElement ai = ai(bVar2);
        arrayList.add(ai);
        bVar.u(arrayList);
        if (ai != null) {
            try {
                str = ((JsonObject) ai).getAsJsonPrimitive("promotion_id").getAsString();
            } catch (Exception e) {
                Logger.e("app_checkout_biz", e);
            }
        }
        JsonElement jsonElement = bVar.j;
        if (jsonElement == null) {
            jsonElement = new JsonObject();
        }
        ((JsonObject) jsonElement).addProperty("duoduo_promotion_id", str);
        bVar.j = jsonElement;
    }

    private static void ah(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a aVar2) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar;
        String str = null;
        if (com.android.efix.d.c(new Object[]{aVar, aVar2}, null, f21165a, true, 12513).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.x() || aVar == null || (bVar = aVar.f21279a) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        JsonElement ai = ai(bVar);
        arrayList.add(ai);
        aVar2.e(arrayList);
        if (ai != null) {
            try {
                str = ((JsonObject) ai).getAsJsonPrimitive("promotion_id").getAsString();
            } catch (Exception e) {
                Logger.e("app_checkout_biz", e);
            }
        }
        JsonElement jsonElement = aVar2.b;
        if (jsonElement == null) {
            jsonElement = new JsonObject();
        }
        ((JsonObject) jsonElement).addProperty("duoduo_promotion_id", str);
        aVar2.b = jsonElement;
    }

    private static JsonElement ai(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12517);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        if (bVar.h != null) {
            return bVar.h;
        }
        return bVar.B();
    }

    private static void aj(com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        if (com.android.efix.d.c(new Object[]{aVar, bVar}, null, f21165a, true, 12519).f1422a || aVar == null) {
            return;
        }
        bVar.x("lite_contract_code", aVar.b);
    }

    private static IPaymentService ak() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f21165a, true, 12535);
        if (c.f1422a) {
            return (IPaymentService) c.b;
        }
        return (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
    }

    private static boolean al(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f21165a, true, 12537);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (str == null || com.xunmeng.pinduoduo.aop_defensor.l.l(str).isEmpty()) {
            return false;
        }
        return AppUtils.h(NewBaseApplication.getContext(), str);
    }

    private static JsonElement am(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        JsonObject jsonObject;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12561);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e eVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(p.f21175a).h(q.f21176a).j(null);
        if (bVar.ad() instanceof JsonObject) {
            jsonObject = (JsonObject) bVar.ad();
        } else {
            jsonObject = new JsonObject();
        }
        if (eVar != null && !TextUtils.isEmpty(eVar.j)) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("id_card_snapshot_id", eVar.j);
            jsonObject = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, jsonObject2);
        }
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(r.f21177a).h(s.f21178a).h(u.f21180a).j(com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bV() && TextUtils.isEmpty(str)) {
            str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(v.f21181a).h(w.f21182a).j(com.pushsdk.a.d);
        }
        if (!TextUtils.isEmpty(str)) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("overseas_id_card_snapshot_id", str);
            jsonObject = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, jsonObject3);
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(x.f21183a).j(null);
        if (aVar != null && !TextUtils.isEmpty(aVar.d)) {
            JsonObject jsonObject4 = new JsonObject();
            jsonObject4.addProperty("trade_in_evaluation_id", aVar.d);
            jsonObject = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, jsonObject4);
        }
        if (aVar != null) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(y.f21184a).h(z.f21185a).h(aa.f21080a).h(ab.f21081a).h(ac.f21082a).h(ad.f21083a).h(af.f21085a).j(false));
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.addProperty("create_trade_in_order", Boolean.valueOf(g));
            jsonObject = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, jsonObject5);
        }
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar2 = (com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ag.f21086a).j(null);
        if (aVar2 != null) {
            JsonObject jsonObject6 = new JsonObject();
            jsonObject6.addProperty("lite_contract_code", aVar2.b);
            jsonObject = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, jsonObject6);
        }
        return com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(jsonObject, k(bVar));
    }

    private static boolean an(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12563);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (bVar == null || TextUtils.isEmpty(bVar.aE()) || !com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.aop_defensor.l.l(bVar.aE()))) ? false : true;
    }

    private static boolean ao(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12565);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (bVar == null || TextUtils.isEmpty(bVar.aG()) || !com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.aop_defensor.l.l(bVar.aG()))) ? false : true;
    }

    public static boolean b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12422);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (aVar == null || aVar.f21474a == null || aVar.A() == null) ? false : true;
    }

    public static boolean c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, ForwardProps forwardProps, Map<String, String> map, GoodsTransmission goodsTransmission, boolean z) {
        boolean z2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, forwardProps, map, goodsTransmission, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21165a, true, 12424);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.a(forwardProps);
        aVar.C(map);
        if (goodsTransmission != null) {
            aVar.E(goodsTransmission.getPromotionExtendInfo());
            aVar.F(goodsTransmission.getSkuDirectOrderExtendInfo());
        }
        if (com.xunmeng.pinduoduo.sku.n.s.b().getInt("ADDRESS_TIP_LIMIT_KEY") >= com.xunmeng.pinduoduo.sku.n.s.c()) {
            z2 = true;
        } else {
            z2 = false;
        }
        bVar.M = z2;
        if (!b(aVar)) {
            return false;
        }
        bVar.ab(aVar, z);
        return true;
    }

    public static void d(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (com.android.efix.d.c(new Object[]{dVar, bVar, aVar}, null, f21165a, true, 12427).f1422a) {
            return;
        }
        Q(dVar, bVar, aVar, true);
    }

    public static void e(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a Y;
        if (com.android.efix.d.c(new Object[]{dVar, bVar, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21165a, true, 12428).f1422a) {
            return;
        }
        if (z) {
            Y = ac(aVar, bVar.m);
        } else {
            Y = Y(aVar, bVar.m);
        }
        Q(dVar, bVar, Y, false);
    }

    public static void f(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a Z;
        if (com.android.efix.d.c(new Object[]{dVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f21165a, true, 12429).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = dVar.e;
        if (z) {
            Z = aa(dVar);
        } else {
            Z = Z(dVar);
        }
        Q(dVar, bVar, Z, false);
    }

    public static void g(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        j.a az;
        if (com.android.efix.d.c(new Object[]{aVar}, null, f21165a, true, 12450).f1422a || (az = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.az(aVar)) == null || az.b == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku.c.c cVar = new com.xunmeng.pinduoduo.sku.c.c();
        cVar.f20910a = az.f21516a;
        cVar.b = az.b;
        com.xunmeng.pinduoduo.sku.n.s.b().putString("product_top_lego_bundle_template_entity", JSONFormatUtils.toJson(cVar));
    }

    public static void h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, boolean z, boolean z2) {
        List<PayChannel> aB;
        List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> list;
        PayChannel payChannel;
        PayChannel payChannel2 = null;
        if (!com.android.efix.d.c(new Object[]{bVar, aVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f21165a, true, 12452).f1422a && (aB = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aB(aVar)) != null && !aB.isEmpty()) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = bVar.s;
            if (cVar != null) {
                list = cVar.g();
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aB);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    PayChannel payChannel3 = (PayChannel) V.next();
                    if (TextUtils.equals("DUODUOPAY", payChannel3.getChannel())) {
                        payChannel2 = payChannel3;
                        break;
                    }
                }
                if (payChannel2 == null) {
                    return;
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V2.next();
                    if (bVar2 != null && (payChannel = bVar2.f13214a) != null && TextUtils.equals("DUODUOPAY", payChannel.getChannel())) {
                        if (z) {
                            payChannel.setDuoDuoAvailableBindCardList(payChannel2.getDuoDuoAvailableBindCardList());
                        }
                        if (z2) {
                            payChannel.setDuoDuoBindCardVOList(payChannel2.getDuoDuoBindCardVOList());
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.SpannableStringBuilder i(com.xunmeng.pinduoduo.sku_service.entity.a r11) {
        /*
            r0 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r3 = 0
            r2[r3] = r11
            com.android.efix.a r4 = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.f21165a
            r5 = 0
            r6 = 12465(0x30b1, float:1.7467E-41)
            com.android.efix.e r2 = com.android.efix.d.c(r2, r5, r4, r0, r6)
            boolean r4 = r2.f1422a
            if (r4 == 0) goto L1c
            java.lang.Object r11 = r2.b
            android.text.SpannableStringBuilder r11 = (android.text.SpannableStringBuilder) r11
            return r11
        L1c:
            if (r11 != 0) goto L1f
            return r5
        L1f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4 = 17
            java.lang.String r6 = r11.f21742a
            ab(r2, r4, r6, r1)
            java.lang.String r4 = r11.f21742a
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r6 = " "
            r7 = 5
            if (r4 != 0) goto L39
            ab(r2, r7, r6, r1)
        L39:
            java.lang.String r4 = r11.b
            r8 = 19
            ab(r2, r8, r4, r1)
            java.lang.String r4 = r11.c
            boolean r9 = com.xunmeng.pinduoduo.sku_checkout.i.a.aK()
            if (r9 == 0) goto L73
            if (r4 == 0) goto L73
            java.lang.String r9 = "\\."
            java.lang.String[] r4 = com.xunmeng.pinduoduo.aop_defensor.l.k(r4, r9)
            int r9 = r4.length
            r10 = 2
            if (r9 != r10) goto L73
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r10 = r4[r3]
            r9.append(r10)
            java.lang.String r10 = "."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            ab(r2, r8, r9, r1)
            r9 = 16
            r4 = r4[r0]
            ab(r2, r9, r4, r1)
            r4 = 1
            goto L74
        L73:
            r4 = 0
        L74:
            if (r4 != 0) goto L7b
            java.lang.String r4 = r11.c
            ab(r2, r8, r4, r1)
        L7b:
            java.lang.String r4 = r11.c
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L86
            ab(r2, r7, r6, r1)
        L86:
            r1 = 14
            java.lang.String r11 = r11.d
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            ab(r2, r1, r11, r4)
            r11 = -2085340(0xffffffffffe02e24, float:NaN)
            android.text.SpannableStringBuilder r11 = com.xunmeng.pinduoduo.sku.n.v.f(r2, r11, r5, r3, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.i(com.xunmeng.pinduoduo.sku_service.entity.a):android.text.SpannableStringBuilder");
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b j(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        String str;
        String str2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, dVar}, null, f21165a, true, 12477);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b n = n(bVar, dVar);
        n.p = k(bVar);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = bVar.p;
        if (aVar != null) {
            str = aVar.f;
        } else {
            str = null;
        }
        n.c = str;
        if (aVar != null) {
            str2 = aVar.g;
        }
        n.d = str2;
        n.i = bVar.ag();
        n.g = bVar.K;
        n.k = bVar.I;
        n.l = bVar.ae();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074W7\u0005\u0007%s", "0", JSONFormatUtils.toJson(n));
        return n;
    }

    public static JsonObject k(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12479);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        ConcentratedTransportationVo.ConsoServiceProviderInfo consoServiceProviderInfo = (ConcentratedTransportationVo.ConsoServiceProviderInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.w).h(au.f21100a).h(av.f21101a).j(null);
        if (consoServiceProviderInfo != null) {
            jsonObject.addProperty("conso_model", consoServiceProviderInfo.getConsoModel());
            jsonObject.addProperty("conso_warehouse_code", consoServiceProviderInfo.getConsoWarehouseCode());
            jsonObject.addProperty("conso_provider_code", consoServiceProviderInfo.getConsoProviderCode());
            jsonObject.addProperty("conso_shipping_type", Integer.valueOf(consoServiceProviderInfo.getConsoShippingType()));
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.Q()) {
                ConcentratedTransportationVo.DeliveryTypeInfoMap aL = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aL(consoServiceProviderInfo);
                if (aL != null) {
                    jsonObject.addProperty("conso_delivery_type", aL.getDeliveryType());
                    jsonObject.addProperty("conso_station_code", aL.getStationCode());
                }
                jsonObject.addProperty("conso_entry_type", "not_home");
            }
        }
        return jsonObject;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b l(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, AddressEntity addressEntity, com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        String str;
        String str2;
        String str3 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, addressEntity, dVar}, null, f21165a, true, 12482);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b n = n(bVar, dVar);
        if (addressEntity != null) {
            str = addressEntity.getAddress_id();
        } else {
            str = null;
        }
        if (addressEntity != null) {
            str2 = addressEntity.getAddressSnapshotId();
        } else {
            str2 = null;
        }
        if (bVar.p == null) {
            str = null;
        }
        n.c = str;
        if (bVar.p != null) {
            str3 = str2;
        }
        n.d = str3;
        n.i = bVar.ag();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ww\u0005\u0007%s", "0", JSONFormatUtils.toJson(n));
        return n;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b m(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, dVar}, null, f21165a, true, 12486);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b n = n(bVar, dVar);
        n.i = bVar.ah(true);
        n.c = null;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wx\u0005\u0007%s", "0", JSONFormatUtils.toJson(n));
        return n;
    }

    public static void o(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        if (!com.android.efix.d.c(new Object[]{aVar, bVar}, null, f21165a, true, 12521).f1422a && aVar != null && aVar.h()) {
            bVar.g = "41";
            bVar.x("trade_in_record_id", aVar.c);
        }
    }

    public static JsonElement p(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, map}, null, f21165a, true, 12522);
        if (c.f1422a) {
            return (JsonElement) c.b;
        }
        JsonObject t = t(map);
        if (aVar == null) {
            return t;
        }
        if (!TextUtils.isEmpty(aVar.b)) {
            t.addProperty("new_card_bind_id", aVar.b);
            t.addProperty("selected_bind_id", aVar.f13213a);
        } else if (!TextUtils.isEmpty(aVar.f13213a)) {
            t.addProperty("selected_bind_id", aVar.f13213a);
        }
        return t;
    }

    public static boolean q(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12524);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (bVar == null || (aVar = bVar.p) == null || !aVar.x()) ? false : true;
    }

    public static boolean s(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12528);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (bVar == null) {
            return false;
        }
        String r = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.r(bVar.m);
        return (TextUtils.isEmpty(r) || com.xunmeng.pinduoduo.aop_defensor.l.R("0", r) || com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.g(bVar.m) > 0) ? false : true;
    }

    public static JsonObject t(Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, null, f21165a, true, 12530);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        JsonObject jsonObject = new JsonObject();
        String str5 = "1";
        if (al("com.tencent.mm")) {
            str = "1";
        } else {
            str = "0";
        }
        jsonObject.addProperty("is_install_weixin", str);
        if (al("com.tencent.mobileqq")) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        jsonObject.addProperty("is_install_qq", str2);
        if (al("com.eg.android.AlipayGphone")) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        jsonObject.addProperty("is_install_alipay", str3);
        if (al("com.unionpay")) {
            str4 = "1";
        } else {
            str4 = "0";
        }
        jsonObject.addProperty("is_install_unionpay", str4);
        if (!ak().isSupportPaymentType(15)) {
            str5 = "0";
        }
        jsonObject.addProperty("is_install_heytap", str5);
        jsonObject.addProperty("phone_brand_info", Build.BRAND);
        if (map != null && !map.isEmpty()) {
            for (String str6 : map.keySet()) {
                String str7 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str6);
                if (!TextUtils.isEmpty(str7)) {
                    jsonObject.addProperty(str6, str7);
                }
            }
        }
        return jsonObject;
    }

    public static String u(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar;
        com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar;
        if (bVar == null || (aVar = bVar.m) == null || (jVar = aVar.t) == null) {
            return null;
        }
        return jVar.b;
    }

    public static void v(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        if (!com.android.efix.d.c(new Object[]{bVar, str}, null, f21165a, true, 12539).f1422a && bVar != null && !TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074WH\u0005\u0007%s", "0", str);
            StringBuilder sb = new StringBuilder();
            sb.append(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.b());
            if (!str.startsWith("/")) {
                sb.append("/");
            }
            sb.append(str);
            bVar.F = sb.toString();
        }
    }

    public static void w(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, String str) {
        if (!com.android.efix.d.c(new Object[]{bVar, str}, null, f21165a, true, 12541).f1422a && bVar != null && !TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074WI\u0005\u0007%s", "0", str);
            StringBuilder sb = new StringBuilder();
            sb.append(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.b());
            if (!str.startsWith("/")) {
                sb.append("/");
            }
            sb.append(str);
            bVar.G = sb.toString();
        }
    }

    public static void x(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, long j) {
        if (!com.android.efix.d.c(new Object[]{bVar, new Long(j)}, null, f21165a, true, 12543).f1422a && bVar != null && j >= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074WJ\u0005\u0007%s", "0", Long.valueOf(j));
            bVar.H = j;
        }
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.a y(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f21165a, true, 12546);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.a) c.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = bVar.B;
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074WK", "0");
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.a aVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.a();
        aVar2.f21488a = aVar.d;
        aVar2.b = "10014";
        aVar2.d = bVar.e;
        aVar2.e = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aj(bVar.m);
        aVar2.c = aVar.e;
        aVar2.f = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.d(bVar.m)).h(l.f21171a).j(null);
        return aVar2;
    }

    public static CreateOrderRequest z(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{dVar, bVar}, null, f21165a, true, 12549);
        if (c.f1422a) {
            return (CreateOrderRequest) c.b;
        }
        return A(dVar, bVar, 0);
    }

    public static boolean G(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (aVar == null) {
            return false;
        }
        return true;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a H(String str, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, bVar}, null, f21165a, true, 12570);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a) c.b;
        }
        if (!TextUtils.isEmpty(str) && bVar != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a(3, 7, str, F(), bVar.aJ(), bVar.ad(), p(bVar.A, bVar.aP()), cy.h(bVar));
            aVar.c = bVar.K;
            aVar.d = bc.B(bVar);
            ah(bVar.q, aVar);
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar2 = bVar.A;
            if (aVar2 != null) {
                aVar.f21480a = aVar2.c;
                aVar2.c = false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074X6\u0005\u0007%s", "0", JSONFormatUtils.toJson(aVar));
            return aVar;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074X5", "0");
        return null;
    }

    private static com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a Y(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar2) {
        if (aVar == null) {
            return aVar2;
        }
        if (aVar2 == null) {
        }
        return aVar;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b n(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.d.d dVar) {
        String ak;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String valueOf;
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, dVar}, null, f21165a, true, 12488);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b) c.b;
        }
        boolean z = bVar.k;
        String g = com.aimi.android.common.auth.b.g();
        String str2 = bVar.d;
        if (dVar == null) {
            ak = bVar.f;
        } else {
            ak = dVar.ak();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b(z, g, str2, ak, bVar.e, bVar.i, 1, null, bVar.h, bVar.az(), bVar.aA(), bVar.aB(), bVar.aI(), az.d(bVar, dVar, true), F(), cy.h(bVar), bVar.aJ(), bVar.aD(), bVar.af(), null, p(bVar.A, bVar.aP()));
        bVar2.o = Build.MODEL;
        ae(bVar.x, bVar2);
        af(bVar.y, bVar2);
        o(bVar.B, bVar2);
        aj(bVar.C, bVar2);
        ag(bVar.q, bVar2);
        bVar2.g = bVar.K;
        bVar2.k = bVar.I;
        bVar2.l = bVar.ae();
        if (bVar.k && dVar != null && dVar.h != null) {
            SkuEntity aj = dVar.aj();
            if (dVar.h.v() != null) {
                valueOf = String.valueOf(dVar.h.v().d);
            } else {
                valueOf = null;
            }
            if (aj != null && aj.getTransmission() != null) {
                JsonElement jsonElement3 = aj.getTransmission().f21752a;
                jsonElement2 = aj.getTransmission().b;
                str = valueOf;
                jsonElement = jsonElement3;
            }
            jsonElement2 = null;
            str = valueOf;
            jsonElement = null;
        } else {
            GoodsEntity goodsEntity = (GoodsEntity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(aw.f21102a).h(ax.f21103a).j(null);
            if (goodsEntity != null) {
                valueOf = String.valueOf(goodsEntity.getMin_on_sale_group_price());
                jsonElement2 = null;
                str = valueOf;
                jsonElement = null;
            } else {
                jsonElement = null;
                jsonElement2 = null;
            }
        }
        bVar2.y("min_on_sale_group_price", str);
        if (!bVar.k) {
            jsonElement2 = bVar.aR();
        }
        bVar2.z(jsonElement2);
        if (!bVar.k) {
            jsonElement = bVar.aQ();
        }
        bVar2.m = jsonElement;
        bVar2.n = bc.B(bVar);
        bVar2.v(cy.g(bVar));
        bVar2.e = !TextUtils.isEmpty(bVar.e);
        return bVar2;
    }

    public static boolean r(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (bVar != null && bVar.z != null) {
            return true;
        }
        return false;
    }
}
