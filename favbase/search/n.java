package com.xunmeng.pinduoduo.favbase.search;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.favbase.FavListAdapter;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.FavNewEntity;
import com.xunmeng.pinduoduo.favbase.entity.MergePayLimit;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import com.xunmeng.pinduoduo.favbase.search.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends com.xunmeng.pinduoduo.favbase.c.b<a> {

    /* renamed from: a  reason: collision with root package name */
    public final FavListModel f15232a;
    public FavListAdapter b;
    public FavViewModel c;
    public boolean d;
    public String e;
    public com.xunmeng.pinduoduo.favbase.k.a g;
    public int f = 0;
    public boolean h = false;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a extends com.xunmeng.pinduoduo.favbase.c.a {
        void f();

        void g();

        void i(int i);
    }

    private void A() {
        this.d = true;
        this.f = 0;
        this.h = false;
    }

    public void k() {
        z(false);
    }

    static /* synthetic */ int q(n nVar, int i) {
        int i2 = nVar.f + i;
        nVar.f = i2;
        return i2;
    }

    private void z(final boolean z) {
        if (this.d) {
            final ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.e);
            com.xunmeng.pinduoduo.favbase.k.b.j(jSONArray, "fav_list", "10034", this.f, new CMTCallback<FavNewEntity>() { // from class: com.xunmeng.pinduoduo.favbase.search.n.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, FavNewEntity favNewEntity) {
                    List<MergePayLimit> list;
                    if (!((PDDFragment) n.this.aS).isAdded()) {
                        return;
                    }
                    if (n.this.aS instanceof SearchResultAbFragment) {
                        ((SearchResultAbFragment) n.this.aS).dismissErrorStateView();
                    }
                    if (favNewEntity != null) {
                        FavNewEntity.b mergePayRule = favNewEntity.getMergePayRule();
                        FavListModel favListModel = n.this.f15232a;
                        if (mergePayRule != null) {
                            list = mergePayRule.c();
                        } else {
                            list = null;
                        }
                        favListModel.ad(list);
                        if (mergePayRule != null && !TextUtils.isEmpty(mergePayRule.b)) {
                            n.this.f15232a.s = mergePayRule.b;
                        }
                        n.this.d = favNewEntity.hasMore;
                        n.q(n.this, 10);
                        if (!favNewEntity.getList().isEmpty()) {
                            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(favNewEntity.getList());
                            boolean z2 = false;
                            while (V.hasNext()) {
                                FavGoodsNew favGoodsNew = (FavGoodsNew) V.next();
                                if (favGoodsNew != null) {
                                    if (com.xunmeng.pinduoduo.favbase.n.a.q()) {
                                        com.xunmeng.pinduoduo.favbase.model.f fVar = (com.xunmeng.pinduoduo.favbase.model.f) com.xunmeng.pinduoduo.aop_defensor.l.h(n.this.f15232a.ac(), favGoodsNew.getGoodsId());
                                        if (!z2) {
                                            if (fVar != null && n.this.l(fVar, favGoodsNew)) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                        }
                                    }
                                    com.xunmeng.pinduoduo.favbase.model.f W = n.this.f15232a.W(favGoodsNew);
                                    if (W != null) {
                                        n.this.c.e(favGoodsNew.getGoodsId(), W);
                                        if (!favGoodsNew.isGoodsOnSale()) {
                                            arrayList.add(favGoodsNew);
                                        } else {
                                            arrayList.add(favGoodsNew);
                                        }
                                    }
                                }
                            }
                            if (!n.this.d) {
                                n.this.b.B(false);
                            }
                            if (z2) {
                                FavListModel.ax("fav_list", null, n.this.f15232a);
                            }
                        } else if (n.this.f == 10) {
                            arrayList.add(11);
                            n.this.h = true;
                            n.this.g.i(arrayList, z, null);
                        } else if (!n.this.d) {
                            n.this.h = true;
                            n.this.g.i(arrayList, z, null);
                        }
                        n.this.b.t(arrayList, z);
                    } else {
                        arrayList.add(11);
                        n.this.b.t(arrayList, z);
                    }
                    n.this.b.stopLoadingMore(true);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    if (!((PDDFragment) n.this.aS).isAdded()) {
                        return;
                    }
                    ((a) n.this.aS).hideLoading();
                    ((a) n.this.aS).f();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    if (z && (n.this.aS instanceof SearchResultAbFragment)) {
                        ((SearchResultAbFragment) n.this.aS).showErrorStateView(-1);
                    }
                    n.this.b.stopLoadingMore(false);
                    n.this.b.C();
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    int i2;
                    super.onResponseError(i, httpError);
                    if (z && (n.this.aS instanceof SearchResultAbFragment)) {
                        SearchResultAbFragment searchResultAbFragment = (SearchResultAbFragment) n.this.aS;
                        if (httpError == null) {
                            i2 = -1;
                        } else {
                            i2 = -2;
                        }
                        searchResultAbFragment.showErrorStateView(i2);
                    }
                    n.this.b.stopLoadingMore(false);
                    n.this.b.C();
                    ActivityToastUtil.showActivityToast((Activity) ((a) n.this.aS).getContext(), (int) R.string.app_favorite_no_network);
                }
            });
        } else if (this.h) {
            this.g.h(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        ((a) this.aS).g();
        A();
        this.g.g();
        z(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(FavListModel favListModel, FavViewModel favViewModel) {
        this.f15232a = favListModel;
        this.c = favViewModel;
    }

    @Override // com.xunmeng.pinduoduo.favbase.c.b, com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: i */
    public void attachView(final a aVar) {
        super.attachView(aVar);
        FavListAdapter favListAdapter = new FavListAdapter(2, aVar.getContext(), this.f15232a.as(aVar), this.c, (PDDFragment) aVar, "fav_list", "fav_list", null);
        this.b = favListAdapter;
        favListAdapter.setOnBindListener(new BaseLoadingListAdapter.OnBindListener(aVar) { // from class: com.xunmeng.pinduoduo.favbase.search.o

            /* renamed from: a  reason: collision with root package name */
            private final n.a f15234a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
            public void onBind(RecyclerView.Adapter adapter, int i) {
                this.f15234a.i(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15234a = aVar;
            }
        });
        this.b.setHasMorePage(true);
        this.b.setOnLoadMoreListener(new BaseLoadingListAdapter.OnLoadMoreListener(this) { // from class: com.xunmeng.pinduoduo.favbase.search.p

            /* renamed from: a  reason: collision with root package name */
            private final n f15235a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void onLoadMore() {
                this.f15235a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15235a = this;
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void tellLoadMoreScene(int i) {
                BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
            }
        });
        this.b.setPreLoading(true);
        this.g = new com.xunmeng.pinduoduo.favbase.k.a(this.b, this.f15232a);
    }

    public boolean l(com.xunmeng.pinduoduo.favbase.model.f fVar, FavGoodsNew favGoodsNew) {
        List<SkuInfo> O = fVar.O();
        List<SkuInfo> selectedSkus = favGoodsNew.getSelectedSkus();
        if (O == null || selectedSkus == null || com.xunmeng.pinduoduo.aop_defensor.l.u(O) != com.xunmeng.pinduoduo.aop_defensor.l.u(selectedSkus)) {
            return true;
        }
        HashMap hashMap = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(O);
        long j = 0;
        long j2 = 0;
        while (V.hasNext()) {
            SkuInfo skuInfo = (SkuInfo) V.next();
            if (skuInfo != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, skuInfo.getSkuId(), Long.valueOf(skuInfo.amount));
                j2 += skuInfo.amount * skuInfo.skuPrice;
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(selectedSkus);
        while (V2.hasNext()) {
            SkuInfo skuInfo2 = (SkuInfo) V2.next();
            if (skuInfo2 != null) {
                Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, skuInfo2.getSkuId());
                if (l == null || com.xunmeng.pinduoduo.aop_defensor.p.c(l) != skuInfo2.amount) {
                    return true;
                }
                j += skuInfo2.amount * skuInfo2.skuPrice;
            }
        }
        if (j2 != j) {
            return true;
        }
        return false;
    }
}
