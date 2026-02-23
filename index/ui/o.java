package com.xunmeng.pinduoduo.index.ui;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_base_category.entity.IndexDynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.home.base.coupon.price.CouponPriceInfo;
import com.xunmeng.pinduoduo.index.entity.FirstCategoryApi;
import com.xunmeng.pinduoduo.index.entity.FirstCategoryPage;
import com.xunmeng.pinduoduo.index.ui.n;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o implements n.a {
    public static com.android.efix.a h;
    private static boolean u;
    public n.b i;
    private String s;
    private final com.xunmeng.pinduoduo.av.b t = new com.xunmeng.pinduoduo.av.b(ThreadBiz.Home);
    private Integer v;

    private void w(PDDFragment pDDFragment, Map<String, String> map, r rVar) {
        if (com.android.efix.d.c(new Object[]{pDDFragment, map, rVar}, this, h, false, 22178).f1422a) {
            return;
        }
        s.f(map, "opt_id", rVar.c());
        s.f(map, "opt_type", rVar.l());
        s.f(map, "opt_name", Uri.encode(rVar.d()));
        s.f(map, "page_sn", "10002");
        s.f(map, "support_types", y());
        s.f(map, "count", String.valueOf(20));
        s.f(map, "offset", String.valueOf(rVar.b()));
        s.f(map, "sort_type", "DEFAULT");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "content_goods_num", "4");
    }

    private void x(Map<String, String> map, r rVar) {
        if (com.android.efix.d.c(new Object[]{map, rVar}, this, h, false, 22187).f1422a) {
            return;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b(rVar.L());
        if (b == 15 || b == 16) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "cache_flag", "1");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "req_action_type", String.valueOf(b));
        int e = com.xunmeng.pinduoduo.home.base.c.a.a().e(rVar.c());
        if (e >= 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "opt_idx", String.valueOf(e));
        }
    }

    private JSONObject z(String str, List<Object> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, h, false, 22226);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41021);
            jSONObject.put("list_id", str);
            jSONObject.put("page_sn", "10002");
            jSONObject.put("price_str_support_type", new JSONArray().put(1));
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    Object obj = list.get(i);
                    if (obj instanceof com.xunmeng.pinduoduo.app_base_category.entity.a) {
                        com.xunmeng.pinduoduo.app_base_category.entity.a aVar = (com.xunmeng.pinduoduo.app_base_category.entity.a) obj;
                        jSONArray.put(aVar.goods_id);
                        hashSet.add(aVar.goods_id);
                    }
                }
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
            }
        } catch (Exception e) {
            PLog.e("FirstCategoryPresenterImpl", e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void a(BaseFragment baseFragment, final String str, String str2) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str, str2}, this, h, false, 22214).f1422a) {
            return;
        }
        this.t.a(new com.xunmeng.pinduoduo.av.a<Object[], Object[]>("FirstCategoryPresenterImpl#loadFirstCategoryHeadersFromCache") { // from class: com.xunmeng.pinduoduo.index.ui.o.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16706a;

            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: e */
            public Object[] b(Object[]... objArr) {
                FirstCategoryApi firstCategoryApi;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{objArr}, this, f16706a, false, 22167);
                if (c.f1422a) {
                    return (Object[]) c.b;
                }
                String str3 = com.aimi.android.common.util.c.f1119a.get(o.this.o(str));
                if (TextUtils.isEmpty(str3) || (firstCategoryApi = (FirstCategoryApi) JSONFormatUtils.fromJson(str3, FirstCategoryApi.class)) == null || firstCategoryApi.getOptList() == null || com.xunmeng.pinduoduo.aop_defensor.l.u(firstCategoryApi.getOptList()) <= 0) {
                    return null;
                }
                return new Object[]{firstCategoryApi};
            }

            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: f */
            public void g(Object[] objArr) {
                if (com.android.efix.d.c(new Object[]{objArr}, this, f16706a, false, 22181).f1422a) {
                    return;
                }
                if (objArr != null && objArr.length != 0 && (objArr[0] instanceof FirstCategoryApi)) {
                    o.this.i.k((FirstCategoryApi) objArr[0], true);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073LX", "0");
                }
            }
        }, new Object[0]);
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void b(PDDFragment pDDFragment, final r rVar) {
        if (com.android.efix.d.c(new Object[]{pDDFragment, rVar}, this, h, false, 22203).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        s.f(hashMap, "opt1_id", rVar.c());
        s.f(hashMap, "opt_name", Uri.encode(rVar.d()));
        s.f(hashMap, "list_id", rVar.N());
        s.f(hashMap, "support_type", GalerieService.APPID_OTHERS);
        x(hashMap, rVar);
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(hashMap, "index.html?dy_sub_page=category");
        HttpCall.get().method("GET").header(com.xunmeng.pinduoduo.aj.c.b()).tag(pDDFragment.requestTag()).url(com.xunmeng.pinduoduo.aj.b.i("/api/caterham/query/opt2_brand_pcard", hashMap)).callback(new CMTCallback<FirstCategoryApi>() { // from class: com.xunmeng.pinduoduo.index.ui.o.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16705a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, FirstCategoryApi firstCategoryApi) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), firstCategoryApi}, this, f16705a, false, 22165).f1422a) {
                    return;
                }
                if (firstCategoryApi == null) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073LZ", "0");
                    return;
                }
                CollectionUtils.removeNull(firstCategoryApi.getOptList());
                o.this.i.k(firstCategoryApi, false);
                o.this.l(rVar.c(), firstCategoryApi);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public FirstCategoryApi parseResponseString(String str) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f16705a, false, 22169);
                if (c.f1422a) {
                    return (FirstCategoryApi) c.b;
                }
                FirstCategoryApi firstCategoryApi = (FirstCategoryApi) super.parseResponseString(str);
                if (firstCategoryApi == null) {
                    return null;
                }
                firstCategoryApi.parseNewTabContent();
                return firstCategoryApi;
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void c(BaseFragment baseFragment, final String str, final String str2) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str, str2}, this, h, false, 22222).f1422a) {
            return;
        }
        this.t.a(new com.xunmeng.pinduoduo.av.a<Object[], Object[]>("FirstCategoryPresenterImpl#loadFirstCategoryGoodsFromCache") { // from class: com.xunmeng.pinduoduo.index.ui.o.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16707a;

            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: f */
            public Object[] b(Object[]... objArr) {
                FirstCategoryPage firstCategoryPage;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{objArr}, this, f16707a, false, 22166);
                if (c.f1422a) {
                    return (Object[]) c.b;
                }
                String str3 = com.aimi.android.common.util.c.f1119a.get(o.this.n(str));
                if (!TextUtils.isEmpty(str3) && (firstCategoryPage = (FirstCategoryPage) JSONFormatUtils.fromJson(str3, FirstCategoryPage.class)) != null && firstCategoryPage.getOriginalList() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(firstCategoryPage.getOriginalList()) > 0) {
                    firstCategoryPage.parseItems();
                    return new Object[]{firstCategoryPage};
                }
                return null;
            }

            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: h */
            public void g(Object[] objArr) {
                if (com.android.efix.d.c(new Object[]{objArr}, this, f16707a, false, 22182).f1422a) {
                    return;
                }
                if (objArr != null && objArr.length != 0 && (objArr[0] instanceof FirstCategoryPage)) {
                    o.this.i.g(0, (FirstCategoryPage) objArr[0], true, str2);
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mq", "0");
                }
            }
        }, new Object[0]);
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void d(PDDFragment pDDFragment, final r rVar, final int i, boolean z, Map<String, String> map, final com.xunmeng.pinduoduo.index.entity.e eVar) {
        String listId;
        if (com.android.efix.d.c(new Object[]{pDDFragment, rVar, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), map, eVar}, this, h, false, 22188).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(8);
        if (z && i == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "back", "1");
        }
        if (i == 0) {
            this.s = null;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "flip", Uri.encode(this.s));
        w(pDDFragment, hashMap, rVar);
        if (i == 0) {
            listId = rVar.N();
        } else {
            listId = pDDFragment.getListId();
        }
        final String str = listId;
        s.f(hashMap, "list_id", str);
        x(hashMap, rVar);
        if (i == 0) {
            this.v = rVar.L();
        }
        s.f(hashMap, "req_list_action_type", String.valueOf(this.v));
        com.xunmeng.pinduoduo.app_dynamic_view.e.e.f(hashMap, "index.html?dy_sub_page=category");
        s.e(hashMap, map);
        HttpCall.get().method("GET").url(com.xunmeng.pinduoduo.aj.b.i("/api/caterham/query/fenlei_gyl_group", hashMap)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<FirstCategoryPage>() { // from class: com.xunmeng.pinduoduo.index.ui.o.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16704a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i2, FirstCategoryPage firstCategoryPage) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), firstCategoryPage}, this, f16704a, false, 22168).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.index.entity.e eVar2 = eVar;
                if (eVar2 != null && eVar2.f16678a == 1) {
                    PLog.logI("FirstCategoryPresenterImpl", "onResponseSuccess() responseStrategy = " + eVar, "0");
                    o.this.i.f(i, firstCategoryPage, eVar.b, str);
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073M1", "0");
                o.this.j(i2, firstCategoryPage, i, str);
                if (i == 0) {
                    o.this.m(rVar.c(), firstCategoryPage);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public FirstCategoryPage parseResponseString(String str2) throws Throwable {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str2}, this, f16704a, false, 22189);
                if (c.f1422a) {
                    return (FirstCategoryPage) c.b;
                }
                FirstCategoryPage firstCategoryPage = (FirstCategoryPage) super.parseResponseString(str2);
                if (firstCategoryPage != null) {
                    CollectionUtils.removeNull(firstCategoryPage.getOriginalList());
                    firstCategoryPage.parseItems();
                    d.b(firstCategoryPage.getGoodsList());
                }
                return firstCategoryPage;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16704a, false, 22170).f1422a) {
                    return;
                }
                PLog.logE("FirstCategoryPresenterImpl", "onFailure(), e = " + exc, "0");
                o.this.i.h(i);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                String str2;
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError}, this, f16704a, false, 22175).f1422a) {
                    return;
                }
                PLog.logE("FirstCategoryPresenterImpl", "onResponseError(), code = " + i2 + ", httpError = " + httpError, "0");
                o.this.i.i(i, httpError);
                if (i == 0) {
                    o oVar = o.this;
                    if (httpError != null) {
                        str2 = httpError.toString();
                    } else {
                        str2 = "httpError is null";
                    }
                    oVar.k(i2, str2);
                }
            }
        }).build().execute();
        if (com.xunmeng.pinduoduo.net_base.hera.c.c() && !u) {
            u = true;
            com.xunmeng.pinduoduo.net_adapter.hera.a.e(IndexDynamicViewEntity.class);
            com.xunmeng.pinduoduo.net_adapter.hera.a.e(com.xunmeng.pinduoduo.app_base_category.entity.a.class);
        }
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void e(BaseFragment baseFragment, final r rVar, String str, List<Object> list) {
        if (com.android.efix.d.c(new Object[]{baseFragment, rVar, str, list}, this, h, false, 22225).f1422a) {
            return;
        }
        if (!rVar.Q() && !list.isEmpty()) {
            rVar.R(true);
            HttpCall.get().method("POST").tag(baseFragment.getTag()).url(com.xunmeng.pinduoduo.aj.b.i("/api/arsenal/consult_goods_price", null)).params(z(str, list).toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<CouponPriceInfo>() { // from class: com.xunmeng.pinduoduo.index.ui.o.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f16708a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, CouponPriceInfo couponPriceInfo) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), couponPriceInfo}, this, f16708a, false, 22173).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mm", "0");
                    if (couponPriceInfo != null) {
                        if (couponPriceInfo.isNotSafe()) {
                            PLog.logI("FirstCategoryPresenterImpl", "price info request error code :" + couponPriceInfo.getErrorCode(), "0");
                        } else if (o.this.i != null) {
                            o.this.i.q(couponPriceInfo);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    if (com.android.efix.d.c(new Object[0], this, f16708a, false, 22206).f1422a) {
                        return;
                    }
                    super.onEndCall();
                    rVar.R(false);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f16708a, false, 22204).f1422a) {
                        return;
                    }
                    PLog.logE("FirstCategoryPresenterImpl", "loadCategoryGoodsPrice onFailure: " + exc, "0");
                    if (o.this.i != null) {
                        o.this.i.r();
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16708a, false, 22191).f1422a) {
                        return;
                    }
                    PLog.logE("FirstCategoryPresenterImpl", "loadCategoryGoodsPrice onResponseError: code = " + i + ", httpError = " + httpError, "0");
                    if (o.this.i != null) {
                        o.this.i.r();
                    }
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073M2", "0");
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void f(PDDFragment pDDFragment, r rVar) {
        if (com.android.efix.d.c(new Object[]{pDDFragment, rVar}, this, h, false, 22229).f1422a) {
            return;
        }
        HttpCall.get().method("GET").url(com.xunmeng.pinduoduo.aj.b.i("/api/caterham/config/switch_recommand?type=opts&show_opt_tip=true", null)).callback(new CommonCallback<com.xunmeng.pinduoduo.index.entity.d>() { // from class: com.xunmeng.pinduoduo.index.ui.o.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16709a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.index.entity.d dVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), dVar}, this, f16709a, false, 22176).f1422a) {
                    return;
                }
                if (dVar != null && dVar.b && dVar.f16676a != null) {
                    o.this.i.w(dVar.f16676a);
                } else {
                    o.this.i.x();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16709a, false, 22180).f1422a) {
                    return;
                }
                super.onFailure(exc);
                o.this.i.x();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16709a, false, 22184).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                o.this.i.x();
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.index.ui.n.a
    public void g(PDDFragment pDDFragment, r rVar) {
        if (com.android.efix.d.c(new Object[]{pDDFragment, rVar}, this, h, false, 22234).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "type", "open_opt");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "opts", rVar.c());
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/caterham/config/switch_recommand", null)).params(hashMap).callback(new CommonCallback<com.xunmeng.pinduoduo.index.entity.c>() { // from class: com.xunmeng.pinduoduo.index.ui.o.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f16710a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.index.entity.c cVar) {
                String str;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, f16710a, false, 22179).f1422a && cVar != null && cVar.f16675a) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Mk", "0");
                    n.b bVar = o.this.i;
                    if (TextUtils.isEmpty(cVar.b)) {
                        str = "已开启个性化推荐";
                    } else {
                        str = cVar.b;
                    }
                    bVar.y(str);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f16710a, false, 22185).f1422a) {
                    return;
                }
                super.onFailure(exc);
                o.this.i.z();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f16710a, false, 22186).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                o.this.i.z();
            }
        }).build().execute();
    }

    public void j(int i, FirstCategoryPage firstCategoryPage, int i2, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), firstCategoryPage, new Integer(i2), str}, this, h, false, 22193).f1422a) {
            return;
        }
        if (i2 == 0) {
            String str2 = null;
            if (firstCategoryPage == null) {
                str2 = "response is null";
            } else if (firstCategoryPage.getOriginalList() == null) {
                str2 = "response.list is null";
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(firstCategoryPage.getOriginalList()) == 0) {
                str2 = "response.list size=0";
            }
            if (!TextUtils.isEmpty(str2)) {
                k(i, str2);
            }
        }
        this.i.g(i2, firstCategoryPage, false, str);
        if (firstCategoryPage != null) {
            this.s = firstCategoryPage.getFlip();
        }
    }

    public void k(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, h, false, 22202).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rec_page", "recommend_tab");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.STATUS_CODE, i + com.pushsdk.a.d);
        ITracker.error().e(30018).d(630018).c(NewBaseApplication.getContext()).g(hashMap).f(str).b(true).l();
    }

    public void l(final String str, final FirstCategoryApi firstCategoryApi) {
        if (!com.android.efix.d.c(new Object[]{str, firstCategoryApi}, this, h, false, 22208).f1422a && firstCategoryApi != null && firstCategoryApi.getOptList() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(firstCategoryApi.getOptList()) != 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "FirstCategoryPresenterImpl#cacheFirstCategoryList", new Runnable(this, str, firstCategoryApi) { // from class: com.xunmeng.pinduoduo.index.ui.p

                /* renamed from: a  reason: collision with root package name */
                private final o f16711a;
                private final String b;
                private final FirstCategoryApi c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16711a.r(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16711a = this;
                    this.b = str;
                    this.c = firstCategoryApi;
                }
            });
        }
    }

    public void m(final String str, final FirstCategoryPage firstCategoryPage) {
        if (!com.android.efix.d.c(new Object[]{str, firstCategoryPage}, this, h, false, 22210).f1422a && firstCategoryPage != null && firstCategoryPage.getOriginalList() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(firstCategoryPage.getOriginalList()) != 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Home, "FirstCategoryPresenterImpl#cacheFirstCategoryGoods", new Runnable(this, str, firstCategoryPage) { // from class: com.xunmeng.pinduoduo.index.ui.q

                /* renamed from: a  reason: collision with root package name */
                private final o f16712a;
                private final String b;
                private final FirstCategoryPage c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16712a.q(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16712a = this;
                    this.b = str;
                    this.c = firstCategoryPage;
                }
            });
        }
    }

    public String n(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, h, false, 22211);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "app_index_goods_list_cache_" + str;
    }

    public String o(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, h, false, 22213);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "app_index_header_list_cache_" + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(String str, FirstCategoryPage firstCategoryPage) {
        com.aimi.android.common.util.c.f1119a.put(n(str), JSONFormatUtils.toJson(firstCategoryPage));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str, FirstCategoryApi firstCategoryApi) {
        com.aimi.android.common.util.c.f1119a.put(o(str), JSONFormatUtils.toJson(firstCategoryApi));
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: p */
    public void attachView(n.b bVar) {
        this.i = bVar;
    }

    private String y() {
        return "0_3";
    }
}
