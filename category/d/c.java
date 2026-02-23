package com.xunmeng.pinduoduo.category.d;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.category.d;
import com.xunmeng.pinduoduo.category.d.b;
import com.xunmeng.pinduoduo.category.entity.CategoryGoods;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements b.a {
    public b.InterfaceC0510b b;

    private JSONObject d(String str, List<Object> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41021);
            jSONObject.put("list_id", str);
            jSONObject.put("page_sn", "10028");
            jSONObject.put("price_str_support_type", new JSONArray().put(1));
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    Object obj = list.get(i);
                    if (obj instanceof CategoryGoods) {
                        CategoryGoods categoryGoods = (CategoryGoods) obj;
                        jSONArray.put(categoryGoods.goods_id);
                        hashSet.add(categoryGoods.goods_id);
                    }
                }
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
            }
        } catch (Exception e) {
            PLog.e("PddHome.OperationProductsPresenterImpl", e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.category.d.b.a
    public void a(BaseFragment baseFragment, final d dVar, String str, List<Object> list) {
        if (!dVar.l() && !list.isEmpty()) {
            dVar.h = true;
            HttpCall.get().method("POST").tag(baseFragment.getTag()).url(com.xunmeng.pinduoduo.aj.b.i("/api/arsenal/consult_goods_price", null)).params(d(str, list).toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<CouponPriceInfo>() { // from class: com.xunmeng.pinduoduo.category.d.c.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, CouponPriceInfo couponPriceInfo) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Q0", "0");
                    if (couponPriceInfo != null) {
                        if (couponPriceInfo.isNotSafe()) {
                            PLog.logI("PddHome.OperationProductsPresenterImpl", "price info request error code :" + couponPriceInfo.getErrorCode(), "0");
                        } else if (c.this.b != null) {
                            c.this.b.l(couponPriceInfo);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logE("PddHome.OperationProductsPresenterImpl", "loadCategoryGoodsCouponPriceInfo onFailure: " + exc, "0");
                    if (c.this.b != null) {
                        c.this.b.m();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("PddHome.OperationProductsPresenterImpl", "loadCategoryGoodsCouponPriceInfo onResponseError: code = " + i + ", httpError = " + httpError, "0");
                    if (c.this.b != null) {
                        c.this.b.m();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    dVar.h = false;
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Qf", "0");
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: c */
    public void attachView(b.InterfaceC0510b interfaceC0510b) {
        this.b = interfaceC0510b;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }
}
