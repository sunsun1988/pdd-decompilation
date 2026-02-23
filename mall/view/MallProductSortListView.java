package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecPriceInfo;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.mall.MallProductSortFragment;
import com.xunmeng.pinduoduo.mall.b.ba;
import com.xunmeng.pinduoduo.mall.b.bb;
import com.xunmeng.pinduoduo.mall.b.be;
import com.xunmeng.pinduoduo.mall.b.bg;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.az;
import com.xunmeng.pinduoduo.mall.widget.MallStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallProductSortListView extends RelativeLayout implements BottomRecTitanPushListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, a.InterfaceC0597a, bb, an {
    private StaggeredGridLayoutManager A;
    private ErrorStateView B;
    private BottomRecPriceInfoTitan C;
    private String D;
    private String E;
    private String F;
    private String G;
    private int H;
    private int I;
    private String J;
    private String K;
    private Context L;
    private MallProductSortFragment M;
    private com.xunmeng.pinduoduo.mall.b.o N;
    private com.xunmeng.pinduoduo.mall.l.c O;
    private String P;
    private boolean Q;
    private boolean R;
    private String S;
    private String T;
    private String U;
    private boolean V;
    private com.xunmeng.pinduoduo.mall.entity.p W;
    private boolean aa;
    private String ab;
    private com.xunmeng.pinduoduo.mall.b.r ac;
    private ba ad;
    private com.xunmeng.pinduoduo.mall.q.j ae;
    private ImpressionTracker af;
    private com.xunmeng.pinduoduo.mall.filter.h ag;
    private com.xunmeng.pinduoduo.mall.l.e ah;
    private View x;
    private MallProductListView y;
    private bg z;

    private void aj() {
        this.I = 0;
        k();
    }

    public void i(String str) {
        this.I = 0;
        this.J = str;
        this.Q = false;
        k();
        if (!this.z.k()) {
            this.y.scrollToPosition(0);
        }
    }

    public void j(String str) {
        this.I = 0;
        this.K = str;
        this.Q = false;
        k();
        if (!this.z.k()) {
            this.y.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.an
    public void o(boolean z, MallPageGoods mallPageGoods, int i, String str) {
        boolean z2;
        this.aa = true;
        ErrorStateView errorStateView = this.B;
        if (errorStateView != null) {
            errorStateView.setVisibility(8);
        }
        if (mallPageGoods != null && mallPageGoods.goods_list != null) {
            if (z && mallPageGoods.goods_list.isEmpty()) {
                if (this.z.k()) {
                    this.z.notifyDataSetChanged();
                }
            } else {
                an(z, mallPageGoods);
                this.I = i;
                this.N.a(str);
                bg bgVar = this.z;
                List<MallGoods> list = mallPageGoods.goods_list;
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bgVar.h(list, z2, mallPageGoods.getMergePayRuleVo());
                if (this.z.k()) {
                    this.O.g(this.M, this.z.t(0, Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(mallPageGoods.goods_list), 20), mallPageGoods.goods_list), false, z, true, this.E, this.D);
                }
            }
            this.z.stopLoadingMore(true);
            if (mallPageGoods.goods_list != null) {
                ao(com.xunmeng.pinduoduo.aop_defensor.l.u(mallPageGoods.goods_list));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.an
    public void p(boolean z, int i) {
        this.aa = true;
        this.M.hideLoading();
        if (z) {
            f(i);
            return;
        }
        this.z.stopLoadingMore(false);
        this.z.setHasMorePage(true);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.an
    public void q(be beVar, boolean z, boolean z2, boolean z3) {
        this.aa = true;
        bg bgVar = this.z;
        if (bgVar != null) {
            bgVar.o(beVar, z, z2, z3);
            if (z2) {
                this.y.scrollToPosition(0);
            }
        }
    }

    private void ai(MallProductSortFragment mallProductSortFragment, String str) {
        com.xunmeng.pinduoduo.mall.l.c cVar = new com.xunmeng.pinduoduo.mall.l.c();
        this.O = cVar;
        cVar.attachView(this);
        View inflate = inflate(this.L, R.layout.pdd_res_0x7f0c0335, null);
        this.x = inflate;
        MallProductListView mallProductListView = (MallProductListView) inflate.findViewById(R.id.pdd_res_0x7f09126b);
        this.y = mallProductListView;
        mallProductListView.setPullRefreshEnabled(false);
        this.y.setItemAnimator(null);
        this.y.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.ac

            /* renamed from: a  reason: collision with root package name */
            private final MallProductSortListView f17919a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f17919a.u(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17919a = this;
            }
        });
        this.y.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductSortListView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                boolean z;
                if (MallProductSortListView.this.ae != null) {
                    MallProductSortListView.this.ae.g();
                    com.xunmeng.pinduoduo.mall.q.j jVar = MallProductSortListView.this.ae;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jVar.f(z);
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (MallProductSortListView.this.ae != null) {
                    MallProductSortListView.this.ae.h();
                }
            }
        });
        bg bgVar = new bg(mallProductSortFragment, str, this, this.D, this.E, this.W, this.P);
        this.z = bgVar;
        bgVar.v(this.V);
        this.z.setOnLoadMoreListener(this);
        this.z.setOnBindListener(this);
        this.z.l(this.T, this.S);
        this.z.registerAdapterDataObserver(new RecyclerView.b() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductSortListView.2
            @Override // android.support.v7.widget.RecyclerView.b
            public void a() {
                if (MallProductSortListView.this.ae != null) {
                    MallProductSortListView.this.ae.g();
                }
            }
        });
        MallStaggeredGridLayoutManager mallStaggeredGridLayoutManager = new MallStaggeredGridLayoutManager(2, 1);
        this.A = mallStaggeredGridLayoutManager;
        this.y.setLayoutManager(mallStaggeredGridLayoutManager);
        this.y.addItemDecoration(this.z.g());
        this.y.setAdapter(this.z);
        this.B = ak(this.x);
        addView(this.x);
    }

    private ErrorStateView ak(View view) {
        ErrorStateView errorStateView;
        if (view != null) {
            errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        } else {
            errorStateView = null;
        }
        if (errorStateView != null) {
            errorStateView.setNetworkOffInfoIconOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductSortListView.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Router.build("error_info").go(MallProductSortListView.this.L);
                }
            });
            errorStateView.setOnRetryListener(new OnRetryListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.ad

                /* renamed from: a  reason: collision with root package name */
                private final MallProductSortListView f17920a;

                @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
                public void onRetry() {
                    this.f17920a.k();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17920a = this;
                }
            });
        }
        return errorStateView;
    }

    private void al() {
        com.xunmeng.pinduoduo.mall.q.j jVar = new com.xunmeng.pinduoduo.mall.q.j(new WeakReference(this.M), this.A, this.z);
        this.ae = jVar;
        this.af = new ImpressionTracker(jVar);
    }

    private void an(boolean z, MallPageGoods mallPageGoods) {
        if (!z) {
            return;
        }
        this.ag.a(mallPageGoods.getFilterBarsInfo());
    }

    private void ao(int i) {
        if (i == 0) {
            return;
        }
        if (i > 0 && i <= 5 && !this.Q) {
            k();
            this.Q = true;
            return;
        }
        this.Q = false;
    }

    public void a() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(new WeakReference(this));
        this.C = bottomRecPriceInfoTitan;
        bottomRecPriceInfoTitan.d();
    }

    @Override // com.xunmeng.pinduoduo.mall.b.bb
    public void b() {
        MallProductListView mallProductListView = this.y;
        if (mallProductListView != null) {
            mallProductListView.scrollToPosition(0);
        }
        this.M.hideLoading();
    }

    public void c() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.C;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    public void d(Set<String> set, boolean z) {
        this.z.q(set, z);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ah
    public void dg(BottomRecPriceInfo bottomRecPriceInfo, boolean z) {
        boolean z2;
        MallProductSortFragment mallProductSortFragment = this.M;
        if (mallProductSortFragment != null && mallProductSortFragment.isAdded() && !com.xunmeng.pinduoduo.util.a.d(this.M.getActivity())) {
            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isNotSafe()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073V1", "0");
                return;
            }
            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isSuccess()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vy", "0");
                aj();
                return;
            }
            Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) <= 0) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073W6", "0");
                aj();
                return;
            }
            this.z.p(priceInfoMap);
        }
    }

    public void e(Collection<String> collection) {
        this.z.r(collection);
    }

    public void f(int i) {
        if (this.B != null) {
            if (NetworkDowngradeManager.e().h()) {
                Logger.logI("Pdd.BaseFragment", "showErrorStateView(), new year down grade, errorCode = " + i, "0");
                this.B.updateState(ErrorState.DOWN_GRADE);
            } else if (!com.aimi.android.common.util.j.l(this.L)) {
                this.B.updateState(ErrorState.NETWORK_OFF);
            } else if (i == 54001) {
                this.B.updateState(ErrorState.RISK);
            } else if (i == 700001) {
                this.B.updateState(ErrorState.FUSING);
            } else if (i == -1) {
                this.B.updateState(ErrorState.NETWORK_OFF);
            } else {
                this.B.updateState(ErrorState.FAILED);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.common.c.a.b
    public void g(List<Goods> list) {
        this.z.notifyDataSetChanged();
    }

    public void h(boolean z) {
        if (z) {
            this.af.startTracking();
        } else {
            this.af.stopTracking();
        }
    }

    public void k() {
        if (TextUtils.isEmpty(this.D)) {
            return;
        }
        if (this.I == 0) {
            this.U = am();
            this.aa = false;
        }
        az y = new az.a().a(this.D).b(this.U).c(this.I + 1).r(this.G).s(this.H).k(this.F).e(this.J).q(this.ab).t(this.K).u(this.ag.k()).y();
        this.O.b = this.P;
        this.O.d(this.ah);
        this.O.f(this.M, y, this.E);
    }

    public boolean m() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.S);
    }

    public void n() {
        List<String> t;
        if (this.z != null) {
            l();
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.A;
            int[] t2 = staggeredGridLayoutManager.t(new int[staggeredGridLayoutManager.getSpanCount()]);
            com.xunmeng.pinduoduo.mall.filter.h hVar = this.ag;
            hVar.f(hVar.h());
            ba baVar = this.ad;
            if (baVar != null) {
                baVar.c(this.z.m());
            }
            String str = this.S;
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            int i2 = 0;
            if (i != 573532139) {
                if (i != 1065544188) {
                    if (i == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                        c = 1;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_NORMAL")) {
                    c = 2;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
                c = 0;
            }
            if (c != 0) {
                if (t2.length > 0) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.l.b(t2, 0);
                }
                this.z.n(null);
            } else if (t2.length > 0) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(t2, 0) >= 5) {
                    t = this.z.t(com.xunmeng.pinduoduo.aop_defensor.l.b(t2, 0) - 5, com.xunmeng.pinduoduo.aop_defensor.l.b(t2, 0) + 5, null);
                } else {
                    t = this.z.t(0, 20, null);
                }
                List<String> list = t;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    this.O.g(this.M, list, true, false, false, this.E, this.D);
                } else {
                    this.z.n(null);
                }
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.b(t2, 0) + 1;
            }
            MallProductListView mallProductListView = this.y;
            if (mallProductListView != null) {
                mallProductListView.scrollToPosition(i2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        int i2;
        boolean z;
        if (this.z.k()) {
            i2 = 4;
        } else {
            i2 = 8;
        }
        if (i > i2) {
            z = true;
        } else {
            z = false;
        }
        this.R = z;
        com.xunmeng.pinduoduo.mall.b.r rVar = this.ac;
        if (rVar != null) {
            rVar.b(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (this.I == 0) {
            return;
        }
        k();
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073WB", "0");
        MallProductSortFragment mallProductSortFragment = this.M;
        if (mallProductSortFragment != null && mallProductSortFragment.isAdded() && !com.xunmeng.pinduoduo.util.a.d(this.M.getActivity())) {
            this.O.h(this.M, this.z.s());
        }
    }

    public void s() {
        this.y.scrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean u(View view, MotionEvent motionEvent) {
        if (this.z.k() && motionEvent.getAction() == 0) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.A;
            int[] t = staggeredGridLayoutManager.t(new int[staggeredGridLayoutManager.getSpanCount()]);
            if (t.length > 0) {
                this.O.g(this.M, this.z.u(com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0)), false, false, false, this.E, this.D);
            }
        }
        return false;
    }

    public MallProductSortListView(Context context, MallProductSortFragment mallProductSortFragment, String str, String str2, String str3, String str4, String str5, String str6, int i, com.xunmeng.pinduoduo.mall.b.o oVar, com.xunmeng.pinduoduo.mall.b.r rVar, ba baVar, boolean z, com.xunmeng.pinduoduo.mall.entity.p pVar, String str7) {
        super(context);
        this.I = 0;
        this.J = "default";
        this.Q = false;
        this.R = false;
        this.S = "TYPE_PRODUCT_NORMAL";
        this.aa = false;
        this.ag = new com.xunmeng.pinduoduo.mall.filter.h();
        this.D = str2;
        this.E = str3;
        this.L = context;
        this.F = str;
        this.M = mallProductSortFragment;
        this.G = str6;
        this.H = i;
        this.T = str4;
        this.S = str5;
        this.N = oVar;
        this.ac = rVar;
        this.ad = baVar;
        this.V = z;
        this.ab = mallProductSortFragment.b();
        this.W = pVar;
        this.P = str7;
        this.ag.l(com.xunmeng.pinduoduo.mall.c.al.h(str5));
        ai(mallProductSortFragment, str6);
        al();
        a();
    }

    private String am() {
        String uuid = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(uuid)) {
            String replace = uuid.replace("-", com.pushsdk.a.d);
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(replace) > 10) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(replace, 0, 10);
            }
            return replace;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.US, "%010d", Integer.valueOf(new Random().nextInt(Integer.MAX_VALUE)));
    }

    public void l() {
        if (!m()) {
            this.S = "TYPE_PRODUCT_NORMAL";
        } else {
            this.S = this.T;
        }
    }

    public void setParameterCollection(com.xunmeng.pinduoduo.mall.l.e eVar) {
        this.ah = eVar;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public String getOtherListType() {
        return this.S;
    }

    public com.xunmeng.pinduoduo.mall.filter.h getSortPageFilterModel() {
        return this.ag;
    }

    public boolean r() {
        return this.R;
    }

    public boolean t() {
        return this.aa;
    }
}
