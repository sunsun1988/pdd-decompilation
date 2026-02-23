package com.xunmeng.pinduoduo.mall.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.b.ba;
import com.xunmeng.pinduoduo.mall.b.be;
import com.xunmeng.pinduoduo.mall.bg;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.az;
import com.xunmeng.pinduoduo.mall.entity.h;
import com.xunmeng.pinduoduo.mall.t.d;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mall.widget.MallStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallProductPageView extends MallTabPageView implements BottomRecTitanPushListener, BaseLoadingListAdapter.OnLoadMoreListener, com.xunmeng.pinduoduo.mall.a.h {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17893a;
    private WeakReference<BaseFragment> aH;
    private int aI;
    private int aJ;
    private String aK;
    private String aL;
    private String aM;
    private GoodsCategoryEntity aN;
    private String aO;
    private String aP;
    private String aQ;
    private String aR;
    private String aS;
    private String aT;
    private String aU;
    private String aV;
    private int aW;
    private int aX;
    private boolean aY;
    private final List<Integer> aZ;
    private int bA;
    private boolean bB;
    private boolean bC;
    private String bD;
    private com.xunmeng.pinduoduo.mall.entity.p bE;
    private boolean bF;
    private ba bG;
    private RecyclerView.OnScrollListener bH;
    private View.OnTouchListener bI;
    private a.InterfaceC0597a bJ;
    private boolean bK;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a ba;
    private String bb;
    private String bc;
    private com.xunmeng.pinduoduo.mall.entity.g bd;
    private int be;
    private boolean bf;
    private boolean bg;
    private String bh;
    private com.xunmeng.pinduoduo.mall.filter.h bi;
    private StaggeredGridLayoutManager bj;
    private com.xunmeng.pinduoduo.mall.b.c bk;
    private com.xunmeng.pinduoduo.mall.a.l bl;
    private TextView bm;
    private TextView bn;
    private RelativeLayout bo;
    private LinearLayout bp;
    private com.xunmeng.pinduoduo.mall.h.b bq;
    private ErrorStateView br;
    private View bs;
    private ViewGroup bt;
    private boolean bu;
    private a bv;
    private String bw;
    private boolean bx;
    private BottomRecPriceInfoTitan by;
    private int bz;
    public boolean g;
    public com.xunmeng.pinduoduo.mall.o.f h;
    public RecyclerView i;
    public boolean j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(200L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.ab

                /* renamed from: a  reason: collision with root package name */
                private final MallProductPageView.a f17918a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f17918a.b(valueAnimator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17918a = this;
                }
            });
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.a.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    MallProductPageView.this.bx = false;
                }
            });
            ofFloat.start();
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(ValueAnimator valueAnimator) {
            FragmentActivity activity;
            float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
            Fragment fragment = (Fragment) MallProductPageView.this.aH.get();
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                if (fragment.isAdded() || !com.xunmeng.pinduoduo.util.a.d(activity)) {
                    if (MallProductPageView.this.h != null && MallProductPageView.this.h.b) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) MallProductPageView.this.h.f17816a.getLayoutParams();
                        layoutParams.bottomMargin = (int) (ScreenUtil.dip2px(33.0f) * d);
                        if (d == 1.0f) {
                            MallProductPageView.this.h.u(8);
                            layoutParams.bottomMargin = 0;
                        }
                        MallProductPageView.this.h.f17816a.setLayoutParams(layoutParams);
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) MallProductPageView.this.bm.getLayoutParams();
                    layoutParams2.bottomMargin = (int) (ScreenUtil.dip2px(33.0f) * d);
                    if (d == 1.0f) {
                        MallProductPageView.this.bm.setVisibility(8);
                        layoutParams2.bottomMargin = 0;
                    }
                    MallProductPageView.this.bm.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public static String T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f17893a, true, 9873);
        if (c.f1422a) {
            return (String) c.b;
        }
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

    private void bL() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9809).f1422a) {
            return;
        }
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(new WeakReference(this));
        this.by = bottomRecPriceInfoTitan;
        bottomRecPriceInfoTitan.d();
    }

    private void bM(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9811).f1422a && !TextUtils.isEmpty(str)) {
            this.bx = true;
            try {
                this.bw = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optString("new_store_date");
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private void bN() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9812).f1422a) {
            return;
        }
        this.ba = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(100000, 50);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bO */
    public void aB() {
        float f;
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9828).f1422a) {
            return;
        }
        View findViewByPosition = this.bj.findViewByPosition(this.bA);
        LinearLayout linearLayout = this.bp;
        if (findViewByPosition != null) {
            f = Math.max(findViewByPosition.getTop(), 0);
        } else {
            f = 0.0f;
        }
        linearLayout.setTranslationY(f);
    }

    private void bP(GoodsCategoryEntity goodsCategoryEntity, String str) {
        if (com.android.efix.d.c(new Object[]{goodsCategoryEntity, str}, this, f17893a, false, 9848).f1422a) {
            return;
        }
        bQ(false, goodsCategoryEntity, str);
    }

    private void bQ(boolean z, GoodsCategoryEntity goodsCategoryEntity, String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), goodsCategoryEntity, str}, this, f17893a, false, 9849).f1422a || this.bl == null || this.bk == null) {
            return;
        }
        int i = this.aI + 1;
        az azVar = null;
        if (i == 1) {
            if (this.g && this.bK) {
                this.bK = false;
                String str3 = this.aV;
                if (TextUtils.isEmpty(str3)) {
                    str3 = T();
                }
                this.bE.s(str3);
            } else {
                this.bE.s(T());
            }
            this.bk.E(this.bE.r());
            this.aM = null;
            this.bF = false;
            this.bk.g = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_goods", this.bD)) {
            az.a k = new az.a().b(this.bE.r()).c(i).d(goodsCategoryEntity).e(str).f(this.aP).g(this.aX).h(this.aQ).i(this.aR).j(this.bJ).k(this.aS);
            if (this.aY) {
                str2 = this.aT;
            } else {
                str2 = com.pushsdk.a.d;
            }
            azVar = k.l(str2).n(this.aY).m(this.aZ).o(this.bk.M()).p(this.bk.N()).u(this.bi.k()).t(this.bi.d()).x(this.bE).a(this.aK).y();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("discount_region", this.bD)) {
            azVar = new az.a().b(this.bE.r()).e(str).c(i).v(this.bD).x(this.bE).w(this.bE.b()).y();
        }
        az azVar2 = azVar;
        if (azVar2 != null) {
            this.bl.d(azVar2, z, this.bF, this.bk.aC(), this.aM, this);
        }
    }

    private void bR(boolean z, int i) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, f17893a, false, 9852).f1422a) {
            return;
        }
        if (z && i < 4 && this.bk.aB().isEmpty()) {
            onLoadMore();
        } else {
            r(true);
        }
    }

    private void bS(MallPageGoods mallPageGoods) {
        List<MallGoods> list;
        if (com.android.efix.d.c(new Object[]{mallPageGoods}, this, f17893a, false, 9853).f1422a || !com.xunmeng.pinduoduo.mall.c.s.P() || !com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.bh) || (list = mallPageGoods.goods_list) == null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        if (u > 3) {
            u = 3;
        }
        for (int i = 0; i < u; i++) {
            String str = ((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).hd_url;
            if (!TextUtils.isEmpty(str)) {
                GlideUtils.with(this.aE).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).listener(this.bk).preload();
            }
        }
    }

    private void bT(boolean z, MallPageGoods mallPageGoods) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallPageGoods}, this, f17893a, false, 9861).f1422a || !z) {
            return;
        }
        this.bi.a(mallPageGoods.getFilterBarsInfo());
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.bs, 0);
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (cVar != null) {
            cVar.Z(this.h);
        }
        com.xunmeng.pinduoduo.mall.o.f fVar = this.h;
        if (fVar != null) {
            fVar.j(this.bi);
            if (this.h.d != null) {
                MallFragment mallFragment = getMallFragment();
                if (mallFragment != null && !com.xunmeng.pinduoduo.aop_defensor.p.g(mallFragment.bW.a()) && com.xunmeng.pinduoduo.mall.c.s.aP()) {
                    mallFragment.bW.c(new d.a(this) { // from class: com.xunmeng.pinduoduo.mall.view.y

                        /* renamed from: a  reason: collision with root package name */
                        private final MallProductPageView f17958a;

                        @Override // com.xunmeng.pinduoduo.mall.t.d.b
                        public void e() {
                            this.f17958a.ah();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17958a = this;
                        }

                        @Override // com.xunmeng.pinduoduo.mall.t.d.b
                        public void d(Object obj, Object obj2) {
                            com.xunmeng.pinduoduo.mall.t.e.a(this, obj, obj2);
                        }
                    });
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073V3", "0");
                    com.xunmeng.pinduoduo.mall.widget.f.j(this.aH.get(), this.i, this.aK, this.h.d, true);
                }
            }
            this.h.b = true;
        }
    }

    private void bU() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9871).f1422a) {
            return;
        }
        if (!this.bu && this.bl != null && com.xunmeng.pinduoduo.aop_defensor.l.R("mall_goods", this.bD)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073Vw", "0");
            this.bu = true;
            int i = this.aJ + 1;
            if (i == 1) {
                String T = T();
                this.aU = T;
                this.bk.F(T);
            }
            this.bl.f(new h.a().a(this.aK).b(this.aL).d(this.aQ).c(i).f(this.aU).e(this.aS).h(this.bE).g(this.ba).i());
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073Vv", "0");
    }

    private ErrorStateView bV(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, f17893a, false, 9885);
        if (c.f1422a) {
            return (ErrorStateView) c.b;
        }
        ErrorStateView errorStateView = null;
        if (view != null) {
            errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        }
        if (errorStateView != null) {
            errorStateView.setNetworkOffInfoIconOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Router.build("error_info").go(MallProductPageView.this.aE);
                }
            });
            errorStateView.setOnRetryListener(new OnRetryListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.z

                /* renamed from: a  reason: collision with root package name */
                private final MallProductPageView f17959a;

                @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
                public void onRetry() {
                    this.f17959a.ag();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17959a = this;
                }
            });
        }
        return errorStateView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MallFragment getMallFragment() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9889);
        if (c.f1422a) {
            return (MallFragment) c.b;
        }
        WeakReference<BaseFragment> weakReference = this.aH;
        if (weakReference != null) {
            BaseFragment baseFragment = weakReference.get();
            if (baseFragment instanceof MallFragment) {
                return (MallFragment) baseFragment;
            }
            return null;
        }
        return null;
    }

    public void A(CustomMallInfo customMallInfo, String str) {
        if (com.android.efix.d.c(new Object[]{customMallInfo, str}, this, f17893a, false, 9838).f1422a) {
            return;
        }
        this.bk.G(customMallInfo, str);
    }

    public void D() {
        com.xunmeng.pinduoduo.mall.o.f fVar;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9839).f1422a && (fVar = this.h) != null) {
            fVar.p(true);
        }
    }

    public void E() {
        com.xunmeng.pinduoduo.mall.o.f fVar;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9840).f1422a && (fVar = this.h) != null) {
            fVar.p(false);
        }
    }

    public RecyclerView.ViewHolder F(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17893a, false, 9843);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return this.i.findViewHolderForAdapterPosition(i);
    }

    public void G() {
        this.bu = false;
    }

    public void I(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f17893a, false, 9844).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.aP = com.xunmeng.pinduoduo.aop_defensor.r.e(str);
        }
        this.aX = i;
    }

    public void K(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9846).f1422a) {
            return;
        }
        bQ(z, this.aN, this.aO);
    }

    public void L() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9847).f1422a) {
            return;
        }
        this.aI = 0;
        this.aY = true;
        K(true);
    }

    public void M(final boolean z, MallPageGoods mallPageGoods) {
        WeakReference<BaseFragment> weakReference;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallPageGoods}, this, f17893a, false, 9855).f1422a) {
            return;
        }
        this.bB = true;
        if (mallPageGoods != null && (weakReference = this.aH) != null && weakReference.get() != null && this.aH.get().isAdded() && !this.bC) {
            if (mallPageGoods.goods_list != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.u(mallPageGoods.goods_list);
            } else {
                i = 0;
            }
            p(z);
            bT(z, mallPageGoods);
            if (z && i == 0) {
                this.bk.O();
                com.xunmeng.pinduoduo.mall.a.l lVar = this.bl;
                if (lVar != null) {
                    lVar.j(2000L);
                    return;
                }
                return;
            }
            this.aI = mallPageGoods.getPageNum();
            this.aO = mallPageGoods.getSortType();
            this.aM = mallPageGoods.cardNumTotal;
            com.xunmeng.pinduoduo.mall.a.l lVar2 = this.bl;
            if (lVar2 != null) {
                lVar2.i(this.aO, this.bi.d());
            }
            GoodsCategoryEntity categoryEntity = mallPageGoods.getCategoryEntity();
            if (z && categoryEntity != null) {
                this.aN = categoryEntity;
            }
            if (this.aY && !this.aZ.isEmpty()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aZ, 0));
                if (b != 0 && i <= 1) {
                    this.bk.am(b);
                } else if (!TextUtils.isEmpty(this.bh) && !com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.bh)) {
                    this.bk.an(this.bh);
                }
            }
            if (z) {
                bS(mallPageGoods);
            }
            this.bk.ac(mallPageGoods.isFoldGoodsListFlag());
            this.bk.U(mallPageGoods.getSortType(), mallPageGoods.isInit());
            GoodsCategoryEntity goodsCategoryEntity = this.aN;
            if (goodsCategoryEntity != null) {
                this.bk.X(goodsCategoryEntity.getCategory_id());
            }
            this.bk.V(z, mallPageGoods.getPrioritySortInfos());
            if (!this.bF) {
                if (!mallPageGoods.isHasMore() && mallPageGoods.hasUnsupportedShippingGoods) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.bF = z4;
            }
            this.bk.L(this.bF, mallPageGoods.foldUnsupportedShippingGoodsText, mallPageGoods.isHasMore(), mallPageGoods.goods_list, this.aZ, z, mallPageGoods.getFoldGoodsListIdx(), mallPageGoods.getMallCardList());
            this.bk.setOnBindListener(new BaseLoadingListAdapter.OnBindListener(this, z) { // from class: com.xunmeng.pinduoduo.mall.view.x

                /* renamed from: a  reason: collision with root package name */
                private final MallProductPageView f17957a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
                public void onBind(RecyclerView.Adapter adapter, int i2) {
                    this.f17957a.ai(this.b, adapter, i2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17957a = this;
                    this.b = z;
                }
            });
            if (this.bk.ao()) {
                O(this.bk.ar(0, Math.min(i, 20), mallPageGoods.goods_list), false, z, true);
            }
            if (this.aY) {
                this.aY = false;
                this.be = mallPageGoods.getFocusPos();
                if (z && this.bg) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.bf = z3;
            }
            com.xunmeng.pinduoduo.mall.a.l lVar3 = this.bl;
            if (lVar3 != null && this.bf) {
                if (this.be <= 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lVar3.k(false);
                com.xunmeng.pinduoduo.mall.c.e eVar = new com.xunmeng.pinduoduo.mall.c.e(getContext(), this.be);
                if (z2) {
                    eVar.u(1);
                } else {
                    eVar.u(this.bk.az(this.be));
                }
                this.bj.startSmoothScroll(eVar);
                this.bl.j(5000L);
            }
            bR(z, i);
        }
    }

    public void N() {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9856).f1422a && (cVar = this.bk) != null) {
            cVar.B();
        }
    }

    public void O(List<String> list, boolean z, boolean z2, boolean z3) {
        com.xunmeng.pinduoduo.mall.a.l lVar;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9862).f1422a && (lVar = this.bl) != null) {
            lVar.e(list, z, z2, z3);
        }
    }

    public void P(be beVar, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9864).f1422a) {
            return;
        }
        this.bk.al(beVar, z, z2, z3);
    }

    public void Q(boolean z, boolean z2) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9866).f1422a) {
            return;
        }
        this.bk.ag(z);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (z) {
            if (z2) {
                i = MallCombinedOrderView.g;
            } else {
                i = MallCombinedOrderView.f;
            }
            layoutParams.bottomMargin = i;
        } else {
            layoutParams.bottomMargin = 0;
        }
        this.i.setLayoutParams(layoutParams);
    }

    public void R(boolean z, MallCombinedOrderView mallCombinedOrderView) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallCombinedOrderView}, this, f17893a, false, 9868).f1422a || mallCombinedOrderView == null) {
            return;
        }
        boolean E = mallCombinedOrderView.E();
        boolean z2 = mallCombinedOrderView.y.b;
        this.bk.ag(z);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (z2) {
            if (mallCombinedOrderView.y.c) {
                if (E) {
                    i2 = MallCombinedOrderView.g;
                } else {
                    i2 = MallCombinedOrderView.f;
                }
                layoutParams.bottomMargin = i2;
            } else {
                layoutParams.bottomMargin = MallCombinedOrderView.b;
            }
        } else if (z) {
            if (E) {
                i = MallCombinedOrderView.g;
            } else {
                i = MallCombinedOrderView.f;
            }
            layoutParams.bottomMargin = i;
        } else {
            layoutParams.bottomMargin = 0;
        }
        this.i.setLayoutParams(layoutParams);
    }

    public void S(int i, com.xunmeng.pinduoduo.mall.entity.j jVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{new Integer(i), jVar}, this, f17893a, false, 9872).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (i == 1) {
            z = true;
        }
        cVar.Q(jVar, z);
        this.aJ = i;
        r(true);
    }

    public void U(Map<String, PriceInfo> map, boolean z) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9879).f1422a && (cVar = this.bk) != null) {
            cVar.at(map, z);
        }
    }

    public void V(List<String> list, boolean z) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9880).f1422a && (cVar = this.bk) != null) {
            cVar.au(list, z);
        }
    }

    public void W(List<String> list) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{list}, this, f17893a, false, 9881).f1422a && (cVar = this.bk) != null) {
            cVar.av(list);
        }
    }

    public void aa(int i) {
        ErrorStateView errorStateView;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17893a, false, 9882).f1422a && (errorStateView = this.br) != null) {
            errorStateView.setVisibility(0);
            if (NetworkDowngradeManager.e().h()) {
                Logger.logI("MallProductPageView", "showErrorStateView(), new year down grade, errorCode = " + i, "0");
                this.br.updateState(ErrorState.DOWN_GRADE);
            } else if (!com.aimi.android.common.util.j.l(this.aE)) {
                this.br.updateState(ErrorState.NETWORK_OFF);
            } else if (i == 54001) {
                this.br.updateState(ErrorState.RISK);
            } else if (i == 700001) {
                this.br.updateState(ErrorState.FUSING);
            } else if (i == -1) {
                this.br.updateState(ErrorState.NETWORK_OFF);
            } else {
                this.br.updateState(ErrorState.FAILED);
            }
        }
    }

    public void ab() {
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9883).f1422a && this.bt != null && com.xunmeng.pinduoduo.mall.c.s.aY()) {
            this.j = true;
            this.bt.setVisibility(0);
            MallFragment mallFragment = getMallFragment();
            if (mallFragment != null && mallFragment.bT == this) {
                mallFragment.V.setVisibility(8);
            }
            GlideUtils.with(getContext()).load("https://pfile.pddpic.com/galerie-go/maidong/d9e5b9c1-2dbc-4771-9009-dc0b387b018e.png.slim.png").diskCacheStrategy(DiskCacheStrategy.SOURCE).atMost().imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into((ImageView) this.bt.findViewById(R.id.pdd_res_0x7f0915e3));
            View findViewById = this.bt.findViewById(R.id.pdd_res_0x7f09183e);
            if (findViewById != null) {
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        MallFragment mallFragment2 = MallProductPageView.this.getMallFragment();
                        if (mallFragment2 != null) {
                            mallFragment2.cc();
                        }
                    }
                });
            }
        }
    }

    public void ac() {
        ErrorStateView errorStateView;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9884).f1422a && (errorStateView = this.br) != null) {
            errorStateView.setVisibility(8);
        }
    }

    public void ad() {
        com.xunmeng.pinduoduo.mall.o.f fVar;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9886).f1422a && (fVar = this.h) != null) {
            fVar.m();
        }
    }

    public void ae(com.xunmeng.pinduoduo.mall.filter.f fVar) {
        com.xunmeng.pinduoduo.mall.o.f fVar2;
        if (!com.android.efix.d.c(new Object[]{fVar}, this, f17893a, false, 9888).f1422a && (fVar2 = this.h) != null) {
            fVar2.l(fVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.a.h
    public void b(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9874).f1422a) {
            return;
        }
        this.aI = 0;
        this.aO = str;
        bP(this.aN, str);
    }

    @Override // com.xunmeng.pinduoduo.mall.a.h
    public void c() {
        WeakReference<BaseFragment> weakReference;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9876).f1422a && (weakReference = this.aH) != null) {
            BaseFragment baseFragment = weakReference.get();
            if (baseFragment instanceof MallFragment) {
                ((MallFragment) baseFragment).ce();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.a.h
    public void d(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9875).f1422a) {
            return;
        }
        this.aI = 0;
        bP(this.aN, this.aO);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public void d(WeakReference<BaseFragment> weakReference) {
        if (com.android.efix.d.c(new Object[]{weakReference}, this, f17893a, false, 9813).f1422a) {
            return;
        }
        this.aC = new com.xunmeng.pinduoduo.mall.q.e(weakReference, this.bj, this.bk);
        this.aD = new ImpressionTracker(this.aC);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public void e(boolean z) {
        RecyclerView recyclerView;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9824).f1422a && !z && (recyclerView = this.i) != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public void f(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9858).f1422a) {
            return;
        }
        super.f(z);
        if (z) {
            com.xunmeng.pinduoduo.mall.o.f fVar = this.h;
            if (fVar != null) {
                fVar.q();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.mall.o.f fVar2 = this.h;
        if (fVar2 != null) {
            fVar2.r();
        }
    }

    public String getCurrentListType() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9834);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.bk.ap();
    }

    public int[] getFirstVisibleItemPosition() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9842);
        if (c.f1422a) {
            return (int[]) c.b;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.bj;
        return staggeredGridLayoutManager.t(new int[staggeredGridLayoutManager.getSpanCount()]);
    }

    public a getPageTipRunnable() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9845);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.bv == null) {
            this.bv = new a();
        }
        return this.bv;
    }

    public int getRecHeaderPosition() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9841);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.bk.ah();
    }

    public void k() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9810).f1422a && (bottomRecPriceInfoTitan = this.by) != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    public boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17893a, false, 9815);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.i.computeVerticalScrollOffset() >= this.bk.aq();
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView
    public void lazyInitView(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f17893a, false, 9814).f1422a) {
            return;
        }
        super.lazyInitView(context);
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c032f, (ViewGroup) null);
        this.bt = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f090ed3);
        this.bm = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09025f);
        this.bn = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090257);
        this.bo = (RelativeLayout) inflate.findViewById(R.id.pdd_res_0x7f090258);
        this.bp = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f091260);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f091228);
        this.i = recyclerView;
        this.bd.y(recyclerView);
        MallStaggeredGridLayoutManager mallStaggeredGridLayoutManager = new MallStaggeredGridLayoutManager(2, 1);
        this.bj = mallStaggeredGridLayoutManager;
        mallStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        this.i.setItemAnimator(null);
        this.i.setLayoutManager(this.bj);
        this.i.setAdapter(this.bk);
        this.i.addItemDecoration(this.bk.I());
        this.i.addOnScrollListener(this.bH);
        this.i.setOnTouchListener(this.bI);
        this.bk.T(this.aO);
        this.bk.setPreLoading(true);
        this.bk.setPreLoadingOffset(6);
        this.bk.setOnLoadMoreListener(this);
        this.bk.aj(this.bG);
        this.bk.D(new com.xunmeng.pinduoduo.mall.a.k() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.4
            @Override // com.xunmeng.pinduoduo.mall.a.k
            public void b(int i, int i2) {
                MallProductPageView.this.bz = i;
                MallProductPageView.this.bA = i2;
            }

            @Override // com.xunmeng.pinduoduo.mall.a.k
            public void a() {
            }
        });
        this.bs = inflate.findViewById(R.id.pdd_res_0x7f09104b);
        com.xunmeng.pinduoduo.mall.o.f fVar = new com.xunmeng.pinduoduo.mall.o.f(this.bs, this, this.bG, "mall_fragment_page");
        this.h = fVar;
        fVar.h(this.aK);
        this.h.g = new com.xunmeng.pinduoduo.mall.o.o() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.5
            @Override // com.xunmeng.pinduoduo.mall.o.o
            public void a(String str) {
                MallProductPageView.this.u(str);
            }
        };
        this.h.i(false);
        WeakReference<BaseFragment> weakReference = this.aH;
        if (weakReference != null && (weakReference.get() instanceof PDDFragment)) {
            this.h.n((PDDFragment) this.aH.get());
        }
        this.br = bV(inflate);
        addView(inflate);
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (cVar != null) {
            cVar.x = new com.xunmeng.pinduoduo.mall.a.j() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.6
                @Override // com.xunmeng.pinduoduo.mall.a.j
                public void a(boolean z) {
                    MallProductPageView.this.K(z);
                }

                @Override // com.xunmeng.pinduoduo.mall.a.j
                public void b() {
                    if (MallProductPageView.this.bk != null) {
                        MallProductPageView.this.bk.g = true;
                    }
                    MallProductPageView.this.bl.c();
                }
            };
        }
        d(this.bd.p());
    }

    public void m(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17893a, false, 9817).f1422a) {
            return;
        }
        this.i.scrollBy(i, i2);
    }

    public void n() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9818).f1422a) {
            return;
        }
        this.i.scrollToPosition(0);
    }

    public void o() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9819).f1422a) {
            return;
        }
        this.bk.checkLoading();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9877).f1422a) {
            return;
        }
        if (this.bk.aa()) {
            K(false);
        } else {
            bU();
        }
    }

    public void p(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9820).f1422a && !z) {
            r(true);
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        BaseFragment baseFragment;
        com.xunmeng.pinduoduo.mall.a.l lVar;
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9878).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073VA", "0");
        WeakReference<BaseFragment> weakReference = this.aH;
        if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded() && !com.xunmeng.pinduoduo.util.a.d(baseFragment.getActivity()) && (lVar = this.bl) != null && (cVar = this.bk) != null) {
            lVar.l(cVar.aw(), true);
            this.bl.l(this.bk.ax(), false);
            this.bl.m();
        }
    }

    public void q() {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[0], this, f17893a, false, 9821).f1422a && (cVar = this.bk) != null && cVar.r != null) {
            this.bk.ad(false);
            this.bk.r.c(true);
        }
    }

    public void r(boolean z) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9822).f1422a && (cVar = this.bk) != null) {
            cVar.stopLoadingMore(z);
        }
    }

    public void s() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9823).f1422a) {
            return;
        }
        if (this.bk.ao()) {
            O(this.bk.ar(0, 20, null), false, true, false);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.bs, 0);
    }

    public void setFloatTabVisible(boolean z) {
        com.xunmeng.pinduoduo.mall.o.f fVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9816).f1422a && this.bB && (fVar = this.h) != null) {
            fVar.i(z);
        }
    }

    public void setHasMorePage(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9836).f1422a) {
            return;
        }
        this.bk.setHasMorePage(z);
    }

    public void setListIsEmpty(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9837).f1422a) {
            return;
        }
        this.bC = z;
        this.bk.S(z);
    }

    public void setPageListData(MallCombinationInfo mallCombinationInfo) {
        com.xunmeng.pinduoduo.mall.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{mallCombinationInfo}, this, f17893a, false, 9829).f1422a && (cVar = this.bk) != null) {
            cVar.H(mallCombinationInfo);
        }
    }

    public void setProductTabInfo(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (com.android.efix.d.c(new Object[]{pVar}, this, f17893a, false, 9887).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.entity.p pVar2 = this.bE;
        if (pVar2 != null && pVar2.p()) {
            pVar.o();
        }
        this.bE = pVar;
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (cVar != null) {
            cVar.C(pVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView
    public void setUserVisibleHint(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9859).f1422a) {
            return;
        }
        super.setUserVisibleHint(z);
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (cVar != null) {
            cVar.ai(z);
        }
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, f17893a, false, 9825).f1422a) {
            return;
        }
        getDefaultPos();
        if (TextUtils.isEmpty(this.bw)) {
            this.bx = false;
            return;
        }
        com.xunmeng.pinduoduo.mall.o.f fVar = this.h;
        if (fVar != null && fVar.b) {
            this.h.t(ImString.format(R.string.app_mall_new_goods_store_date, this.bw));
            this.h.u(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.bm, ImString.format(R.string.app_mall_new_goods_store_date, this.bw));
            this.bm.setVisibility(0);
        }
        bg.a().b("MallProductPageView#showPageTip", getPageTipRunnable(), 2000L);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17893a, false, 9890).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public void u(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9826).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.bx = false;
            return;
        }
        com.xunmeng.pinduoduo.mall.o.f fVar = this.h;
        if (fVar != null && fVar.b) {
            this.h.t(str);
            this.h.u(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.bm, str);
            this.bm.setVisibility(0);
        }
        bg.a().b("MallProductPageView#showPageTip", getPageTipRunnable(), 2000L);
    }

    public void v(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f17893a, false, 9827).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.bo, 0);
        com.xunmeng.pinduoduo.mall.c.o.h(this.bn, str);
        com.xunmeng.pinduoduo.mall.c.o.d(this.bn, str2);
        com.xunmeng.pinduoduo.mall.c.o.e(this.bn, str3);
        com.xunmeng.pinduoduo.mall.c.o.a(this.bn, 0);
        bg.a().b("MallProductPageView#showLotteryTips", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.7
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.mall.c.o.a(MallProductPageView.this.bn, 8);
                com.xunmeng.pinduoduo.mall.c.o.a(MallProductPageView.this.bo, 8);
            }
        }, 2000L);
    }

    public void w(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9830).f1422a) {
            return;
        }
        this.bi.l(com.xunmeng.pinduoduo.mall.c.al.h(str));
        this.bh = str;
    }

    public void x(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17893a, false, 9831).f1422a) {
            return;
        }
        this.aP = str;
        this.bk.W(str);
        this.aI = 0;
    }

    public void y(MallDecorationResponse.FavoriteInfo favoriteInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{favoriteInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17893a, false, 9832).f1422a) {
            return;
        }
        this.bk.R(favoriteInfo, z);
    }

    public void z(List<Integer> list, int i) {
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, f17893a, false, 9835).f1422a || list.isEmpty()) {
            return;
        }
        this.aZ.clear();
        this.aZ.addAll(list);
        this.bk.P(this.aZ, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag() {
        bQ(true, this.aN, this.aO);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073W3", "0");
        com.xunmeng.pinduoduo.mall.widget.f.j(this.aH.get(), this.i, this.aK, this.h.d, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(boolean z, RecyclerView.Adapter adapter, int i) {
        if (z && i == this.bA) {
            bg.a().c("MallProductPageView#loadProductsSuccess", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.view.aa

                /* renamed from: a  reason: collision with root package name */
                private final MallProductPageView f17917a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17917a.aB();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17917a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj(List list) {
        BaseFragment baseFragment;
        WeakReference<BaseFragment> weakReference = this.aH;
        if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded()) {
            this.bk.notifyDataSetChanged();
        }
    }

    public void setHasDecoration(boolean z) {
        com.xunmeng.pinduoduo.mall.b.c cVar = this.bk;
        if (cVar != null) {
            cVar.u = z;
        }
    }

    public MallProductPageView(Context context, com.xunmeng.pinduoduo.mall.entity.g gVar, Bundle bundle) {
        super(context);
        this.aO = "default";
        this.aW = 0;
        this.aX = 0;
        this.aY = true;
        this.aZ = new ArrayList();
        this.be = 0;
        this.bf = false;
        this.bh = "TYPE_PRODUCT_NORMAL";
        this.bi = new com.xunmeng.pinduoduo.mall.filter.h();
        this.bu = false;
        this.bB = false;
        this.bC = false;
        this.bD = "mall_goods";
        this.bE = new com.xunmeng.pinduoduo.mall.entity.p();
        this.bF = false;
        this.j = false;
        this.bG = new ba() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.1
            @Override // com.xunmeng.pinduoduo.mall.b.ba
            protected int[] d() {
                return MallProductPageView.this.bj.t(new int[MallProductPageView.this.bj.getSpanCount()]);
            }

            @Override // com.xunmeng.pinduoduo.mall.b.ba
            public void e(int[] iArr) {
                List<String> ar;
                if (MallProductPageView.this.bk != null && iArr.length > 0) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) >= 5) {
                        ar = MallProductPageView.this.bk.ar(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) - 5, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + 5, null);
                    } else {
                        ar = MallProductPageView.this.bk.ar(0, 20, null);
                    }
                    if (!ar.isEmpty()) {
                        MallProductPageView.this.O(ar, true, false, false);
                    } else {
                        MallProductPageView.this.bk.ak(null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.b.ba
            protected void f() {
                if (MallProductPageView.this.bk != null) {
                    MallProductPageView.this.bk.ak(null);
                    if (com.xunmeng.pinduoduo.mall.c.s.ae()) {
                        MallProductPageView.this.aF();
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.b.ba
            protected void g(int i) {
                int i2;
                if (MallProductPageView.this.i != null) {
                    if (MallProductPageView.this.bk != null && com.xunmeng.pinduoduo.aop_defensor.l.R(MallProductPageView.this.bk.ap(), "TYPE_PRODUCT_NORMAL") && MallProductPageView.this.bk.s != -1) {
                        int i3 = 1;
                        if (i >= MallProductPageView.this.bk.t) {
                            if ((MallProductPageView.this.bk.t - MallProductPageView.this.bk.s) % 2 == 0) {
                                i2 = MallProductPageView.this.bk.t;
                            } else {
                                i2 = MallProductPageView.this.bk.t - 1;
                            }
                        } else {
                            if ((MallProductPageView.this.bk.t - i) % 2 != 0) {
                                i3 = 0;
                            }
                            i2 = i - i3;
                        }
                        MallProductPageView.this.i.scrollToPosition(i2);
                        return;
                    }
                    MallProductPageView.this.i.scrollToPosition(i);
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.b.ba
            protected void h(String str) {
                char c;
                int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
                if (i != 573532139) {
                    if (i == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                        c = 0;
                    }
                    c = 65535;
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
                        c = 1;
                    }
                    c = 65535;
                }
                if (c != 0) {
                    if (c == 1) {
                        NewEventTrackerUtils.with(MallProductPageView.this.aE).pageElSn(616255).click().track();
                        return;
                    }
                    return;
                }
                NewEventTrackerUtils.with(MallProductPageView.this.aE).pageElSn(1411022).click().track();
            }
        };
        this.bH = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.2
            private com.xunmeng.pinduoduo.mall.t.d<Boolean> b = new com.xunmeng.pinduoduo.mall.t.d<>(true);
            private d.b<Boolean> c = new d.b<Boolean>() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.2.1
                @Override // com.xunmeng.pinduoduo.mall.t.d.b
                /* renamed from: b */
                public void d(Boolean bool, Boolean bool2) {
                    if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool2) && MallProductPageView.this.bk != null) {
                        MallProductPageView.this.bk.notifyItemChanged(0);
                        MallProductPageView.this.bk.notifyItemChanged(1);
                    }
                }

                @Override // com.xunmeng.pinduoduo.mall.t.d.b
                public void e() {
                    com.xunmeng.pinduoduo.mall.t.f.a(this);
                }
            };

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                boolean z;
                MallProductPageView.this.aC.g();
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                MallProductPageView.this.aC.f(z);
                if (MallProductPageView.this.bf && MallProductPageView.this.bl != null && MallProductPageView.this.aW != 0 && z) {
                    MallProductPageView.this.bl.g();
                    MallProductPageView.this.bl.j(100L);
                    MallProductPageView.this.bf = false;
                    if (MallProductPageView.this.be > 0) {
                        MallProductPageView.this.m(0, (-com.xunmeng.pinduoduo.mall.c.af.b) - com.xunmeng.pinduoduo.mall.c.af.c);
                    }
                    MallProductPageView.this.B(false);
                }
                MallProductPageView.this.aW = i;
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                boolean z;
                super.onScrolled(recyclerView, i, i2);
                if (com.xunmeng.pinduoduo.mall.c.s.Z()) {
                    com.xunmeng.pinduoduo.mall.t.d<Boolean> c = this.b.c(this.c);
                    if (MallProductPageView.this.i.computeVerticalScrollOffset() < 5) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c.b(Boolean.valueOf(z));
                }
                MallProductPageView.this.aC.h();
                if (MallProductPageView.this.bl != null) {
                    MallProductPageView.this.bl.h(i, i2);
                }
                if (!MallProductPageView.this.bf) {
                    MallProductPageView.this.aB();
                }
            }
        };
        this.bI = new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.view.MallProductPageView.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (MallProductPageView.this.bk.ao() && motionEvent.getAction() == 0) {
                    int[] t = MallProductPageView.this.bj.t(new int[MallProductPageView.this.bj.getSpanCount()]);
                    if (t.length > 0) {
                        MallProductPageView.this.O(MallProductPageView.this.bk.as(t[0]), false, false, false);
                    }
                }
                return false;
            }
        };
        this.bJ = new a.InterfaceC0597a(this) { // from class: com.xunmeng.pinduoduo.mall.view.w

            /* renamed from: a  reason: collision with root package name */
            private final MallProductPageView f17956a;

            @Override // com.xunmeng.pinduoduo.common.c.a.b
            public void g(List<Goods> list) {
                this.f17956a.aj(list);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17956a = this;
            }
        };
        this.bK = true;
        this.aH = gVar.p();
        this.aK = gVar.r();
        this.aL = gVar.s();
        this.aQ = gVar.t();
        this.aR = gVar.u();
        this.aN = gVar.x();
        this.aS = gVar.v();
        String w = gVar.w();
        this.aT = w;
        this.bg = true ^ TextUtils.isEmpty(w);
        this.bl = gVar.B();
        this.bq = gVar.C();
        this.bb = gVar.E();
        this.bc = gVar.F();
        this.bd = gVar;
        if (!TextUtils.isEmpty(gVar.D())) {
            this.bD = gVar.D();
        }
        bM(this.aT);
        bN();
        bL();
        if (bundle != null) {
            boolean z = bundle.getBoolean("preload_goods_enable", false);
            this.g = z;
            if (z) {
                setTempListId(bundle.getString("preload_goods_list_id"));
            }
        }
        this.bk = new com.xunmeng.pinduoduo.mall.b.c(context, this.bd, this, this.bq, this.bb, this.bc);
        grayInitView();
    }

    private void setTempListId(String str) {
        this.aV = str;
    }

    public void B(boolean z) {
        this.bg = z;
    }

    public void C(boolean z) {
        this.bf = z;
    }

    public void H(String str) {
        this.aO = str;
    }

    public boolean J() {
        return this.bx;
    }

    public boolean af() {
        return this.bB;
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallBaseTabPageView
    public void apmInit() {
    }

    public int getDefaultPos() {
        return this.be;
    }

    public com.xunmeng.pinduoduo.mall.b.c getListAdapter() {
        return this.bk;
    }

    public a.InterfaceC0597a getLocalGroupCallback() {
        return this.bJ;
    }

    public String getPageType() {
        return this.bD;
    }

    public com.xunmeng.pinduoduo.mall.entity.p getProductTabInfo() {
        return this.bE;
    }

    @Override // com.xunmeng.pinduoduo.mall.view.MallTabPageView
    public RecyclerView getScrollView() {
        return this.i;
    }

    public RecyclerView.ViewHolder getSortHeaderHolder() {
        return this.h;
    }
}
