package com.xunmeng.pinduoduo.app_default_home.dualcolumn;

import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.o;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest;
import com.xunmeng.pinduoduo.app_default_home.util.DefaultHomeDataUtil;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k implements MvpBasePresenter<r>, IHomePageRequest.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7173a;
    public r b;
    private Integer x;
    private com.xunmeng.pinduoduo.app_default_home.util.e y;

    private void A(String str, int i, HttpError httpError) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), httpError}, this, f7173a, false, 3522).f1422a) {
            return;
        }
        PLog.logE("PddHome.DefaultHomePresenter", "load homePageData error code=" + i, "0");
        com.xunmeng.pinduoduo.app_default_home.util.d.c(Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, "PddHome.DefaultHomePresenteronHomePageDataError()", "finalUrl = " + str + ", httpError = " + httpError);
    }

    private void B(Map<String, String> map, int i, String str, String str2, Integer num) {
        if (com.android.efix.d.c(new Object[]{map, new Integer(i), str, str2, num}, this, f7173a, false, 3530).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "offset", i + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "count", str);
        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "list_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "platform", "2");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_sn", "10002");
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(map, "index_list.html");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, com.xunmeng.pinduoduo.app_dynamic_view.e.e.e(), "3.0");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "launch_type", String.valueOf(com.xunmeng.pinduoduo.popup.j.d().a()));
        if (num != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "req_action_type", String.valueOf(num));
        }
        if (i == 0) {
            this.x = num;
        }
        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "req_list_action_type", String.valueOf(this.x));
    }

    private void C(Map<String, String> map, String str) {
        r rVar;
        Map<String, String> V;
        if (com.android.efix.d.c(new Object[]{map, str}, this, f7173a, false, 3537).f1422a || !com.xunmeng.pinduoduo.app_default_home.util.c.q()) {
            return;
        }
        if ((com.xunmeng.pinduoduo.app_default_home.util.i.i(str) || com.xunmeng.pinduoduo.app_default_home.util.i.j(str)) && (rVar = this.b) != null && (V = rVar.V()) != null) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(V, "refer_page_sn");
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "refer_page_sn", str2);
            }
        }
    }

    private JSONObject D(String str, List<HomeBodyEntity> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, f7173a, false, 3590);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41020);
            jSONObject.put("list_id", str);
            jSONObject.put("page_sn", "10002");
            jSONObject.put("price_str_support_type", new JSONArray().put(1));
            if (list != null) {
                boolean isFlowControl = AbTest.instance().isFlowControl("ab_home_floor_price_update_6550", false);
                JSONArray jSONArray = new JSONArray();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    HomeBodyEntity homeBodyEntity = list.get(i);
                    if (homeBodyEntity != null) {
                        if (homeBodyEntity.goods != null) {
                            HomeGoods homeGoods = homeBodyEntity.goods;
                            hashSet.add(homeGoods.goods_id);
                            if (isFlowControl && !TextUtils.isEmpty(homeGoods.floorPriceGuide)) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("goods_id", homeGoods.goods_id);
                                jSONObject2.put("floor_price_guide", homeGoods.floorPriceGuide);
                                jSONArray.put(jSONObject2);
                            }
                        } else if (homeBodyEntity.dynamicViewEntity != null) {
                            DynamicViewEntity dynamicViewEntity = homeBodyEntity.dynamicViewEntity;
                            E(dynamicViewEntity);
                            List<String> goodsIdList = dynamicViewEntity.getGoodsIdList();
                            if (goodsIdList != null) {
                                hashSet.addAll(goodsIdList);
                            }
                        }
                    }
                }
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
                if (jSONArray.length() > 0) {
                    jSONObject.put("goods_extension_list", jSONArray);
                }
            }
        } catch (Exception e) {
            PLog.e("PddHome.DefaultHomePresenter", e);
        }
        return jSONObject;
    }

    private void E(DynamicViewEntity dynamicViewEntity) {
        if (!com.android.efix.d.c(new Object[]{dynamicViewEntity}, this, f7173a, false, 3596).f1422a && dynamicViewEntity != null && com.xunmeng.pinduoduo.app_default_home.util.b.o()) {
            if (dynamicViewEntity.getGoodsIdList() == null || dynamicViewEntity.getPriceExpr() == null) {
                com.xunmeng.pinduoduo.app_default_home.util.m.a(dynamicViewEntity);
            }
        }
    }

    private void F(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, f7173a, false, 3617).f1422a) {
            return;
        }
        String d = com.xunmeng.pinduoduo.app_default_home.util.f.d();
        if (!TextUtils.isEmpty(d)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "bought_catId_params", d);
        }
    }

    public static HomeBodyData h(String str) throws Throwable {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f7173a, true, 3550);
        if (c.f1422a) {
            return (HomeBodyData) c.b;
        }
        JsonElement a2 = new com.google.gson.k().a(str);
        String i = com.xunmeng.pinduoduo.basekit.util.l.i(a2, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        String i2 = com.xunmeng.pinduoduo.basekit.util.l.i(a2, "org");
        boolean s = com.xunmeng.pinduoduo.basekit.util.l.s(a2, "has_more", true);
        HomeBodyData homeBodyData = (HomeBodyData) JSONFormatUtils.getGson().fromJson(i, (Class<Object>) HomeBodyData.class);
        if (homeBodyData == null) {
            PLog.logW("PddHome.DefaultHomePresenter", "parseHomeBodyData homeBodyData is null, org = " + i2, "0");
            homeBodyData = new HomeBodyData();
        }
        homeBodyData.parse(false);
        homeBodyData.setOrg(i2);
        homeBodyData.setHasMore(s);
        return homeBodyData;
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7173a, true, 3580);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.home.base.util.k.a().getBoolean("first_time_prefix_home_first_load", true);
    }

    public static void n(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f7173a, true, 3583).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.home.base.util.k.a().putBoolean("first_time_prefix_home_first_load", z).apply();
    }

    private void z(String str, Exception exc) {
        if (com.android.efix.d.c(new Object[]{str, exc}, this, f7173a, false, 3520).f1422a) {
            return;
        }
        PLog.e("PddHome.DefaultHomePresenter", exc);
        com.xunmeng.pinduoduo.app_default_home.util.d.c(115, "PddHome.DefaultHomePresenteronHomePageDataException()", "finalUrl = " + str + ", e = " + exc);
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: c */
    public void attachView(r rVar) {
        if (com.android.efix.d.c(new Object[]{rVar}, this, f7173a, false, 3510).f1422a) {
            return;
        }
        this.b = rVar;
        com.xunmeng.pinduoduo.app_default_home.request.h.a().addHomePageCallBack(this);
    }

    public void d(BaseFragment baseFragment, final String str) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str}, this, f7173a, false, 3524).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomePageRequestImpl#loadHomePageDataFromCache", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.l

            /* renamed from: a  reason: collision with root package name */
            private final k f7178a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7178a.v(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7178a = this;
                this.b = str;
            }
        });
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7173a, false, 3512).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.request.h.a().removeRequestCallBack(this);
    }

    public JSONObject e(int i, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f7173a, false, 3526);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        HashMap hashMap = new HashMap(10);
        B(hashMap, i, String.valueOf(this.y.a()), str, null);
        try {
            return new JSONObject(hashMap);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public void g(BaseFragment baseFragment, final String str, final String str2, final boolean z) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7173a, false, 3547).f1422a) {
            return;
        }
        NetworkDowngradeManager.e().q(str, "GET", new HashMap(), new CMTCallback<HomeBodyData>() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, HomeBodyData homeBodyData) {
                k.this.l(homeBodyData, 0, str2, z);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                k.this.j(exc, str, 0);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public HomeBodyData parseResponseString(String str3) throws Throwable {
                return k.h(str3);
            }
        });
    }

    public void i(HomeBodyData homeBodyData, BaseFragment baseFragment, String str, com.xunmeng.pinduoduo.app_default_home.entity.g gVar) {
        if (!com.android.efix.d.c(new Object[]{homeBodyData, baseFragment, str, gVar}, this, f7173a, false, 3555).f1422a && (baseFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) && gVar != null) {
            com.xunmeng.pinduoduo.app_default_home.i iVar = (com.xunmeng.pinduoduo.app_default_home.i) baseFragment;
            int N = iVar.N();
            if (N < 0) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000721E", "0");
                return;
            }
            int i = gVar.b + N;
            if (gVar.d >= 0) {
                i = gVar.d;
            }
            PLog.logI("PddHome.DefaultHomePresenter", "dealWithDeleteAndInsertStrategy() maxImpOrVisiblePosition = " + N + ", buffer = " + gVar.b + ", deleteOffset = " + i, "0");
            iVar.K(homeBodyData, i, str, gVar);
        }
    }

    public void j(Exception exc, String str, int i) {
        if (com.android.efix.d.c(new Object[]{exc, str, new Integer(i)}, this, f7173a, false, 3557).f1422a) {
            return;
        }
        PLog.e("PddHome.DefaultHomePresenter", exc);
        r rVar = this.b;
        if (rVar != null) {
            rVar.x(exc, i);
        }
        Map<String, String> b = com.aimi.android.common.stat.b.b(str, exc);
        com.xunmeng.pinduoduo.app_default_home.util.d.c(113, "onHomeBodyDataFailure(), finalUrl = " + str, com.pushsdk.a.d + b);
    }

    public void k(int i, HttpError httpError, String str, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str, new Integer(i2)}, this, f7173a, false, 3560).f1422a) {
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000721G", "0");
        r rVar = this.b;
        if (rVar != null) {
            rVar.w(i, httpError, i2);
        }
        Map<String, String> a2 = com.aimi.android.common.stat.b.a(str, i, httpError);
        com.xunmeng.pinduoduo.app_default_home.util.d.c(112, "onHomeBodyResponseError(), finalUrl = " + str, com.pushsdk.a.d + a2);
    }

    public void l(final HomeBodyData homeBodyData, int i, String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{homeBodyData, new Integer(i), str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7173a, false, 3563).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000721H", "0");
        com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_body_first_request_set_data");
        if (homeBodyData == null) {
            r rVar = this.b;
            if (rVar != null) {
                rVar.v(null, i, str, false, null, false);
            }
            com.xunmeng.pinduoduo.app_default_home.util.d.c(110, "PddHome.DefaultHomePresenter", "get goodsList response null");
            return;
        }
        List<HomeBodyEntity> bodyEntityList = homeBodyData.getBodyEntityList();
        r rVar2 = this.b;
        if (rVar2 != null) {
            rVar2.v(homeBodyData, i, str, false, homeBodyData.getOrg(), homeBodyData.isHasMore());
        }
        if (i == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(bodyEntityList) > 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "DefaultHomePresenter#saveHomeBodyDataFromCacheRunnable", new Runnable(homeBodyData) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.m

                /* renamed from: a  reason: collision with root package name */
                private final HomeBodyData f7179a;

                @Override // java.lang.Runnable
                public void run() {
                    k.u(this.f7179a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7179a = homeBodyData;
                }
            });
            DefaultHomeDataUtil.updateHomeBodyData(homeBodyData.copy());
        }
        if (z) {
            n(false);
        }
    }

    public void o(BaseFragment baseFragment, final com.xunmeng.pinduoduo.app_default_home.g gVar, String str, List<HomeBodyEntity> list) {
        if (com.android.efix.d.c(new Object[]{baseFragment, gVar, str, list}, this, f7173a, false, 3586).f1422a) {
            return;
        }
        if (!gVar.L() && !list.isEmpty()) {
            gVar.M(true);
            HttpCall.get().method("POST").tag(baseFragment.requestTag()).url(com.xunmeng.pinduoduo.aj.b.i("/api/arsenal/consult_goods_price", null)).params(D(str, list).toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<CouponPriceInfo>() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, CouponPriceInfo couponPriceInfo) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000721w", "0");
                    if (couponPriceInfo != null) {
                        if (couponPriceInfo.isNotSafe()) {
                            PLog.logI("PddHome.DefaultHomePresenter", "price info request error code :" + couponPriceInfo.getErrorCode(), "0");
                        } else if (k.this.b != null) {
                            k.this.b.O(couponPriceInfo);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    PLog.logE("PddHome.DefaultHomePresenter", "loadCategoryGoodsPrice onFailure: " + exc, "0");
                    if (k.this.b != null) {
                        k.this.b.P();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    PLog.logE("PddHome.DefaultHomePresenter", "loadCategoryGoodsPrice onResponseError: code = " + i + ", httpError = " + httpError, "0");
                    if (k.this.b != null) {
                        k.this.b.P();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    gVar.M(false);
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722d", "0");
    }

    public void p(final BaseFragment baseFragment, final com.xunmeng.pinduoduo.app_default_home.a.b.d dVar, int i, final int i2, final int i3, final String str, final com.xunmeng.pinduoduo.app_default_home.g gVar, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{baseFragment, dVar, new Integer(i), new Integer(i2), new Integer(i3), str, gVar, map}, this, f7173a, false, BotDateUtil.HOUR).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722h", "0");
            return;
        }
        gVar.m(true);
        if (dVar != null) {
            dVar.f(i, null);
        }
        final String str2 = StringUtil.get32UUID();
        gVar.Q(str2);
        gVar.o(System.currentTimeMillis());
        HashMap hashMap = new HashMap();
        B(hashMap, i3, String.valueOf(this.y.a()), str, gVar.E());
        com.xunmeng.pinduoduo.app_default_home.util.i.l(hashMap, map);
        HttpCall.get().method("get").tag(baseFragment.requestTag()).url(com.xunmeng.pinduoduo.aj.b.i(com.xunmeng.pinduoduo.app_default_home.util.g.a(), hashMap)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<HomeBodyData>() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7177a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: j */
            public void onResponseSuccess(int i4, HomeBodyData homeBodyData) {
                if (com.android.efix.d.c(new Object[]{new Integer(i4), homeBodyData}, this, f7177a, false, 3502).f1422a) {
                    return;
                }
                if (!TextUtils.equals(str2, gVar.P())) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000721s", "0");
                    return;
                }
                com.xunmeng.pinduoduo.app_default_home.a.b.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.e();
                }
                if (k.this.b != null) {
                    k.this.b.Z(true, homeBodyData, -1);
                }
                if (homeBodyData != null) {
                    PLog.logI("PddHome.DefaultHomePresenter", "loadMoreWithCategoryFilter , deleteOffset = " + i2, "0");
                    if (i3 == 0) {
                        if (k.this.b != null) {
                            homeBodyData.setReqActionType(23);
                            k.this.b.v(homeBodyData, i3, str, false, homeBodyData.getOrg(), homeBodyData.isHasMore());
                        }
                    } else if (baseFragment.isAdded()) {
                        BaseFragment baseFragment2 = baseFragment;
                        if ((baseFragment2 instanceof com.xunmeng.pinduoduo.app_default_home.i) && dVar != null) {
                            com.xunmeng.pinduoduo.app_default_home.i iVar = (com.xunmeng.pinduoduo.app_default_home.i) baseFragment2;
                            int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(((com.xunmeng.pinduoduo.app_default_home.i) baseFragment2).M()) - 1;
                            if (e >= dVar.d() && e - dVar.d() > i2) {
                                k.this.i(homeBodyData, baseFragment, str, com.xunmeng.pinduoduo.app_default_home.entity.g.g(0));
                                return;
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000721T", "0");
                            iVar.K(homeBodyData, i2, str, null);
                        }
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: k */
            public HomeBodyData parseResponseString(String str3) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str3}, this, f7177a, false, 3508);
                if (c.f1422a) {
                    return (HomeBodyData) c.b;
                }
                return k.h(str3);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f7177a, false, 3507).f1422a) {
                    return;
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u0007222", "0");
                if (!TextUtils.equals(str2, gVar.P())) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000721s", "0");
                    return;
                }
                com.xunmeng.pinduoduo.app_default_home.a.b.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.e();
                }
                if (k.this.b != null) {
                    k.this.b.Z(false, null, -1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i4, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i4), httpError}, this, f7177a, false, 3505).f1422a) {
                    return;
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u000721U", "0");
                if (!TextUtils.equals(str2, gVar.P())) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000721s", "0");
                    return;
                }
                com.xunmeng.pinduoduo.app_default_home.a.b.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.e();
                }
                if (k.this.b != null) {
                    k.this.b.Z(false, null, -1);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void q(HomePageData homePageData, String str, boolean z, String str2) {
        if (com.android.efix.d.c(new Object[]{homePageData, str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, f7173a, false, 3607).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722O", "0");
        com.xunmeng.pinduoduo.app_default_home.icon.e.f(homePageData);
        r rVar = this.b;
        if (rVar != null) {
            rVar.z(homePageData, z, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void r(String str, Exception exc, String str2) {
        if (com.android.efix.d.c(new Object[]{str, exc, str2}, this, f7173a, false, 3609).f1422a) {
            return;
        }
        z(str, exc);
        r rVar = this.b;
        if (rVar != null) {
            rVar.B(str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void s(String str, int i, HttpError httpError, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), httpError, str2}, this, f7173a, false, 3611).f1422a) {
            return;
        }
        A(str, i, httpError);
        r rVar = this.b;
        if (rVar != null) {
            rVar.B(str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.a
    public void t(HomePageData homePageData) {
        r rVar;
        if (!com.android.efix.d.c(new Object[]{homePageData}, this, f7173a, false, 3612).f1422a && (rVar = this.b) != null) {
            rVar.A(homePageData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void u(HomeBodyData homeBodyData) {
        try {
            com.aimi.android.common.util.c.f1119a.put(MD5Utils.digest("key_home_body_data"), new Gson().toJson(homeBodyData.copy()));
        } catch (Exception e) {
            PLog.logE("PddHome.DefaultHomePresenter", "save body data crash, e = " + e, "0");
        }
    }

    public void f(final BaseFragment baseFragment, final int i, final boolean z, final String str, com.xunmeng.pinduoduo.app_default_home.g gVar, Map<String, String> map, final com.xunmeng.pinduoduo.app_default_home.entity.g gVar2, o.a aVar) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), str, gVar, map, gVar2, aVar}, this, f7173a, false, 3541).f1422a) {
            return;
        }
        gVar.o(System.currentTimeMillis());
        if (i == 0) {
            z2 = true;
        }
        gVar.l(z2);
        final HashMap hashMap = new HashMap();
        final Integer E = gVar.E();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        B(hashMap, i, String.valueOf(this.y.a()), str, E);
        if (aVar != null) {
            aVar.d = SystemClock.elapsedRealtime() - elapsedRealtime;
        }
        if (i == 0) {
            com.xunmeng.pinduoduo.home.base.d.a.a("impr_ratio_default_home", true, hashMap);
        }
        C(hashMap, gVar.I());
        com.xunmeng.pinduoduo.app_default_home.util.i.l(hashMap, map);
        String a2 = com.xunmeng.pinduoduo.app_default_home.util.g.a();
        F(hashMap);
        final String i2 = com.xunmeng.pinduoduo.aj.b.i(a2, hashMap);
        if (aVar != null) {
            aVar.b = SystemClock.elapsedRealtime() - aVar.f7183a;
        }
        o.e(aVar);
        HttpCall.get().method("get").tag(baseFragment.requestTag()).url(i2).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<HomeBodyData>() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: k */
            public void onResponseSuccess(int i3, HomeBodyData homeBodyData) {
                if (k.this.b != null) {
                    k.this.b.Z(true, homeBodyData, E);
                }
                if (gVar2 != null) {
                    if (homeBodyData != null && homeBodyData.getRefreshStrategy() != null) {
                        com.xunmeng.pinduoduo.app_default_home.entity.f refreshStrategy = homeBodyData.getRefreshStrategy();
                        if (!TextUtils.isEmpty(refreshStrategy.f()) && (baseFragment instanceof com.xunmeng.pinduoduo.app_default_home.i)) {
                            com.xunmeng.pinduoduo.app_default_home.g.b().F(19);
                            ((com.xunmeng.pinduoduo.app_default_home.i) baseFragment).e(refreshStrategy.f(), null, false);
                        }
                        if (refreshStrategy.e()) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000721z", "0");
                            return;
                        }
                    }
                    if (gVar2.f7211a == 1 || gVar2.f7211a == 2) {
                        k.this.i(homeBodyData, baseFragment, str, gVar2);
                        return;
                    }
                }
                if (homeBodyData != null) {
                    homeBodyData.setReqActionType(E);
                }
                k.this.l(homeBodyData, i, str, z);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: l */
            public void onResponseSuccess(int i3, HomeBodyData homeBodyData, com.xunmeng.pinduoduo.basekit.http.c.a aVar2) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("body_first_request_result", "1");
                com.xunmeng.pinduoduo.app_default_home.d.a.a().b("body_first_request_success");
                super.onResponseSuccess(i3, (int) homeBodyData, aVar2);
                com.xunmeng.pinduoduo.app_default_home.util.d.h(homeBodyData, aVar2, hashMap);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: m */
            public HomeBodyData parseResponseString(String str2) throws Throwable {
                return k.h(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("body_first_request_result", "0");
                if (k.this.b != null) {
                    k.this.b.Z(false, null, E);
                }
                if (i == 0 && k.this.b != null) {
                    k.this.b.y(i2, str, z);
                }
                k.this.j(exc, i2, i);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("body_first_request_result", "0");
                if (k.this.b != null) {
                    k.this.b.Z(false, null, E);
                }
                if (i == 0 && k.this.b != null) {
                    k.this.b.y(i2, str, z);
                }
                k.this.k(i3, httpError, i2, i);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(HomeBodyData homeBodyData, String str) {
        r rVar = this.b;
        if (rVar != null) {
            rVar.v(homeBodyData, 0, str, true, null, true);
        }
    }

    public k(com.xunmeng.pinduoduo.app_default_home.util.e eVar) {
        this.y = eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(final String str) {
        final HomeBodyData loadHomeBodyData = DefaultHomeDataUtil.loadHomeBodyData();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000722R", "0");
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "DefaultHomePresenter#LoadHomeBodySuccessRunnable", new Runnable(this, loadHomeBodyData, str) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.n

            /* renamed from: a  reason: collision with root package name */
            private final k f7180a;
            private final HomeBodyData b;
            private final String c;

            @Override // java.lang.Runnable
            public void run() {
                this.f7180a.w(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7180a = this;
                this.b = loadHomeBodyData;
                this.c = str;
            }
        });
    }
}
