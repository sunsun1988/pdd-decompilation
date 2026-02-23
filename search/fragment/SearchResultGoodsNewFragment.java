package com.xunmeng.pinduoduo.search.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_search_common.c.a;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryEntity;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.app_search_common.widgets.CommonSearchWebView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.search.SearchStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.c;
import com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard;
import com.xunmeng.pinduoduo.search.dislikev2.c;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.SpecialQuery;
import com.xunmeng.pinduoduo.search.entity.a;
import com.xunmeng.pinduoduo.search.entity.m_0;
import com.xunmeng.pinduoduo.search.left_brand_bar.c;
import com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView;
import com.xunmeng.pinduoduo.search.sort.a;
import com.xunmeng.pinduoduo.search.switch_address.SelectAddressFragment;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OptionsViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.SearchRequestParamsViewModel;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCloudLayout;
import com.xunmeng.pinduoduo.search.widgets.StopScrollRv;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.BezInterpolator;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchResultGoodsNewFragment extends BaseResultFragment implements View.OnClickListener, com.xunmeng.pinduoduo.fragment_slide.b.a, com.xunmeng.pinduoduo.popup.page.a, c.InterfaceC0821c, be, com.xunmeng.pinduoduo.search.k.n, c.a, com.xunmeng.pinduoduo.search.recharge.internal.c, SearchResultBarView.b, a.InterfaceC0834a, SelectAddressFragment.a {
    public static com.android.efix.a k;
    private final String aC = "grpLiteGroupMounted";
    private String aD;
    private String aE;
    private boolean aF;
    private boolean aG;
    private boolean aH;
    private boolean aI;
    private boolean aJ;
    private int aK;
    private int aL;
    private int aM;
    private int aN;
    private String aO;
    private int aP;
    private int aQ;
    private boolean aR;
    private boolean aS;
    private View aT;
    private StopScrollRv aU;
    private com.xunmeng.pinduoduo.search.decoration.c aV;
    private View aW;
    private com.xunmeng.pinduoduo.search.sort.a aX;
    private com.xunmeng.pinduoduo.search.holder.v aY;
    private SearchStaggeredGridLayoutManager aZ;
    private com.xunmeng.pinduoduo.search.k.j bA;
    private BaseLoadingListAdapter.OnLoadMoreListener bB;
    private BaseLoadingListAdapter.OnBindListener bC;
    private com.xunmeng.pinduoduo.app_search_common.d.g bD;
    private com.xunmeng.pinduoduo.app_search_common.filter.h bE;
    private com.xunmeng.pinduoduo.search.c.b bF;
    private RecyclerView.OnScrollListener bG;
    private com.xunmeng.pinduoduo.search.left_brand_bar.c bH;
    private bg bI;
    private com.xunmeng.pinduoduo.search.c ba;
    private ImpressionTracker bb;
    private com.xunmeng.pinduoduo.search.sort.v bc;
    private com.xunmeng.pinduoduo.search.m.b bd;
    private PopupWindow be;
    private com.xunmeng.pinduoduo.search.m.a bf;
    private MainSearchViewModel bg;
    private com.xunmeng.pinduoduo.search.filter.g bh;
    private EventTrackInfoModel bi;
    private SearchResultApmViewModel bj;
    private SearchRequestController bk;
    private LiveDataBus bl;
    private boolean bm;
    private OptionsViewModel bn;
    private SearchRequestParamsViewModel bo;
    private bf bp;
    private boolean bq;
    private com.xunmeng.pinduoduo.search.entity.b br;
    private boolean bs;
    private boolean bt;
    private int bu;
    private final com.xunmeng.pinduoduo.search.b.b bv;
    private com.xunmeng.pinduoduo.search.k.l bw;
    private Observer<String> bx;
    private a.d by;
    private com.xunmeng.pinduoduo.search.sort.p bz;
    public final com.xunmeng.pinduoduo.search.viewmodel.a l;
    List<String> m;

    private void bJ(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, k, false, 11552).f1422a || bundle == null) {
            return;
        }
        this.aR = bundle.getBoolean("is_immersive");
        if (com.xunmeng.pinduoduo.search.s.o.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KU", "0");
            com.xunmeng.pinduoduo.search.entity.r b = m_0.b(bundle);
            if (b != null && !TextUtils.isEmpty(b.k())) {
                b.h(1);
                SearchRequestController searchRequestController = this.bk;
                if (searchRequestController != null) {
                    searchRequestController.w(b);
                }
            }
            this.aD = bundle.getString("result_source", com.pushsdk.a.d);
            this.aE = bundle.getString("result_last_from", com.pushsdk.a.d);
        }
    }

    private void bK(String str, boolean z, String str2) {
        String str3;
        String sort;
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, k, false, 11562).f1422a && this.bo != null) {
            if (z) {
                this.bh.au(str2);
            } else {
                this.bh.at(str);
            }
            com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
            EventTrackInfoModel eventTrackInfoModel = this.bi;
            if (eventTrackInfoModel != null) {
                str3 = eventTrackInfoModel.h();
            } else {
                str3 = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.search.entity.r ak = e.f(str3).ak(false);
            EventTrackInfoModel eventTrackInfoModel2 = this.bi;
            if (eventTrackInfoModel2 != null) {
                sort = eventTrackInfoModel2.i();
            } else {
                sort = SearchSortType.DEFAULT.sort();
            }
            I(ak.i(sort));
        }
    }

    private void bM(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, k, false, 11569).f1422a) {
            return;
        }
        StopScrollRv stopScrollRv = (StopScrollRv) view.findViewById(R.id.pdd_res_0x7f091328);
        this.aU = stopScrollRv;
        if (stopScrollRv != null) {
            stopScrollRv.setItemAnimator(null);
            this.aU.setRecycledViewPool(com.xunmeng.pinduoduo.search.s.l.a());
            this.aU.addOnScrollListener(new com.xunmeng.pinduoduo.search.c.a());
            this.aU.addOnScrollListener(new com.xunmeng.pinduoduo.app_search_common.g.f());
            this.aU.addOnScrollListener(this.bG);
            if (com.xunmeng.pinduoduo.search.s.u.y()) {
                this.aU.setOverScrollMode(2);
            }
        }
        SearchStaggeredGridLayoutManager searchStaggeredGridLayoutManager = new SearchStaggeredGridLayoutManager(2, 1);
        this.aZ = searchStaggeredGridLayoutManager;
        searchStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        StopScrollRv stopScrollRv2 = this.aU;
        if (stopScrollRv2 != null) {
            stopScrollRv2.setLayoutManager(this.aZ);
            stopScrollRv2.setHasFixedSize(true);
            com.xunmeng.pinduoduo.search.c cVar = new com.xunmeng.pinduoduo.search.c(requireActivity(), stopScrollRv2, this.l, this.bd, this.bj, this, cb(), this, this.bk, this.bI, bN());
            this.ba = cVar;
            cVar.o(this);
            com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
            if (cVar2 != null) {
                SearchRequestController searchRequestController = this.bk;
                if (searchRequestController != null) {
                    cVar2.V(searchRequestController.x());
                }
                cVar2.setPreLoading(true);
                cVar2.y(true);
                cVar2.S(this.bE);
                cVar2.ab(this);
                cVar2.setRecyclerView(stopScrollRv2);
            }
        }
    }

    private c.a bN() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 22795);
        if (c.f1422a) {
            return (c.a) c.b;
        }
        if (!com.xunmeng.pinduoduo.search.s.u.I()) {
            return null;
        }
        return new c.a() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.11
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.search.dislikev2.c.a
            public void a(Goods goods, int i, String str) {
                if (com.android.efix.d.c(new Object[]{goods, new Integer(i), str}, this, b, false, 11409).f1422a) {
                    return;
                }
                SearchResultGoodsNewFragment.this.aD = "10203";
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    SearchResultGoodsNewFragment.this.bi.z(SearchResultGoodsNewFragment.this.aD);
                }
                if (SearchResultGoodsNewFragment.this.bg != null) {
                    SearchResultGoodsNewFragment.this.bg.c(true);
                    SearchResultGoodsNewFragment.this.bg.f(str);
                    SearchResultGoodsNewFragment.this.bg.j(SearchResultGoodsNewFragment.this.aD);
                }
                if (SearchResultGoodsNewFragment.this.aV != null && SearchResultGoodsNewFragment.this.aV.e() != null) {
                    SearchResultGoodsNewFragment.this.aV.e().d(false);
                }
                com.xunmeng.pinduoduo.search.entity.r rVar = new com.xunmeng.pinduoduo.search.entity.r();
                rVar.X(SearchResultGoodsNewFragment.this.aD);
                rVar.J("title_same_search");
                rVar.f(goods.goods_name);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "similar_img_url", str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "detail_gid", goods.goods_id);
                rVar.ag("trans_params", JSONFormatUtils.toJson(hashMap));
                rVar.N(true);
                rVar.H("goods");
                rVar.T(true);
                rVar.t(true);
                SearchResultGoodsNewFragment.this.I(rVar);
            }
        };
    }

    private void bO(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, k, false, 11574).f1422a || view == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074LC", "0");
        this.bj.m();
        CommonSearchWebView commonSearchWebView = (CommonSearchWebView) view.findViewById(R.id.pdd_res_0x7f0914d6);
        if (commonSearchWebView != null) {
            this.aY = new com.xunmeng.pinduoduo.search.holder.v(this, commonSearchWebView);
        }
        this.c = view.findViewById(R.id.pdd_res_0x7f090856);
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074LT", "0");
            return;
        }
        SearchDecoratedBoard a2 = cVar.a();
        this.c = view.findViewById(R.id.pdd_res_0x7f090856);
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = (ScrollingWrapperVerticalView) view.findViewById(R.id.pdd_res_0x7f0914bf);
        this.aT = view.findViewById(R.id.pdd_res_0x7f091c9f);
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof NewBaseResultFragment) && ((NewBaseResultFragment) parentFragment).l()) {
            com.xunmeng.pinduoduo.search.decoration.b.c(view, a2, scrollingWrapperVerticalView, this.aP);
        }
        this.aV.b(this.aR);
        this.aV.c(new SearchDecoratedBoard.a(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ar
            private final SearchResultGoodsNewFragment b;

            @Override // com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard.a
            public void a(int i, int i2) {
                this.b.ah(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (this.c != null) {
            this.c.setOnClickListener(this);
        }
        View findViewById = a2.findViewById(R.id.pdd_res_0x7f0914d2);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = a2.findViewById(R.id.pdd_res_0x7f0909dc);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        bM(view);
        com.xunmeng.pinduoduo.search.r.b bVar = new com.xunmeng.pinduoduo.search.r.b(getContext(), this.aU, this.ba, this.l, this.bh);
        SearchRequestController searchRequestController = this.bk;
        if (searchRequestController != null) {
            bVar.a(searchRequestController.x());
        }
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null) {
            this.bb = new ImpressionTracker(new RecyclerViewTrackableManager(stopScrollRv, this.ba, bVar));
            com.xunmeng.pinduoduo.search.sort.v vVar = new com.xunmeng.pinduoduo.search.sort.v(this.aU, a2, this.l, this.bh, this.aP, cb());
            this.bc = vVar;
            scrollingWrapperVerticalView.setOnScrollChangeListener(vVar);
            this.aU.addOnScrollListener(this.bc);
            ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e44);
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c04a1);
            com.xunmeng.pinduoduo.search.sort.a aVar = new com.xunmeng.pinduoduo.search.sort.a(viewStub.inflate(), this.l, this.bA, this.bc, this.bE, this, this, 0);
            this.aX = aVar;
            com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
            if (cVar2 != null) {
                cVar2.ao(aVar);
            }
            this.bc.h(this.aX);
        }
        com.xunmeng.pinduoduo.search.c cVar3 = this.ba;
        if (cVar3 != null) {
            cVar3.p(this.bc);
            this.ba.X(this.bc);
            this.ba.setOnLoadMoreListener(this.bB);
            this.ba.setOnBindListener(this.bC);
            this.ba.U(this.by);
            this.ba.q(this.bv);
            this.ba.T(new com.xunmeng.pinduoduo.search.k.i(this) { // from class: com.xunmeng.pinduoduo.search.fragment.au
                private final SearchResultGoodsNewFragment b;

                @Override // com.xunmeng.pinduoduo.search.k.i
                public void a(boolean z) {
                    this.b.ag(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.ba.K(new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.av

                /* renamed from: a  reason: collision with root package name */
                private final SearchResultGoodsNewFragment f20225a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20225a.af();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20225a = this;
                }
            });
            this.ba.L(new c.a(this) { // from class: com.xunmeng.pinduoduo.search.fragment.aw
                private final SearchResultGoodsNewFragment b;

                @Override // com.xunmeng.pinduoduo.search.c.a
                public void a(String str) {
                    this.b.ae(str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            this.ba.M(this.bf);
            this.ba.Y(this.bz);
            this.ba.R(this.bF);
            this.ba.W(this.bD);
            this.ba.aa(this.bw);
        }
        StopScrollRv stopScrollRv2 = this.aU;
        if (stopScrollRv2 != null) {
            stopScrollRv2.addItemDecoration(new com.xunmeng.pinduoduo.search.n(this.l, cb()));
            this.aU.setAdapter(this.ba);
        }
        this.bj.s();
        com.xunmeng.pinduoduo.search.left_brand_bar.c cVar4 = new com.xunmeng.pinduoduo.search.left_brand_bar.c((ViewStub) this.rootView.findViewById(R.id.pdd_res_0x7f091e71), this.bc, this, this.l, this.bh);
        this.bH = cVar4;
        this.bh.ay(cVar4);
    }

    private void bP() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11576).f1422a) {
            return;
        }
        this.bh.ag(this.aX);
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
        if (cVar != null) {
            this.bh.ah(cVar.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bQ */
    public void Y() {
        final com.xunmeng.pinduoduo.search.entity.b bVar;
        com.xunmeng.pinduoduo.search.sort.v vVar;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11577).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if ((cVar != null && cVar.al()) || (bVar = this.br) == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        final List<String> d = bVar.d();
        final String c = bVar.c();
        if (activity == null || !getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED) || activity.isFinishing() || !isAdded() || d == null || d.isEmpty() || c == null || c.isEmpty()) {
            return;
        }
        this.aS = false;
        if (this.be == null) {
            PopupWindow popupWindow = new PopupWindow();
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.be = popupWindow;
            popupWindow.setWidth(-1);
            this.be.setHeight(-2);
            com.xunmeng.pinduoduo.search.decoration.c cVar2 = this.aV;
            if (cVar2 != null) {
                this.be.setWidth(cVar2.f() + com.xunmeng.pinduoduo.app_search_common.b.a.s);
            }
            this.be.setClippingEnabled(false);
            this.be.setBackgroundDrawable(new ColorDrawable());
            this.be.setOutsideTouchable(false);
            this.be.setFocusable(false);
            this.be.setAnimationStyle(0);
        }
        Animator animator = null;
        final View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0461, (ViewGroup) null);
        ViewStub viewStub = (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e61);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c04a7);
            viewStub.inflate();
        }
        BubbleShadowView bubbleShadowView = (BubbleShadowView) inflate.findViewById(R.id.pdd_res_0x7f091698);
        if (bubbleShadowView != null) {
            bubbleShadowView.setTriangleShowRatio(0.261f);
        }
        final TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a66);
        final TextView textView3 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0916c8);
        if (com.xunmeng.pinduoduo.search.s.u.D()) {
            textView.setPadding(0, 0, 0, 0);
            textView.setText(R.string.app_search_guess_you_want);
            textView.getLayoutParams().width = (int) Math.ceil(com.xunmeng.pinduoduo.util.ak.a(textView));
            com.xunmeng.pinduoduo.search.s.ab.f(textView2, 8);
            com.xunmeng.pinduoduo.search.s.ab.f(textView3, 8);
        } else {
            com.xunmeng.pinduoduo.search.s.ab.f(textView2, 0);
            com.xunmeng.pinduoduo.search.s.ab.f(textView3, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, bVar.a() + "“");
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, "”" + bVar.b());
            ThreadPool.getInstance().postTaskWithView(inflate, ThreadBiz.Search, "SearchResultGoodsNewFragment#showAfterPayBubble", new Runnable(this, textView2, textView3, c, textView) { // from class: com.xunmeng.pinduoduo.search.fragment.ax

                /* renamed from: a  reason: collision with root package name */
                private final SearchResultGoodsNewFragment f20226a;
                private final TextView b;
                private final TextView c;
                private final String d;
                private final TextView e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20226a.ad(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20226a = this;
                    this.b = textView2;
                    this.c = textView3;
                    this.d = c;
                    this.e = textView;
                }
            });
        }
        inflate.findViewById(R.id.pdd_res_0x7f09268c).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ay

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultGoodsNewFragment f20227a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20227a.ac(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20227a = this;
            }
        });
        SearchTagCloudLayout searchTagCloudLayout = (SearchTagCloudLayout) inflate.findViewById(R.id.pdd_res_0x7f0903b2);
        com.xunmeng.pinduoduo.search.widgets.b bVar2 = new com.xunmeng.pinduoduo.search.widgets.b(getContext(), d);
        EventTrackSafetyUtils.with(getContext()).impr().pageElSn(2605185).appendSafely("req_id", bVar.e()).append("query_list", (Object) new JSONArray((Collection) d)).appendSafely("q_search", (Object) bVar.f()).track();
        searchTagCloudLayout.setAdapter(bVar2);
        searchTagCloudLayout.setItemClickListener(new TagCloudLayout.TagItemClickListener(this, d, bVar) { // from class: com.xunmeng.pinduoduo.search.fragment.az

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultGoodsNewFragment f20228a;
            private final List b;
            private final com.xunmeng.pinduoduo.search.entity.b c;

            @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
            public void onItemClick(int i) {
                this.f20228a.ab(this.b, this.c, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20228a = this;
                this.b = d;
                this.c = bVar;
            }
        });
        this.be.setContentView(inflate);
        inflate.setAlpha(0.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(inflate) { // from class: com.xunmeng.pinduoduo.search.fragment.ba

            /* renamed from: a  reason: collision with root package name */
            private final View f20230a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f20230a.setAlpha(com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue()));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20230a = inflate;
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ScreenUtil.dip2px(-9.0f), 0.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(inflate) { // from class: com.xunmeng.pinduoduo.search.fragment.bb

            /* renamed from: a  reason: collision with root package name */
            private final View f20231a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f20231a.setTranslationY(com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue()));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20231a = inflate;
            }
        });
        com.xunmeng.pinduoduo.search.decoration.c cVar3 = this.aV;
        if (cVar3 == null) {
            return;
        }
        try {
            this.be.showAsDropDown(cVar3.e(), -com.xunmeng.pinduoduo.app_search_common.b.a.m, 0);
        } catch (Exception e) {
            Logger.e("Search.SearchResultGoodsNewFragment", e);
            com.xunmeng.pinduoduo.app_search_common.g.c.a(5773, "SearchResultGoodsNewFragment#showAfterPayBubble" + e.toString());
        }
        if (this.aV.a().getScrollY() != 0 && (vVar = this.bc) != null) {
            animator = vVar.o(0, this.aV.a());
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        animatorSet.setDuration(500L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(BezInterpolator.getInstance().getDefaultInterpolator());
        animatorSet2.setDuration(500L);
        animatorSet2.playTogether(ofFloat, ofFloat2);
        if (animator != null) {
            animatorSet.playSequentially(animator, animatorSet2);
        } else {
            animatorSet.play(animatorSet2);
        }
        animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20199a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f20199a, false, 11405).f1422a) {
                    return;
                }
                super.onAnimationEnd(animator2);
                SearchResultGoodsNewFragment.this.aS = true;
            }
        });
        animatorSet.start();
    }

    private void bR(int i) {
        String str;
        String sort;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11580).f1422a) {
            return;
        }
        int h = this.bf.h();
        int e = this.bf.e();
        if (h >= 0 && i == this.bf.j()) {
            com.xunmeng.pinduoduo.search.entity.r e2 = com.xunmeng.pinduoduo.search.entity.r.e();
            EventTrackInfoModel eventTrackInfoModel = this.bi;
            String str2 = com.pushsdk.a.d;
            if (eventTrackInfoModel != null) {
                str = eventTrackInfoModel.h();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.search.entity.r h2 = e2.f(str).h(this.aN + 1);
            EventTrackInfoModel eventTrackInfoModel2 = this.bi;
            if (eventTrackInfoModel2 != null) {
                sort = eventTrackInfoModel2.i();
            } else {
                sort = SearchSortType.DEFAULT.sort();
            }
            com.xunmeng.pinduoduo.search.entity.r z = h2.i(sort).z(true);
            com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
            if (bVar != null) {
                str2 = bVar.a();
            }
            com.xunmeng.pinduoduo.search.entity.r B = z.R(str2).B(h);
            if (this.bs) {
                B.D(e);
            }
            bW();
            I(B);
        }
    }

    private void bS(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, k, false, 11589).f1422a) {
            return;
        }
        PopupWindow popupWindow = this.be;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        com.xunmeng.pinduoduo.search.left_brand_bar.c cVar = this.bH;
        if (cVar != null) {
            cVar.h();
        }
        this.bl.a("input_checkout", String.class).setValue(str);
    }

    private void bT(com.xunmeng.pinduoduo.search.entity.r rVar) {
        int U;
        String str;
        EventTrackInfoModel eventTrackInfoModel;
        String P;
        int U2;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{rVar}, this, k, false, 11590).f1422a) {
            return;
        }
        View view = this.aW;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        if (rVar == null) {
            return;
        }
        String k2 = rVar.k();
        if (com.xunmeng.pinduoduo.app_search_common.g.m.b(k2)) {
            ToastUtil.showToast(getContext(), ImString.get(R.string.app_search_search_content_empty));
            return;
        }
        int l = rVar.l();
        if (this.bs) {
            if (rVar.y()) {
                U2 = this.bf.h() + 1;
            } else if (l == 1) {
                U2 = 0;
            } else {
                U2 = this.l.U();
            }
            rVar.F(U2);
        }
        if (l == 1) {
            U = 0;
        } else {
            U = this.l.U();
        }
        rVar.ap(U);
        if (this.aV != null) {
            hideSoftInputFromWindow(getContext(), this.aV.e());
        }
        if (rVar.s() && rVar.aj()) {
            if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
                this.bl.a("opt_history_save", SearchHistoryEntity.class).setValue(new SearchHistoryEntity(k2));
            } else {
                this.bl.a("history_save", String.class).setValue(k2);
            }
        }
        if (rVar.M()) {
            MainSearchViewModel mainSearchViewModel = this.bg;
            if (mainSearchViewModel != null && mainSearchViewModel.b()) {
                this.aV.h(k2, 48);
            } else {
                com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
                if (cVar != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(k2, cVar.j())) {
                    this.aV.g(k2);
                }
            }
            if (rVar.S() && (P = rVar.P()) != null && !P.isEmpty()) {
                rVar.f(k2 + " " + P);
                EventTrackInfoModel eventTrackInfoModel2 = this.bi;
                if (eventTrackInfoModel2 != null) {
                    eventTrackInfoModel2.b(k2);
                }
                this.aV.h(P, 2);
            }
        }
        com.xunmeng.pinduoduo.search.decoration.c cVar2 = this.aV;
        if (cVar2 != null) {
            cVar2.i(0);
        }
        this.aO = k2;
        if (rVar.S()) {
            SearchRequestParamsViewModel searchRequestParamsViewModel = this.bo;
            if (searchRequestParamsViewModel != null) {
                searchRequestParamsViewModel.j(rVar.o());
            }
            com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
            if (bVar != null) {
                bVar.i(true);
                this.bd.d(null);
            }
            this.bf.g();
            bW();
            this.bh.M();
            resetPopupManager();
        } else {
            SearchRequestParamsViewModel searchRequestParamsViewModel2 = this.bo;
            if (searchRequestParamsViewModel2 != null) {
                str = searchRequestParamsViewModel2.i();
            } else {
                str = null;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("corrected_sort", str) && com.xunmeng.pinduoduo.aop_defensor.l.R("keyboard_sort", rVar.o())) {
                rVar.p("corrected_sort");
            }
        }
        if (rVar.aj()) {
            this.bh.o().w().clear();
        }
        if (l == 1) {
            bY(rVar.m());
            this.l.b = null;
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            if (l == 1 && !aVar.h()) {
                showLoading(com.pushsdk.a.d, LoadingType.BLACK);
            } else if (this.aX.h()) {
                hideLoading();
            }
        }
        if (this.aF) {
            this.aF = false;
        }
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null && !(stopScrollRv.getAdapter() instanceof com.xunmeng.pinduoduo.search.c)) {
            com.xunmeng.pinduoduo.search.sort.a aVar2 = this.aX;
            if (aVar2 != null) {
                aVar2.F();
            }
            this.aU.swapAdapter(this.ba, false);
            this.aU.setLayoutManager(this.aZ);
            ImpressionTracker impressionTracker = this.bb;
            if (impressionTracker != null && !impressionTracker.isStarted()) {
                this.bb.startTracking();
            }
        }
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(rVar.W())) {
            rVar.X(this.aD);
        }
        Logger.logI("Search.SearchResultGoodsNewFragment", "flip: " + this.l.b, "0");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "flip", this.l.b);
        if (TextUtils.isEmpty(rVar.I()) && (eventTrackInfoModel = this.bi) != null) {
            rVar.J(eventTrackInfoModel.j());
        }
        if (!TextUtils.isEmpty(this.aD)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, this.aD);
        }
        rVar.aa(this.bh.ae());
        if (rVar.ab()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "filter", this.bh.V(rVar));
        }
        if (rVar.ao()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refresh_type", rVar.am() + com.pushsdk.a.d);
        }
        if (this.bs && !rVar.y()) {
            if (l != 1) {
                i = this.l.e() - 1;
            }
            rVar.D(i);
        }
        this.bf.l(hashMap, l);
        SearchRequestController searchRequestController = this.bk;
        if (searchRequestController != null) {
            searchRequestController.o(rVar, hashMap);
        }
        com.xunmeng.pinduoduo.search.c.d.d(hashMap);
    }

    private void bU(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, k, false, 11593).f1422a) {
            return;
        }
        if (!isAdded() && this.ba == null) {
            return;
        }
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.setHasMorePage(false);
            this.ba.stopLoadingMore(false);
            this.ba.H();
        }
        ToastUtil.showCustomToast(str);
    }

    private void bV() {
        com.xunmeng.pinduoduo.search.c cVar;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11579).f1422a || (cVar = this.ba) == null) {
            return;
        }
        int itemCount = cVar.getItemCount();
        this.l.f();
        this.l.X();
        this.ba.notifyItemRangeChanged(0, itemCount);
    }

    private void bW() {
        com.xunmeng.pinduoduo.search.c cVar;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11597).f1422a || (cVar = this.ba) == null) {
            return;
        }
        cVar.setHasMorePage(true);
        this.ba.y(true);
    }

    private void bX(List<com.xunmeng.pinduoduo.search.entity.b.a> list, boolean z) {
        com.xunmeng.pinduoduo.search.c cVar;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11601).f1422a) {
            return;
        }
        if (list != null && (cVar = this.ba) != null) {
            int itemCount = cVar.getItemCount();
            this.l.n(list, z);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
            if (!z && com.xunmeng.pinduoduo.aop_defensor.l.u(list) <= 4) {
                z2 = true;
            }
            cVar2.r(z2);
            this.ba.stopLoadingMore(true);
            this.ba.H();
            if (!z) {
                this.ba.J(-1);
                this.ba.G();
                return;
            }
            if (this.l.af()) {
                this.ba.notifyItemRangeChanged(itemCount - 2, 2);
            } else if (this.l.ag()) {
                this.ba.notifyItemRangeChanged(itemCount - 1, 1);
            }
            this.ba.notifyItemRangeInserted(itemCount, u);
            return;
        }
        bU(ImString.get(R.string.app_search_load_fail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bY(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, k, false, 11606).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = SearchSortType.DEFAULT.sort();
        }
        EventTrackInfoModel eventTrackInfoModel = this.bi;
        if (eventTrackInfoModel != null) {
            eventTrackInfoModel.c(str);
        }
    }

    private JSONArray bZ() throws JSONException {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 22819);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.bh.o().s());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if ((dVar instanceof a.C0422a) && ((a.C0422a) dVar).k) {
                jSONArray.put(com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(dVar)));
            }
        }
        return jSONArray;
    }

    private void cc(SearchResponse searchResponse) {
        if (com.android.efix.d.c(new Object[]{searchResponse}, this, k, false, 11636).f1422a || !com.xunmeng.pinduoduo.search.s.u.R()) {
            return;
        }
        if (searchResponse.isSearch()) {
            com.xunmeng.pinduoduo.search.a.a.b("android_xsearch_common");
            com.xunmeng.pinduoduo.search.a.a.a("android_search_common");
        } else if (searchResponse.isXsearch()) {
            com.xunmeng.pinduoduo.search.a.a.b("android_search_common");
            com.xunmeng.pinduoduo.search.a.a.a("android_xsearch_common");
        }
    }

    private void cd(com.xunmeng.pinduoduo.search.entity.r rVar, SearchResponse searchResponse, boolean z) {
        if (com.android.efix.d.c(new Object[]{rVar, searchResponse, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11638).f1422a) {
            return;
        }
        if (z) {
            O();
            com.xunmeng.pinduoduo.search.sort.v vVar = this.bc;
            if (vVar != null) {
                vVar.r();
            }
        }
        a.C0825a address = searchResponse.getAddress();
        if (address != null) {
            String i = address.i();
            if (!TextUtils.isEmpty(i) && !this.bh.V(rVar).contains(i) && address.e()) {
                address.g(true);
            }
        }
        this.bf.i(searchResponse.getPrefetchGoodsScene());
        this.l.l(rVar, searchResponse);
        if (this.bh.R()) {
            this.bh.L(searchResponse, false);
            com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
            if (aVar != null) {
                aVar.C();
            }
        } else {
            this.bh.N(searchResponse, com.xunmeng.pinduoduo.aop_defensor.l.R(SearchSortType.BRAND_.sort(), rVar.m()), false);
            this.bh.aw(rVar.al());
        }
        com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
        if (bVar != null) {
            bVar.i(true);
        }
        this.bf.g();
        this.l.as(searchResponse);
        com.xunmeng.pinduoduo.search.sort.a aVar2 = this.aX;
        if (aVar2 != null) {
            aVar2.A(true);
            this.aX.B();
            this.aX.N();
        }
        com.xunmeng.pinduoduo.search.entity.v filter = searchResponse.getFilter();
        if (filter != null) {
            List<com.xunmeng.pinduoduo.search.entity.n> c = filter.c();
            com.xunmeng.pinduoduo.search.left_brand_bar.c cVar = this.bH;
            if (cVar != null) {
                cVar.c(c);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.search.left_brand_bar.c cVar2 = this.bH;
        if (cVar2 != null) {
            cVar2.c(null);
        }
    }

    private boolean ce(com.xunmeng.pinduoduo.search.entity.r rVar, SearchResponse searchResponse, Map<String, String> map) {
        String webActivePageUrl;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{rVar, searchResponse, map}, this, k, false, 11641);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (searchResponse != null) {
            if (!TextUtils.isEmpty(searchResponse.getLandingPage())) {
                com.xunmeng.pinduoduo.search.s.j.h(getContext(), searchResponse.getLandingPage(), null, null, false);
                HandlerBuilder.getMainHandler(ThreadBiz.Search).postDelayed("SearchResultGoodsNewFragment#onResponseSuccess", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.at

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchResultGoodsNewFragment f20224a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20224a.X();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20224a = this;
                    }
                }, 100L);
                return true;
            } else if (searchResponse.hasWebLocalPage()) {
                SpecialQuery specialQuery = searchResponse.getSpecialQuery();
                if (specialQuery != null) {
                    String I = rVar.I();
                    if (!TextUtils.isEmpty(I)) {
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_met_track", I);
                        webActivePageUrl = com.xunmeng.pinduoduo.web_url_handler.b.a.s(specialQuery.getWebActivePageUrl(), hashMap);
                    } else {
                        webActivePageUrl = specialQuery.getWebActivePageUrl();
                    }
                    com.xunmeng.pinduoduo.search.holder.v vVar = this.aY;
                    if (vVar != null) {
                        vVar.a(webActivePageUrl);
                    }
                }
                com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
                if (cVar != null) {
                    cVar.k(false, false);
                }
                return true;
            } else {
                com.xunmeng.pinduoduo.search.holder.v vVar2 = this.aY;
                if (vVar2 != null) {
                    vVar2.c();
                }
            }
        }
        return false;
    }

    private void cf(com.xunmeng.pinduoduo.search.entity.r rVar, SearchResponse searchResponse, boolean z) {
        com.xunmeng.pinduoduo.search.sort.v vVar;
        StopScrollRv stopScrollRv;
        boolean z2;
        boolean z3;
        if (!com.android.efix.d.c(new Object[]{rVar, searchResponse, new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11645).f1422a && this.aN == 1) {
            if (com.xunmeng.pinduoduo.search.s.u.i()) {
                this.bh.Q(true);
            } else if (rVar.aj()) {
                this.bh.Q(true);
            }
            this.l.ap(searchResponse.getAddress());
            com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
            if (aVar != null && !aVar.a()) {
                this.aX.K(false);
                if (rVar.u() || this.bh.ai()) {
                    int q = rVar.q();
                    if (q != 1 && q != 8 && q != 4 && q != 16) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
                    if (cVar != null) {
                        if (this.l.B() && !this.aX.a()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        cVar.k(false, z3);
                    }
                    com.xunmeng.pinduoduo.search.sort.v vVar2 = this.bc;
                    if (vVar2 != null) {
                        if (z2) {
                            if (q != 4 && q != 16) {
                                vVar2.j();
                            } else {
                                vVar2.b(true);
                            }
                        } else {
                            vVar2.d();
                        }
                    }
                    this.bh.B(false);
                }
            } else {
                com.xunmeng.pinduoduo.search.sort.a aVar2 = this.aX;
                if (aVar2 != null) {
                    aVar2.K(true);
                }
            }
            if (z && (vVar = this.bc) != null && (stopScrollRv = this.aU) != null) {
                vVar.onScrolled(stopScrollRv, 0, 0);
            }
        }
    }

    private void cg(String str, String str2) {
        Fragment parentFragment;
        Fragment parentFragment2;
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, k, false, 11671).f1422a && com.xunmeng.pinduoduo.search.s.u.l() && (parentFragment = getParentFragment()) != null && (parentFragment2 = parentFragment.getParentFragment()) != null && (parentFragment2 instanceof NewSearchFragment)) {
            Logger.logI("Search.SearchResultGoodsNewFragment", "rn: " + str2 + ", query: " + str, "0");
            NewSearchFragment newSearchFragment = (NewSearchFragment) parentFragment2;
            newSearchFragment.i(str2);
            newSearchFragment.j(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void A(com.xunmeng.pinduoduo.search.entity.r rVar, Exception exc) {
        String exc2;
        if (com.android.efix.d.c(new Object[]{rVar, exc}, this, k, false, 11651).f1422a) {
            return;
        }
        if (exc == null) {
            exc2 = "exception null";
        } else {
            exc2 = exc.toString();
        }
        PLog.logE("Search.SearchResultGoodsNewFragment", exc2, "0");
        com.xunmeng.pinduoduo.search.s.r.b(rVar, "search goods type", exc);
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.L(false);
        }
        com.xunmeng.pinduoduo.app_search_common.d.i n = rVar.n();
        if (n != null) {
            n.a(false);
        }
        if (rVar.l() == 1) {
            showErrorStateView(-1);
            return;
        }
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.stopLoadingMore(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void B(com.xunmeng.pinduoduo.search.entity.r rVar) {
        if (com.android.efix.d.c(new Object[]{rVar}, this, k, false, 11654).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.search.s.o.e() && rVar.q() == 64) {
            rVar.r(0);
        }
        SearchRequestController searchRequestController = this.bk;
        if (searchRequestController != null) {
            searchRequestController.w(rVar);
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.i();
        }
        hideLoading();
        EventTrackInfoModel.p(null);
    }

    @Override // com.xunmeng.pinduoduo.search.sort.a.InterfaceC0834a
    public void C() {
        PopupWindow popupWindow;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11662).f1422a && (popupWindow = this.be) != null) {
            popupWindow.dismiss();
        }
    }

    public void D(String str, String str2, String str3, boolean z, int i) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, k, false, 11581).f1422a) {
            return;
        }
        F(str, str2, str3, true, null, z, i, false);
    }

    public void G(String str, String str2, String str3, boolean z, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), str4}, this, k, false, 11584).f1422a) {
            return;
        }
        H(str, str2, str3, true, null, z, str4);
    }

    public void H(String str, String str2, String str3, boolean z, com.xunmeng.pinduoduo.app_search_common.d.i iVar, boolean z2, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), iVar, new Byte(z2 ? (byte) 1 : (byte) 0), str4}, this, k, false, 11585).f1422a) {
            return;
        }
        I(com.xunmeng.pinduoduo.search.entity.r.e().f(str).i(str2).p(str3).T(z).J(str4).t(z2).j(iVar));
    }

    public void I(com.xunmeng.pinduoduo.search.entity.r rVar) {
        if (com.android.efix.d.c(new Object[]{rVar}, this, k, false, 11586).f1422a || rVar == null) {
            return;
        }
        PopupWindow popupWindow = this.be;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        MainSearchViewModel mainSearchViewModel = this.bg;
        if (mainSearchViewModel != null) {
            mainSearchViewModel.v(rVar.G());
        }
        bT(rVar);
    }

    public void J() {
        com.xunmeng.pinduoduo.search.decoration.c cVar;
        boolean z;
        com.xunmeng.pinduoduo.search.sort.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11604).f1422a && isAdded() && (cVar = this.aV) != null) {
            if (this.l.B() && (aVar = this.aX) != null && !aVar.a()) {
                z = true;
            } else {
                z = false;
            }
            cVar.k(false, z);
        }
    }

    public void O() {
        String str;
        Object h;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11657).f1422a || !com.xunmeng.pinduoduo.search.s.u.P()) {
            return;
        }
        boolean z = this.aI;
        String str2 = com.pushsdk.a.d;
        if (!z) {
            if (!isHidden()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Mt", "0");
                HashMap hashMap = new HashMap();
                if (getActivity() != null) {
                    EventTrackInfoModel eventTrackInfoModel = this.bi;
                    if (eventTrackInfoModel != null) {
                        str = eventTrackInfoModel.h();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "query", str);
                    }
                    SearchRequestParamsViewModel searchRequestParamsViewModel = this.bo;
                    if (searchRequestParamsViewModel != null && (h = com.xunmeng.pinduoduo.aop_defensor.l.h(searchRequestParamsViewModel.b(), "trans_params")) != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "trans_params", h);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "max_exposure_idx", Integer.valueOf(this.bf.h()));
                    com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
                    if (bVar != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "enter_goods_detail_time", Long.valueOf(bVar.c()));
                        String a2 = this.bd.a();
                        String b = this.bd.b();
                        if (!TextUtils.isEmpty(a2)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "enter_goods_id", a2);
                        }
                        if (!TextUtils.isEmpty(b)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_price", b);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", Integer.valueOf(this.bd.g()));
                        EventTrackInfoModel eventTrackInfoModel2 = this.bi;
                        if (eventTrackInfoModel2 != null) {
                            str2 = eventTrackInfoModel2.m();
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rn", str2);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_status", Integer.valueOf(this.aK));
                    }
                }
                PLog.logI("Search.SearchResultGoodsNewFragment", "map" + JSONFormatUtils.toJson(hashMap), "0");
                requestPopupAndShow(hashMap, null);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074MH", "0");
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.be
    public void P() {
        MainSearchViewModel mainSearchViewModel;
        SearchRequestController searchRequestController;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11665).f1422a && this.bq && (mainSearchViewModel = this.bg) != null && mainSearchViewModel.A() && this.bg.p() && (searchRequestController = this.bk) != null && searchRequestController.v() != null) {
            this.bk.v().h(1).Z(com.pushsdk.a.d).an(1);
            I(this.bk.v());
            this.bk.v().an(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, k, false, 11675).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.be
    public boolean R() {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11666);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        MainSearchViewModel mainSearchViewModel = this.bg;
        if (mainSearchViewModel != null && mainSearchViewModel.A()) {
            z = true;
        } else {
            z = false;
        }
        return !hasBecomeVisible() && z && mainSearchViewModel != null && mainSearchViewModel.p();
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.be
    public boolean S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11667);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SearchRequestController searchRequestController = this.bk;
        return searchRequestController == null || searchRequestController.v() == null || !TextUtils.equals(this.bk.v().m(), SearchSortType.DEFAULT.sort());
    }

    @Override // com.xunmeng.pinduoduo.search.sort.a.InterfaceC0834a
    public void U(int i) {
        com.xunmeng.pinduoduo.search.c cVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11663).f1422a && i == 0 && (cVar = this.ba) != null) {
            cVar.aj();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.left_brand_bar.c.a
    public void V(com.xunmeng.pinduoduo.search.entity.n nVar) {
        String str;
        String sort;
        if (com.android.efix.d.c(new Object[]{nVar}, this, k, false, 11668).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
        EventTrackInfoModel eventTrackInfoModel = this.bi;
        if (eventTrackInfoModel != null) {
            str = eventTrackInfoModel.h();
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.search.entity.r f = e.f(str);
        EventTrackInfoModel eventTrackInfoModel2 = this.bi;
        if (eventTrackInfoModel2 != null) {
            sort = eventTrackInfoModel2.i();
        } else {
            sort = SearchSortType.DEFAULT.sort();
        }
        I(f.i(sort).ak(false).r(32).v(true));
    }

    public void W() {
        com.xunmeng.pinduoduo.search.decoration.c cVar;
        LiveDataBus liveDataBus;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11669).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.left_brand_bar.c cVar2 = this.bH;
        if (cVar2 != null) {
            cVar2.h();
        }
        if (com.xunmeng.pinduoduo.search.s.u.r() && (liveDataBus = this.bl) != null) {
            liveDataBus.a("search_result_page_back", String.class).setValue(com.pushsdk.a.d);
        }
        if (this.bg != null && (cVar = this.aV) != null && cVar.e() != null) {
            if (this.bg.b()) {
                this.bg.c(false);
                this.aV.e().h();
            }
            this.aV.e().d(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.c.InterfaceC0821c
    public void a(boolean z, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, k, false, 11673).f1422a) {
            return;
        }
        this.l.A(z);
        HandlerBuilder.getMainHandler(ThreadBiz.Search).post("SearchResultGoodsNewFragment#change", new Runnable() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.15

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20202a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f20202a, false, 11410).f1422a) {
                    return;
                }
                if (SearchResultGoodsNewFragment.this.aV != null) {
                    SearchResultGoodsNewFragment.this.aV.l(z2);
                    SearchResultGoodsNewFragment.this.aV.k(false, SearchResultGoodsNewFragment.this.l.B());
                }
                if (SearchResultGoodsNewFragment.this.bc != null) {
                    SearchResultGoodsNewFragment.this.bc.k();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae(String str) {
        bR(2);
        com.xunmeng.pinduoduo.search.r.z.a(this.bg, this.bk, this.l, this.bh);
        this.bl.a("refresh_sug_data", String.class).setValue("goods");
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11567);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof NewBaseResultFragment) {
            Fragment parentFragment2 = parentFragment.getParentFragment();
            if (parentFragment2 instanceof BaseFragment) {
                return ((BaseFragment) parentFragment2).onBackPressed();
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map<String, Object> map) {
        String str;
        Object h;
        if (!com.android.efix.d.c(new Object[]{map}, this, k, false, 11659).f1422a && getActivity() != null) {
            EventTrackInfoModel eventTrackInfoModel = this.bi;
            String str2 = com.pushsdk.a.d;
            if (eventTrackInfoModel != null) {
                str = eventTrackInfoModel.h();
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "query", str);
            }
            SearchRequestParamsViewModel searchRequestParamsViewModel = this.bo;
            if (searchRequestParamsViewModel != null && (h = com.xunmeng.pinduoduo.aop_defensor.l.h(searchRequestParamsViewModel.b(), "trans_params")) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "trans_params", h);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "max_exposure_idx", Integer.valueOf(this.bf.h()));
            com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
            if (bVar != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "enter_goods_detail_time", Long.valueOf(bVar.c()));
                String a2 = this.bd.a();
                String b = this.bd.b();
                if (!TextUtils.isEmpty(a2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, "enter_goods_id", a2);
                }
                if (!TextUtils.isEmpty(b)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, "goods_price", b);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "idx", Integer.valueOf(this.bd.g()));
                EventTrackInfoModel eventTrackInfoModel2 = this.bi;
                if (eventTrackInfoModel2 != null) {
                    str2 = eventTrackInfoModel2.m();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, "rn", str2);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "pay_status", Integer.valueOf(this.aK));
            PLog.logI("Search.SearchResultGoodsNewFragment", "onRequestPopupParam, where pay_status = " + this.aK, "0");
            this.aK = 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{popupInfoModel}, this, k, false, 11677);
        if (c.f1422a) {
            return (PopupLoadResult) c.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11563);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof NewBaseResultFragment) {
            Fragment parentFragment2 = parentFragment.getParentFragment();
            if ((parentFragment2 instanceof NewSearchFragment) && ((NewSearchFragment) parentFragment2).h() != 2) {
                return false;
            }
        }
        return !this.aI;
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.BaseResultFragment
    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11661);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        EventTrackInfoModel eventTrackInfoModel = this.bi;
        return (eventTrackInfoModel != null && com.xunmeng.pinduoduo.aop_defensor.l.R("1", eventTrackInfoModel.k())) || this.bm;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void hideLoading() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11617).f1422a) {
            return;
        }
        super.hideLoading();
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null) {
            stopScrollRv.setScroll(true);
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.s(false);
        }
        this.bm = false;
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.s(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, k, false, 11568);
        if (c.f1422a) {
            return (View) c.b;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lp", "0");
        this.bj.setFragmentInitViewStartTimeMills();
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0484, viewGroup, false);
        if (com.xunmeng.pinduoduo.search.s.u.Q()) {
            this.aR = com.xunmeng.pinduoduo.search.decoration.b.a(getActivity(), this.rootView, this.l);
        }
        bO(this.rootView);
        bP();
        if (this.bp == null) {
            this.bp = new bf(getContext(), ThreadBiz.Search, "SearchMallResultNewFragment#initView");
        } else {
            ThreadPool.getInstance().removeMainIdleHandler(this.bp);
        }
        ThreadPool.getInstance().addMainIdleHandler(this.bp);
        if (this.bI != null) {
            if (com.xunmeng.pinduoduo.search.s.u.w()) {
                this.bI.d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04a0, viewGroup, false));
                this.bI.b(com.xunmeng.pinduoduo.search.b.a.a(layoutInflater, viewGroup, this.bv));
            }
            this.bI.e(layoutInflater, viewGroup);
        }
        this.bj.setFragmentInitViewEndTimeMills();
        return this.rootView;
    }

    public void n(com.xunmeng.pinduoduo.search.decoration.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, k, false, 11545).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074KA", "0");
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KB", "0");
            return;
        }
        this.aV = cVar;
        SearchResultBarView e = cVar.e();
        if (e != null) {
            e.setOnSearchListener(this);
            e.setOnCameraClickListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        com.xunmeng.pinduoduo.search.entity.r rVar;
        if (com.android.efix.d.c(new Object[]{bundle}, this, k, false, 11558).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (bundle == null) {
            u();
        } else if (com.xunmeng.pinduoduo.search.s.o.e()) {
            SearchRequestController searchRequestController = this.bk;
            if (searchRequestController != null) {
                rVar = searchRequestController.v();
            } else {
                rVar = null;
            }
            if (rVar != null && !TextUtils.isEmpty(rVar.k())) {
                bT(rVar);
                com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
                if (cVar != null) {
                    cVar.g(rVar.k());
                }
            } else {
                bS(com.pushsdk.a.d);
            }
        } else {
            bS(com.pushsdk.a.d);
        }
        SearchRequestController searchRequestController2 = this.bk;
        if (searchRequestController2 != null) {
            searchRequestController2.k(this);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, k, false, 11560).f1422a && i == 10021) {
            com.xunmeng.pinduoduo.search.s.b.d(this, i, i2, intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, k, false, 11547).f1422a) {
            return;
        }
        super.onAttach(context);
        ViewModelProvider of = ViewModelProviders.of((FragmentActivity) context);
        SearchResultApmViewModel searchResultApmViewModel = (SearchResultApmViewModel) of.get(SearchResultApmViewModel.class);
        this.bj = searchResultApmViewModel;
        searchResultApmViewModel.setFragmentAttachedTimeMills();
        this.aP = ScreenUtil.getStatusBarHeight(context);
        com.xunmeng.pinduoduo.search.viewmodel.a.h = GoodsConfig.getPageSize();
        this.aQ = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127);
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof NewBaseResultFragment) {
            this.aR = ((NewBaseResultFragment) parentFragment).l();
        } else {
            this.aR = Build.VERSION.SDK_INT >= 21;
        }
        this.bi = (EventTrackInfoModel) of.get(EventTrackInfoModel.class);
        this.bk = (SearchRequestController) of.get(SearchRequestController.class);
        this.bl = (LiveDataBus) of.get(LiveDataBus.class);
        this.bg = (MainSearchViewModel) of.get(MainSearchViewModel.class);
        this.bo = (SearchRequestParamsViewModel) of.get(SearchRequestParamsViewModel.class);
        this.bn = (OptionsViewModel) of.get(OptionsViewModel.class);
        if (com.xunmeng.pinduoduo.search.s.u.n() && getActivity() != null) {
            this.bI = new bg(getActivity(), this.aQ);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11565).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        ImpressionTracker bL = bL();
        if (z) {
            if (bL != null) {
                bL.startTracking();
            }
            if (this.aV != null) {
                com.xunmeng.pinduoduo.search.decoration.b.b(getActivity(), true ^ this.aV.q());
            }
        } else {
            if (bL != null) {
                bL.stopTracking();
            }
            com.xunmeng.pinduoduo.search.c cVar = this.ba;
            if (cVar != null) {
                cVar.an();
            }
        }
        com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
        if (cVar2 != null) {
            cVar2.aj();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, k, false, 11613).f1422a) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090856) {
            com.xunmeng.pinduoduo.search.sort.v vVar = this.bc;
            if (vVar != null) {
                vVar.q();
            }
        } else if (id != R.id.pdd_res_0x7f0914d2 && id != R.id.pdd_res_0x7f0909dc) {
            if (id == R.id.pdd_res_0x7f0908c3) {
                Map<String, String> track = EventTrackSafetyUtils.with(this).pageElSn(294115).click().track();
                com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
                if (bVar != null) {
                    bVar.i(false);
                }
                com.xunmeng.pinduoduo.search.s.j.f(getActivity(), track);
            }
        } else {
            g(2);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, k, false, 11571).f1422a) {
            return;
        }
        super.onCreate(bundle);
        if (com.xunmeng.pinduoduo.search.s.u.L()) {
            registerEpvTracker();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.getWindow().setSoftInputMode(34);
        }
        q();
        bJ(bundle);
        this.bd = new com.xunmeng.pinduoduo.search.m.b();
        this.bj.setFragmentCreatedTimeMills();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11621).f1422a) {
            return;
        }
        super.onDestroy();
        if (this.bp != null) {
            ThreadPool.getInstance().removeMainIdleHandler(this.bp);
            this.bp = null;
        }
        ImpressionTracker impressionTracker = this.bb;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
        if (bVar != null) {
            bVar.j();
        }
        unRegisterEvent(this.m);
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.ai();
        }
        com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
        if (cVar2 != null) {
            cVar2.af();
        }
        com.xunmeng.pinduoduo.search.a.a.b("android_xsearch_common");
        com.xunmeng.pinduoduo.search.a.a.b("android_search_common");
        this.bl.a("coupon_refresh", String.class).removeObserver(this.bx);
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null) {
            stopScrollRv.setAdapter(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, k, false, 11566).f1422a) {
            return;
        }
        super.onHiddenChanged(z);
        if (z) {
            com.xunmeng.pinduoduo.search.sort.v vVar = this.bc;
            if (vVar != null) {
                vVar.d();
            }
            com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
            if (aVar != null) {
                aVar.e();
            }
            resetPopupManager();
            com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
            if (bVar != null) {
                bVar.l();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11543).f1422a) {
            return;
        }
        super.onPause();
        com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
        if (bVar != null) {
            bVar.h();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{message0}, this, k, false, 11608).f1422a) {
            return;
        }
        String str = message0.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2084549663:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "checkout_close_checkout_dialog")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -2008640565:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1641389364:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "message_pay_result")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -667104719:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.FAVORITE_CHANED)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 375367116:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "grpLiteGroupMounted")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                if (this.aG) {
                    if (message0.payload.optInt("is_success") == 1) {
                        SearchRequestController searchRequestController = this.bk;
                        if (searchRequestController != null) {
                            I(searchRequestController.v());
                        }
                        this.aG = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (message0.payload.optInt("type") == 0 && this.aG) {
                    SearchRequestController searchRequestController2 = this.bk;
                    if (searchRequestController2 != null) {
                        I(searchRequestController2.v());
                    }
                    this.aG = false;
                    return;
                }
                return;
            case 2:
                this.aH = true;
                return;
            case 3:
                try {
                    Object obj = message0.payload.get("extra");
                    if (obj instanceof PayResultInfo) {
                        if (((PayResultInfo) obj).getPayResult() == 1) {
                            z = true;
                        }
                    }
                } catch (JSONException e) {
                    PLog.e("Search.SearchResultGoodsNewFragment", e);
                }
                if (z) {
                    this.aK = 1;
                    return;
                }
                return;
            case 4:
                if (message0.payload == null || this.bn == null || this.aV == null || !isVisible()) {
                    return;
                }
                if (message0.payload.optBoolean("isClose")) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Ma", "0");
                    ThreadPool.getInstance().uiTaskDelayWithView(this.aV.a(), ThreadBiz.Search, "SearchResultGoodsNewFragment#H5_PAYMENT_WINDOWS_STATUS_CHANGED", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.as

                        /* renamed from: a  reason: collision with root package name */
                        private final SearchResultGoodsNewFragment f20223a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f20223a.Y();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20223a = this;
                        }
                    }, 100L);
                    return;
                }
                OptionsViewModel optionsViewModel = this.bn;
                if (optionsViewModel != null && optionsViewModel.f()) {
                    this.br = null;
                    com.xunmeng.pinduoduo.search.s.h.a(this.aO, message0.payload.optString("goodsId"), new CMTCallback<com.xunmeng.pinduoduo.search.entity.b>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.13

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20200a;

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: c */
                        public void onResponseSuccess(int i, com.xunmeng.pinduoduo.search.entity.b bVar) {
                            if (!com.android.efix.d.c(new Object[]{new Integer(i), bVar}, this, f20200a, false, 11401).f1422a && SearchResultGoodsNewFragment.this.isAdded() && bVar != null) {
                                SearchResultGoodsNewFragment.this.br = bVar;
                            }
                        }
                    });
                    return;
                }
                return;
            case 5:
                if (message0.payload != null && !TextUtils.isEmpty(message0.payload.optString("goods_id"))) {
                    message0.payload.optInt("type", -1);
                    return;
                }
                return;
            case 6:
                ca(message0);
                return;
            default:
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        com.xunmeng.pinduoduo.search.m.b bVar;
        if (com.android.efix.d.c(new Object[0], this, k, false, 11564).f1422a) {
            return;
        }
        super.onResume();
        if (this.bi != null && com.xunmeng.pinduoduo.aop_defensor.l.R(SearchSortType.DEFAULT.sort(), this.bi.i()) && (bVar = this.bd) != null && bVar.k(this.aH)) {
            bR(1);
        }
        this.aI = false;
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.am(this.aH);
        }
        com.xunmeng.pinduoduo.search.m.b bVar2 = this.bd;
        if (bVar2 != null) {
            bVar2.e(false);
        }
        this.aH = false;
        this.bj.setFragmentResumedTimeMills();
        if (this.aJ) {
            this.aJ = false;
            if (com.aimi.android.common.auth.b.K() && getErrorStateView().getState() == ErrorState.INVALID_LOG) {
                getErrorStateView().updateState(ErrorState.NONE);
                SearchRequestController searchRequestController = this.bk;
                if (searchRequestController != null) {
                    I(searchRequestController.v());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11619).f1422a) {
            return;
        }
        if (getErrorStateView().getState() == ErrorState.INVALID_LOG && !com.aimi.android.common.auth.b.K()) {
            this.aJ = true;
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(getContext());
            return;
        }
        SearchRequestController searchRequestController = this.bk;
        if (searchRequestController != null) {
            I(searchRequestController.v());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, k, false, 11556).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_immersive", this.aR);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074L8\u0005\u0007%b", "0", Boolean.valueOf(com.xunmeng.pinduoduo.search.s.o.e()));
        if (com.xunmeng.pinduoduo.search.s.o.e()) {
            SearchRequestController searchRequestController = this.bk;
            if (searchRequestController != null) {
                m_0.a(bundle, searchRequestController.v());
            }
            bundle.putString("result_source", this.aD);
            bundle.putString("result_last_from", this.aE);
        }
    }

    public void p() {
        com.xunmeng.pinduoduo.search.m.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11550).f1422a && (bVar = this.bd) != null) {
            bVar.d(null);
        }
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, k, false, 11554).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList(7);
        this.m = arrayList;
        arrayList.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        this.m.add(BotMessageConstants.APP_GO_TO_BACK);
        this.m.add(BotMessageConstants.CAPTCHA_AUTH_VERIFY_RES);
        this.m.add("message_pay_result");
        this.m.add("grpLiteGroupMounted");
        this.m.add("onOrderCreatedEvent");
        this.m.add("checkout_close_checkout_dialog");
        registerEvent(this.m);
    }

    public void r(String str, boolean z, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, k, false, 11561).f1422a) {
            return;
        }
        bK(str, z, str2);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.b
    public void s(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, k, false, 11587).f1422a) {
            return;
        }
        bS(str);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, k, false, 11595).f1422a) {
            return;
        }
        if (!isAdded() && this.ba == null) {
            return;
        }
        super.showErrorStateView(i);
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.setHasMorePage(false);
            this.ba.stopLoadingMore(false);
            this.ba.H();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void showLoading(String str, LoadingType loadingType) {
        if (com.android.efix.d.c(new Object[]{str, loadingType}, this, k, false, 11615).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.s(true);
        }
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null) {
            stopScrollRv.setScroll(false);
        }
        this.bm = true;
        RecyclerView.Adapter K = K();
        if (K != null && this.aY != null && K.getItemCount() <= 1 && !this.aG && !this.aY.b()) {
            loadingType = LoadingType.TRANSPARENT;
        }
        super.showLoading(str, loadingType);
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null) {
            cVar.s(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, k, false, 11674).f1422a) {
            return;
        }
        j(map);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportPopup() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, k, false, 11655);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.search.s.u.P();
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.SearchResultBarView.b
    public void t(String str, com.xunmeng.pinduoduo.search.search_bar.l lVar) {
        int c;
        String str2;
        boolean z;
        EventTrackInfoModel eventTrackInfoModel;
        String i;
        if (com.android.efix.d.c(new Object[]{str, lVar}, this, k, false, 11588).f1422a) {
            return;
        }
        if (lVar == null) {
            c = -1;
        } else {
            c = lVar.c();
        }
        if (com.xunmeng.pinduoduo.app_search_common.g.m.b(str)) {
            ToastUtil.showToast(getContext(), ImString.get(R.string.app_search_search_content_empty));
            return;
        }
        String o = EventTrackInfoModel.o();
        MainSearchViewModel mainSearchViewModel = this.bg;
        String str3 = com.pushsdk.a.d;
        if (mainSearchViewModel != null) {
            str2 = mainSearchViewModel.C().c();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.search.r.c.b(this, str, "manual", o, "0", str2, null);
        EventTrackInfoModel eventTrackInfoModel2 = this.bi;
        if (eventTrackInfoModel2 != null) {
            eventTrackInfoModel2.d("manual");
        }
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
        if (cVar != null) {
            cVar.h(str, 1);
        }
        if (!com.xunmeng.pinduoduo.search.search_bar.l.g(c)) {
            z = true;
        } else {
            if (lVar != null && lVar.c() == 8) {
                this.bh.ak(lVar.a());
            }
            z = false;
        }
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.e();
        }
        StopScrollRv stopScrollRv = this.aU;
        if (stopScrollRv != null && (stopScrollRv.getAdapter() instanceof com.xunmeng.pinduoduo.search.c)) {
            com.xunmeng.pinduoduo.app_search_common.g.h.b(getContext(), null, -1, IEventTrack.Op.CLICK);
        }
        EventTrackInfoModel eventTrackInfoModel3 = this.bi;
        if (eventTrackInfoModel3 != null) {
            str3 = eventTrackInfoModel3.h();
        }
        com.xunmeng.pinduoduo.search.c.d.b(str3);
        if (z || (eventTrackInfoModel = this.bi) == null) {
            i = SearchSortType.DEFAULT.sort();
        } else {
            i = eventTrackInfoModel.i();
        }
        F(str, i, "keyboard_sort", z, null, false, -1, false);
    }

    public void u() {
        Bundle arguments;
        MainSearchViewModel mainSearchViewModel;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11572).f1422a && (arguments = getArguments()) != null) {
            this.aD = arguments.getString(Consts.PAGE_SOURCE);
            String string = arguments.getString("search_key");
            String string2 = arguments.getString("trans_params");
            if (com.xunmeng.pinduoduo.app_search_common.g.m.c(string)) {
                this.aO = string;
                this.aE = arguments.getString("search_from");
                if (this.aV != null) {
                    hideSoftInputFromWindow(getContext(), this.aV.e());
                }
                bW();
                showLoading(com.pushsdk.a.d, LoadingType.BLACK);
                MainSearchViewModel mainSearchViewModel2 = this.bg;
                if (mainSearchViewModel2 != null) {
                    if (mainSearchViewModel2.p()) {
                        if (com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
                            this.bl.a("opt_history_save", SearchHistoryEntity.class).setValue(new SearchHistoryEntity(string));
                        } else {
                            this.bl.a("history_save", String.class).setValue(string);
                        }
                    }
                    this.bg.v("goods");
                }
            }
            if ((getParentFragment() instanceof NewBaseResultFragment) && arguments.getBoolean("is_init")) {
                if (arguments.getBoolean("is_first")) {
                    if (this.aV != null && (mainSearchViewModel = this.bg) != null && mainSearchViewModel.b()) {
                        this.aV.h(string, 48);
                        return;
                    }
                    String string3 = arguments.getString("sug_suffix");
                    com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
                    if (cVar != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(string, cVar.j())) {
                        this.aV.g(string);
                    }
                    if (string3 != null && !string3.isEmpty()) {
                        this.aV.h(string3, 2);
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.search.entity.r rVar = new com.xunmeng.pinduoduo.search.entity.r();
                rVar.X(this.aD);
                rVar.f(string);
                rVar.N(true);
                rVar.H("goods");
                rVar.T(true);
                rVar.t(true);
                rVar.ag("trans_params", string2);
                I(rVar);
            }
        }
    }

    public void v() {
        PopupWindow popupWindow;
        if (!com.android.efix.d.c(new Object[0], this, k, false, 11573).f1422a && (popupWindow = this.be) != null) {
            popupWindow.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void z(int i, com.xunmeng.pinduoduo.search.entity.r rVar, HttpError httpError) {
        String error_msg;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), rVar, httpError}, this, k, false, 11648).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.s.r.a(rVar, "search goods type", httpError, i);
        com.xunmeng.pinduoduo.search.sort.a aVar = this.aX;
        if (aVar != null) {
            aVar.L(false);
        }
        if (httpError == null) {
            error_msg = com.pushsdk.a.d;
        } else {
            error_msg = httpError.getError_msg();
        }
        if (error_msg == null) {
            error_msg = "Http error content is null.";
        }
        PLog.logI("Search.SearchResultGoodsNewFragment", error_msg, "0");
        com.xunmeng.pinduoduo.app_search_common.d.i n = rVar.n();
        if (n != null) {
            n.a(false);
        }
        if (httpError != null) {
            i2 = httpError.getError_code();
        }
        boolean a2 = com.xunmeng.pinduoduo.search.s.m.a(i, i2);
        this.aG = a2;
        if (a2) {
            i = i2;
        }
        showErrorStateView(i);
    }

    private void ca(Message0 message0) {
        SearchResultEntity searchResultEntity;
        JSONObject jSONObject;
        if (com.android.efix.d.c(new Object[]{message0}, this, k, false, 11612).f1422a || !this.l.aP() || !com.xunmeng.pinduoduo.search.s.u.A() || message0.payload == null) {
            return;
        }
        String optString = message0.payload.optString("goods_id");
        if (optString.isEmpty() || !com.xunmeng.pinduoduo.aop_defensor.l.R(optString, this.l.aL())) {
            return;
        }
        int aM = this.l.aM();
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        JSONArray jSONArray = null;
        if (cVar != null) {
            searchResultEntity = cVar.z(aM);
        } else {
            searchResultEntity = null;
        }
        if (searchResultEntity == null) {
            return;
        }
        try {
            jSONObject = new JSONObject(message0.payload.optString("sku_data"));
            try {
                jSONArray = new JSONArray(message0.payload.optString("all_sku_ids"));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("all_sku_ids", jSONArray);
            jSONObject2.put("sku_info", jSONObject);
            jSONObject2.put("goods_id", optString);
            jSONObject2.put("selected_filter", bZ());
            jSONObject2.put("filter_version", 1);
        } catch (JSONException unused3) {
        }
        com.xunmeng.pinduoduo.search.s.h.b(getContext(), jSONObject2.toString(), new com.xunmeng.pinduoduo.search.p.a() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.14

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20201a;

            @Override // com.xunmeng.pinduoduo.search.p.a
            public void c(JSONArray jSONArray2) {
                if (!com.android.efix.d.c(new Object[]{jSONArray2}, this, f20201a, false, 11404).f1422a && SearchResultGoodsNewFragment.this.ba != null) {
                    SearchResultGoodsNewFragment.this.ba.au(jSONArray2);
                }
            }

            @Override // com.xunmeng.pinduoduo.search.p.a
            public void d(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
                if (!com.android.efix.d.c(new Object[]{list}, this, f20201a, false, 11408).f1422a && SearchResultGoodsNewFragment.this.ba != null) {
                    SearchResultGoodsNewFragment.this.ba.av(list);
                }
            }
        });
    }

    private int cb() {
        if (this.aR) {
            return this.aQ + this.aP;
        }
        return this.aQ;
    }

    public void E(String str, String str2, String str3, boolean z, com.xunmeng.pinduoduo.app_search_common.d.i iVar, boolean z2, int i, boolean z3, String str4) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), iVar, new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0), str4}, this, k, false, 11582).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.entity.r j = com.xunmeng.pinduoduo.search.entity.r.e().f(str).i(str2).p(str3).T(z).L(i).t(z2).d(str4).j(iVar);
        if (z3) {
            j.N(true);
        }
        I(j);
    }

    public void F(String str, String str2, String str3, boolean z, com.xunmeng.pinduoduo.app_search_common.d.i iVar, boolean z2, int i, boolean z3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), iVar, new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, k, false, 11583).f1422a) {
            return;
        }
        E(str, str2, str3, z, iVar, z2, i, z3, null);
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void T(int i, com.xunmeng.pinduoduo.search.entity.r rVar, SearchResponse searchResponse, Map<String, String> map, com.xunmeng.pinduoduo.basekit.http.c.a aVar) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        MainSearchViewModel mainSearchViewModel;
        if (com.android.efix.d.c(new Object[]{new Integer(i), rVar, searchResponse, map, aVar}, this, k, false, 11624).f1422a || !isAdded()) {
            return;
        }
        if (this.ba != null && rVar.l() == 1) {
            this.ba.aq();
        }
        if (searchResponse != null) {
            i2 = searchResponse.getOrg();
        } else {
            i2 = 0;
        }
        this.bu = i2;
        h(i2);
        com.xunmeng.pinduoduo.search.sort.a aVar2 = this.aX;
        if (aVar2 != null) {
            aVar2.L(false);
        }
        if (rVar.l() == 1 && (mainSearchViewModel = this.bg) != null) {
            mainSearchViewModel.h();
        }
        if (ce(rVar, searchResponse, map)) {
            return;
        }
        bY(rVar.m());
        String k2 = rVar.k();
        boolean S = rVar.S();
        boolean y = rVar.y();
        EventTrackInfoModel eventTrackInfoModel = this.bi;
        if (eventTrackInfoModel != null) {
            eventTrackInfoModel.b(k2);
        }
        this.aN = rVar.l();
        EventTrackInfoModel eventTrackInfoModel2 = this.bi;
        if (eventTrackInfoModel2 != null) {
            if (!rVar.ac()) {
                str = "0";
            } else {
                str = "1";
            }
            eventTrackInfoModel2.e(str);
        }
        if (S) {
            bV();
            com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
            if (bVar != null) {
                bVar.l();
            }
        }
        if (rVar.al()) {
            this.l.az(true);
        }
        if (searchResponse != null) {
            boolean a2 = com.xunmeng.pinduoduo.search.s.m.a(i, searchResponse.getError_code());
            this.aG = a2;
            if (a2) {
                int i3 = this.aN;
                if (i3 > 1) {
                    this.aN = i3 - 1;
                }
                showErrorStateView(searchResponse.getError_code());
                return;
            }
        }
        com.xunmeng.pinduoduo.app_search_common.d.i n = rVar.n();
        if (n != null) {
            n.a(true);
        }
        if (searchResponse == null) {
            bU(ImString.get(R.string.error_network_slow));
            return;
        }
        if (rVar.l() == 1) {
            this.l.aO(searchResponse.getSupportFeat());
        }
        com.xunmeng.pinduoduo.search.c cVar = this.ba;
        if (cVar != null && !cVar.C()) {
            z = false;
        } else {
            z = true;
        }
        this.bs = searchResponse.isXsearch();
        cc(searchResponse);
        boolean enablePriceChange = searchResponse.enablePriceChange();
        this.bq = enablePriceChange;
        if (enablePriceChange) {
            if (this.bt) {
                this.bt = false;
                this.bl.a("coupon_refresh", String.class).d(this.bx);
            }
            com.xunmeng.pinduoduo.search.c cVar2 = this.ba;
            if (cVar2 != null) {
                cVar2.ae();
            }
        }
        dismissErrorStateView();
        if (this.bi != null) {
            String rn = searchResponse.getRn();
            cg(k2, rn);
            this.bi.f(rn);
        }
        this.l.F(k2);
        this.l.C(rVar.ab());
        List<com.xunmeng.pinduoduo.search.entity.b.a> items = searchResponse.getItems();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(items);
        if (this.aN == 1) {
            cd(rVar, searchResponse, S);
        }
        com.xunmeng.pinduoduo.search.c cVar3 = this.ba;
        if (y && (cVar3 == null || !this.bf.k(searchResponse.getExposureExtIdx(), u, this.l, cVar3, this.bs))) {
            items.clear();
        } else {
            Logger.logI("Search.SearchResultGoodsNewFragment", "update flip: " + searchResponse.getFlip(), "0");
            this.l.b = searchResponse.getFlip();
        }
        if (this.aN != 1 && this.l.Y() != searchResponse.getQueryMode()) {
            com.xunmeng.pinduoduo.search.c cVar4 = this.ba;
            z2 = false;
            if (cVar4 != null) {
                cVar4.setHasMorePage(false);
                this.ba.H();
            }
        } else {
            z2 = false;
            this.l.m(this.aN == 1, rVar.m(), items, searchResponse);
            com.xunmeng.pinduoduo.search.c cVar5 = this.ba;
            if (cVar5 != null) {
                if (!searchResponse.isLastPage() && (!items.isEmpty() || y)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                cVar5.setHasMorePage(z3);
            }
            bX(items, this.aN != 1);
        }
        this.bj.d(this.l.ae());
        this.bj.k();
        cf(rVar, searchResponse, z);
        MainSearchViewModel mainSearchViewModel2 = this.bg;
        if (mainSearchViewModel2 != null) {
            mainSearchViewModel2.H(searchResponse.getRefererParams());
        }
        if (rVar.S() && !com.xunmeng.pinduoduo.aop_defensor.l.R("waist", rVar.I())) {
            z2 = true;
        }
        com.xunmeng.pinduoduo.search.r.c.f(getContext(), searchResponse, z2, map, aVar == null ? null : aVar.f8749a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(List list, com.xunmeng.pinduoduo.search.entity.b bVar, int i) {
        String sort;
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && this.aS) {
            com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
            if (cVar != null) {
                cVar.g((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
            }
            EventTrackInfoModel eventTrackInfoModel = this.bi;
            if (eventTrackInfoModel != null) {
                eventTrackInfoModel.d("suggestion_after_deal");
            }
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            EventTrackInfoModel eventTrackInfoModel2 = this.bi;
            if (eventTrackInfoModel2 != null) {
                sort = eventTrackInfoModel2.i();
            } else {
                sort = SearchSortType.DEFAULT.sort();
            }
            G(str, sort, "opt", true, null);
            EventTrackSafetyUtils.with(getContext()).click().pageElSn(2605188).append("target_query", (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).append("req_id", bVar.e()).appendSafely("q_search", (Object) bVar.f()).track();
            PopupWindow popupWindow = this.be;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(View view) {
        if (this.aS) {
            EventTrackSafetyUtils.with(getContext()).click().pageElSn(2605190).track();
            PopupWindow popupWindow = this.be;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad(TextView textView, TextView textView2, String str, TextView textView3) {
        int i;
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
        if (cVar == null) {
            return;
        }
        CharSequence ellipsize = TextUtils.ellipsize(str, textView3.getPaint(), ((cVar.f() - textView.getMeasuredWidth()) - textView2.getMeasuredWidth()) - ScreenUtil.dip2px(54.0f), TextUtils.TruncateAt.END);
        if (ellipsize.toString().startsWith("【")) {
            i = com.xunmeng.pinduoduo.search.d.b.i;
        } else {
            i = 0;
        }
        textView3.setPadding(-i, 0, 0, 0);
        textView3.getLayoutParams().width = ((int) Math.ceil(com.xunmeng.pinduoduo.util.ak.b(textView3, ellipsize.toString()))) - i;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ellipsize);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af() {
        com.xunmeng.pinduoduo.search.m.b bVar = this.bd;
        if (bVar != null) {
            bVar.i(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(boolean z) {
        String str;
        EventTrackInfoModel eventTrackInfoModel = this.bi;
        if (eventTrackInfoModel != null) {
            if (z) {
                str = "1";
            } else {
                str = "0";
            }
            eventTrackInfoModel.l(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(int i, int i2) {
        com.xunmeng.pinduoduo.search.decoration.c cVar = this.aV;
        if (cVar != null) {
            cVar.d(i);
            this.aV.p(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(int i, int i2) {
        this.aL = Math.max(this.aL, i);
        int max = Math.max(this.aM, i2);
        this.aM = max;
        com.xunmeng.pinduoduo.search.c.d.c(this.aL, max, com.xunmeng.pinduoduo.search.c.c.a().c());
    }

    public SearchResultGoodsNewFragment() {
        com.xunmeng.pinduoduo.search.viewmodel.a aVar = new com.xunmeng.pinduoduo.search.viewmodel.a();
        this.l = aVar;
        this.aF = true;
        this.aG = false;
        this.aH = false;
        this.aI = true;
        this.aJ = false;
        this.aK = 0;
        this.aL = 0;
        this.aM = 0;
        this.aN = 1;
        this.aO = com.pushsdk.a.d;
        this.aS = false;
        this.bf = new com.xunmeng.pinduoduo.search.m.a();
        this.bh = aVar.J();
        this.bm = false;
        this.bt = true;
        this.bv = new com.xunmeng.pinduoduo.search.b.b() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.1
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.search.b.b
            public void a(String str, String str2, int i, com.xunmeng.pinduoduo.search.b.c cVar) {
                String sort;
                if (!com.android.efix.d.c(new Object[]{str, str2, new Integer(i), cVar}, this, b, false, 11362).f1422a && com.xunmeng.pinduoduo.app_search_common.g.m.c(str2)) {
                    com.xunmeng.pinduoduo.search.r.c.h(SearchResultGoodsNewFragment.this, str, str2, cVar);
                    if (SearchResultGoodsNewFragment.this.bi != null) {
                        SearchResultGoodsNewFragment.this.bi.d("qc");
                    }
                    if (SearchResultGoodsNewFragment.this.aV != null) {
                        SearchResultGoodsNewFragment.this.aV.g(str2);
                    }
                    SearchResultGoodsNewFragment searchResultGoodsNewFragment = SearchResultGoodsNewFragment.this;
                    if (searchResultGoodsNewFragment.bi != null) {
                        sort = SearchResultGoodsNewFragment.this.bi.i();
                    } else {
                        sort = SearchSortType.DEFAULT.sort();
                    }
                    searchResultGoodsNewFragment.D(str2, sort, "corrected_sort", true, -1);
                }
            }
        };
        this.bw = new com.xunmeng.pinduoduo.search.k.l() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20203a;

            @Override // com.xunmeng.pinduoduo.search.k.l
            public void c(int i, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f20203a, false, 11413).f1422a) {
                    return;
                }
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    SearchResultGoodsNewFragment.this.bi.d("no_result_suggestion");
                }
                SearchResultGoodsNewFragment.this.bh.B(true);
                if (SearchResultGoodsNewFragment.this.aV != null) {
                    SearchResultGoodsNewFragment.this.aV.g(str);
                }
                SearchResultGoodsNewFragment.this.D(str, SearchSortType.DEFAULT.sort(), "rec_sort", false, i);
            }
        };
        this.bx = new Observer<String>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20204a;

            @Override // android.arch.lifecycle.Observer
            /* renamed from: c */
            public void onChanged(String str) {
                if (!com.android.efix.d.c(new Object[]{str}, this, f20204a, false, 11363).f1422a && com.xunmeng.pinduoduo.util.x.c(SearchResultGoodsNewFragment.this) && SearchResultGoodsNewFragment.this.ba != null) {
                    SearchResultGoodsNewFragment.this.ba.priceInfoChangeListener();
                }
            }
        };
        this.by = new a.d() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.3
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.app_search_common.c.a.d
            public void a(MidHintEntity.a aVar2, int i, int i2, int i3, MidHintEntity midHintEntity) {
                String str;
                String sort;
                int i4;
                JsonElement jsonElement;
                boolean z = true;
                if (com.android.efix.d.c(new Object[]{aVar2, new Integer(i), new Integer(i2), new Integer(i3), midHintEntity}, this, b, false, 11388).f1422a) {
                    return;
                }
                String str2 = aVar2.b;
                String str3 = null;
                if (i3 != 3 && i3 != 7) {
                    if (i3 != 4 && i3 != 10) {
                        if (SearchResultGoodsNewFragment.this.aV != null) {
                            SearchResultGoodsNewFragment.this.aV.h(str2, 2);
                            str = SearchResultGoodsNewFragment.this.aV.j();
                        } else {
                            str = null;
                        }
                    } else {
                        if (SearchResultGoodsNewFragment.this.aV != null) {
                            SearchResultGoodsNewFragment.this.aV.g(str2);
                        }
                        str = str2;
                    }
                    SearchResultGoodsNewFragment.this.bY(SearchSortType.DEFAULT.sort());
                } else {
                    SearchResultGoodsNewFragment.this.bh.am(aVar2);
                    if (SearchResultGoodsNewFragment.this.aV != null) {
                        SearchResultGoodsNewFragment.this.aV.h(str2, 8);
                    }
                    str = null;
                    z = false;
                }
                if (TextUtils.isEmpty(str)) {
                    if (SearchResultGoodsNewFragment.this.bi != null) {
                        str = SearchResultGoodsNewFragment.this.bi.h();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                }
                JsonElement jsonElement2 = aVar2.f;
                if (com.xunmeng.pinduoduo.app_search_common.g.m.c(str)) {
                    MidHintEntity ap = SearchResultGoodsNewFragment.this.bh.ap();
                    if (ap != null && ap.getItemList().contains(aVar2)) {
                        i4 = 850312;
                    } else {
                        i4 = 97699;
                    }
                    EventTrackSafetyUtils.Builder appendSafely = EventTrackSafetyUtils.with(SearchResultGoodsNewFragment.this).pageElSn(i4).append("waist_query", str2).append("idx", i).append("waist_query_pos", i2).append("waist_type", i3).append("waist_pro_id", aVar2.f7784a).append("search_type", "goods").append("industry_label", str2).appendSafely("p_search", (Object) midHintEntity.getpSearch());
                    if (i4 == 97699) {
                        jsonElement = jsonElement2;
                    } else {
                        jsonElement = null;
                    }
                    appendSafely.appendSafely("q_search", (Object) jsonElement).appendSafely("query_list", midHintEntity.getQueryList()).click().track();
                }
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    SearchResultGoodsNewFragment.this.bi.d("waist");
                }
                SearchResultGoodsNewFragment searchResultGoodsNewFragment = SearchResultGoodsNewFragment.this;
                if (searchResultGoodsNewFragment.bi != null) {
                    sort = SearchResultGoodsNewFragment.this.bi.i();
                } else {
                    sort = SearchSortType.DEFAULT.sort();
                }
                String str4 = sort;
                String str5 = SearchResultGoodsNewFragment.this.aE;
                if (jsonElement2 != null) {
                    str3 = jsonElement2.toString();
                }
                searchResultGoodsNewFragment.E(str, str4, str5, z, null, false, i2, false, str3);
            }
        };
        this.bz = new com.xunmeng.pinduoduo.search.sort.p() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20205a;

            @Override // com.xunmeng.pinduoduo.search.sort.p
            public void b(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f20205a, false, 11372).f1422a) {
                    return;
                }
                if (SearchResultGoodsNewFragment.this.aX != null && SearchResultGoodsNewFragment.this.aX.itemView.getVisibility() != 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchResultGoodsNewFragment.this.aX.itemView, 0);
                }
                if (SearchResultGoodsNewFragment.this.aV != null && SearchResultGoodsNewFragment.this.bc != null) {
                    SearchResultGoodsNewFragment.this.bc.n(SearchResultGoodsNewFragment.this.aV.a().getScrollY());
                }
            }

            @Override // com.xunmeng.pinduoduo.search.sort.p
            public void c(View view) {
            }
        };
        this.bA = new com.xunmeng.pinduoduo.search.k.j() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.5
            public static com.android.efix.a d;

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void a(String str, com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                String sort;
                String str2;
                if (com.android.efix.d.c(new Object[]{str, iVar}, this, d, false, 11377).f1422a) {
                    return;
                }
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    sort = SearchResultGoodsNewFragment.this.bi.i();
                } else {
                    sort = SearchSortType.DEFAULT.sort();
                }
                if (TextUtils.equals(sort, str)) {
                    return;
                }
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    str2 = SearchResultGoodsNewFragment.this.bi.h();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r j = e.f(str2).i(str).r(1).ak(false).j(iVar);
                if (SearchResultGoodsNewFragment.this.bH != null) {
                    SearchResultGoodsNewFragment.this.bH.h();
                }
                SearchResultGoodsNewFragment.this.I(j);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void b(com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                if (com.android.efix.d.c(new Object[]{iVar}, this, d, false, 11386).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.search.k.k.a(this, iVar);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.d.c
            public void c() {
                if (!com.android.efix.d.c(new Object[0], this, d, false, 11385).f1422a && SearchResultGoodsNewFragment.this.ba != null) {
                    SearchResultGoodsNewFragment.this.ba.aj();
                }
            }

            @Override // com.xunmeng.pinduoduo.search.k.j
            public void e(int i, com.xunmeng.pinduoduo.app_search_common.d.i iVar) {
                String str;
                String sort;
                if (com.android.efix.d.c(new Object[]{new Integer(i), iVar}, this, d, false, 11381).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    str = SearchResultGoodsNewFragment.this.bi.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r f = e.f(str);
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    sort = SearchResultGoodsNewFragment.this.bi.i();
                } else {
                    sort = SearchSortType.DEFAULT.sort();
                }
                SearchResultGoodsNewFragment.this.I(f.i(sort).j(iVar).ak(false).r(i).v(SearchResultGoodsNewFragment.this.bh.ai()));
            }
        };
        this.bB = new BaseLoadingListAdapter.OnLoadMoreListener() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20206a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void onLoadMore() {
                if (!com.android.efix.d.c(new Object[0], this, f20206a, false, 11380).f1422a && SearchResultGoodsNewFragment.this.bk != null) {
                    SearchResultGoodsNewFragment.this.bk.v().h(SearchResultGoodsNewFragment.this.aN + 1);
                    SearchResultGoodsNewFragment.this.bk.v().T(false);
                    SearchResultGoodsNewFragment.this.bk.v().ak(false);
                    SearchResultGoodsNewFragment.this.bk.v().z(false);
                    SearchResultGoodsNewFragment searchResultGoodsNewFragment = SearchResultGoodsNewFragment.this;
                    searchResultGoodsNewFragment.I(searchResultGoodsNewFragment.bk.v());
                }
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void tellLoadMoreScene(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f20206a, false, 11384).f1422a) {
                    return;
                }
                BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
            }
        };
        this.bC = new BaseLoadingListAdapter.OnBindListener() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20207a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
            public void onBind(RecyclerView.Adapter adapter, int i) {
                if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, f20207a, false, 11383).f1422a) {
                    return;
                }
                if (i > 20) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchResultGoodsNewFragment.this.c, 0);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(SearchResultGoodsNewFragment.this.c, 8);
                }
            }
        };
        this.bD = new com.xunmeng.pinduoduo.app_search_common.d.g() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.8
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.app_search_common.d.g
            public void a(int i) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.e f;
                String str;
                String sort;
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 11392).f1422a || (f = SearchResultGoodsNewFragment.this.bh.f(i)) == null) {
                    return;
                }
                if (SearchResultGoodsNewFragment.this.aX != null && SearchResultGoodsNewFragment.this.aX.t()) {
                    SearchResultGoodsNewFragment.this.bh.B(true);
                }
                f.h(false);
                boolean isSelected = f.isSelected();
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    str = SearchResultGoodsNewFragment.this.bi.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r f2 = e.f(str);
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    sort = SearchResultGoodsNewFragment.this.bi.i();
                } else {
                    sort = SearchSortType.DEFAULT.sort();
                }
                SearchResultGoodsNewFragment.this.I(f2.i(sort).r(16).ak(false).v(SearchResultGoodsNewFragment.this.bh.ai()));
                EventTrackSafetyUtils.with(SearchResultGoodsNewFragment.this).pageElSn(97038).append("check", isSelected ? 1 : 0).append("promotion", f.d).click().track();
                if (SearchResultGoodsNewFragment.this.ba != null) {
                    SearchResultGoodsNewFragment.this.ba.ah();
                }
            }
        };
        this.bE = new com.xunmeng.pinduoduo.app_search_common.filter.h() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.9
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.app_search_common.filter.h
            public void a(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
                String str;
                String sort;
                if (com.android.efix.d.c(new Object[]{dVar}, this, b, false, 11394).f1422a) {
                    return;
                }
                SearchResultGoodsNewFragment.this.bh.B(true);
                com.xunmeng.pinduoduo.search.entity.r e = com.xunmeng.pinduoduo.search.entity.r.e();
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    str = SearchResultGoodsNewFragment.this.bi.h();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.search.entity.r f = e.f(str);
                if (SearchResultGoodsNewFragment.this.bi != null) {
                    sort = SearchResultGoodsNewFragment.this.bi.i();
                } else {
                    sort = SearchSortType.DEFAULT.sort();
                }
                SearchResultGoodsNewFragment.this.I(f.i(sort).p(SearchResultGoodsNewFragment.this.aE).T(false).L(-1).t(true).r(4));
            }
        };
        this.bF = new com.xunmeng.pinduoduo.search.c.b(this) { // from class: com.xunmeng.pinduoduo.search.fragment.aq
            private final SearchResultGoodsNewFragment b;

            @Override // com.xunmeng.pinduoduo.search.c.b
            public void a(int i, int i2) {
                this.b.ai(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        this.bG = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchResultGoodsNewFragment.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20198a;

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f20198a, false, 11397).f1422a) {
                    return;
                }
                super.onScrolled(recyclerView, i, i2);
                if (SearchResultGoodsNewFragment.this.be != null) {
                    SearchResultGoodsNewFragment.this.be.dismiss();
                }
                if (SearchResultGoodsNewFragment.this.aZ != null) {
                    int H = SearchResultGoodsNewFragment.this.aZ.H();
                    int findFirstVisibleItemPosition = SearchResultGoodsNewFragment.this.aZ.findFirstVisibleItemPosition();
                    if (SearchResultGoodsNewFragment.this.ba != null && H >= SearchResultGoodsNewFragment.this.ba.O()) {
                        SearchResultGoodsNewFragment.this.bF.a(SearchResultGoodsNewFragment.this.ba.getDataPosition(H), 0);
                    }
                    if (SearchResultGoodsNewFragment.this.ba != null) {
                        SearchResultGoodsNewFragment.this.ba.ap(i, i2);
                        if (findFirstVisibleItemPosition >= SearchResultGoodsNewFragment.this.ba.O()) {
                            SearchResultGoodsNewFragment.this.l.G((H - findFirstVisibleItemPosition) + 1);
                        } else {
                            SearchResultGoodsNewFragment.this.l.G((SearchResultGoodsNewFragment.this.ba.getDataPosition(H) - findFirstVisibleItemPosition) + 1);
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void X() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void w(int i, com.xunmeng.pinduoduo.search.entity.r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map) {
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void x(int i, com.xunmeng.pinduoduo.search.entity.r rVar, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map) {
    }

    public void o(View view) {
        this.aW = view;
    }

    @Override // com.xunmeng.pinduoduo.search.k.n
    public void y(com.xunmeng.pinduoduo.search.entity.r rVar) {
    }

    private ImpressionTracker bL() {
        return this.bb;
    }

    public RecyclerView.Adapter K() {
        return this.ba;
    }

    @Override // com.xunmeng.pinduoduo.search.recharge.internal.c
    public RecyclerView L() {
        return this.aU;
    }

    @Override // com.xunmeng.pinduoduo.search.recharge.internal.c
    public View M() {
        return this.aT;
    }

    @Override // com.xunmeng.pinduoduo.search.recharge.internal.c
    public boolean N() {
        return this.aR;
    }

    @Override // com.xunmeng.pinduoduo.search.fragment.BaseResultFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return false;
    }
}
