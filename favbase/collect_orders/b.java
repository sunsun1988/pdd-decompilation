package com.xunmeng.pinduoduo.favbase.collect_orders;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.Fragment;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.FavNewEntity;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.model.f;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.favbase.c.b<d> {

    /* renamed from: a  reason: collision with root package name */
    public FavListModel.a f15029a;
    private d j;
    private FavViewModel k;
    private FavListModel l;
    private int m = 1;
    private boolean n = true;
    private Object o;
    private String p;
    private String q;

    public void c(boolean z) {
        if (this.n) {
            d();
        }
    }

    public void d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("prompt_promotion_info_list", this.p);
            Collection<f> values = FavListModel.aa("fav_list").values();
            JSONArray jSONArray = new JSONArray();
            for (f fVar : values) {
                jSONArray.put(fVar.b);
            }
            jSONObject.put("selected_goods", jSONArray.toString());
            jSONObject.put("list_id", this.q);
        } catch (JSONException e) {
            Logger.e("CollectOrdersPresenter", "queryData", e);
        }
        Object obj = this.o;
        int i = this.m;
        if (i == 1) {
            obj = null;
        }
        com.xunmeng.pinduoduo.favbase.k.b.c(i, 20, "make_up_order_rec", "10034", null, obj, jSONObject, null, false, new CMTCallback<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.collect_orders.b.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i2, FavNewEntity favNewEntity) {
                b.this.e(favNewEntity);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.e("CollectOrdersPresenter", "onFailure", exc);
                b.this.f();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(i2);
                if (httpError == null) {
                    httpError = com.pushsdk.a.d;
                }
                objArr[1] = httpError;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073tQ\u0005\u0007%d\u0005\u0007%s", "0", objArr);
                b.this.f();
            }
        });
    }

    public f g(String str) {
        FavViewModel favViewModel = this.k;
        if (favViewModel != null) {
            return favViewModel.d(str).getValue();
        }
        return null;
    }

    public boolean h() {
        d dVar = this.j;
        if (dVar instanceof Fragment) {
            return ((Fragment) dVar).isAdded();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Long l) {
        d dVar;
        if (l != null && (dVar = this.j) != null) {
            dVar.g();
        }
    }

    public b(String str) {
        this.p = str;
        CommonListIdProvider commonListIdProvider = new CommonListIdProvider();
        commonListIdProvider.generateListId();
        this.q = commonListIdProvider.getListId();
    }

    private void r(CollectOrdersFragment collectOrdersFragment) {
        FavListModel favListModel = (FavListModel) ViewModelProviders.of(collectOrdersFragment.requireActivity()).get(FavListModel.class);
        this.l = favListModel;
        this.f15029a = favListModel.as(collectOrdersFragment);
        this.k = (FavViewModel) ViewModelProviders.of(collectOrdersFragment.requireActivity()).get(FavViewModel.class);
        this.l.w().observe(collectOrdersFragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.favbase.collect_orders.c

            /* renamed from: a  reason: collision with root package name */
            private final b f15031a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f15031a.i((Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15031a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.b, com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: b */
    public void attachView(d dVar) {
        super.attachView(dVar);
        this.j = dVar;
        r((CollectOrdersFragment) dVar);
    }

    public void e(FavNewEntity favNewEntity) {
        f W;
        if (h() && this.l != null && this.k != null && this.j != null) {
            if (favNewEntity != null) {
                this.m++;
                this.n = favNewEntity.hasMore;
                this.o = favNewEntity.frontControl;
                List<FavGoodsNew> list = favNewEntity.getList();
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
                    if (favGoodsNew != null && (W = this.l.W(favGoodsNew)) != null) {
                        W.g = this.l.ap();
                        if (W.g) {
                            l.I(this.l.k, W.b, W);
                        }
                        this.k.e(favGoodsNew.getGoodsId(), W);
                    }
                }
                this.j.e(list, favNewEntity.hasMore);
                if (l.u(list) < 4 && this.n && this.m == 2) {
                    c(false);
                    return;
                }
                return;
            }
            f();
        }
    }

    public void f() {
        d dVar;
        if (h() && (dVar = this.j) != null) {
            if (this.m == 1) {
                dVar.f(2);
            } else {
                dVar.f(!this.n ? 1 : 0);
            }
        }
    }
}
