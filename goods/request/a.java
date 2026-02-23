package com.xunmeng.pinduoduo.goods.request;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallOnlineStatus;
import com.xunmeng.pinduoduo.goods.entity.section.UnifyPriceResponse;
import com.xunmeng.pinduoduo.goods.j.a.w;
import com.xunmeng.pinduoduo.goods.j.a.y;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16139a;
    private static Map<String, JSONObject> s;
    public final String b = "goods_coupon_layer.html?lego_minversion=6.79.0&minversion=6.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fgoods_coupon_layer%2Fget_config%2Fgoods_detail_detainment_layer&scene_name=goods_detail_detainment_layer";
    public final String c = "goods_detail_lego_pages.html?lego_minversion=6.79.0&minversion=6.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fgoods_detail_push_layer&scene_name=goods_detail_push_layer";
    public final ProductDetailFragment d;
    public String e;

    public static JSONObject i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16139a, true, 7958);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        Map<String, JSONObject> t = t();
        return (JSONObject) l.h(t, "GoodsDetail.GoodsRequestManager_" + com.aimi.android.common.auth.b.g());
    }

    public static boolean q(m mVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, f16139a, true, 8009);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return j.j() && n.w(mVar) != null;
    }

    private static Map<String, JSONObject> t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16139a, true, 7966);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, JSONObject> map = s;
        if (map == null) {
            map = u("GoodsDetail.GoodsRequestManager");
            s = map;
        }
        if (map == null) {
            HashMap hashMap = new HashMap(8);
            s = hashMap;
            return hashMap;
        }
        return map;
    }

    private static Map<String, JSONObject> u(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f16139a, true, 7968);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.goods.helper.c.e().getString(str, null), new TypeToken<HashMap<String, JSONObject>>() { // from class: com.xunmeng.pinduoduo.goods.request.GoodsRequestManager$2
        });
    }

    private void v(String str, c.a aVar, List<com.xunmeng.pinduoduo.goods.entity.section.b.a> list) {
        if (com.android.efix.d.c(new Object[]{str, aVar, list}, this, f16139a, false, 7996).f1422a) {
            return;
        }
        String str2 = aVar.f15800a;
        String ak = this.d.ak();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.goods.entity.section.b.a aVar2 = (com.xunmeng.pinduoduo.goods.entity.section.b.a) V.next();
            String str3 = aVar2.f15835a;
            String sectionId = aVar2.getSectionId();
            if (TextUtils.equals(str3, str) && TextUtils.equals(str2, sectionId)) {
                aVar.c = aVar2.getData();
                aVar.b = aVar2.getTemplate();
                com.xunmeng.pinduoduo.goods.dynamic.b.b.c(aVar.b, ak);
                aVar.f(aVar2.getTrackList());
                return;
            }
        }
    }

    private GoodsDynamicSection w(List<GoodsDynamicSection> list, GoodsDynamicSection goodsDynamicSection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, goodsDynamicSection}, this, f16139a, false, 8005);
        if (c.f1422a) {
            return (GoodsDynamicSection) c.b;
        }
        if (list != null && goodsDynamicSection != null) {
            String sectionId = goodsDynamicSection.getSectionId();
            if (TextUtils.isEmpty(sectionId)) {
                return goodsDynamicSection;
            }
            Iterator V = l.V(list);
            while (V.hasNext()) {
                GoodsDynamicSection goodsDynamicSection2 = (GoodsDynamicSection) V.next();
                if (TextUtils.equals(goodsDynamicSection2.getSectionId(), sectionId)) {
                    return goodsDynamicSection2;
                }
            }
            return goodsDynamicSection;
        }
        return null;
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f16139a, false, 7945).f1422a) {
            return;
        }
        final m z = this.d.z();
        com.xunmeng.pinduoduo.goods.entity.g w = n.w(z);
        if (w == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Es", "0");
        } else if (TextUtils.isEmpty(w.f15807a)) {
            Logger.logE("GoodsDetail.GoodsRequestManager", "requestSecondary, secApi.url=null, params=" + w.c, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(65100, "msg_error_goods_detail_api_url_null", "GoodsDetail.GoodsRequestManager_requestSecondary: " + w.c);
        } else {
            final String valueOf = String.valueOf(System.currentTimeMillis());
            this.e = valueOf;
            long j = 0;
            if (this.d.P()) {
                j = com.xunmeng.basiccomponent.titan.util.a.b(com.xunmeng.pinduoduo.apollo.a.l().y("goods.secondary_request_timeout", "3000"), 3000L);
            }
            h.a(this.d, w, new CMTCallback<com.xunmeng.pinduoduo.goods.entity.section.a>() { // from class: com.xunmeng.pinduoduo.goods.request.a.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16140a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public com.xunmeng.pinduoduo.goods.entity.section.a parseResponseString(String str) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f16140a, false, 7944);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.goods.entity.section.a) c.b;
                    }
                    com.xunmeng.pinduoduo.goods.entity.section.a aVar = null;
                    try {
                        aVar = (com.xunmeng.pinduoduo.goods.entity.section.a) super.parseResponseString(str);
                    } catch (Throwable th) {
                        Logger.logE("GoodsDetail.GoodsRequestManager", "requestSecondary, th=" + th + ", originResp=" + str, "0");
                        if (j.aa()) {
                            HashMap hashMap = new HashMap(2);
                            l.I(hashMap, "response_string", str);
                            l.I(hashMap, "throw_msg", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(th).h(f.f16146a).j(com.pushsdk.a.d));
                            com.xunmeng.pinduoduo.goods.m.a.c.c(51701, "secondary_response_parse_error", hashMap);
                        }
                    }
                    if (aVar != null) {
                        com.xunmeng.pinduoduo.goods.dynamic.b.b.i(aVar.b());
                    }
                    return aVar;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.goods.entity.section.a aVar) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f16140a, false, 7950).f1422a && aVar != null && TextUtils.equals(valueOf, a.this.e)) {
                        a.this.n(aVar);
                        if (z != null && aVar.f15830a != null) {
                            z.Q.f("require_extra_transmission", aVar.f15830a);
                            a.this.g(aVar.f15830a);
                        }
                        if (j.aU() && ((aVar.b() == null || l.u(aVar.b()) == 0) && (aVar.c() == null || l.u(aVar.c()) == 0))) {
                            return;
                        }
                        a.this.p(aVar);
                        if (j.au()) {
                            a.this.o(aVar);
                        }
                        com.xunmeng.pinduoduo.goods.b.h Z = a.this.d.Z();
                        if (Z != null && !a.this.d.P()) {
                            Z.s();
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    com.xunmeng.pinduoduo.goods.b.h Z;
                    if (!com.android.efix.d.c(new Object[0], this, f16140a, false, 7965).f1422a && (Z = a.this.d.Z()) != null && a.this.d.P()) {
                        Z.s();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f16140a, false, 7962).f1422a) {
                        return;
                    }
                    super.onErrorWithOriginResponse(i, httpError, str);
                    Logger.logE("GoodsDetail.GoodsRequestManager", "requestSecondary, httpError=" + httpError + ", originResp=" + str, "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f16140a, false, 7960).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    Logger.logE("GoodsDetail.GoodsRequestManager", "requestSecondary, e=" + exc, "0");
                }
            }, j);
        }
    }

    public void g(JsonElement jsonElement) {
        b.a aVar;
        if (!com.android.efix.d.c(new Object[]{jsonElement}, this, f16139a, false, 7949).f1422a && j.ck() && jsonElement != null && jsonElement.isJsonObject() && (aVar = (b.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.sku_service.entity.f) JSONFormatUtils.fromJson(jsonElement.getAsJsonObject(), com.xunmeng.pinduoduo.sku_service.entity.f.class)).h(b.f16143a).h(c.f16144a).h(d.f16145a).j(null)) != null && !TextUtils.isEmpty(aVar.b) && !TextUtils.isEmpty(aVar.f21744a)) {
            com.xunmeng.pinduoduo.goods.helper.e.a(aVar.b, aVar.f21744a);
        }
    }

    public void j(m mVar) {
        SkuSection skuSection;
        if (com.android.efix.d.c(new Object[]{mVar}, this, f16139a, false, 7970).f1422a || !j.cH()) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073EN", "0");
        if (mVar != null && mVar.t() != null && (skuSection = mVar.t().getSkuSection()) != null && skuSection.getSkuCloseTip() != null) {
            JsonElement skuCloseTip = skuSection.getSkuCloseTip();
            String str = null;
            try {
                str = skuCloseTip.getAsJsonObject().get("benefit_lego_push_url").getAsString();
            } catch (Exception e) {
                Logger.logE("GoodsDetail.GoodsRequestManager", "tryToShowBenefitLegoPush get url error" + e, "0");
            }
            if (TextUtils.isEmpty(str)) {
                str = "goods_detail_lego_pages.html?lego_minversion=6.79.0&minversion=6.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fgoods_detail_push_layer&scene_name=goods_detail_push_layer";
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073EO", "0");
            h();
            mVar.E = true;
            com.xunmeng.pinduoduo.goods.j.b.b().b(str).f(skuCloseTip).c("goods_detail_push_layer").k(true).l(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.goods.request.e
                private final a b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    this.b.r(jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).n(this.d.getActivity());
        }
    }

    public void k(String str, JsonElement jsonElement) {
        if (com.android.efix.d.c(new Object[]{str, jsonElement}, this, f16139a, false, 7971).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073EP", "0");
        if (jsonElement == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "goods_coupon_layer.html?lego_minversion=6.79.0&minversion=6.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fgoods_coupon_layer%2Fget_config%2Fgoods_detail_detainment_layer&scene_name=goods_detail_detainment_layer";
        }
        com.xunmeng.pinduoduo.goods.j.b.b().b(str).d(jsonElement.toString()).c("goods_detail_detainment_layer").n(this.d.getActivity());
    }

    public void l(final m mVar, SkuEntity skuEntity, long j, long j2) {
        int i;
        String str;
        UnifyPriceResponse unifyPriceResponse;
        if (com.android.efix.d.c(new Object[]{mVar, skuEntity, new Long(j), new Long(j2)}, this, f16139a, false, 7974).f1422a || mVar == null) {
            return;
        }
        if (skuEntity != null) {
            i = (int) skuEntity.group_price;
        } else {
            i = 0;
        }
        String str2 = null;
        if (i == 0) {
            if (mVar.t() != null && (unifyPriceResponse = mVar.t().getUnifyPriceResponse(false)) != null) {
                str = unifyPriceResponse.getPrice();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                i = (int) (com.xunmeng.pinduoduo.basekit.commonutil.b.c(str) * 100.0f);
            }
        }
        if (mVar.d() != null) {
            str2 = mVar.d().getCat_id_1();
        }
        if (TextUtils.isEmpty(mVar.u()) || TextUtils.isEmpty(str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073EZ\u0005\u0007%s\u0005\u0007%s", "0", mVar.u(), str2);
            return;
        }
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(mVar.u());
        long b2 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("goods_id", b);
            jSONObject.put("catid1", b2);
            jSONObject.put("price", i);
            jSONObject.put("selected_sku_num", j);
            jSONObject.put("merchant_promotion_price", j2);
        } catch (Exception e) {
            Logger.logE("GoodsDetail.GoodsRequestManager", "put params error " + e, "0");
        }
        int c = com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_goods_detail_manor_coupon_popup_timeout", "3000"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Fj", "0");
        HttpCall.get().method("post").requestTimeout(c).tag(this.d.requestTag()).url(com.xunmeng.pinduoduo.goods.d.a.l()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.goods.d.a.d()).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.goods.request.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16141a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, JsonElement jsonElement) {
                String str3;
                Integer num = new Integer(i2);
                boolean z = false;
                if (com.android.efix.d.c(new Object[]{num, jsonElement}, this, f16141a, false, 7946).f1422a) {
                    return;
                }
                Logger.logI("GoodsDetail.GoodsRequestManager", "requestManorCouponPopup onResponseSuccess jsonElement = " + jsonElement, "0");
                if (jsonElement == null) {
                    return;
                }
                JsonObject jsonObject = null;
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    z = asJsonObject.get("status").getAsBoolean();
                    str3 = asJsonObject.get(BaseFragment.EXTRA_KEY_PUSH_URL).getAsString();
                    try {
                        jsonObject = asJsonObject.get("coupon_vo").getAsJsonObject();
                    } catch (Exception e2) {
                        e = e2;
                        Logger.logE("GoodsDetail.GoodsRequestManager", "requestManorCouponPopup getJsonData error" + e, "0");
                        if (!com.xunmeng.pinduoduo.goods.util.n.b(a.this.d)) {
                            return;
                        }
                        return;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str3 = null;
                }
                if (!com.xunmeng.pinduoduo.goods.util.n.b(a.this.d) && a.this.d.hasBecomeVisible() && !mVar.H) {
                    if (z && jsonObject != null) {
                        a.this.k(str3, jsonElement);
                    } else if (!mVar.E) {
                        a.this.j(mVar);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f16141a, false, 7952).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Eq", "0");
                if (j.cG() && com.xunmeng.pinduoduo.goods.util.n.b(a.this.d) && a.this.d.hasBecomeVisible() && !mVar.H && !mVar.E) {
                    a.this.j(mVar);
                }
                super.onResponseError(i2, httpError);
            }
        }).build().execute();
    }

    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f16139a, false, 7984).f1422a) {
            return;
        }
        m z = this.d.z();
        com.xunmeng.pinduoduo.goods.entity.g w = n.w(z);
        if (w == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ft", "0");
        } else if (TextUtils.isEmpty(w.f15807a)) {
            Logger.logE("GoodsDetail.GoodsRequestManager", "requestSecondary, secApi.url=null, params=" + w.c, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(65100, "msg_error_goods_detail_api_url_null", "GoodsDetail.GoodsRequestManager_requestActiveTime: " + w.c);
        } else {
            HttpCall.get().header(com.xunmeng.pinduoduo.aj.c.b()).url(h.d(w.f15807a)).method(h.e(w.b)).params(g.a(z)).tag(this.d.requestTag()).callback(new CMTCallback<GoodsMallOnlineStatus>() { // from class: com.xunmeng.pinduoduo.goods.request.a.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16142a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, GoodsMallOnlineStatus goodsMallOnlineStatus) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), goodsMallOnlineStatus}, this, f16142a, false, 7948).f1422a && goodsMallOnlineStatus != null) {
                        a.this.n(goodsMallOnlineStatus);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str}, this, f16142a, false, 7957).f1422a) {
                        return;
                    }
                    super.onErrorWithOriginResponse(i, httpError, str);
                    Logger.logE("GoodsDetail.GoodsRequestManager", "requestActiveTime, httpError=" + httpError + ", originResp=" + str, "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f16142a, false, 7953).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    Logger.logE("GoodsDetail.GoodsRequestManager", "requestActiveTime, e=" + exc, "0");
                }
            }).build().execute();
        }
    }

    public void n(GoodsMallOnlineStatus goodsMallOnlineStatus) {
        m z;
        GoodsMallEntity goodsMallEntity;
        if (com.android.efix.d.c(new Object[]{goodsMallOnlineStatus}, this, f16139a, false, 7987).f1422a || (z = this.d.z()) == null || (goodsMallEntity = z.c) == null) {
            return;
        }
        goodsMallEntity.setMallOnlineStatus(goodsMallOnlineStatus);
        z.am(goodsMallOnlineStatus);
        GoodsViewModel ac = this.d.ac();
        if (ac != null) {
            ac.getMallOnlineStatusObservable().c(goodsMallOnlineStatus);
        }
    }

    public void o(com.xunmeng.pinduoduo.goods.entity.section.a aVar) {
        List<GoodsEntity.GalleryEntity> d;
        c.a aVar2;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f16139a, false, 7990).f1422a) {
            return;
        }
        List<com.xunmeng.pinduoduo.goods.entity.section.b.a> c = aVar.c();
        m z = this.d.z();
        if (c != null && !c.isEmpty() && z != null && (d = z.L.d()) != null && !d.isEmpty()) {
            Iterator V = l.V(d);
            while (V.hasNext()) {
                GoodsEntity.GalleryEntity galleryEntity = (GoodsEntity.GalleryEntity) V.next();
                if ((galleryEntity instanceof com.xunmeng.pinduoduo.goods.entity.c) && (aVar2 = ((com.xunmeng.pinduoduo.goods.entity.c) galleryEntity).b) != null) {
                    v(galleryEntity.getId(), aVar2, c);
                }
            }
        }
    }

    public void p(com.xunmeng.pinduoduo.goods.entity.section.a aVar) {
        List<GoodsDynamicSection> b;
        List<GoodsDynamicSection> t;
        if (!com.android.efix.d.c(new Object[]{aVar}, this, f16139a, false, 8000).f1422a && (b = aVar.b()) != null && !b.isEmpty() && (t = n.t(this.d.z())) != null && !t.isEmpty()) {
            ListIterator<GoodsDynamicSection> listIterator = t.listIterator();
            while (listIterator.hasNext()) {
                listIterator.set(w(b, listIterator.next()));
            }
        }
    }

    public static void h() {
        if (com.android.efix.d.c(new Object[0], null, f16139a, true, 7954).f1422a) {
            return;
        }
        long c = p.c(TimeStamp.getRealLocalTime());
        JSONObject i = i();
        if (i == null) {
            i = new JSONObject();
        }
        try {
            i.put("type", "benefit_retain_push");
            i.put("show_timestamp", c);
            Map<String, JSONObject> t = t();
            l.I(t, "GoodsDetail.GoodsRequestManager_" + com.aimi.android.common.auth.b.g(), i);
        } catch (JSONException e) {
            Logger.logI("GoodsDetail.GoodsRequestManager", "putStampMap, e=" + e, "0");
        }
        com.xunmeng.pinduoduo.goods.helper.c.e().edit().putString("GoodsDetail.GoodsRequestManager", JSONFormatUtils.toJson(t())).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.goods.util.n.a(this.d.getContext()) && this.d.hasBecomeVisible() && jSONObject != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073FO", "0", jSONObject.toString());
            w wVar = (w) JSONFormatUtils.fromJson(jSONObject, w.class);
            if (wVar != null && !TextUtils.isEmpty(wVar.f15989a)) {
                new y(null, null).d(this.d.getContext(), wVar);
            }
        }
    }

    public a(ProductDetailFragment productDetailFragment) {
        this.d = productDetailFragment;
    }
}
