package com.xunmeng.pinduoduo.mall;

import android.arch.lifecycle.Observer;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.BottomRecPriceInfo;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.mall.b.bi;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.az;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.p.a;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.search.MallSearchStickyView;
import com.xunmeng.pinduoduo.mall.view.MallProductListView;
import com.xunmeng.pinduoduo.mall.widget.MallDisableSlideViewPage;
import com.xunmeng.pinduoduo.mall.widget.MallStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.mall.widget.StickyTabLayout;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.widget.TextTabBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallProductSortFragment extends PDDFragment implements BottomRecTitanPushListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, a.InterfaceC0597a, bi.a, com.xunmeng.pinduoduo.mall.combiner_order.o, com.xunmeng.pinduoduo.mall.combiner_order.y, com.xunmeng.pinduoduo.mall.view.ao, TextTabBar.b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17328a;
    private static final int am = ScreenUtil.dip2px(46.0f);
    private static String[] bv = {BotMessageConstants.FAVORITE_CHANED, "OrderCreatedNotification", "close_browse_red_packet_view", BotMessageConstants.LOGIN_STATUS_CHANGED, "mall_sku_changed"};
    private MallSearchStickyView aA;
    private MallDisableSlideViewPage aB;
    private bi aC;
    private StaggeredGridLayoutManager aD;
    private ViewGroup aE;
    private MallProductListView aF;
    private View aG;
    private com.xunmeng.pinduoduo.mall.b.o aH;
    private com.xunmeng.pinduoduo.mall.b.bg aI;
    private com.xunmeng.pinduoduo.mall.l.d aJ;
    private ImpressionTracker aK;
    private com.xunmeng.pinduoduo.mall.q.j aL;
    private String aO;
    private String aP;
    private MallCombinedOrderView aR;
    private BrowseRedPacketView aS;
    private com.xunmeng.pinduoduo.app_dynamic_view.f.b aT;
    private CombinedOrderModel aV;
    private BottomRecPriceInfoTitan aW;
    private com.xunmeng.pinduoduo.mall.o.f aX;
    private String aY;
    private String an;
    private ImageView ao;
    private View ap;
    private View aq;
    private View ar;
    private TextView as;
    private String at;
    private String au;
    private String av;
    private int aw;
    private String ax;
    private StickyTabLayout ay;
    private ViewStub az;
    private String ba;
    private String bd;
    private String bh;
    private boolean bk;
    private GoodsCategoryEntity bp;
    private com.xunmeng.pinduoduo.mall.b.ba bq;
    private com.xunmeng.pinduoduo.mall.b.bb br;
    private com.xunmeng.pinduoduo.mall.b.r bs;
    @EventTrackInfo(key = "page_sn", value = "11439")
    private String c;
    @EventTrackInfo(key = "mall_id")
    private String d;
    @EventTrackInfo(key = "page_name", value = "mall_classification")
    private String f;
    @EventTrackInfo(key = "is_like")
    private String e = "0";
    private int aM = 0;
    private String aN = "default";
    private boolean aQ = false;
    private boolean aU = false;
    private boolean aZ = false;
    private String bb = com.pushsdk.a.d;
    private com.xunmeng.pinduoduo.mall.l.e bc = new com.xunmeng.pinduoduo.mall.l.e();
    private com.xunmeng.pinduoduo.mall.widget.a be = null;
    private String bf = "TYPE_PRODUCT_NORMAL";
    private String bg = "TYPE_PRODUCT_NORMAL";
    private final List<Integer> bi = new ArrayList();
    private boolean bj = false;
    private boolean bl = com.xunmeng.pinduoduo.mall.c.s.e();
    private com.xunmeng.pinduoduo.mall.entity.p bm = new com.xunmeng.pinduoduo.mall.entity.p();
    private com.xunmeng.pinduoduo.mall.filter.h bn = new com.xunmeng.pinduoduo.mall.filter.h();
    private final List<GoodsCategoryEntity> bo = new ArrayList();
    private com.xunmeng.pinduoduo.mall.a.h bt = new com.xunmeng.pinduoduo.mall.a.h() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.1
        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void b(String str) {
            int i = 0;
            if (MallProductSortFragment.this.bj) {
                MallProductSortFragment.this.aC.f(str);
            } else {
                MallProductSortFragment.this.aM = 0;
                MallProductSortFragment.this.aN = str;
                MallProductSortFragment.this.aQ = false;
                MallProductSortFragment mallProductSortFragment = MallProductSortFragment.this;
                mallProductSortFragment.bG(mallProductSortFragment.av, MallProductSortFragment.this.aw, str);
                if (!MallProductSortFragment.this.aI.k()) {
                    MallProductSortFragment.this.aF.scrollToPosition(0);
                }
            }
            char c2 = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case -1468263350:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "_price")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -1465996275:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "_sales")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 3355:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "id")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 106934601:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "price")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1544803905:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "default")) {
                        c2 = 0;
                        break;
                    }
                    break;
            }
            if (c2 != 0) {
                if (c2 != 1) {
                    if (c2 != 2) {
                        if (c2 != 3) {
                            if (c2 == 4) {
                                i = 723162;
                            }
                        } else {
                            i = 723161;
                        }
                    } else {
                        i = 723160;
                    }
                } else {
                    i = 723157;
                }
            } else {
                i = 723156;
            }
            if (i != 0) {
                NewEventTrackerUtils.with(MallProductSortFragment.this.getContext()).pageElSn(i).click().track();
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void d(String str) {
            if (MallProductSortFragment.this.bj) {
                MallProductSortFragment.this.aC.g(str);
                return;
            }
            MallProductSortFragment.this.aM = 0;
            MallProductSortFragment.this.aQ = false;
            MallProductSortFragment mallProductSortFragment = MallProductSortFragment.this;
            mallProductSortFragment.bH(mallProductSortFragment.av, MallProductSortFragment.this.aw, MallProductSortFragment.this.aN, str);
            if (!MallProductSortFragment.this.aI.k()) {
                MallProductSortFragment.this.aF.scrollToPosition(0);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void c() {
        }
    };
    private RecyclerView.b bu = new RecyclerView.b() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.2
        @Override // android.support.v7.widget.RecyclerView.b
        public void a() {
            super.a();
            if (MallProductSortFragment.this.aL != null) {
                MallProductSortFragment.this.aL.g();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends com.xunmeng.pinduoduo.mall.b.ba {
        a() {
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        public void b(String str, String str2) {
            if (MallProductSortFragment.this.bj) {
                MallProductSortFragment.this.aC.h(MallProductSortFragment.this.aB.getCurrentItem());
                MallProductSortFragment.this.aA.setScrollEnabled(true);
                return;
            }
            String str3 = MallProductSortFragment.this.bf;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", MallProductSortFragment.this.bf)) {
                MallProductSortFragment mallProductSortFragment = MallProductSortFragment.this;
                mallProductSortFragment.bf = mallProductSortFragment.bg;
            } else {
                MallProductSortFragment.this.bf = "TYPE_PRODUCT_NORMAL";
            }
            super.b(MallProductSortFragment.this.bf, str3);
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected int[] d() {
            return MallProductSortFragment.this.aD != null ? MallProductSortFragment.this.aD.t(new int[MallProductSortFragment.this.aD.getSpanCount()]) : new int[]{0};
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void e(int[] iArr) {
            List<String> t;
            if (MallProductSortFragment.this.aI != null && iArr.length > 0) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) >= 5) {
                    t = MallProductSortFragment.this.aI.t(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) - 5, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + 5, null);
                } else {
                    t = MallProductSortFragment.this.aI.t(0, 20, null);
                }
                List<String> list = t;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    com.xunmeng.pinduoduo.mall.l.d dVar = MallProductSortFragment.this.aJ;
                    MallProductSortFragment mallProductSortFragment = MallProductSortFragment.this;
                    dVar.g(mallProductSortFragment, list, true, false, false, mallProductSortFragment.an, MallProductSortFragment.this.d);
                    return;
                }
                MallProductSortFragment.this.aI.n(null);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void f() {
            if (MallProductSortFragment.this.aI != null) {
                MallProductSortFragment.this.aI.n(null);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void g(int i) {
            if (MallProductSortFragment.this.aF != null) {
                MallProductSortFragment.this.aF.scrollToPosition(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void h(String str) {
            MallProductSortFragment.this.bR(str);
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        public void c(String str) {
            char c;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            boolean z = false;
            if (i != 573532139) {
                if (i != 1065544188) {
                    if (i == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_NORMAL")) {
                        c = 2;
                    }
                    c = 65535;
                }
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c != 1) {
                    ImString.get(R.string.app_mall_product_double_list);
                } else {
                    ImString.get(R.string.app_mall_product_single_list);
                }
            } else {
                ImString.get(R.string.app_mall_product_bigimage_list);
            }
            MallProductSortFragment.this.getContext();
            if (MallProductSortFragment.this.aI != null) {
                int i2 = MallProductSortFragment.this.aI.i();
                MallSearchStickyView mallSearchStickyView = MallProductSortFragment.this.aA;
                if (MallProductSortFragment.this.bP() ? i2 > 2 : i2 > 1) {
                    z = true;
                }
                mallSearchStickyView.setScrollEnabled(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b implements com.xunmeng.pinduoduo.mall.b.bb {
        b() {
        }

        @Override // com.xunmeng.pinduoduo.mall.b.bb
        public void b() {
            if (MallProductSortFragment.this.aF != null) {
                MallProductSortFragment.this.aF.scrollToPosition(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class c implements com.xunmeng.pinduoduo.mall.b.r {
        c() {
        }

        @Override // com.xunmeng.pinduoduo.mall.b.r
        public void b(boolean z) {
            MallProductSortFragment.this.bK(z);
        }

        @Override // com.xunmeng.pinduoduo.mall.b.r
        public void c(String str) {
            MallProductSortFragment.this.bR(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bA(boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22260).f1422a) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.aA.getLayoutParams();
        if (z) {
            i = MallCombinedOrderView.g;
        } else {
            i = MallCombinedOrderView.f;
        }
        layoutParams.bottomMargin = i;
        this.aA.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bB() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22261).f1422a) {
            return;
        }
        boolean E = this.aR.E();
        MallCombinedOrderView mallCombinedOrderView = this.aR;
        mallCombinedOrderView.K(this.aG, E, mallCombinedOrderView.t);
        MallSearchStickyView mallSearchStickyView = this.aA;
        if (mallSearchStickyView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mallSearchStickyView.getLayoutParams();
            if (E) {
                i = MallCombinedOrderView.g;
            } else {
                i = MallCombinedOrderView.f;
            }
            layoutParams.bottomMargin = i;
            this.aA.setLayoutParams(layoutParams);
        }
        bC();
    }

    private void bC() {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22262).f1422a) {
            return;
        }
        boolean E = this.aR.E();
        boolean z = this.aR.y.b;
        MallSearchStickyView mallSearchStickyView = this.aA;
        if (mallSearchStickyView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mallSearchStickyView.getLayoutParams();
            if (z) {
                if (this.aR.y.c) {
                    if (E) {
                        i2 = MallCombinedOrderView.g;
                    } else {
                        i2 = MallCombinedOrderView.f;
                    }
                    marginLayoutParams.bottomMargin = i2;
                } else {
                    marginLayoutParams.bottomMargin = MallCombinedOrderView.b;
                }
            } else if (this.bk) {
                if (E) {
                    i = MallCombinedOrderView.g;
                } else {
                    i = MallCombinedOrderView.f;
                }
                marginLayoutParams.bottomMargin = i;
            } else {
                marginLayoutParams.bottomMargin = 0;
            }
            this.aA.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bD(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17328a, false, 22263).f1422a || !isAdded()) {
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073SJ", "0");
        final int dip2px = (i2 - i) + ScreenUtil.dip2px(30.0f);
        ViewGroup viewGroup = this.aE;
        if (viewGroup != null && viewGroup.getLayoutParams().height != dip2px) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "MallProductSortFragment#changeSortBarHeight", new Runnable(this, dip2px) { // from class: com.xunmeng.pinduoduo.mall.bb

                /* renamed from: a  reason: collision with root package name */
                private final MallProductSortFragment f17435a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17435a.w(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17435a = this;
                    this.b = dip2px;
                }
            });
        }
    }

    private void bE(View view) {
        int i;
        if (com.android.efix.d.c(new Object[]{view}, this, f17328a, false, 22264).f1422a) {
            return;
        }
        StickyTabLayout stickyTabLayout = (StickyTabLayout) view.findViewById(R.id.pdd_res_0x7f091052);
        this.ay = stickyTabLayout;
        if (stickyTabLayout != null && !this.bo.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ImString.format(R.string.app_mall_sub_category_parent_title, new Object[0]));
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bo); i3++) {
                GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bo, i3);
                if (goodsCategoryEntity != null) {
                    String name = goodsCategoryEntity.getName();
                    if (!TextUtils.isEmpty(name)) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.m(name) > 6) {
                            name = com.xunmeng.pinduoduo.aop_defensor.i.b(name, 0, 6);
                        }
                        arrayList.add(name);
                        if (!TextUtils.isEmpty(this.av) && com.xunmeng.pinduoduo.aop_defensor.l.R(this.av, goodsCategoryEntity.getCategory_id())) {
                            i2 = i3;
                            z = true;
                        }
                    }
                }
            }
            this.ay.c(arrayList, null, this, true, null);
            this.ay.setViewPager(this.aB);
            StickyTabLayout stickyTabLayout2 = this.ay;
            if (z) {
                i = i2 + 1;
            } else {
                i = 0;
            }
            stickyTabLayout2.e(i, false, false);
            this.ay.setVisibility(0);
            this.ay.setDividerVisiable(true);
            if (z) {
                this.aB.setCurrentItem(i2 + 1, false);
            }
        }
    }

    private void bF() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22272).f1422a) {
            return;
        }
        this.aM = 0;
        bG(this.av, this.aw, this.aN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bG(String str, int i, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), str2}, this, f17328a, false, 22280).f1422a) {
            return;
        }
        bH(str, i, str2, this.bn.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bH(String str, int i, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), str2, str3}, this, f17328a, false, 22287).f1422a || TextUtils.isEmpty(this.d)) {
            return;
        }
        if (this.aM == 0) {
            generateListId();
        }
        com.xunmeng.pinduoduo.mall.entity.az y = new az.a().a(this.d).b(getListId()).c(this.aM + 1).r(str).s(i).k(this.aP).e(str2).m(this.bi).t(str3).u(this.bn.k()).q(this.bd).y();
        this.aJ.c = this.ba;
        this.aJ.d(this.bc);
        this.aJ.f(this, y, this.an);
    }

    private void bI(boolean z, MallPageGoods mallPageGoods) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallPageGoods}, this, f17328a, false, 22292).f1422a || !z) {
            return;
        }
        this.bn.a(mallPageGoods.getFilterBarsInfo());
        s(this.bn);
    }

    private void bJ(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17328a, false, 22308).f1422a || i == 0) {
            return;
        }
        if (i > 0 && i <= 5 && !this.aQ) {
            bG(this.av, this.aw, this.aN);
            this.aQ = true;
            return;
        }
        this.aQ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bK(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22316).f1422a) {
            return;
        }
        if (z && this.aG.getVisibility() == 8) {
            bU(true);
        } else if (!z && this.aG.getVisibility() == 0) {
            bU(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r7, "TYPE_PRODUCT_SINGLE") == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bL(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r7
            com.android.efix.a r3 = com.xunmeng.pinduoduo.mall.MallProductSortFragment.f17328a
            r4 = 22320(0x5730, float:3.1277E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r6, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            android.content.Context r1 = r6.getContext()
            if (r1 == 0) goto L67
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r7)
            r5 = 573532139(0x222f67eb, float:2.3771936E-18)
            if (r4 == r5) goto L32
            r5 = 1203024221(0x47b4b15d, float:92514.73)
            if (r4 == r5) goto L29
            goto L3c
        L29:
            java.lang.String r4 = "TYPE_PRODUCT_SINGLE"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r4)
            if (r7 == 0) goto L3c
            goto L3d
        L32:
            java.lang.String r2 = "TYPE_PRODUCT_BIG"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r2)
            if (r7 == 0) goto L3c
            r2 = 1
            goto L3d
        L3c:
            r2 = -1
        L3d:
            if (r2 == 0) goto L55
            if (r2 == r0) goto L42
            goto L67
        L42:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r0 = 723504(0xb0a30, float:1.013845E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = r7.pageElSn(r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = r7.impr()
            r7.track()
            goto L67
        L55:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r0 = 1478898(0x1690f2, float:2.072377E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = r7.pageElSn(r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r7 = r7.impr()
            r7.track()
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.MallProductSortFragment.bL(java.lang.String):void");
    }

    private void bM(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17328a, false, 22328).f1422a) {
            return;
        }
        if (i == 0) {
            bN(this.bp);
            return;
        }
        int i2 = i - 1;
        if (i2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bo)) {
            bN((GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bo, i2));
        }
    }

    private void bN(GoodsCategoryEntity goodsCategoryEntity) {
        if (!com.android.efix.d.c(new Object[]{goodsCategoryEntity}, this, f17328a, false, 22331).f1422a && goodsCategoryEntity != null && this.as != null && !TextUtils.isEmpty(goodsCategoryEntity.getName())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.as, goodsCategoryEntity.getName());
        }
    }

    private void bO(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17328a, false, 22333).f1422a) {
            return;
        }
        bK(this.aC.i(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bP() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17328a, false, 22335);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
        if (bgVar != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_BIG", bgVar.m());
        }
        return false;
    }

    private com.xunmeng.pinduoduo.mall.b.ba bQ() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17328a, false, 22336);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.mall.b.ba) c2.b;
        }
        if (this.bq == null) {
            this.bq = new a();
        }
        return this.bq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "TYPE_PRODUCT_SINGLE") == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bR(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r6
            com.android.efix.a r3 = com.xunmeng.pinduoduo.mall.MallProductSortFragment.f17328a
            r4 = 22342(0x5746, float:3.1308E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r5, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            r1 = -1
            int r3 = com.xunmeng.pinduoduo.aop_defensor.l.i(r6)
            r4 = 573532139(0x222f67eb, float:2.3771936E-18)
            if (r3 == r4) goto L2c
            r4 = 1203024221(0x47b4b15d, float:92514.73)
            if (r3 == r4) goto L23
            goto L36
        L23:
            java.lang.String r3 = "TYPE_PRODUCT_SINGLE"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r3)
            if (r6 == 0) goto L36
            goto L37
        L2c:
            java.lang.String r2 = "TYPE_PRODUCT_BIG"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r2)
            if (r6 == 0) goto L36
            r2 = 1
            goto L37
        L36:
            r2 = -1
        L37:
            if (r2 == 0) goto L53
            if (r2 == r0) goto L3c
            goto L69
        L3c:
            android.content.Context r6 = r5.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r6)
            r0 = 723504(0xb0a30, float:1.013845E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = r6.pageElSn(r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = r6.click()
            r6.track()
            goto L69
        L53:
            android.content.Context r6 = r5.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r6)
            r0 = 1478898(0x1690f2, float:2.072377E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = r6.pageElSn(r0)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r6 = r6.click()
            r6.track()
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.MallProductSortFragment.bR(java.lang.String):void");
    }

    private com.xunmeng.pinduoduo.mall.b.bb bS() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17328a, false, 22344);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.mall.b.bb) c2.b;
        }
        if (this.br == null) {
            this.br = new b();
        }
        return this.br;
    }

    private com.xunmeng.pinduoduo.mall.b.r bT() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17328a, false, 22345);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.mall.b.r) c2.b;
        }
        if (this.bs == null) {
            this.bs = new c();
        }
        return this.bs;
    }

    private void bU(boolean z) {
        int i;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22354).f1422a) {
            return;
        }
        View view = this.aG;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        MallCombinedOrderView mallCombinedOrderView = this.aR;
        if (mallCombinedOrderView != null) {
            mallCombinedOrderView.L(this.aS, (bV() && this.aR.E()) ? false : false, this.aR.t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bV() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f17328a, false, 22359);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        View view = this.aG;
        return view != null && view.getVisibility() == 0;
    }

    private void bw(String str, boolean z, JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), jSONObject}, this, f17328a, false, 22251).f1422a) {
            return;
        }
        HashSet hashSet = new HashSet();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.FAVORITE_CHANED, str)) {
            String optString = jSONObject.optString("goods_id");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            hashSet.add(optString);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("OrderCreatedNotification", str)) {
            String optString2 = jSONObject.optString("mall_id", com.pushsdk.a.d);
            String optString3 = jSONObject.optString("source_channel", com.pushsdk.a.d);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, this.d) || !com.xunmeng.pinduoduo.aop_defensor.l.R(optString3, com.xunmeng.pinduoduo.mall.e.a.e) || (optJSONArray = jSONObject.optJSONArray("order_goods_info")) == null) {
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                try {
                    String optString4 = optJSONArray.getJSONObject(i).optString("goods_id");
                    if (!TextUtils.isEmpty(optString4)) {
                        hashSet.add(optString4);
                    }
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        this.aR.N(this.bm, false);
        com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
        if (bgVar != null) {
            bgVar.q(hashSet, z);
        }
        bi biVar = this.aC;
        if (biVar != null) {
            biVar.c(hashSet, z);
        }
    }

    private void bx() {
        ForwardProps forwardProps;
        List<GoodsCategoryEntity> categoryList;
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22255).f1422a) {
            return;
        }
        Bundle arguments = getArguments();
        Map<String, String> exPassThroughContext = getExPassThroughContext();
        if (exPassThroughContext != null) {
            this.bd = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(exPassThroughContext, "_x_query");
        }
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String props = forwardProps.getProps();
            this.aO = props;
            if (!TextUtils.isEmpty(props)) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(this.aO);
                    this.d = a2.optString("mall_id");
                    this.an = a2.optString("msn");
                    this.at = a2.optString("mall_name");
                    this.au = a2.optString("mall_logo");
                    this.av = a2.optString("category_id");
                    this.aw = a2.optInt("category_type");
                    this.ax = a2.optString("category_name");
                    this.bk = a2.optBoolean("mall_is_combined_mode");
                    this.aY = a2.optString("coupons");
                    this.aZ = a2.optBoolean("isMemberCoupon");
                    this.ba = a2.optString("oc_promotion_tag");
                    if (com.xunmeng.pinduoduo.mall.c.s.y()) {
                        this.bb = a2.optString("collect_assistance_lego");
                    }
                    this.bc.a(a2);
                    int optInt = a2.optInt("has_other_list_type");
                    this.bg = com.xunmeng.pinduoduo.mall.c.al.f(optInt);
                    if (optInt != 0) {
                        this.bi.add(0);
                        this.bi.add(Integer.valueOf(optInt));
                    }
                    String optString = a2.optString("main_product_list_type");
                    this.bh = optString;
                    this.bf = optString;
                    this.bn.l(com.xunmeng.pinduoduo.mall.c.al.h(optString));
                    this.aP = a2.optString("refer_page_sn");
                    String optString2 = a2.optString("first_level_category");
                    if (!TextUtils.isEmpty(optString2)) {
                        GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) JSONFormatUtils.fromJson(optString2, GoodsCategoryEntity.class);
                        this.bp = goodsCategoryEntity;
                        if (goodsCategoryEntity != null && (categoryList = goodsCategoryEntity.getCategoryList()) != null && !categoryList.isEmpty() && com.xunmeng.pinduoduo.aop_defensor.l.u(categoryList) > 1) {
                            this.bj = true;
                            this.bo.addAll(categoryList);
                        }
                    }
                } catch (JSONException e) {
                    Logger.e("MallProductSortFragment", e);
                }
            }
        }
    }

    private void bz() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22259).f1422a) {
            return;
        }
        this.aR.setVisible(0);
        this.aR.z(this.d, this.an, "11439", this);
        CombinedOrderModel combinedOrderModel = this.aV;
        if (combinedOrderModel != null) {
            if (combinedOrderModel.f != null) {
                this.aR.T(this.aV.f);
            }
            com.xunmeng.pinduoduo.mall.entity.p o = this.aV.o();
            this.bm = o;
            this.aR.B(o);
            this.aR.D(this.aV.n(this.bm), this.d, this.an);
            this.aV.s(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.mall.ba

                /* renamed from: a  reason: collision with root package name */
                private final MallProductSortFragment f17434a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f17434a.x((Map) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17434a = this;
                }
            });
        }
        this.aR.N(this.bm, false);
        this.aR.setCouponTvData(this.aY);
        this.aR.setCouponTvVisibility(0);
        bB();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cZ() {
        CombinedOrderModel combinedOrderModel;
        if (!com.android.efix.d.c(new Object[0], this, f17328a, false, 22369).f1422a && (combinedOrderModel = this.aV) != null && combinedOrderModel.f != null && this.aV.f.b != null) {
            List<String> f = com.xunmeng.pinduoduo.mall.p.a.a(this.aV.f.b.b).b(bc.f17436a).f();
            MallCombinedOrderView mallCombinedOrderView = this.aR;
            if (mallCombinedOrderView != null) {
                mallCombinedOrderView.F(f);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cb() {
        CombinedOrderModel combinedOrderModel;
        com.xunmeng.pinduoduo.mall.model.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, f17328a, false, 22370).f1422a && (combinedOrderModel = this.aV) != null && (aVar = combinedOrderModel.g) != null) {
            com.xunmeng.pinduoduo.mall.g.a.d(getContext(), "coupon_detail_dialog", aVar.h(), null);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.y
    public void de(View view, boolean z) {
        MallCombinedOrderView mallCombinedOrderView;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22340).f1422a) {
            return;
        }
        if (z && (mallCombinedOrderView = this.aR) != null) {
            mallCombinedOrderView.S(view);
        }
        MallCombinedOrderView mallCombinedOrderView2 = this.aR;
        if (mallCombinedOrderView2 != null) {
            this.aR.N(mallCombinedOrderView2.getCurrentPageTabInfo(), false);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ah
    public void dg(BottomRecPriceInfo bottomRecPriceInfo, boolean z) {
        boolean z2 = false;
        if (!com.android.efix.d.c(new Object[]{bottomRecPriceInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22271).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isNotSafe()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073T3", "0");
                return;
            }
            if ((bottomRecPriceInfo == null || !bottomRecPriceInfo.isSuccess()) ? true : true) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073T4", "0");
                bF();
                return;
            }
            Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) <= 0) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Th", "0");
                bF();
                return;
            }
            this.aI.p(priceInfoMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void dp(com.xunmeng.pinduoduo.mall.entity.p pVar, List<com.xunmeng.pinduoduo.mall.combiner_order.z> list) {
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        if (!com.android.efix.d.c(new Object[]{pVar, list}, this, f17328a, false, 22371).f1422a && (aVar = this.be) != null && aVar.r()) {
            com.xunmeng.pinduoduo.mall.entity.p pVar2 = null;
            MallCombinedOrderView mallCombinedOrderView = this.aR;
            if (mallCombinedOrderView != null) {
                pVar2 = mallCombinedOrderView.getCurrentPageTabInfo();
            }
            if (this.aI != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.aI.c);
                com.xunmeng.pinduoduo.mall.i.a aVar2 = (com.xunmeng.pinduoduo.mall.i.a) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a(arrayList).c(new a.InterfaceC0728a(this) { // from class: com.xunmeng.pinduoduo.mall.bd
                    private final MallProductSortFragment b;

                    @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                    public boolean a(Object obj) {
                        return this.b.u((com.xunmeng.pinduoduo.mall.i.a) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).f(), 0);
                if (pVar == pVar2) {
                    com.xunmeng.pinduoduo.mall.combiner_order.z zVar = (com.xunmeng.pinduoduo.mall.combiner_order.z) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a((Collection) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.mall.p.a.a(list).e(be.f17437a).c(), this.be.f)).c(new a.InterfaceC0728a(this) { // from class: com.xunmeng.pinduoduo.mall.bf
                        private final MallProductSortFragment b;

                        @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                        public boolean a(Object obj) {
                            return this.b.t((com.xunmeng.pinduoduo.mall.combiner_order.z) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    }).f(), 0);
                    if (zVar == null) {
                        Logger.logI("MallProductSortFragment", "updateSelectedGoods selectedSkuEntity null " + this.be.g, "0");
                        this.be.t();
                        return;
                    }
                    this.be.u(zVar, aVar2);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.common.c.a.b
    public void g(List<Goods> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f17328a, false, 22252).f1422a && isAdded()) {
            this.aI.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void h(int i, TextView textView) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), textView}, this, f17328a, false, 22322).f1422a) {
            return;
        }
        bM(i);
        bO(i);
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void i(int i, TextView textView) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), textView}, this, f17328a, false, 22327).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.o.f fVar = this.aX;
        if (fVar != null) {
            fVar.m();
        }
        this.aB.setCurrentItem(i, false);
        bM(i);
        bO(i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f17328a, false, 22256);
        if (c2.f1422a) {
            return (View) c2.b;
        }
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0300, viewGroup, false);
        by(this.rootView);
        return this.rootView;
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22258).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.t.a.b(new com.xunmeng.pinduoduo.mall.a.c() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.6
            @Override // com.xunmeng.pinduoduo.mall.a.c
            public void c(List<String> list) {
                String str = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 0);
                MallProductSortFragment.this.bb = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 1);
                if (MallProductSortFragment.this.aR != null) {
                    MallProductSortFragment.this.aR.v = MallProductSortFragment.this.bb;
                    MallProductSortFragment.this.aR.w = str;
                }
            }
        }, Arrays.asList("/legoTemplate/coupon_detail_dialog", "/legoTemplate/collect_order_assistance", "/legoTemplate/mall_detail_page"));
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22268).f1422a) {
            return;
        }
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(new WeakReference(this));
        this.aW = bottomRecPriceInfoTitan;
        bottomRecPriceInfoTitan.d();
    }

    public void m() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan;
        if (!com.android.efix.d.c(new Object[0], this, f17328a, false, 22269).f1422a && (bottomRecPriceInfoTitan = this.aW) != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ao
    public void n(boolean z, MallPageGoods mallPageGoods, int i, String str) {
        int i2;
        boolean z2;
        boolean z3 = false;
        int i3 = 2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallPageGoods, new Integer(i), str}, this, f17328a, false, 22288).f1422a) {
            return;
        }
        dismissErrorStateView();
        if (!isAdded() || mallPageGoods == null) {
            return;
        }
        if (mallPageGoods.goods_list != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(mallPageGoods.goods_list);
        } else {
            i2 = 0;
        }
        if (z && i2 == 0) {
            hideLoading();
            if (this.aI.k()) {
                this.aI.notifyDataSetChanged();
            }
        } else {
            bI(z, mallPageGoods);
            this.aM = i;
            this.aH.a(str);
            com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
            List<MallGoods> list = mallPageGoods.goods_list;
            if (i == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            bgVar.h(list, z2, mallPageGoods.getMergePayRuleVo());
            if (this.aI.k()) {
                this.aJ.g(this, this.aI.t(0, Math.min(i2, 20), mallPageGoods.goods_list), false, z, true, this.an, this.d);
            }
            if (z) {
                hideLoading();
                this.aA.setHeaderHeight(am);
                if (bP()) {
                    i3 = 1;
                }
                if (i2 > i3) {
                    z3 = true;
                }
                this.aA.setScrollEnabled(z3);
            }
        }
        this.aI.stopLoadingMore();
        bJ(i2);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ao
    public void o(boolean z, int i) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, f17328a, false, 22295).f1422a) {
            return;
        }
        hideLoading();
        if (z) {
            showErrorStateView(i);
            return;
        }
        this.aI.stopLoadingMore(false);
        this.aI.setHasMorePage(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f17328a, false, 22265).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        com.xunmeng.pinduoduo.mall.q.j jVar = new com.xunmeng.pinduoduo.mall.q.j(new WeakReference(this), this.aD, this.aI);
        this.aL = jVar;
        this.aK = new ImpressionTracker(jVar);
        if (!this.bj) {
            bG(this.av, this.aw, this.aN);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f17328a, false, 22254).f1422a) {
            return;
        }
        super.onAttach(context);
        com.xunmeng.pinduoduo.mall.l.d dVar = new com.xunmeng.pinduoduo.mall.l.d();
        this.aJ = dVar;
        dVar.attachView(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f17328a, false, 22279).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        if (z) {
            if (this.bj) {
                this.aC.b(this.aB.getCurrentItem());
            } else {
                this.aK.startTracking();
            }
        } else if (this.bj) {
            this.aC.e();
        } else {
            this.aK.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        int i2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, f17328a, false, 22311).f1422a) {
            return;
        }
        if (bP()) {
            i2 = 4;
        } else {
            i2 = 8;
        }
        if (i > i2) {
            z = true;
        }
        bK(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f17328a, false, 22253).f1422a) {
            return;
        }
        super.onCreate(bundle);
        bx();
        l();
        registerEvent(bv);
        this.aV = CombinedOrderModel.i(getContext(), this.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22352).f1422a) {
            return;
        }
        super.onDestroy();
        m();
        unRegisterEvent(bv);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22350).f1422a) {
            return;
        }
        super.onDestroyView();
        this.aI.unregisterAdapterDataObserver(this.bu);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22307).f1422a || this.aM == 0) {
            return;
        }
        bG(this.av, this.aw, this.aN);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22347).f1422a) {
            return;
        }
        super.onPause();
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.d);
            if (!f.x()) {
                f.k();
                f.n();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        if (com.android.efix.d.c(new Object[]{message0}, this, f17328a, false, 22250).f1422a) {
            return;
        }
        super.onReceive(message0);
        String str = message0.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1285983296:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "close_browse_red_packet_view")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.FAVORITE_CHANED)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 1299289573:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "OrderCreatedNotification")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1414741991:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall_sku_changed")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    if (c2 != 3) {
                        if (c2 == 4 && message0.payload != null) {
                            String optString = message0.payload.optString("goods_id");
                            if (!TextUtils.isEmpty(optString)) {
                                com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
                                if (bgVar != null) {
                                    bgVar.r(Collections.singletonList(optString));
                                }
                                bi biVar = this.aC;
                                if (biVar != null) {
                                    biVar.d(Collections.singletonList(optString));
                                    return;
                                }
                                return;
                            }
                            Logger.logE("MallProductSortFragment", "MALL_SKU_CHANGED:" + optString, "0");
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.mall.c.o.b(this.aS);
                    return;
                }
                bw("OrderCreatedNotification", false, message0.payload);
                return;
            }
            JSONObject jSONObject = message0.payload;
            if (jSONObject != null) {
                int optInt = jSONObject.optInt("type", -1);
                if (optInt == -1) {
                    optInt = jSONObject.optInt("publisher_type", -1);
                }
                if (optInt == 0 || 1 == optInt) {
                    bw(BotMessageConstants.FAVORITE_CHANED, optInt == 0, jSONObject);
                }
                if (optInt == 0 && (optJSONObject = jSONObject.optJSONObject("params")) != null && (optJSONObject2 = optJSONObject.optJSONObject("extend_map")) != null) {
                    String optString2 = optJSONObject2.optString("fav_private_domain_cart");
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.b, optString2) || com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.f17540a, optString2)) {
                        String optString3 = optJSONObject.optString("goods_id");
                        String str2 = null;
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                            str2 = optJSONObject.optString("sku_id");
                            Logger.logI("MallProductSortFragment", "FAVORITE_CHANED sku_id " + str2, "0");
                            if (TextUtils.isEmpty(str2)) {
                                str2 = optJSONObject.optString("default_sku_id");
                                Logger.logI("MallProductSortFragment", "FAVORITE_CHANED default_sku_id " + str2, "0");
                            }
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                            str2 = optJSONObject.optString("default_sku_id");
                            Logger.logI("MallProductSortFragment", "FAVORITE_CHANED 2 default_sku_id  " + str2, "0");
                        }
                        if (!isResumed() && da() && !TextUtils.isEmpty(str2) && (aVar = this.be) != null) {
                            aVar.p(optString3, str2, com.xunmeng.pinduoduo.aop_defensor.l.q(message0));
                        }
                    }
                }
            }
        } else if (com.xunmeng.pinduoduo.mall.c.s.j()) {
            if (message0.payload.optInt("type") == 1) {
                if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.d).v();
                    return;
                }
                return;
            }
            bz();
            this.aR.N(this.bm, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22266).f1422a) {
            return;
        }
        super.onResume();
        com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.d);
        if (this.aU) {
            f.n();
        } else {
            this.aU = true;
        }
        f.p(this.aT);
        if (f.x()) {
            f.k();
            f.w(false);
        }
        f.m();
        if (com.xunmeng.pinduoduo.mall.m.d.c == null) {
            f.g(f);
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.aS, 0);
        MallCombinedOrderView mallCombinedOrderView = this.aR;
        if (mallCombinedOrderView != null) {
            com.xunmeng.pinduoduo.mall.entity.p currentPageTabInfo = mallCombinedOrderView.getCurrentPageTabInfo();
            com.xunmeng.pinduoduo.mall.widget.a aVar = this.be;
            if (aVar != null && aVar.s() && currentPageTabInfo != null) {
                this.be.q(currentPageTabInfo);
                this.aR.M();
            }
        }
        com.xunmeng.pinduoduo.mall.m.c.c(this.d, getContext());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22299).f1422a) {
            return;
        }
        super.onRetry();
        bG(this.av, this.aw, this.aN);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22349).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pinduoduo.mall.widget.a aVar = this.be;
        if (aVar != null) {
            aVar.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ao
    public void p(com.xunmeng.pinduoduo.mall.b.be beVar, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17328a, false, 22304).f1422a) {
            return;
        }
        if (!isAdded() && com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            return;
        }
        this.aI.o(beVar, z, z2, z3);
        if (z2) {
            this.aF.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22273).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073TE", "0");
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.aJ.h(this, this.aI.s(), false);
        }
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, f17328a, false, 22318).f1422a) {
            return;
        }
        String str = "TYPE_PRODUCT_NORMAL";
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.bg)) {
            return;
        }
        com.xunmeng.pinduoduo.mall.b.ba bQ = bQ();
        if (!TextUtils.isEmpty(this.bh)) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.bh)) {
                str = this.bg;
            }
            this.bh = com.pushsdk.a.d;
        } else {
            str = this.bg;
        }
        bQ.c(str);
        bL(str);
    }

    @Override // com.xunmeng.pinduoduo.mall.b.bi.a
    public void s(com.xunmeng.pinduoduo.mall.filter.h hVar) {
        if (com.android.efix.d.c(new Object[]{hVar}, this, f17328a, false, 22338).f1422a) {
            return;
        }
        this.az.setVisibility(0);
        com.xunmeng.pinduoduo.mall.o.f fVar = this.aX;
        if (fVar != null) {
            fVar.j(hVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17328a, false, 22374).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    private void by(View view) {
        boolean z;
        int i;
        if (com.android.efix.d.c(new Object[]{view}, this, f17328a, false, 22257).f1422a) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f091058);
        this.ao = imageView;
        if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        }
        this.ap = view.findViewById(R.id.pdd_res_0x7f09051a);
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.as = textView;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.ax);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090afc);
        this.aq = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.ax

            /* renamed from: a  reason: collision with root package name */
            private final MallProductSortFragment f17358a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17358a.A(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17358a = this;
            }
        });
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090c02);
        this.ar = findViewById2;
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f0910c3);
        this.az = viewStub;
        this.aX = new com.xunmeng.pinduoduo.mall.o.f(viewStub.inflate(), this.bt, bQ(), "mall_sort_result_page");
        this.az.setVisibility(8);
        this.aE = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d95);
        this.aG = view.findViewById(R.id.pdd_res_0x7f09104d);
        MallCombinedOrderView mallCombinedOrderView = (MallCombinedOrderView) view.findViewById(R.id.pdd_res_0x7f0904fb);
        this.aR = mallCombinedOrderView;
        mallCombinedOrderView.x = this.ba;
        if (!com.xunmeng.pinduoduo.mall.c.s.y()) {
            k();
        } else {
            this.aR.v = this.bb;
        }
        if (this.bk) {
            bz();
        } else {
            this.aR.setVisibility(8);
        }
        com.xunmeng.pinduoduo.mall.b.o oVar = new com.xunmeng.pinduoduo.mall.b.o(getContext(), this.bt);
        this.aH = oVar;
        oVar.a(this.aN);
        MallProductListView mallProductListView = (MallProductListView) view.findViewById(R.id.pdd_res_0x7f09103c);
        this.aF = mallProductListView;
        mallProductListView.setPullRefreshEnabled(false);
        this.aF.setItemAnimator(null);
        this.aF.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.ay

            /* renamed from: a  reason: collision with root package name */
            private final MallProductSortFragment f17359a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17359a.z(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17359a = this;
            }
        });
        this.aF.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.3
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                boolean z2;
                if (MallProductSortFragment.this.aL != null) {
                    MallProductSortFragment.this.aL.g();
                    com.xunmeng.pinduoduo.mall.q.j jVar = MallProductSortFragment.this.aL;
                    if (i2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jVar.f(z2);
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                if (MallProductSortFragment.this.aL != null) {
                    MallProductSortFragment.this.aL.h();
                }
            }
        });
        com.xunmeng.pinduoduo.mall.b.bg bgVar = new com.xunmeng.pinduoduo.mall.b.bg(this, this.av, bS(), this.d, this.an, this.bm, this.ba);
        this.aI = bgVar;
        bgVar.v(this.bk);
        this.aI.setOnLoadMoreListener(this);
        this.aI.setOnBindListener(this);
        this.aI.l(this.bg, this.bf);
        this.aI.registerAdapterDataObserver(this.bu);
        this.aF.setAdapter(this.aI);
        MallStaggeredGridLayoutManager mallStaggeredGridLayoutManager = new MallStaggeredGridLayoutManager(2, 1);
        this.aD = mallStaggeredGridLayoutManager;
        this.aF.setLayoutManager(mallStaggeredGridLayoutManager);
        this.aF.addItemDecoration(this.aI.g());
        this.aB = (MallDisableSlideViewPage) view.findViewById(R.id.pdd_res_0x7f09104f);
        MallSearchStickyView mallSearchStickyView = (MallSearchStickyView) view.findViewById(R.id.pdd_res_0x7f09104c);
        this.aA = mallSearchStickyView;
        mallSearchStickyView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.4
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                MallProductSortFragment.this.bD(i3, i5);
            }
        });
        r();
        this.aG.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.az

            /* renamed from: a  reason: collision with root package name */
            private final MallProductSortFragment f17360a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17360a.y(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17360a = this;
            }
        });
        showLoading(com.pushsdk.a.d, new String[0]);
        if (this.bj) {
            this.aB.setVisibility(0);
            this.aF.setVisibility(8);
            bi biVar = new bi(bT(), this, this, this.ba, this.bc);
            this.aC = biVar;
            biVar.a(getContext(), this, this.bp, this.bo, this.aP, this.d, this.an, this.bg, this.bf, this.aH, bQ(), this.bk, this.bm);
            this.aB.setOffscreenPageLimit(5);
            this.aB.setAdapter(this.aC);
            this.aB.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.5
                @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i2) {
                    MallProductSortFragment.this.aC.b(i2);
                }
            });
            bE(view);
            this.aA.setHeaderHeight(am);
            this.aA.setScrollEnabled(true);
        }
        MallCombinedOrderView mallCombinedOrderView2 = this.aR;
        if (mallCombinedOrderView2 != null) {
            if (this.bk) {
                boolean E = mallCombinedOrderView2.E();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.aA.getLayoutParams();
                if (E) {
                    i = MallCombinedOrderView.g;
                } else {
                    i = MallCombinedOrderView.f;
                }
                layoutParams.bottomMargin = i;
                this.aA.setLayoutParams(layoutParams);
            } else {
                mallCombinedOrderView2.setVisibility(8);
            }
        }
        this.be = new com.xunmeng.pinduoduo.mall.widget.a(view, this.d, this.aV, this.aR);
        this.aS = (BrowseRedPacketView) view.findViewById(R.id.pdd_res_0x7f09024e);
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            MallCombinedOrderView mallCombinedOrderView3 = this.aR;
            if (mallCombinedOrderView3 != null) {
                boolean E2 = mallCombinedOrderView3.E();
                MallCombinedOrderView mallCombinedOrderView4 = this.aR;
                BrowseRedPacketView browseRedPacketView = this.aS;
                if (E2 && bV()) {
                    z = true;
                } else {
                    z = false;
                }
                mallCombinedOrderView4.L(browseRedPacketView, z, this.aR.t);
            }
            com.xunmeng.pinduoduo.mall.m.d.f(this.d).s(this.aS, this);
            this.aT = com.xunmeng.pinduoduo.mall.m.d.f(this.d).r();
        }
        com.xunmeng.pinduoduo.mall.o.f fVar = this.aX;
        if (fVar != null && fVar.d != null) {
            com.xunmeng.pinduoduo.mall.widget.f.j(this, this.aB, this.d, this.aX.d, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public boolean da() {
        CombinedOrderModel combinedOrderModel = this.aV;
        if (combinedOrderModel != null && combinedOrderModel.f != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean u(com.xunmeng.pinduoduo.mall.i.a aVar) {
        return j$$ExternalSynthetic0.m0(aVar.goods_id, this.be.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(final Map map) {
        if (map != null) {
            this.aR.O(this.bm, new com.xunmeng.pinduoduo.mall.combiner_order.f() { // from class: com.xunmeng.pinduoduo.mall.MallProductSortFragment.7
                @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                public void e(String str, com.xunmeng.pinduoduo.mall.entity.combinedOrder.b bVar) {
                    if (!com.xunmeng.pinduoduo.util.a.c(MallProductSortFragment.this.getContext()) && bVar != null && MallProductSortFragment.this.aV != null) {
                        MallProductSortFragment.this.aV.w(MallProductSortFragment.this.bm, bVar);
                        MallProductSortFragment.this.aR.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, MallProductSortFragment.this.aR.getCurrentPageTabInfo()), MallProductSortFragment.this.d, MallProductSortFragment.this.an);
                        b.C0724b f = bVar.f();
                        MallProductSortFragment.this.aR.aa(bVar.c, MallProductSortFragment.this.bm);
                        if (MallProductSortFragment.this.bl) {
                            boolean z = false;
                            if (f != null) {
                                MallProductSortFragment.this.aR.t = true;
                                MallProductSortFragment.this.aR.setCollectOrderCouponVisible(true);
                                MallProductSortFragment.this.aR.setCouponPromptVo(f);
                                MallProductSortFragment.this.aR.K(MallProductSortFragment.this.aG, MallProductSortFragment.this.aR.E(), true);
                                MallCombinedOrderView mallCombinedOrderView = MallProductSortFragment.this.aR;
                                BrowseRedPacketView browseRedPacketView = MallProductSortFragment.this.aS;
                                if (MallProductSortFragment.this.aR.E() && MallProductSortFragment.this.bV()) {
                                    z = true;
                                }
                                mallCombinedOrderView.L(browseRedPacketView, z, true);
                            } else {
                                MallProductSortFragment.this.aR.t = false;
                                MallProductSortFragment.this.aR.setCollectOrderCouponVisible(false);
                                MallProductSortFragment.this.aR.K(MallProductSortFragment.this.aG, MallProductSortFragment.this.aR.E(), false);
                                MallProductSortFragment.this.aR.L(MallProductSortFragment.this.aS, MallProductSortFragment.this.aR.E(), false);
                            }
                        }
                        boolean E = MallProductSortFragment.this.aR.E();
                        MallProductSortFragment.this.aR.K(MallProductSortFragment.this.aG, E, MallProductSortFragment.this.aR.t);
                        MallProductSortFragment.this.bA(E);
                        MallProductSortFragment.this.aR.U(bVar.b, bVar.f17585a);
                        if (MallProductSortFragment.this.da()) {
                            MallProductSortFragment.this.bB();
                            com.xunmeng.pinduoduo.mall.c.c.a(MallProductSortFragment.this.aF);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                public void f() {
                    MallProductSortFragment.this.bm.l(true);
                    MallProductSortFragment.this.aR.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, MallProductSortFragment.this.aR.getCurrentPageTabInfo()), MallProductSortFragment.this.d, MallProductSortFragment.this.an);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(View view) {
        this.aA.scrollTo(0, 0);
        if (this.bj) {
            this.aC.j(this.aB.getCurrentItem());
            bU(false);
            return;
        }
        this.aF.scrollToPosition(0);
        com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
        if (bgVar != null && bgVar.k()) {
            this.aJ.g(this, this.aI.t(0, 20, null), false, true, false, this.an, this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean z(View view, MotionEvent motionEvent) {
        com.xunmeng.pinduoduo.mall.b.bg bgVar = this.aI;
        if (bgVar != null && bgVar.k() && motionEvent.getAction() == 0) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.aD;
            int[] t = staggeredGridLayoutManager.t(new int[staggeredGridLayoutManager.getSpanCount()]);
            if (t.length > 0) {
                this.aJ.g(this, this.aI.u(com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0)), false, false, false, this.an, this.d);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(View view) {
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean t(com.xunmeng.pinduoduo.mall.combiner_order.z zVar) {
        return j$$ExternalSynthetic0.m0(zVar.b().getSku_id(), this.be.g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(int i) {
        if (!isAdded()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.aE.getLayoutParams();
        PLog.logD("MallProductSortFragment", "SearchStickyView OnLayoutChange height : " + i, "0");
        if (this.bj) {
            layoutParams.height = i;
        } else {
            layoutParams.height = i + ScreenUtil.dip2px(40.0f);
        }
        this.aE.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void j(int i) {
    }

    public String b() {
        return this.bd;
    }

    public String q() {
        return this.aO;
    }
}
