package com.xunmeng.pinduoduo.index.promotion;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.k;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_dynamic_view.e.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import com.xunmeng.pinduoduo.index.promotion.b;
import com.xunmeng.pinduoduo.index.ui.r;
import com.xunmeng.pinduoduo.index.ui.s;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements b.a {
    public b.InterfaceC0691b c;

    private JSONObject f(String str, List<Object> list) {
        com.xunmeng.pinduoduo.app_base_category.entity.a aVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41049);
            jSONObject.put("list_id", str);
            jSONObject.put("page_sn", "10002");
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    Object obj = list.get(i);
                    if ((obj instanceof PromotionGoodsEntity) && (aVar = ((PromotionGoodsEntity) obj).goods) != null) {
                        jSONArray.put(aVar.goods_id);
                        hashSet.add(aVar.goods_id);
                    }
                }
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
            }
        } catch (Exception e) {
            PLog.e("PromotionCategoryPresenterImpl", e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.a
    public void a(PDDFragment pDDFragment, r rVar, final int i, int i2, Map<String, String> map, String str, String str2) {
        final String listId;
        HashMap hashMap = new HashMap(8);
        if (i == 0) {
            listId = rVar.N();
        } else {
            listId = pDDFragment.getListId();
        }
        s.f(hashMap, "group", "home_tab_goods");
        s.f(hashMap, "page_size", "20");
        s.f(hashMap, "page_no", String.valueOf(i2));
        s.f(hashMap, "promotion_id", str);
        s.f(hashMap, "carnival_id", str2);
        s.f(hashMap, "offset", String.valueOf(rVar.b()));
        s.f(hashMap, "list_id", listId);
        s.f(hashMap, "page_sn", "10002");
        e(hashMap, rVar);
        e.f(hashMap, "home_page_promotion.html");
        s.e(hashMap, map);
        String i3 = com.xunmeng.pinduoduo.aj.b.i("/api/carnival/goods_list/home_tab", hashMap);
        HttpCall.get().method("POST").url(i3).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<PromotionCategoryApi>() { // from class: com.xunmeng.pinduoduo.index.promotion.c.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i4, PromotionCategoryApi promotionCategoryApi) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Lx", "0");
                c.this.c.b(i, promotionCategoryApi, false, listId);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public PromotionCategoryApi parseResponseString(String str3) {
                JsonElement a2 = new k().a(str3);
                String i4 = l.i(a2, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                String i5 = l.i(a2, "org");
                boolean s = l.s(a2, "has_more", true);
                PromotionCategoryApi promotionCategoryApi = (PromotionCategoryApi) JSONFormatUtils.getGson().fromJson(i4, (Class<Object>) PromotionCategoryApi.class);
                if (promotionCategoryApi == null) {
                    promotionCategoryApi = new PromotionCategoryApi();
                }
                promotionCategoryApi.parseItems();
                promotionCategoryApi.setOrg(i5);
                promotionCategoryApi.setHasMore(s);
                return promotionCategoryApi;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logE("PromotionCategoryPresenterImpl", "onFailure(), e = " + exc, "0");
                c.this.c.d(i);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i4, HttpError httpError) {
                PLog.logE("PromotionCategoryPresenterImpl", "onResponseError(), code = " + i4 + ", httpError = " + httpError, "0");
                c.this.c.e(i, httpError);
            }
        }).build().execute();
    }

    private void e(Map<String, String> map, r rVar) {
        int b = p.b(rVar.L());
        if (b == 15 || b == 16) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "cache_flag", "1");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "req_action_type", String.valueOf(b));
    }

    @Override // com.xunmeng.pinduoduo.index.promotion.b.a
    public void b(BaseFragment baseFragment, final r rVar, String str, List<Object> list) {
        if (!rVar.Q() && !list.isEmpty()) {
            rVar.R(true);
            HttpCall.get().method("POST").tag(baseFragment.getTag()).url(com.xunmeng.pinduoduo.aj.b.i("/api/arsenal/consult_goods_price", null)).params(f(str, list).toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<CouponPriceInfo>() { // from class: com.xunmeng.pinduoduo.index.promotion.c.2
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, CouponPriceInfo couponPriceInfo) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073LV", "0");
                    if (couponPriceInfo != null) {
                        if (couponPriceInfo.isNotSafe()) {
                            PLog.logI("PromotionCategoryPresenterImpl", "price info request error code :" + couponPriceInfo.getErrorCode(), "0");
                        } else if (c.this.c != null) {
                            c.this.c.i(couponPriceInfo);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logE("PromotionCategoryPresenterImpl", "loadCategoryGoodsPrice onFailure: " + exc, "0");
                    if (c.this.c != null) {
                        c.this.c.k();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("PromotionCategoryPresenterImpl", "loadCategoryGoodsPrice onResponseError: code = " + i + ", httpError = " + httpError, "0");
                    if (c.this.c != null) {
                        c.this.c.k();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    rVar.R(false);
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ly", "0");
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: d */
    public void attachView(b.InterfaceC0691b interfaceC0691b) {
        this.c = interfaceC0691b;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }
}
