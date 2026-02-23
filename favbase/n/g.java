package com.xunmeng.pinduoduo.favbase.n;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.favbase.entity.DiscountInfo;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static long f15197a = c.a();

    public static void d(String str, String str2, FavListModel favListModel, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, Map<String, Set<String>> map) {
        e(str, str2, favListModel, z, aVar, z2, map, false);
    }

    public static void f(String str, FavListModel favListModel, com.xunmeng.pinduoduo.favbase.c.a aVar) {
        c(str, favListModel, false, aVar, false, null, null);
    }

    public static void g(String str, FavListModel favListModel, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z) {
        c(str, favListModel, z, aVar, false, null, null);
    }

    private static void l(FavListModel favListModel, String str, String str2, long j, JSONArray jSONArray, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, Map<String, Set<String>> map) {
        m(favListModel, str, str2, j, jSONArray, z, aVar, z2, map, false);
    }

    public static void e(String str, String str2, FavListModel favListModel, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, Map<String, Set<String>> map, boolean z3) {
        String str3;
        if (!z3 && FavListModel.aa(str).size() <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        long j = 0;
        try {
            for (com.xunmeng.pinduoduo.favbase.model.f fVar : FavListModel.aa(str).values()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.O());
                while (V.hasNext()) {
                    SkuInfo skuInfo = (SkuInfo) V.next();
                    if (skuInfo != null && !TextUtils.isEmpty(skuInfo.getSkuId())) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("goods_id", fVar.b);
                        jSONObject.put("sku_id", skuInfo.getSkuId());
                        jSONObject.put("group_id", fVar.x);
                        jSONObject.put("goods_number", skuInfo.amount);
                        jSONObject.put("page_from", fVar.i);
                        jSONArray.put(jSONObject);
                        long j2 = skuInfo.amount;
                        long j3 = skuInfo.skuPrice;
                        Long.signum(j2);
                        j += j2 * j3;
                    }
                    if (skuInfo == null) {
                        str3 = "sku null.";
                    } else {
                        str3 = "sku id null.";
                    }
                    PLog.logE("FavListModelUtil", str3, "0");
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        long j4 = j;
        if (jSONArray.length() < 1) {
            w.g("FavListModelUtil.queryDiscount(4)", "params is null，selectGoods==" + Arrays.toString(FavListModel.aa(str).values().toArray()));
        }
        m(favListModel, str, str2, j4, jSONArray, z, aVar, z2, map, z3);
    }

    public static void j(FavListModel favListModel) {
        com.xunmeng.pinduoduo.favbase.model.f value;
        for (Map.Entry<String, com.xunmeng.pinduoduo.favbase.model.e<com.xunmeng.pinduoduo.favbase.model.f>> entry : favListModel.q.a().entrySet()) {
            com.xunmeng.pinduoduo.favbase.model.e<com.xunmeng.pinduoduo.favbase.model.f> value2 = entry.getValue();
            if (value2 != null && (value = value2.getValue()) != null && value.T() && value.M != null) {
                value.M = null;
                value2.postValue(value);
            }
        }
    }

    private static void m(final FavListModel favListModel, final String str, String str2, final long j, final JSONArray jSONArray, final boolean z, final com.xunmeng.pinduoduo.favbase.c.a aVar, final boolean z2, final Map<String, Set<String>> map, final boolean z3) {
        final Runnable runnable = new Runnable(favListModel, j, map) { // from class: com.xunmeng.pinduoduo.favbase.n.h

            /* renamed from: a  reason: collision with root package name */
            private final FavListModel f15199a;
            private final long b;
            private final Map c;

            @Override // java.lang.Runnable
            public void run() {
                this.f15199a.ai(this.b, this.c, true);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15199a = favListModel;
                this.b = j;
                this.c = map;
            }
        };
        String aF = TextUtils.isEmpty(str2) ? favListModel.aF() : str2;
        if (favListModel.B().getValue() == Boolean.TRUE) {
            aF = "make_up_order_rec";
        }
        final String str3 = aF;
        com.xunmeng.pinduoduo.favbase.k.b.o(jSONArray, str3, new CMTCallback<DiscountInfo>() { // from class: com.xunmeng.pinduoduo.favbase.n.g.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: l */
            public void onResponseSuccess(int i, DiscountInfo discountInfo) {
                boolean z4;
                boolean z5 = true;
                if (com.xunmeng.pinduoduo.favbase.k.b.n(str3, this)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073uy\u0005\u0007%s", "0", str3);
                    return;
                }
                if (z) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
                }
                if (a.p() && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (discountInfo != null && discountInfo.f15048a) {
                    if (z4) {
                        favListModel.S(discountInfo.f);
                    }
                    if (z2 && map != null && discountInfo.c != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            if (entry != null) {
                                DiscountInfo.MallPrice mallPrice = (DiscountInfo.MallPrice) com.xunmeng.pinduoduo.aop_defensor.l.h(discountInfo.c, entry.getKey());
                                if (mallPrice == null) {
                                    mallPrice = new DiscountInfo.MallPrice();
                                    mallPrice.f15049a = 0L;
                                }
                                if (entry.getValue() != null) {
                                    mallPrice.h().addAll((Collection) entry.getValue());
                                }
                                favListModel.q.g((String) entry.getKey()).postValue(mallPrice);
                            }
                        }
                    }
                    favListModel.aj(discountInfo);
                    if (discountInfo.b != null) {
                        favListModel.w().postValue(Long.valueOf(discountInfo.b.c));
                        if (discountInfo.b.f != null) {
                            favListModel.z().postValue(discountInfo.b.f);
                        } else {
                            favListModel.y().postValue(Long.valueOf(discountInfo.b.b));
                        }
                        favListModel.u().postValue(discountInfo.d);
                    } else {
                        z5 = false;
                    }
                    if (!z5 && z3 && discountInfo.d != null) {
                        favListModel.u().postValue(discountInfo.d);
                    }
                    favListModel.U(discountInfo.c);
                    g.i(discountInfo.g, favListModel);
                    favListModel.x().postValue(discountInfo.e);
                    if (!TextUtils.isEmpty(discountInfo.h)) {
                        favListModel.H().postValue(discountInfo.h);
                        return;
                    }
                    return;
                }
                int length = jSONArray.length();
                FavListModel favListModel2 = favListModel;
                if (length <= favListModel2.al(favListModel2.af())) {
                    z5 = false;
                }
                if (z || z5) {
                    favListModel.ai(j, map, false);
                }
                if (z4) {
                    favListModel.T();
                }
                g.j(favListModel);
                favListModel.x().postValue(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.xunmeng.pinduoduo.favbase.k.b.n(str3, this)) {
                    return;
                }
                super.onEndCall();
                com.xunmeng.pinduoduo.favbase.c.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.hideLoading();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.xunmeng.pinduoduo.favbase.k.b.n(str3, this)) {
                    return;
                }
                super.onFailure(exc);
                if (z) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
                    favListModel.ai(j, map, false);
                }
                if (a.p() && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str)) {
                    favListModel.T();
                }
                g.j(favListModel);
                favListModel.x().postValue(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onPreCall() {
                if (!com.xunmeng.pinduoduo.favbase.k.b.n(str3, this) && z) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("FavListModelUtil#doQueryDiscountNew", runnable, g.f15197a);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.xunmeng.pinduoduo.favbase.k.b.n(str3, this)) {
                    return;
                }
                super.onResponseError(i, httpError);
                if (z) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
                    favListModel.ai(j, map, false);
                }
                if (a.p() && com.xunmeng.pinduoduo.aop_defensor.l.R("fav_list", str)) {
                    favListModel.T();
                }
                g.j(favListModel);
                favListModel.x().postValue(null);
            }
        });
    }

    private static Map<String, Set<String>> n(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, new HashSet(Collections.singleton(str2)));
        }
        return hashMap;
    }

    public static void c(String str, FavListModel favListModel, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, String str2, String str3) {
        d(str, null, favListModel, z, aVar, z2, n(str2, str3));
    }

    public static void h(FavListModel favListModel, String str, long j, JSONArray jSONArray, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, String str2, String str3) {
        l(favListModel, str, null, j, jSONArray, z, aVar, z2, n(str2, str3));
    }

    public static void i(List<com.xunmeng.pinduoduo.favbase.entity.n> list, FavListModel favListModel) {
        j(favListModel);
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                List<com.xunmeng.pinduoduo.favbase.entity.i> list2 = ((com.xunmeng.pinduoduo.favbase.entity.n) V.next()).b;
                if (list2 != null && !list2.isEmpty()) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V2.hasNext()) {
                        com.xunmeng.pinduoduo.favbase.entity.i iVar = (com.xunmeng.pinduoduo.favbase.entity.i) V2.next();
                        com.xunmeng.pinduoduo.favbase.model.e<com.xunmeng.pinduoduo.favbase.model.f> d = favListModel.q.d(iVar.f15067a);
                        com.xunmeng.pinduoduo.favbase.model.f value = d.getValue();
                        if (value != null) {
                            value.M = iVar;
                        }
                        d.postValue(value);
                    }
                }
            }
        }
        favListModel.G().postValue(true);
    }

    public static void b(String str, FavListModel favListModel, boolean z, com.xunmeng.pinduoduo.favbase.c.a aVar, boolean z2, String str2, String str3, boolean z3) {
        e(str, null, favListModel, z, aVar, z2, n(str2, str3), z3);
    }
}
