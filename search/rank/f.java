package com.xunmeng.pinduoduo.search.rank;

import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.app_search_common.price_info.SearchPriceInfo;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.s.t;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class f implements com.xunmeng.pinduoduo.app_search_common.price_info.a {

    /* renamed from: a  reason: collision with root package name */
    public final e f20386a;
    public Boolean b;
    private final com.xunmeng.pinduoduo.app_search_common.price_info.b k;
    private final t l;
    private final PDDFragment m;
    private boolean n;
    private final Observer o;

    public void f(List<HotQueryEntity> list) {
        boolean z;
        boolean z2 = true;
        if (list != null && !list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        Boolean valueOf = Boolean.valueOf(z);
        this.b = valueOf;
        this.f20386a.e((p.g(valueOf) && this.n) ? false : false);
    }

    private Object p() {
        return this.m.requestTag();
    }

    private void q(Map<String, PriceInfo> map) {
        List<com.xunmeng.pinduoduo.search.rank.a.a> a2;
        PriceInfo priceInfo;
        com.xunmeng.pinduoduo.search.rank.a.d h = this.f20386a.h();
        if (h != null && h.a() != null && (a2 = h.a().a()) != null && !a2.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074LW", "0");
            Iterator V = l.V(a2);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.rank.a.a aVar = (com.xunmeng.pinduoduo.search.rank.a.a) V.next();
                if (aVar != null && aVar.f() != null && !aVar.f().isEmpty()) {
                    Iterator V2 = l.V(aVar.f());
                    while (V2.hasNext()) {
                        com.xunmeng.pinduoduo.search.rank.a.b bVar = (com.xunmeng.pinduoduo.search.rank.a.b) V2.next();
                        if (bVar != null && (priceInfo = (PriceInfo) l.h(map, String.valueOf(bVar.g()))) != null) {
                            bVar.i(priceInfo.getPriceInfo());
                            bVar.j(priceInfo.getPriceType());
                        }
                    }
                }
            }
            this.f20386a.c(h, false);
        }
    }

    public void c(final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", 5);
            jSONObject.put("flush", z);
            jSONObject.put("list_id", this.l.getListId());
            HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/imalgo-ranking-list/search_act", null)).params(jSONObject.toString()).callback(new CMTCallback<com.xunmeng.pinduoduo.search.rank.a.d>() { // from class: com.xunmeng.pinduoduo.search.rank.f.2
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.search.rank.a.d dVar) {
                    if (f.this.b == null) {
                        f.this.f20386a.e(false);
                    }
                    f.this.f20386a.c(dVar, !z);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    if (!z) {
                        f.this.f20386a.d();
                    }
                }
            }).build().execute();
        } catch (Exception unused) {
        }
    }

    public void d(boolean z) {
        if (z) {
            this.f20386a.f();
        } else {
            this.f20386a.g();
        }
    }

    public void e() {
        List<com.xunmeng.pinduoduo.search.rank.a.a> a2;
        com.xunmeng.pinduoduo.search.rank.a.d h = this.f20386a.h();
        if (h != null && h.a() != null && (a2 = h.a().a()) != null && !a2.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator V = l.V(a2);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.rank.a.a aVar = (com.xunmeng.pinduoduo.search.rank.a.a) V.next();
                if (aVar != null && aVar.f() != null && !aVar.f().isEmpty()) {
                    Iterator V2 = l.V(aVar.f());
                    while (V2.hasNext()) {
                        com.xunmeng.pinduoduo.search.rank.a.b bVar = (com.xunmeng.pinduoduo.search.rank.a.b) V2.next();
                        if (bVar != null) {
                            jSONArray.put(String.valueOf(bVar.g()));
                        }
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
                PLog.e("SuggestRankPresenter", e);
            }
            this.k.c(p(), jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Observable observable, Object obj) {
        if (obj instanceof Boolean) {
            boolean g = p.g((Boolean) obj);
            this.n = g;
            this.f20386a.e(g);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void i(SearchPriceInfo searchPriceInfo) {
        if (searchPriceInfo == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074LA", "0");
        if (!this.m.isAdded()) {
            return;
        }
        Map<String, PriceInfo> priceInfoMap = searchPriceInfo.getPriceInfoMap();
        if (l.M(priceInfoMap) > 0) {
            q(priceInfoMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void j(int i) {
        PLog.logI("SuggestRankPresenter", "priceInfoUpdateResponseFail， code：" + i, "0");
    }

    public f(View view, final PDDFragment pDDFragment) {
        t tVar = new t(new LetterNumberListIdProvider());
        this.l = tVar;
        this.b = null;
        this.n = true;
        this.m = pDDFragment;
        tVar.generateListId();
        e eVar = new e(view, pDDFragment);
        this.f20386a = eVar;
        this.k = new com.xunmeng.pinduoduo.app_search_common.price_info.b(this);
        eVar.b(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.rank.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                f.this.c(true);
                af.d(pDDFragment, 8450729);
            }
        });
        Observer observer = new Observer(this) { // from class: com.xunmeng.pinduoduo.search.rank.g

            /* renamed from: a  reason: collision with root package name */
            private final f f20389a;

            @Override // java.util.Observer
            public void update(Observable observable, Object obj) {
                this.f20389a.h(observable, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20389a = this;
            }
        };
        this.o = observer;
        com.xunmeng.pinduoduo.search.d.a.a().addObserver(observer);
    }

    public void g() {
        com.xunmeng.pinduoduo.search.d.a.a().deleteObserver(this.o);
    }
}
