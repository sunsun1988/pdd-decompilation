package com.xunmeng.pinduoduo.mall.combiner_order;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private TagFactory f17499a;
    private final FavoriteService b = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);

    public void m(boolean z, ICommonCallBack iCommonCallBack, String str, String str2, String str3) {
        n(z, iCommonCallBack, str, str2, str3, true);
    }

    public static boolean i(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (pVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R("discount_region", pVar.a())) {
            return true;
        }
        return false;
    }

    public static void l(JSONArray jSONArray, JSONArray jSONArray2, String str, final CMTCallback<com.xunmeng.pinduoduo.mall.entity.f> cMTCallback) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        HashMap hashMap = new HashMap(16);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "merchant_tag", 53);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msn", str);
        if (jSONArray2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "coupon_take_info_list", jSONArray2);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "batch_sn_list", jSONArray);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "like_from", "101001");
        HttpCall.get().method("POST").header(com.xunmeng.pinduoduo.t.a.c()).params(new JSONObject(hashMap).toString()).requestTimeout(300L).url(ah.x()).callback(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.f>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.v.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.f fVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Uc", "0");
                CMTCallback.this.onResponseSuccess(i, fVar);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Um", "0");
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }

    public static void p(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, String str2, String str3, String str4, boolean z, final d dVar, Object obj) {
        String A;
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ui", "0");
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "promotion_sn", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "promotion_type", str4);
        }
        HashMap hashMap2 = new HashMap();
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ignore_auto_select", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, new JSONObject(hashMap2));
        }
        if (pVar.d()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_id", "other_mall_fav_goods");
            A = ah.B();
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_id", j(pVar));
            A = ah.A();
        }
        HttpCall.get().tag(obj).method("POST").header(com.xunmeng.pinduoduo.t.a.c()).params(new JSONObject(hashMap).toString()).url(A).callback(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.combinedOrder.e>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.v.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.combinedOrder.e eVar) {
                if (eVar != null) {
                    d.this.e(eVar);
                } else {
                    d.this.f("selectedGoodsResonse is null");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str5;
                super.onFailure(exc);
                d dVar2 = d.this;
                if (exc != null) {
                    str5 = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                } else {
                    str5 = "onFailure";
                }
                dVar2.f(str5);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str5;
                super.onResponseError(i, httpError);
                d dVar2 = d.this;
                if (httpError != null) {
                    str5 = httpError.getError_msg();
                } else {
                    str5 = "onResponseError";
                }
                dVar2.f(str5);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(ICommonCallBack iCommonCallBack, String str, boolean z, int i, Object obj) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(i, obj);
        }
        if (i == 0) {
            com.xunmeng.pinduoduo.mall.c.k.a("mall_sku_changed", str, false);
            if (z) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_fav_goods_succcess));
            }
        } else if (z) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_fav_goods_fail));
        }
    }

    public void n(boolean z, final ICommonCallBack iCommonCallBack, final String str, String str2, String str3, final boolean z2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.mall.c.d.b(hashMap, "mall_like_params", null, false);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", str3);
        if (!z) {
            this.b.cancel(this.f17499a, 0, str, new ICommonCallBack(iCommonCallBack, str, z2) { // from class: com.xunmeng.pinduoduo.mall.combiner_order.w

                /* renamed from: a  reason: collision with root package name */
                private final ICommonCallBack f17503a;
                private final String b;
                private final boolean c;

                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    v.q(this.f17503a, this.b, this.c, i, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17503a = iCommonCallBack;
                    this.b = str;
                    this.c = z2;
                }
            }, hashMap);
        }
    }

    public void o(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, String str2, long j, boolean z, ICommonCallBack iCommonCallBack) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_id", j(pVar));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sub_biz_type", com.xunmeng.pinduoduo.mall.e.a.c);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "amount", String.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_selected", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "like_from", String.valueOf(39));
        this.b.favAndCheck(hashMap, str, iCommonCallBack, null);
    }

    public static String j(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (i(pVar)) {
            return com.xunmeng.pinduoduo.mall.e.a.b;
        }
        return com.xunmeng.pinduoduo.mall.e.a.f17540a;
    }

    public static void k(com.xunmeng.pinduoduo.mall.entity.p pVar, long j, String str, String str2, String str3, String str4, final t tVar, String str5) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", str);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_id", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "msn", str5);
            if (j != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "opt_after_sku_id", str4);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "opt_after_amount", Long.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "opt_before_sku_id", str3);
            if (pVar != null && pVar.d()) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "scene_id", "other_mall_fav_goods");
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "scene_id", j(pVar));
            }
            HttpCall.get().method("POST").url(ah.v()).params(new JSONObject(hashMap).toString()).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<x>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.v.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, x xVar) {
                    t.this.a(xVar);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    t.this.b();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ud", "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    String str6;
                    super.onFailure(exc);
                    t.this.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append("operateSku.onFailure:");
                    if (exc != null) {
                        str6 = exc.toString();
                    } else {
                        str6 = com.pushsdk.a.d;
                    }
                    sb.append(str6);
                    Logger.logI("NormalMallMergePayPresenter", sb.toString(), "0");
                }
            }).build().execute();
        }
    }

    public void h(TagFactory tagFactory) {
        this.f17499a = tagFactory;
    }
}
