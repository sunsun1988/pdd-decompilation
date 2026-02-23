package com.xunmeng.pinduoduo.search.search_mall.a.a;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.price_info.SearchPriceInfo;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.search.search_mall.a.a.a;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.widgets.ScrollableLinearLayoutManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.app_search_common.price_info.a {

    /* renamed from: a  reason: collision with root package name */
    public MainSearchViewModel f20415a;
    public boolean b = false;
    public final WeakReference<PDDFragment> c;
    private com.xunmeng.pinduoduo.app_search_common.price_info.b m;
    private RecyclerView n;
    private View o;
    private View p;
    private final b q;
    private final Context r;
    private ImpressionTracker s;
    private final ListIdProvider t;

    private Object u() {
        Context context = this.r;
        if (context instanceof BaseActivity) {
            return ((BaseActivity) context).requestTag();
        }
        return null;
    }

    private void v(a.C0832a c0832a, Map<String, PriceInfo> map) {
        PriceInfo priceInfo;
        if (c0832a != null && map.containsKey(c0832a.a()) && (priceInfo = (PriceInfo) l.h(map, c0832a.a())) != null) {
            c0832a.f(priceInfo.getPriceInfo());
            c0832a.h(priceInfo.getPriceType());
        }
    }

    public void d() {
        HashMap<String, String> hashMap = new HashMap<>(1);
        l.K(hashMap, Consts.PAGE_SOURCE, this.f20415a.i());
        if (!TextUtils.isEmpty(this.f20415a.y())) {
            l.K(hashMap, "extra_params", this.f20415a.y());
        }
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/search/mall/active", null)).params(hashMap).tag(u()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<d>() { // from class: com.xunmeng.pinduoduo.search.search_mall.a.a.c.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, d dVar) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Lx", "0");
                PDDFragment pDDFragment = c.this.c.get();
                if (pDDFragment != null && pDDFragment.isAdded() && c.this.b) {
                    c.this.g(dVar);
                }
                c.this.f20415a.x(dVar.b());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str;
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("onFailure");
                if (exc != null) {
                    str = l.s(exc);
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                Logger.logE("RecMallManger", sb.toString(), "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                super.onResponseError(i, httpError);
                StringBuilder sb = new StringBuilder();
                sb.append("onResponseError");
                if (httpError != null) {
                    str = httpError.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                Logger.logE("RecMallManger", sb.toString(), "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
            }
        }).build().execute();
    }

    public void e() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        l.T(this.o, 0);
        l.T(this.p, 0);
        ImpressionTracker impressionTracker = this.s;
        if (impressionTracker != null && !impressionTracker.isStarted()) {
            this.s.startTracking();
        }
    }

    public void f(boolean z) {
        ImpressionTracker impressionTracker = this.s;
        if (impressionTracker == null) {
            return;
        }
        if (z) {
            impressionTracker.startTracking();
        } else {
            impressionTracker.stopTracking();
        }
    }

    public void g(d dVar) {
        if (dVar == null) {
            return;
        }
        this.t.generateListId();
        this.q.q(this.t.getListId());
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.q);
        }
        if (dVar.a().isEmpty()) {
            return;
        }
        e();
        this.q.h(dVar.a());
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void i(SearchPriceInfo searchPriceInfo) {
        PDDFragment pDDFragment;
        if (searchPriceInfo == null || this.q == null || (pDDFragment = this.c.get()) == null || !pDDFragment.isAdded()) {
            return;
        }
        Map<String, PriceInfo> priceInfoMap = searchPriceInfo.getPriceInfoMap();
        if (l.M(priceInfoMap) > 0) {
            Iterator V = l.V(this.q.g());
            while (V.hasNext()) {
                a aVar = (a) V.next();
                if (aVar != null) {
                    v(aVar.d(0), priceInfoMap);
                    v(aVar.d(1), priceInfoMap);
                }
            }
            this.q.notifyDataSetChanged();
            return;
        }
        d();
    }

    public void k() {
        b bVar = this.q;
        if (bVar == null) {
            return;
        }
        List<a> g = bVar.g();
        JSONArray jSONArray = new JSONArray();
        Iterator V = l.V(g);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null) {
                a.C0832a d = aVar.d(0);
                a.C0832a d2 = aVar.d(1);
                if (d != null) {
                    jSONArray.put(d.a());
                }
                if (d2 != null) {
                    jSONArray.put(d2.a());
                }
            }
        }
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41017);
            jSONObject.put("goods_id_list", jSONArray);
        } catch (Exception e) {
            Logger.e("RecMallManger", e);
        }
        this.m.c(u(), jSONObject);
    }

    public void l() {
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        ImpressionTracker impressionTracker = this.s;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    public c(View view, View view2, PDDFragment pDDFragment, ListIdProvider listIdProvider) {
        Context context = view.getContext();
        this.r = context;
        this.t = listIdProvider;
        WeakReference<PDDFragment> weakReference = new WeakReference<>(pDDFragment);
        this.c = weakReference;
        this.f20415a = (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) context).get(MainSearchViewModel.class);
        this.n = (RecyclerView) view2.findViewById(R.id.pdd_res_0x7f091307);
        this.p = view2.findViewById(R.id.pdd_res_0x7f091304);
        this.o = view2.findViewById(R.id.pdd_res_0x7f091305);
        ScrollableLinearLayoutManager scrollableLinearLayoutManager = new ScrollableLinearLayoutManager(context);
        scrollableLinearLayoutManager.setOrientation(1);
        scrollableLinearLayoutManager.a(false);
        RecyclerView recyclerView = this.n;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(scrollableLinearLayoutManager);
        }
        this.m = new com.xunmeng.pinduoduo.app_search_common.price_info.b(this);
        b bVar = new b(context, weakReference);
        this.q = bVar;
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 != null) {
            this.s = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, bVar, bVar));
        }
    }

    public void h(boolean z) {
        this.b = z;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void j(int i) {
        d();
    }
}
