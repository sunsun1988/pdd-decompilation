package com.xunmeng.pinduoduo.goods.e;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.section.sub.DiscountPopSection;
import com.xunmeng.pinduoduo.goods.j.a.w;
import com.xunmeng.pinduoduo.goods.j.a.y;
import com.xunmeng.pinduoduo.goods.j.e;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.service.a;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ak;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.util.x;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.e.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.popup.highlayer.a.a {
        final /* synthetic */ Context b;
        final /* synthetic */ DiscountPopSection c;
        final /* synthetic */ Activity d;
        final /* synthetic */ aa e;
        final /* synthetic */ boolean f;
        final /* synthetic */ Map g;

        AnonymousClass1(Context context, DiscountPopSection discountPopSection, Activity activity, aa aaVar, boolean z, Map map) {
            this.b = context;
            this.c = discountPopSection;
            this.d = activity;
            this.e = aaVar;
            this.f = z;
            this.g = map;
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
        public void a(JSONObject jSONObject) {
            if (!x.a(this.b)) {
                return;
            }
            if (jSONObject == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ao", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ap", "0");
            this.c.setHighLayerData(jSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
            if (jSONObject.optInt("on_wx_login") == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073AD", "0");
                ak.a(this.d, this.e, new ak.a() { // from class: com.xunmeng.pinduoduo.goods.e.a.1.1
                    @Override // com.xunmeng.pinduoduo.goods.util.ak.a
                    public void b(Activity activity) {
                        com.xunmeng.pinduoduo.goods.service.a.a().f(AnonymousClass1.this.e.q(), new a.InterfaceC0672a() { // from class: com.xunmeng.pinduoduo.goods.e.a.1.1.1
                            @Override // com.xunmeng.pinduoduo.goods.service.a.InterfaceC0672a
                            public void b(aa aaVar) {
                                a.c(AnonymousClass1.this.b, aaVar, AnonymousClass1.this.f, AnonymousClass1.this.g);
                            }
                        });
                    }
                });
            }
        }
    }

    public static boolean b(Context context, aa aaVar, Map<String, String> map) {
        return c(context, aaVar, false, map);
    }

    private static boolean e(final Context context, final aa aaVar, final DiscountPopSection discountPopSection, final boolean z, final Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073AC", "0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, discountPopSection.getHighLayerData());
            jSONObject.put("show_promotion_string", String.valueOf(z));
            jSONObject.put("goods_id", aaVar.u());
            jSONObject.put("merchant_tag", "4");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsCouponWindowHelper#doLegoWithHighLayer", e);
        }
        final Activity c = n.c(context);
        String str = (String) f.c(discountPopSection.getTemplate()).h(b.f15783a).j(null);
        if (j.l()) {
            com.xunmeng.pinduoduo.goods.j.b.b().b(discountPopSection.getUrl()).d(jSONObject.toString()).c("goods_detail_coupon_window_popup").m(str).k(true).l(new AnonymousClass1(context, discountPopSection, c, aaVar, z, map)).n(c);
        } else {
            e.b().f(10).i(0).g(str).c(discountPopSection.getUrl()).h(jSONObject.toString()).d(c).j("goods_detail_coupon_window_popup").e(0).k(new ICommonCallBack(context, discountPopSection, c, aaVar, z, map) { // from class: com.xunmeng.pinduoduo.goods.e.c

                /* renamed from: a  reason: collision with root package name */
                private final Context f15784a;
                private final DiscountPopSection b;
                private final Activity c;
                private final aa d;
                private final boolean e;
                private final Map f;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    a.d(this.f15784a, this.b, this.c, this.d, this.e, this.f, i, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15784a = context;
                    this.b = discountPopSection;
                    this.c = c;
                    this.d = aaVar;
                    this.e = z;
                    this.f = map;
                }
            }).l().a();
        }
        return true;
    }

    public static Map<String, String> a(aa aaVar) {
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        l.I(hashMap, "goods_id", a2.getGoods_id());
        l.I(hashMap, "event_type", String.valueOf(a2.getEvent_type()));
        l.I(hashMap, "page_el_sn", "252001");
        return hashMap;
    }

    public static boolean c(Context context, aa aaVar, boolean z, Map<String, String> map) {
        if (x.a(context) && aaVar != null) {
            DiscountPopSection n = com.xunmeng.pinduoduo.goods.model.n.n(aaVar);
            if (n == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ar", "0");
                return false;
            }
            return e(context, aaVar, n, z, map);
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Aq", "0");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(final Context context, DiscountPopSection discountPopSection, Activity activity, final aa aaVar, final boolean z, final Map map, int i, JSONObject jSONObject) {
        w wVar;
        if (!x.a(context)) {
            return;
        }
        if (jSONObject == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ao", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ap", "0");
        discountPopSection.setHighLayerData(jSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
        if (jSONObject.optInt("on_wx_login") == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073AD", "0");
            ak.a(activity, aaVar, new ak.a() { // from class: com.xunmeng.pinduoduo.goods.e.a.2
                @Override // com.xunmeng.pinduoduo.goods.util.ak.a
                public void b(Activity activity2) {
                    com.xunmeng.pinduoduo.goods.service.a.a().f(aa.this.q(), new a.InterfaceC0672a() { // from class: com.xunmeng.pinduoduo.goods.e.a.2.1
                        @Override // com.xunmeng.pinduoduo.goods.service.a.InterfaceC0672a
                        public void b(aa aaVar2) {
                            a.c(context, aaVar2, z, map);
                        }
                    });
                }
            });
        }
        if (j.m() && (wVar = (w) JSONFormatUtils.fromJson(jSONObject.optJSONObject("action_data"), w.class)) != null && !TextUtils.isEmpty(wVar.f15989a)) {
            new y(null, null).d(context, wVar);
        }
    }
}
