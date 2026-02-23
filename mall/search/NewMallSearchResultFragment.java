package com.xunmeng.pinduoduo.mall.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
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
import com.xunmeng.pinduoduo.app_search_common.widgets.CommonSearchResultQueryLayout;
import com.xunmeng.pinduoduo.app_search_common.widgets.CommonSearchResultTitleBarView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.b.ba;
import com.xunmeng.pinduoduo.mall.b.bb;
import com.xunmeng.pinduoduo.mall.b.be;
import com.xunmeng.pinduoduo.mall.bg;
import com.xunmeng.pinduoduo.mall.c.al;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.entity.k;
import com.xunmeng.pinduoduo.mall.holder.ai;
import com.xunmeng.pinduoduo.mall.p.a;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment;
import com.xunmeng.pinduoduo.mall.view.MallProductListView;
import com.xunmeng.pinduoduo.mall.widget.MallStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewMallSearchResultFragment extends PDDFragment implements BottomRecTitanPushListener, BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, a.InterfaceC0597a, com.xunmeng.pinduoduo.mall.combiner_order.o, com.xunmeng.pinduoduo.mall.combiner_order.y, z {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17836a;
    private static final int aQ = ScreenUtil.dip2px(44.0f);
    private static String[] bo = {BotMessageConstants.FAVORITE_CHANED, "OrderCreatedNotification", "close_browse_red_packet_view", BotMessageConstants.LOGIN_STATUS_CHANGED, "mall_sku_changed"};
    private com.xunmeng.pinduoduo.mall.o.f aA;
    private MallCombinedOrderView aB;
    private BrowseRedPacketView aC;
    private com.xunmeng.pinduoduo.app_dynamic_view.f.b aD;
    private String aF;
    private String aH;
    private CombinedOrderModel aK;
    private y aL;
    private String aM;
    private String aO;
    private String aR;
    private String aS;
    private String ah;
    private MallSearchStickyView ai;
    private ViewGroup aj;
    private CommonSearchResultTitleBarView ak;
    private RecyclerView al;
    private LinearLayout am;
    private TextView an;
    private LinearLayout ao;
    private ImageView ap;
    private View aq;
    private ViewStub ar;
    private MallProductListView as;
    private w at;
    private StaggeredGridLayoutManager au;
    private View av;
    private com.xunmeng.pinduoduo.mall.b.o aw;
    private TextView ax;
    private View ay;
    @EventTrackInfo(key = "page_sn", value = "10219")
    private String b;
    private String ba;
    private boolean bb;
    private BottomRecPriceInfoTitan bc;
    private ImpressionTracker bi;
    private ValueAnimator bj;
    private com.xunmeng.pinduoduo.mall.entity.k bk;
    private ba bl;
    @EventTrackInfo(key = "mall_id")
    private String c;
    private String az = "0";
    private boolean aE = false;
    private boolean aG = false;
    private String aI = com.pushsdk.a.d;
    private com.xunmeng.pinduoduo.mall.l.e aJ = new com.xunmeng.pinduoduo.mall.l.e();
    private String aN = "0";
    private int aP = 0;
    private String aT = "default";
    private boolean aU = false;
    private boolean aV = false;
    private boolean aW = false;
    private boolean aX = false;
    private boolean aY = true;
    private String aZ = "TYPE_PRODUCT_NORMAL";
    private boolean bd = com.xunmeng.pinduoduo.mall.c.s.e();
    public boolean d = false;
    private com.xunmeng.pinduoduo.mall.entity.p be = new com.xunmeng.pinduoduo.mall.entity.p();
    private com.xunmeng.pinduoduo.mall.filter.h bf = new com.xunmeng.pinduoduo.mall.filter.h();
    private com.xunmeng.pinduoduo.mall.widget.a bg = null;
    private final List<Integer> bh = new ArrayList();
    private com.xunmeng.pinduoduo.mall.a.h bm = new com.xunmeng.pinduoduo.mall.a.h() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.1
        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void b(String str) {
            NewMallSearchResultFragment.this.aP = 0;
            NewMallSearchResultFragment.this.aR = str;
            NewMallSearchResultFragment.this.aU = false;
            NewMallSearchResultFragment newMallSearchResultFragment = NewMallSearchResultFragment.this;
            newMallSearchResultFragment.bD(newMallSearchResultFragment.aM, str);
            NewMallSearchResultFragment.this.bw(str);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void d(String str) {
            NewMallSearchResultFragment.this.aP = 0;
            NewMallSearchResultFragment newMallSearchResultFragment = NewMallSearchResultFragment.this;
            newMallSearchResultFragment.bE(newMallSearchResultFragment.aM, NewMallSearchResultFragment.this.aT, str);
        }

        @Override // com.xunmeng.pinduoduo.mall.a.h
        public void c() {
        }
    };
    private bb bn = new bb() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.6
        @Override // com.xunmeng.pinduoduo.mall.b.bb
        public void b() {
            if (NewMallSearchResultFragment.this.as != null) {
                NewMallSearchResultFragment.this.as.scrollToPosition(0);
            }
        }
    };
    private Runnable bp = new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.search.f

        /* renamed from: a  reason: collision with root package name */
        private final NewMallSearchResultFragment f17850a;

        @Override // java.lang.Runnable
        public void run() {
            this.f17850a.x();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f17850a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment$11  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass11 implements View.OnLayoutChangeListener {
        AnonymousClass11() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(int i) {
            NewMallSearchResultFragment.this.aj.getLayoutParams().height = i;
            NewMallSearchResultFragment.this.aj.requestLayout();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            final int i9;
            if (NewMallSearchResultFragment.this.isAdded() && NewMallSearchResultFragment.this.getActivity() != null && NewMallSearchResultFragment.this.aj.getLayoutParams().height != (i9 = i4 - i2)) {
                bg.a().c("NewMallSearchResultFragment#initView", new Runnable(this, i9) { // from class: com.xunmeng.pinduoduo.mall.search.u

                    /* renamed from: a  reason: collision with root package name */
                    private final NewMallSearchResultFragment.AnonymousClass11 f17862a;
                    private final int b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17862a.b(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17862a = this;
                        this.b = i9;
                    }
                });
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements View.OnLayoutChangeListener {
        AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            NewMallSearchResultFragment.this.aw.notifyDataSetChanged();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            NewMallSearchResultFragment.this.aw.c(NewMallSearchResultFragment.this.al.getWidth());
            NewMallSearchResultFragment.this.aw.b(true);
            NewMallSearchResultFragment.this.al.removeOnLayoutChangeListener(this);
            bg.a().c("NewMallSearchResultFragment#updateListTypeLayout", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.search.t

                /* renamed from: a  reason: collision with root package name */
                private final NewMallSearchResultFragment.AnonymousClass5 f17861a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17861a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17861a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends ba {
        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void e(int[] iArr) {
            List<String> K;
            if (iArr.length > 0) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) >= 5) {
                    K = NewMallSearchResultFragment.this.at.K(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) - 5, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + 5, null);
                } else {
                    K = NewMallSearchResultFragment.this.at.K(0, 20, null);
                }
                List<String> list = K;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    y yVar = NewMallSearchResultFragment.this.aL;
                    NewMallSearchResultFragment newMallSearchResultFragment = NewMallSearchResultFragment.this;
                    yVar.h(newMallSearchResultFragment, list, true, false, false, newMallSearchResultFragment.ah, NewMallSearchResultFragment.this.c);
                    return;
                }
                NewMallSearchResultFragment.this.at.H(null);
            }
        }

        a() {
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected int[] d() {
            return NewMallSearchResultFragment.this.au.t(new int[NewMallSearchResultFragment.this.au.getSpanCount()]);
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void f() {
            if (NewMallSearchResultFragment.this.at != null) {
                NewMallSearchResultFragment.this.at.H(null);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        protected void g(int i) {
            if (NewMallSearchResultFragment.this.as != null) {
                NewMallSearchResultFragment.this.as.scrollToPosition(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.b.ba
        public void c(String str) {
            char c;
            String str2;
            int i;
            int i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i2 != 573532139) {
                if (i2 != 1065544188) {
                    if (i2 == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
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
                    str2 = ImString.get(R.string.app_mall_product_double_list);
                    i = R.drawable.pdd_res_0x7f0702ad;
                } else {
                    str2 = ImString.get(R.string.app_mall_product_single_list);
                    i = R.drawable.pdd_res_0x7f0702ae;
                }
            } else {
                str2 = ImString.get(R.string.app_mall_product_bigimage_list);
                i = R.drawable.pdd_res_0x7f0702ac;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(NewMallSearchResultFragment.this.an, str2);
            Context context = NewMallSearchResultFragment.this.getContext();
            if (context != null) {
                NewMallSearchResultFragment.this.ap.setImageDrawable(context.getResources().getDrawable(i));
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
                    NewEventTrackerUtils.with(NewMallSearchResultFragment.this.getContext()).pageElSn(722691).click().track();
                    return;
                }
                return;
            }
            NewEventTrackerUtils.with(NewMallSearchResultFragment.this.getContext()).pageElSn(1599558).click().track();
        }
    }

    private void bA() {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22425).f1422a) {
            return;
        }
        boolean E = this.aB.E();
        boolean z = this.aB.y.b;
        MallProductListView mallProductListView = this.as;
        if (mallProductListView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mallProductListView.getLayoutParams();
            if (z) {
                if (this.aB.y.c) {
                    if (E) {
                        i2 = MallCombinedOrderView.g;
                    } else {
                        i2 = MallCombinedOrderView.f;
                    }
                    marginLayoutParams.bottomMargin = i2;
                } else {
                    marginLayoutParams.bottomMargin = MallCombinedOrderView.b;
                }
            } else if (this.bb) {
                if (E) {
                    i = MallCombinedOrderView.g;
                } else {
                    i = MallCombinedOrderView.f;
                }
                marginLayoutParams.bottomMargin = i;
            } else {
                marginLayoutParams.bottomMargin = 0;
            }
            this.as.setLayoutParams(marginLayoutParams);
        }
    }

    private void bB(boolean z) {
        FragmentActivity activity;
        String str;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22426).f1422a && (activity = getActivity()) != null) {
            Intent intent = new Intent();
            if (z) {
                str = com.pushsdk.a.d;
            } else {
                str = this.aM;
            }
            intent.putExtra("search_bar_content", str);
            activity.setResult(1, intent);
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bC(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17836a, false, 22432).f1422a) {
            return;
        }
        this.aP = 0;
        this.aT = "default";
        this.aM = str;
        com.xunmeng.pinduoduo.mall.entity.k kVar = this.bk;
        if (kVar != null) {
            kVar.l("default");
            this.bk.n(str);
        }
        if (this.at.A() > 0) {
            this.at.x();
        }
        this.al.setVisibility(8);
        this.as.setVisibility(8);
        this.aU = false;
        this.aW = true;
        if (this.ax.getVisibility() == 0) {
            this.ax.setVisibility(4);
        }
        bD(str, this.aT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bD(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f17836a, false, 22433).f1422a) {
            return;
        }
        bE(str, str2, this.bf.d());
    }

    private void bF(MallSearchResultApi mallSearchResultApi) {
        if (com.android.efix.d.c(new Object[]{mallSearchResultApi}, this, f17836a, false, 22439).f1422a) {
            return;
        }
        if (this.aK == null) {
            this.aK = CombinedOrderModel.i(getActivity(), this.c);
        }
        if (this.aK != null && mallSearchResultApi.getGoodsList() != null) {
            this.aK.e.a(mallSearchResultApi.getGoodsList(), this.aK.o());
        }
    }

    private void bG(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17836a, false, 22442).f1422a) {
            return;
        }
        this.aW = false;
        this.aV = true;
        this.at.z(str, this.aM, new ai.a() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.4
            @Override // com.xunmeng.pinduoduo.mall.holder.ai.a
            public void a() {
                NewMallSearchResultFragment.this.az = "1";
                NewMallSearchResultFragment newMallSearchResultFragment = NewMallSearchResultFragment.this;
                newMallSearchResultFragment.bC(newMallSearchResultFragment.aM);
                NewMallSearchResultFragment.this.at.h = false;
                NewMallSearchResultFragment.this.at.notifyDataSetChanged();
            }
        });
        this.at.h = true;
        this.at.notifyDataSetChanged();
    }

    private void bH(boolean z, MallSearchResultApi mallSearchResultApi) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), mallSearchResultApi}, this, f17836a, false, 22444).f1422a || !z) {
            return;
        }
        this.bf.a(mallSearchResultApi.getFilterBarsInfo());
        this.am.setVisibility(4);
        this.ar.setVisibility(0);
        com.xunmeng.pinduoduo.mall.o.f fVar = this.aA;
        if (fVar != null) {
            fVar.j(this.bf);
            com.xunmeng.pinduoduo.mall.widget.f.j(this, this.as, this.c, this.aA.d, false);
        }
    }

    private void bI(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17836a, false, 22445).f1422a || i == 0) {
            return;
        }
        if (i > 0 && i <= 5 && !this.aU) {
            bD(this.aM, this.aT);
            this.aU = true;
            return;
        }
        this.aU = false;
    }

    private void bJ(boolean z, long j) {
        TextView textView;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Long(j)}, this, f17836a, false, 22446).f1422a && this.aW && (textView = this.ax) != null && z && j > 0) {
            this.aW = false;
            this.aV = true;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.format(R.string.app_mall_search_result_number, Long.valueOf(j), this.aM));
            this.ax.setVisibility(0);
            bg.a().h(this.bp);
            bg.a().b("NewMallSearchResultFragment#updateResultInfo", this.bp, 2000L);
        }
    }

    private void bK() {
        ImageView imageView;
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22452).f1422a) {
            return;
        }
        if (this.av == null) {
            View inflate = ((ViewStub) this.rootView.findViewById(R.id.pdd_res_0x7f091045)).inflate();
            this.av = inflate;
            if (inflate != null && (imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090bec)) != null) {
                GlideUtils.with(getContext()).load("https://funimg.pddpic.com/mall/search-no-result.png").diskCacheStrategy(DiskCacheStrategy.SOURCE).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.f.f()).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).into(imageView);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.av, 0);
        this.am.setVisibility(8);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "98597");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "query", this.aM);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.IMPR.value());
        EventTrackSafetyUtils.trackEvent(getActivity(), (IEvent) null, hashMap);
    }

    private void bL(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22466).f1422a) {
            return;
        }
        if (z && this.ay.getVisibility() == 8) {
            bM(true);
        } else if (!z && this.ay.getVisibility() == 0) {
            bM(false);
        }
    }

    private void bM(boolean z) {
        int i;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22470).f1422a) {
            return;
        }
        View view = this.ay;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        MallCombinedOrderView mallCombinedOrderView = this.aB;
        if (mallCombinedOrderView != null) {
            mallCombinedOrderView.L(this.aC, (bN() && this.aB.E()) ? false : false, this.aB.t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bN() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17836a, false, 22471);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        View view = this.ay;
        return view != null && view.getVisibility() == 0;
    }

    private boolean bO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17836a, false, 22488);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.aZ) && this.aY;
    }

    private void bP(boolean z) {
        int i;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22490).f1422a) {
            return;
        }
        z2 = (bO() && z) ? false : false;
        View view = this.aq;
        int i2 = 8;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        LinearLayout linearLayout = this.ao;
        if (z2) {
            i2 = 0;
        }
        linearLayout.setVisibility(i2);
        if (z2) {
            this.ao.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.h

                /* renamed from: a  reason: collision with root package name */
                private final NewMallSearchResultFragment f17852a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f17852a.q(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17852a = this;
                }
            });
            this.al.addOnLayoutChangeListener(new AnonymousClass5());
            ba bQ = bQ();
            if (!TextUtils.isEmpty(this.ba)) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.ba)) {
                    bQ.c(this.aZ);
                } else {
                    bQ.c("TYPE_PRODUCT_NORMAL");
                }
                this.ba = com.pushsdk.a.d;
                return;
            } else if (this.at.B()) {
                bQ.c(this.aZ);
                return;
            } else {
                bQ.c("TYPE_PRODUCT_NORMAL");
                return;
            }
        }
        this.aw.b(false);
        bg.a().c("NewMallSearchResultFragment#updateListTypeLayout", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.search.i

            /* renamed from: a  reason: collision with root package name */
            private final NewMallSearchResultFragment f17853a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17853a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17853a = this;
            }
        });
    }

    private ba bQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17836a, false, 22493);
        if (c.f1422a) {
            return (ba) c.b;
        }
        if (this.bl == null) {
            this.bl = new a();
        }
        return this.bl;
    }

    private void bq() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22387).f1422a) {
            return;
        }
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(new WeakReference(this));
        this.bc = bottomRecPriceInfoTitan;
        bottomRecPriceInfoTitan.d();
    }

    private void br(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f17836a, false, 22398).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFragment#addWaitingListUpdateGoods", new Runnable() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.8
            @Override // java.lang.Runnable
            public void run() {
                NewMallSearchResultFragment.this.at.t(Collections.singletonList(str));
            }
        }, 500L);
    }

    private void bs(String str, boolean z, JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), jSONObject}, this, f17836a, false, 22400).f1422a) {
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
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, this.c) || !com.xunmeng.pinduoduo.aop_defensor.l.R(optString3, com.xunmeng.pinduoduo.mall.e.a.e) || (optJSONArray = jSONObject.optJSONArray("order_goods_info")) == null) {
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
        this.aB.N(this.be, false);
        this.at.s(hashSet, z);
    }

    private void bt() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22402).f1422a) {
            return;
        }
        this.aP = 0;
        bD(this.aM, this.aT);
    }

    private void bu() {
        FragmentActivity activity;
        Window window;
        WindowManager.LayoutParams attributes;
        if (!com.android.efix.d.c(new Object[0], this, f17836a, false, 22404).f1422a && com.xunmeng.pinduoduo.mall.c.s.p() && (activity = getActivity()) != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.softInputMode |= 48;
            window.setAttributes(attributes);
        }
    }

    private void bv() {
        Bundle arguments;
        boolean z;
        int e;
        if (!com.android.efix.d.c(new Object[0], this, f17836a, false, 22408).f1422a && (arguments = getArguments()) != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073VU", "0");
                return;
            }
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                    this.c = a2.optString("mall_id");
                    this.ah = a2.optString("msn");
                    this.aS = a2.optString("prop_params");
                    this.aN = a2.optString("search_id");
                    this.aM = a2.optString("current_query");
                    this.aO = a2.optString("list_id");
                    this.aF = a2.optString("coupons");
                    this.aG = a2.optBoolean("isMemberCoupon");
                    this.aH = a2.optString("oc_promotion_tag");
                    if (com.xunmeng.pinduoduo.mall.c.s.y()) {
                        this.aI = a2.optString("collect_assistance_lego");
                    }
                    this.aJ.a(a2);
                    if (!TextUtils.isEmpty(this.aN) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.aN)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.aX = z;
                    int optInt = a2.optInt("has_other_list_type");
                    this.bb = a2.optBoolean("mall_is_combined_mode");
                    this.aZ = al.f(optInt);
                    if (optInt != 0) {
                        this.bh.add(0);
                        this.bh.add(Integer.valueOf(optInt));
                    }
                    this.ba = a2.optString("main_product_list_type");
                    if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.mall.o.d.f17815a) && (e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.mall.o.d.b, -1)) > -1) {
                        this.ba = al.f(e);
                    }
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r9, "default") != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bw(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r9
            com.android.efix.a r3 = com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.f17836a
            r4 = 22412(0x578c, float:3.1406E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r8, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r9)
            r5 = 4
            r6 = 3
            r7 = 2
            switch(r4) {
                case -1468263350: goto L4b;
                case -1465996275: goto L41;
                case 3355: goto L37;
                case 106934601: goto L2d;
                case 1544803905: goto L24;
                default: goto L23;
            }
        L23:
            goto L55
        L24:
            java.lang.String r4 = "default"
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r4)
            if (r9 == 0) goto L55
            goto L56
        L2d:
            java.lang.String r2 = "price"
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r2)
            if (r9 == 0) goto L55
            r2 = 3
            goto L56
        L37:
            java.lang.String r2 = "id"
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r2)
            if (r9 == 0) goto L55
            r2 = 1
            goto L56
        L41:
            java.lang.String r2 = "_sales"
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r2)
            if (r9 == 0) goto L55
            r2 = 2
            goto L56
        L4b:
            java.lang.String r2 = "_price"
            boolean r9 = com.xunmeng.pinduoduo.aop_defensor.l.R(r9, r2)
            if (r9 == 0) goto L55
            r2 = 4
            goto L56
        L55:
            r2 = -1
        L56:
            if (r2 == 0) goto L6f
            if (r2 == r0) goto L6c
            if (r2 == r7) goto L69
            if (r2 == r6) goto L66
            if (r2 == r5) goto L63
            java.lang.String r9 = ""
            goto L71
        L63:
            java.lang.String r9 = "98599"
            goto L71
        L66:
            java.lang.String r9 = "98600"
            goto L71
        L69:
            java.lang.String r9 = "98598"
            goto L71
        L6c:
            java.lang.String r9 = "98601"
            goto L71
        L6f:
            java.lang.String r9 = "98602"
        L71:
            java.lang.String r0 = "page_el_sn"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r1, r0, r9)
            java.lang.String r9 = r8.aM
            java.lang.String r0 = "query"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r1, r0, r9)
            com.aimi.android.common.stat.EventStat$Op r9 = com.aimi.android.common.stat.EventStat.Op.CLICK
            java.lang.String r9 = r9.value()
            java.lang.String r0 = "op"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r1, r0, r9)
            android.support.v4.app.FragmentActivity r9 = r8.getActivity()
            r0 = 0
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils.trackEvent(r9, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.bw(java.lang.String):void");
    }

    private void bx() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22417).f1422a) {
            return;
        }
        MallCombinedOrderView mallCombinedOrderView = this.aB;
        if (mallCombinedOrderView != null) {
            mallCombinedOrderView.x = this.aH;
            if (com.xunmeng.pinduoduo.mall.c.s.y()) {
                this.aB.v = this.aI;
            } else {
                f();
            }
        }
        CombinedOrderModel i = CombinedOrderModel.i(getActivity(), this.c);
        this.aK = i;
        if (this.bb && i != null) {
            if (i.f != null) {
                this.aB.T(this.aK.f);
            }
            this.aB.setVisible(0);
            com.xunmeng.pinduoduo.mall.entity.p o = this.aK.o();
            this.be = o;
            List<com.xunmeng.pinduoduo.mall.combiner_order.z> n = this.aK.n(o);
            this.aB.z(this.c, this.ah, "10219", this);
            this.aB.B(this.be);
            this.aB.D(n, this.c, this.ah);
            CombinedOrderModel combinedOrderModel = this.aK;
            if (combinedOrderModel != null) {
                combinedOrderModel.s(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.mall.search.s

                    /* renamed from: a  reason: collision with root package name */
                    private final NewMallSearchResultFragment f17860a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f17860a.r((Map) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17860a = this;
                    }
                });
            }
            this.aB.N(this.be, false);
        } else {
            this.aB.setVisibility(8);
        }
        this.aB.setCouponTvData(this.aF);
        this.aB.setCouponTvVisibility(0);
        bz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void by(boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22420).f1422a) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.as.getLayoutParams();
        if (z) {
            i = MallCombinedOrderView.g;
        } else {
            i = MallCombinedOrderView.f;
        }
        layoutParams.bottomMargin = i;
        this.as.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bz() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22423).f1422a) {
            return;
        }
        boolean E = this.aB.E();
        MallCombinedOrderView mallCombinedOrderView = this.aB;
        mallCombinedOrderView.K(this.ay, E, mallCombinedOrderView.t);
        bA();
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cZ() {
        CombinedOrderModel combinedOrderModel;
        if (!com.android.efix.d.c(new Object[0], this, f17836a, false, 22499).f1422a && (combinedOrderModel = this.aK) != null && combinedOrderModel.f.b != null) {
            this.aB.F(com.xunmeng.pinduoduo.mall.p.a.a(this.aK.f.b.b).b(j.f17854a).f());
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void cb() {
        CombinedOrderModel combinedOrderModel;
        com.xunmeng.pinduoduo.mall.model.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, f17836a, false, 22501).f1422a && (combinedOrderModel = this.aK) != null && (aVar = combinedOrderModel.g) != null) {
            com.xunmeng.pinduoduo.mall.g.a.d(getContext(), "coupon_detail_dialog", aVar.h(), null);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.y
    public void de(View view, boolean z) {
        MallCombinedOrderView mallCombinedOrderView;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22494).f1422a) {
            return;
        }
        if (z && (mallCombinedOrderView = this.aB) != null) {
            mallCombinedOrderView.S(view);
        }
        MallCombinedOrderView mallCombinedOrderView2 = this.aB;
        if (mallCombinedOrderView2 != null) {
            this.aB.N(mallCombinedOrderView2.getCurrentPageTabInfo(), false);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.ah
    public void dg(BottomRecPriceInfo bottomRecPriceInfo, boolean z) {
        boolean z2 = false;
        if (!com.android.efix.d.c(new Object[]{bottomRecPriceInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22401).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            if (bottomRecPriceInfo != null && bottomRecPriceInfo.isNotSafe()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vd", "0");
                return;
            }
            if ((bottomRecPriceInfo == null || !bottomRecPriceInfo.isSuccess()) ? true : true) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vj", "0");
                bt();
                return;
            }
            Map<String, PriceInfo> priceInfoMap = bottomRecPriceInfo.getPriceInfoMap();
            if (com.xunmeng.pinduoduo.aop_defensor.l.M(priceInfoMap) <= 0) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Vk", "0");
                bt();
                return;
            }
            this.at.r(priceInfoMap);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public void dp(com.xunmeng.pinduoduo.mall.entity.p pVar, List<com.xunmeng.pinduoduo.mall.combiner_order.z> list) {
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        if (!com.android.efix.d.c(new Object[]{pVar, list}, this, f17836a, false, 22503).f1422a && (aVar = this.bg) != null && aVar.r()) {
            com.xunmeng.pinduoduo.mall.entity.p currentPageTabInfo = this.aB.getCurrentPageTabInfo();
            if (this.at != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.at.i);
                arrayList.addAll(this.at.j);
                com.xunmeng.pinduoduo.mall.i.a aVar2 = (com.xunmeng.pinduoduo.mall.i.a) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a(arrayList).c(new a.InterfaceC0728a(this) { // from class: com.xunmeng.pinduoduo.mall.search.k
                    private final NewMallSearchResultFragment b;

                    @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                    public boolean a(Object obj) {
                        return this.b.n((com.xunmeng.pinduoduo.mall.i.a) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                }).f(), 0);
                if (pVar == currentPageTabInfo) {
                    com.xunmeng.pinduoduo.mall.combiner_order.z zVar = (com.xunmeng.pinduoduo.mall.combiner_order.z) com.xunmeng.pinduoduo.mall.c.r.a(com.xunmeng.pinduoduo.mall.p.a.a((Collection) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.mall.p.a.a(list).e(l.f17855a).c(), this.bg.f)).c(new a.InterfaceC0728a(this) { // from class: com.xunmeng.pinduoduo.mall.search.m
                        private final NewMallSearchResultFragment b;

                        @Override // com.xunmeng.pinduoduo.mall.p.a.InterfaceC0728a
                        public boolean a(Object obj) {
                            return this.b.m((com.xunmeng.pinduoduo.mall.combiner_order.z) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    }).f(), 0);
                    if (zVar == null) {
                        Logger.logI("PDDFragment", "updateSelectedGoods selectedSkuEntity null " + this.bg.g, "0");
                        this.bg.t();
                        return;
                    }
                    this.bg.u(zVar, aVar2);
                }
            }
        }
    }

    public void e() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan;
        if (!com.android.efix.d.c(new Object[0], this, f17836a, false, 22390).f1422a && (bottomRecPriceInfoTitan = this.bc) != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22416).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.t.a.b(new com.xunmeng.pinduoduo.mall.a.c() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.2
            @Override // com.xunmeng.pinduoduo.mall.a.c
            public void c(List<String> list) {
                String str = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 0);
                NewMallSearchResultFragment.this.aI = (String) com.xunmeng.pinduoduo.mall.c.r.a(list, 1);
                if (NewMallSearchResultFragment.this.aB != null) {
                    NewMallSearchResultFragment.this.aB.v = NewMallSearchResultFragment.this.aI;
                    NewMallSearchResultFragment.this.aB.w = str;
                }
            }
        }, Arrays.asList("/legoTemplate/coupon_detail_dialog", "/legoTemplate/collect_order_assistance", "/legoTemplate/mall_detail_page"));
    }

    @Override // com.xunmeng.pinduoduo.common.c.a.b
    public void g(List<Goods> list) {
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{list}, this, f17836a, false, 22472).f1422a && isAdded()) {
            int[] t = this.au.t(null);
            if (t.length > 0) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0);
            }
            this.at.y(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getReferPageContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17836a, false, 22495);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, String> referPageContext = super.getReferPageContext();
        if (referPageContext != null) {
            referPageContext.remove("refer_page_id");
        }
        return referPageContext;
    }

    @Override // com.xunmeng.pinduoduo.mall.search.z
    public void h(MallSearchResultApi mallSearchResultApi, int i, String str, String str2) {
        boolean z;
        boolean z2;
        int i2 = 4;
        int i3 = 0;
        i3 = 0;
        if (!com.android.efix.d.c(new Object[]{mallSearchResultApi, new Integer(i), str, str2}, this, f17836a, false, 22441).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            bF(mallSearchResultApi);
            this.at.m = mallSearchResultApi.hasUnsupportedShippingGoods;
            this.aR = null;
            this.at.stopLoadingMore();
            dismissErrorStateView();
            List<MallGoods> list = mallSearchResultApi.items;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z && list != null && list.isEmpty() && this.at.A() == 0) {
                hideLoading();
                bK();
            } else {
                this.aT = str2;
                bH(z, mallSearchResultApi);
                com.xunmeng.pinduoduo.mall.entity.k kVar = this.bk;
                if (kVar != null) {
                    kVar.l(str2);
                }
                this.aw.a(str2);
                this.aP = i;
                View view = this.av;
                if (view != null && view.getVisibility() == 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.av, 8);
                }
                if (this.al.getVisibility() == 8) {
                    this.al.setVisibility(0);
                }
                if (list != null && !list.isEmpty() && this.as.getVisibility() == 8) {
                    this.as.setVisibility(0);
                }
                PLog.logI("PDDFragment", "recommendIndex " + mallSearchResultApi.recommendIndex, "0");
                this.at.v(list, z, mallSearchResultApi.recommendIndex, mallSearchResultApi.getMergePayRuleVoBean());
                if (z) {
                    hideLoading();
                    PLog.logI("PDDFragment", "searchTotal " + mallSearchResultApi.searchTotal, "0");
                    if (mallSearchResultApi.searchTotal > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.aY = z2;
                    bP(true);
                    if (!this.at.C()) {
                        this.as.scrollToPosition(0);
                    }
                }
                if (list != null) {
                    int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                    if (z) {
                        this.at.J();
                    }
                    if (this.at.C()) {
                        this.aL.h(this, this.at.K(0, Math.min(u, 20), list), false, z, true, this.ah, this.c);
                    }
                    if (mallSearchResultApi.correctionWord != null && !TextUtils.isEmpty(mallSearchResultApi.correctionWord)) {
                        bG(mallSearchResultApi.correctionWord);
                        bg.a().h(this.bp);
                        bg.a().b("NewMallSearchResultFragment#showSearchResultupdateResultInfo", this.bp, 2000L);
                    } else {
                        bJ(z, mallSearchResultApi.searchTotal);
                    }
                    if (z) {
                        MallSearchStickyView mallSearchStickyView = this.ai;
                        if (this.at.C()) {
                            i2 = 1;
                        }
                        mallSearchStickyView.setScrollEnabled(u > i2);
                    }
                    i3 = u;
                }
            }
            bI(i3);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.search.z
    public void i(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17836a, false, 22453).f1422a || !isAdded()) {
            return;
        }
        hideLoading();
        if (i == 1 && TextUtils.isEmpty(this.aR)) {
            showErrorStateView(-1);
        } else {
            showNetworkErrorToast();
        }
        this.at.stopLoadingMore();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f17836a, false, 22414);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.pdd_res_0x7f0c02ff, viewGroup, false);
        this.ak = (CommonSearchResultTitleBarView) inflate.findViewById(R.id.pdd_res_0x7f091033);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f09102a);
        this.am = linearLayout;
        linearLayout.setVisibility(8);
        ViewStub viewStub = (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e44);
        this.ar = viewStub;
        View inflate2 = viewStub.inflate();
        this.ar.setVisibility(8);
        this.aA = new com.xunmeng.pinduoduo.mall.o.f(inflate2, this.bm, bQ(), "mall_search_result_page");
        this.al = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f09102b);
        this.aq = inflate.findViewById(R.id.pdd_res_0x7f09102e);
        this.an = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09102f);
        this.ao = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f091032);
        this.ap = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091031);
        this.ay = inflate.findViewById(R.id.pdd_res_0x7f09025d);
        this.aB = (MallCombinedOrderView) inflate.findViewById(R.id.pdd_res_0x7f0904fb);
        this.as = (MallProductListView) inflate.findViewById(R.id.pdd_res_0x7f091028);
        this.aj = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f091027);
        this.ai = (MallSearchStickyView) inflate.findViewById(R.id.pdd_res_0x7f091034);
        this.ax = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091029);
        this.aC = (BrowseRedPacketView) inflate.findViewById(R.id.pdd_res_0x7f09024e);
        this.aw = new com.xunmeng.pinduoduo.mall.b.o(getContext(), this.bm);
        this.bg = new com.xunmeng.pinduoduo.mall.widget.a(inflate, this.c, this.aK, this.aB);
        bx();
        this.al.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.aw.a(this.aT);
        this.al.setAdapter(this.aw);
        this.al.setVisibility(8);
        this.as.setPullRefreshEnabled(false);
        this.as.setItemAnimator(null);
        com.xunmeng.pinduoduo.mall.entity.k g = new k.a().a(getContext()).c(getListId()).b(this.c).e(bQ()).f(this.bn).d(this.aS).g();
        this.bk = g;
        w wVar = new w(g, this.c, this.ah, this, this.be, this.as);
        this.at = wVar;
        wVar.setOnLoadMoreListener(this);
        this.at.setOnBindListener(this);
        this.at.n = new com.xunmeng.pinduoduo.mall.a.j() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.9
            @Override // com.xunmeng.pinduoduo.mall.a.j
            public void a(boolean z2) {
                NewMallSearchResultFragment.this.d = true;
                NewMallSearchResultFragment.this.at.o();
                NewMallSearchResultFragment newMallSearchResultFragment = NewMallSearchResultFragment.this;
                newMallSearchResultFragment.bD(newMallSearchResultFragment.aM, NewMallSearchResultFragment.this.aT);
                NewMallSearchResultFragment.this.at.k = true;
            }

            @Override // com.xunmeng.pinduoduo.mall.a.j
            public void b() {
            }
        };
        this.at.G(this.aZ, this.ba);
        this.bf.l(al.h(this.ba));
        this.at.w(this.bb);
        this.as.setAdapter(this.at);
        MallStaggeredGridLayoutManager mallStaggeredGridLayoutManager = new MallStaggeredGridLayoutManager(2, 1);
        this.au = mallStaggeredGridLayoutManager;
        this.as.setLayoutManager(mallStaggeredGridLayoutManager);
        this.as.addItemDecoration(this.at.q());
        this.as.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.g

            /* renamed from: a  reason: collision with root package name */
            private final NewMallSearchResultFragment f17851a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f17851a.w(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17851a = this;
            }
        });
        this.as.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.10
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (NewMallSearchResultFragment.this.ax.getVisibility() == 0) {
                    bg.a().h(NewMallSearchResultFragment.this.bp);
                    NewMallSearchResultFragment.this.ax.setVisibility(8);
                }
            }
        });
        this.ak.u(this.aM);
        this.ak.setOnQueryLayoutDeleteListener(new CommonSearchResultTitleBarView.a(this) { // from class: com.xunmeng.pinduoduo.mall.search.o
            private final NewMallSearchResultFragment b;

            @Override // com.xunmeng.pinduoduo.app_search_common.widgets.CommonSearchResultTitleBarView.a
            public void a(int i, CommonSearchResultQueryLayout commonSearchResultQueryLayout) {
                this.b.v(i, commonSearchResultQueryLayout);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.ak.getSearchBackIconView().setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.p

            /* renamed from: a  reason: collision with root package name */
            private final NewMallSearchResultFragment f17857a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17857a.u(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17857a = this;
            }
        });
        this.ak.getTagScrollView().setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.q

            /* renamed from: a  reason: collision with root package name */
            private final NewMallSearchResultFragment f17858a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f17858a.t(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17858a = this;
            }
        });
        this.ai.addOnLayoutChangeListener(new AnonymousClass11());
        this.ai.setHeaderHeight(aQ);
        this.ay.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.r

            /* renamed from: a  reason: collision with root package name */
            private final NewMallSearchResultFragment f17859a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17859a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17859a = this;
            }
        });
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            MallCombinedOrderView mallCombinedOrderView = this.aB;
            if (mallCombinedOrderView != null) {
                boolean E = mallCombinedOrderView.E();
                MallCombinedOrderView mallCombinedOrderView2 = this.aB;
                BrowseRedPacketView browseRedPacketView = this.aC;
                if (bN() && E) {
                    z = true;
                }
                mallCombinedOrderView2.L(browseRedPacketView, z, this.aB.t);
            }
            com.xunmeng.pinduoduo.mall.m.d.f(this.c).s(this.aC, this);
            this.aD = com.xunmeng.pinduoduo.mall.m.d.f(this.c).r();
        }
        bC(this.aM);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.mall.search.z
    public void j(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17836a, false, 22455).f1422a || !isAdded()) {
            return;
        }
        hideLoading();
        if (i2 == 1 && TextUtils.isEmpty(this.aR)) {
            showErrorStateView(i);
        } else {
            showServerErrorToast();
        }
        this.at.stopLoadingMore();
    }

    @Override // com.xunmeng.pinduoduo.mall.search.z
    public void k(be beVar, boolean z, boolean z2, boolean z3) {
        if (!com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22458).f1422a && isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.at.I(beVar, z, z2, z3);
            if (z2) {
                this.as.scrollToPosition(0);
            }
        }
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22475).f1422a) {
            return;
        }
        bM(false);
        this.ai.scrollTo(0, 0);
        this.as.scrollToPosition(0);
        w wVar = this.at;
        if (wVar != null && wVar.C()) {
            this.aL.h(this, this.at.K(0, 20, null), false, true, false, this.ah, this.c);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f17836a, false, 22411).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        MallProductListView mallProductListView = this.as;
        w wVar = this.at;
        this.bi = new ImpressionTracker(new RecyclerViewTrackableManager(mallProductListView, wVar, wVar));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f17836a, false, 22410).f1422a) {
            return;
        }
        super.onAttach(context);
        y yVar = new y(this);
        this.aL = yVar;
        yVar.attachView(this);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17836a, false, 22480).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            this.bi.startTracking();
        } else {
            this.bi.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
        int i2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{adapter, new Integer(i)}, this, f17836a, false, 22463).f1422a) {
            return;
        }
        if (this.at.C()) {
            i2 = 4;
        } else {
            i2 = 8;
        }
        if (i >= i2) {
            z = true;
        }
        bL(z);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f17836a, false, 22405).f1422a) {
            return;
        }
        super.onCreate(bundle);
        bv();
        bu();
        bq();
        registerEvent(bo);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22484).f1422a) {
            return;
        }
        super.onDestroy();
        if (this.aV) {
            bg.a().h(this.bp);
        }
        e();
        unRegisterEvent(bo);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22486).f1422a) {
            return;
        }
        super.onFinished();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22462).f1422a || this.aP == 0) {
            return;
        }
        bD(this.aM, this.aT);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22482).f1422a) {
            return;
        }
        super.onPause();
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.c);
            if (!f.x()) {
                f.k();
                f.n();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        com.xunmeng.pinduoduo.mall.widget.a aVar;
        if (com.android.efix.d.c(new Object[]{message0}, this, f17836a, false, 22397).f1422a) {
            return;
        }
        super.onReceive(message0);
        String str = message0.name;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1285983296:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "close_browse_red_packet_view")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -619219183:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.FAVORITE_CHANED)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1299289573:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "OrderCreatedNotification")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1414741991:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mall_sku_changed")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4 && message0.payload != null) {
                            String optString = message0.payload.optString("goods_id");
                            if (!TextUtils.isEmpty(optString)) {
                                br(optString);
                                return;
                            }
                            Logger.logE("PDDFragment", "MALL_SKU_CHANGED:" + optString, "0");
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.mall.c.o.b(this.aC);
                    return;
                }
                bs("OrderCreatedNotification", false, message0.payload);
                return;
            }
            JSONObject jSONObject = message0.payload;
            if (jSONObject != null) {
                int optInt = jSONObject.optInt("type", -1);
                if (optInt == -1) {
                    optInt = jSONObject.optInt("publisher_type", -1);
                }
                if (optInt == 0 || 1 == optInt) {
                    bs(BotMessageConstants.FAVORITE_CHANED, optInt == 0, jSONObject);
                }
                if (optInt == 0 && (optJSONObject = jSONObject.optJSONObject("params")) != null && (optJSONObject2 = optJSONObject.optJSONObject("extend_map")) != null) {
                    String optString2 = optJSONObject2.optString("fav_private_domain_cart");
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.b, optString2) || com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.mall.e.a.f17540a, optString2)) {
                        String optString3 = optJSONObject.optString("goods_id");
                        String str2 = null;
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("2", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                            str2 = optJSONObject.optString("sku_id");
                            Logger.logI("PDDFragment", "FAVORITE_CHANED sku_id " + str2, "0");
                            if (TextUtils.isEmpty(str2)) {
                                str2 = optJSONObject.optString("default_sku_id");
                                Logger.logI("PDDFragment", "FAVORITE_CHANED default_sku_id " + str2, "0");
                            }
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.xunmeng.pinduoduo.mall.c.s.bm())) {
                            str2 = optJSONObject.optString("default_sku_id");
                            Logger.logI("PDDFragment", "FAVORITE_CHANED 2 default_sku_id  " + str2, "0");
                        }
                        if (!isResumed() && da() && !TextUtils.isEmpty(str2) && (aVar = this.bg) != null) {
                            aVar.p(optString3, str2, com.xunmeng.pinduoduo.aop_defensor.l.q(message0));
                        }
                    }
                }
            }
        } else if (com.xunmeng.pinduoduo.mall.c.s.j()) {
            if (message0.payload.optInt("type") == 1) {
                if (com.xunmeng.pinduoduo.mall.c.s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.c).v();
                    return;
                }
                return;
            }
            bD(this.aM, this.aT);
            bx();
            this.aB.N(this.be, false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22406).f1422a) {
            return;
        }
        super.onResume();
        if (com.xunmeng.pinduoduo.mall.c.s.d()) {
            com.xunmeng.pinduoduo.mall.m.d f = com.xunmeng.pinduoduo.mall.m.d.f(this.c);
            if (this.aE) {
                f.n();
            } else {
                this.aE = true;
            }
            f.p(this.aD);
            if (f.x()) {
                f.k();
                f.w(false);
            }
            f.m();
            if (com.xunmeng.pinduoduo.mall.m.d.c == null) {
                f.g(f);
            }
            com.xunmeng.pinduoduo.mall.c.o.a(this.aC, 0);
            MallCombinedOrderView mallCombinedOrderView = this.aB;
            if (mallCombinedOrderView != null) {
                com.xunmeng.pinduoduo.mall.entity.p currentPageTabInfo = mallCombinedOrderView.getCurrentPageTabInfo();
                com.xunmeng.pinduoduo.mall.widget.a aVar = this.bg;
                if (aVar != null && aVar.s() && currentPageTabInfo != null) {
                    this.bg.q(currentPageTabInfo);
                    this.aB.M();
                }
            }
        }
        com.xunmeng.pinduoduo.mall.m.c.c(this.c, getContext());
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22476).f1422a) {
            return;
        }
        bD(this.aM, this.aT);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22407).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pinduoduo.mall.widget.a aVar = this.bg;
        if (aVar != null) {
            aVar.o();
        }
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        if (com.android.efix.d.c(new Object[0], this, f17836a, false, 22403).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073VM", "0");
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            this.aL.i(this, this.at.u());
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17836a, false, 22508).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(View view) {
        bB(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(int i, CommonSearchResultQueryLayout commonSearchResultQueryLayout) {
        bB(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x() {
        this.aV = false;
        if (this.bj == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.bj = ofFloat;
            ofFloat.setDuration(200L);
            this.bj.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.n

                /* renamed from: a  reason: collision with root package name */
                private final NewMallSearchResultFragment f17856a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f17856a.y(valueAnimator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17856a = this;
                }
            });
            this.bj.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (NewMallSearchResultFragment.this.isAdded()) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) NewMallSearchResultFragment.this.ax.getLayoutParams();
                        marginLayoutParams.topMargin = 0;
                        NewMallSearchResultFragment.this.ax.setLayoutParams(marginLayoutParams);
                        NewMallSearchResultFragment.this.ax.setVisibility(8);
                    }
                }
            });
        }
        if (this.ax.getVisibility() == 0) {
            this.bj.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bE(String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f17836a, false, 22434).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.aP == 0) {
            generateListId();
            showLoading(com.pushsdk.a.d, new String[0]);
        }
        boolean z = this.aX;
        if (z) {
            str4 = "2";
        } else {
            str4 = "1";
        }
        String str7 = str4;
        if (z) {
            str5 = com.pushsdk.a.d;
        } else {
            str5 = str;
        }
        if (z) {
            str6 = this.aN;
        } else {
            str6 = com.pushsdk.a.d;
        }
        this.aL.c = this.aH;
        this.aL.d = this.aJ;
        this.aL.g(this, this.c, this.aO, str5, str6, this.aP + 1, this.ah, str2, this.bh, str7, str3, this.bf.k(), this.az, this.d);
        this.az = "0";
    }

    @Override // com.xunmeng.pinduoduo.mall.combiner_order.o
    public boolean da() {
        CombinedOrderModel combinedOrderModel = this.aK;
        if (combinedOrderModel != null && combinedOrderModel.f != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n(com.xunmeng.pinduoduo.mall.i.a aVar) {
        return j$$ExternalSynthetic0.m0(aVar.goods_id, this.bg.f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        this.aw.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        String str;
        if (this.at.B()) {
            str = this.at.E();
        } else {
            str = "TYPE_PRODUCT_NORMAL";
        }
        bQ().b(str, this.at.F());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(final Map map) {
        if (map != null) {
            this.aB.O(this.be, new com.xunmeng.pinduoduo.mall.combiner_order.f() { // from class: com.xunmeng.pinduoduo.mall.search.NewMallSearchResultFragment.3
                @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                public void e(String str, com.xunmeng.pinduoduo.mall.entity.combinedOrder.b bVar) {
                    if (!com.xunmeng.pinduoduo.util.a.c(NewMallSearchResultFragment.this.getContext()) && bVar != null && NewMallSearchResultFragment.this.aK != null) {
                        NewMallSearchResultFragment.this.aK.w(NewMallSearchResultFragment.this.be, bVar);
                        NewMallSearchResultFragment.this.aB.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, NewMallSearchResultFragment.this.aB.getCurrentPageTabInfo()), NewMallSearchResultFragment.this.c, NewMallSearchResultFragment.this.ah);
                        NewMallSearchResultFragment.this.aB.aa(bVar.c, NewMallSearchResultFragment.this.be);
                        b.C0724b f = bVar.f();
                        if (NewMallSearchResultFragment.this.bd) {
                            boolean z = false;
                            if (f != null) {
                                NewMallSearchResultFragment.this.aB.t = true;
                                NewMallSearchResultFragment.this.aB.setCollectOrderCouponVisible(true);
                                NewMallSearchResultFragment.this.aB.setCouponPromptVo(f);
                                NewMallSearchResultFragment.this.aB.K(NewMallSearchResultFragment.this.ay, NewMallSearchResultFragment.this.aB.E(), true);
                                MallCombinedOrderView mallCombinedOrderView = NewMallSearchResultFragment.this.aB;
                                BrowseRedPacketView browseRedPacketView = NewMallSearchResultFragment.this.aC;
                                if (NewMallSearchResultFragment.this.aB.E() && NewMallSearchResultFragment.this.bN()) {
                                    z = true;
                                }
                                mallCombinedOrderView.L(browseRedPacketView, z, true);
                            } else {
                                NewMallSearchResultFragment.this.aB.t = false;
                                NewMallSearchResultFragment.this.aB.setCollectOrderCouponVisible(false);
                                NewMallSearchResultFragment.this.aB.K(NewMallSearchResultFragment.this.ay, NewMallSearchResultFragment.this.aB.E(), false);
                                NewMallSearchResultFragment.this.aB.L(NewMallSearchResultFragment.this.aC, NewMallSearchResultFragment.this.aB.E(), false);
                            }
                        }
                        boolean E = NewMallSearchResultFragment.this.aB.E();
                        NewMallSearchResultFragment.this.aB.K(NewMallSearchResultFragment.this.ay, E, NewMallSearchResultFragment.this.aB.t);
                        NewMallSearchResultFragment.this.by(E);
                        NewMallSearchResultFragment.this.aB.U(bVar.b, bVar.f17585a);
                        if (NewMallSearchResultFragment.this.da()) {
                            NewMallSearchResultFragment.this.bz();
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.f
                public void f() {
                    NewMallSearchResultFragment.this.be.l(true);
                    NewMallSearchResultFragment.this.aB.D((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, NewMallSearchResultFragment.this.aB.getCurrentPageTabInfo()), NewMallSearchResultFragment.this.c, NewMallSearchResultFragment.this.c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean m(com.xunmeng.pinduoduo.mall.combiner_order.z zVar) {
        return j$$ExternalSynthetic0.m0(zVar.b().getSku_id(), this.bg.g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean t(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            bB(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean w(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.at.C() && action == 0) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = this.au;
            int[] t = staggeredGridLayoutManager.t(new int[staggeredGridLayoutManager.getSpanCount()]);
            if (t.length > 0) {
                this.aL.h(this, this.at.L(com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0)), false, false, false, this.ah, this.c);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(ValueAnimator valueAnimator) {
        if (isAdded()) {
            float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ax.getLayoutParams();
            marginLayoutParams.topMargin = (int) (d * ScreenUtil.dip2px(30.0f));
            this.ax.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        l();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return true;
    }
}
