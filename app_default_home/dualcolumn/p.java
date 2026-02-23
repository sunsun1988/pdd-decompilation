package com.xunmeng.pinduoduo.app_default_home.dualcolumn;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyData;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.entity.HomePageData;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p extends BaseLoadingListAdapter implements com.xunmeng.pinduoduo.app_default_home.a.b.d, ITrack {
    public static com.android.efix.a g;
    private final com.xunmeng.pinduoduo.app_default_home.util.e T;
    private com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g U;
    private Context V;
    private PDDFragment W;
    private RecyclerView X;
    private com.xunmeng.pinduoduo.app_default_home.holder.c Y;
    private String Z;
    private int aa;
    public com.xunmeng.pinduoduo.app_default_home.dualcolumn.header.g h;
    public int i = -1;
    private int ab = 0;
    public boolean j = false;
    private boolean ac = false;
    private int ad = 0;
    private boolean ae = false;
    private RecyclerView.OnScrollListener af = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.p.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7184a;

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f7184a, false, 20474).f1422a) {
                return;
            }
            super.onScrollStateChanged(recyclerView, i);
            p.this.i = i;
            if (i == 0 && p.this.j) {
                p.this.j = false;
                p.this.n();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f7184a, false, 20476).f1422a) {
                return;
            }
            super.onScrolled(recyclerView, i, i2);
            if (i2 < 0 && p.this.i == 1) {
                p.this.l();
            }
            p.this.m();
        }
    };
    private Runnable ag = new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.p.2

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7185a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f7185a, false, 20473).f1422a) {
                return;
            }
            p.this.h.j();
        }
    };

    private String ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20519);
        if (c.f1422a) {
            return (String) c.b;
        }
        PDDFragment pDDFragment = this.W;
        if (pDDFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) {
            return ((com.xunmeng.pinduoduo.app_default_home.i) pDDFragment).E();
        }
        return null;
    }

    private void ai(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, g, false, 20548).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.app_default_home.holder.b)) {
            if (com.xunmeng.pinduoduo.app_default_home.c.c.g()) {
                com.xunmeng.pinduoduo.app_default_home.holder.b bVar = (com.xunmeng.pinduoduo.app_default_home.holder.b) viewHolder;
                if (this.ac && i - d() < this.ad) {
                    z = true;
                }
                bVar.setGrayMode(z);
            } else if (this.ac) {
                ((com.xunmeng.pinduoduo.app_default_home.holder.b) viewHolder).setGrayMode(false);
            }
        }
    }

    public void A(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 20618).f1422a) {
            return;
        }
        if (!z) {
            this.h.y();
        }
        this.U.l();
    }

    public void B() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20633).f1422a) {
            return;
        }
        this.h.z();
    }

    public int C(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20634);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return d() + i;
    }

    public void D(HomePageData homePageData, boolean z) {
        if (com.android.efix.d.c(new Object[]{homePageData, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 20644).f1422a) {
            return;
        }
        boolean isGrayMode = homePageData.isGrayMode();
        this.ac = isGrayMode;
        if (isGrayMode) {
            this.ad = homePageData.getGrayModeGoodsCount();
        }
        PLog.logI("PddHome.DefaultHomeParentAdapter", "setHomeHeaderData mIsGrayMode = " + this.ac + ", grayBodyCardNum = " + this.ad, "0");
        this.h.u(homePageData, z);
    }

    public void E(HomeBodyData homeBodyData, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        if (com.android.efix.d.c(new Object[]{homeBodyData, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0)}, this, g, false, 20655).f1422a) {
            return;
        }
        p().k(homeBodyData, z, z2, str, z3, z4);
    }

    public boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20660);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.aimi.android.common.auth.b.S()) {
            return false;
        }
        int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(this.X);
        int d = d();
        PLog.logI("PddHome.DefaultHomeParentAdapter", "canShowBubble(), firstVisibleItemPosition = " + e + ", countAboveBody = " + d, "0");
        return e > d;
    }

    public boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20665);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(this.X);
        int d = d();
        PLog.logI("PddHome.DefaultHomeParentAdapter", "isOverGoodsListTop(), firstVisibleItemPosition = " + e + ", countAboveBody = " + d, "0");
        return e >= d;
    }

    public int H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20668);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (NewAppConfig.e()) {
            return Math.min(this.h.l("recommend_fresh_info_lite"), this.h.l("billion_subsidy_entrance_lite"));
        }
        return Math.min(this.h.l("recommend_fresh_info"), this.h.l("billion_subsidy_entrance_dy"));
    }

    public boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20670);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int d = com.xunmeng.pinduoduo.app_default_home.util.i.d(this.X);
        return d != -1 && getItemViewType(d) == 9998;
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20675).f1422a) {
            return;
        }
        this.h.C();
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20678).f1422a) {
            return;
        }
        this.h.D();
    }

    public void L(Map<String, PriceInfo> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, g, false, 20682).f1422a) {
            return;
        }
        p().Y(map);
    }

    public int M(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20684);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.U.v(i);
    }

    public SparseIntArray N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20692);
        if (c.f1422a) {
            return (SparseIntArray) c.b;
        }
        return this.h.E();
    }

    public Map<Integer, Integer> O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20694);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.h.F();
    }

    public boolean P(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, g, false, 20696);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int l = this.h.l(str);
        return l >= 0 && l >= com.xunmeng.pinduoduo.app_default_home.util.i.e(this.X) && l <= com.xunmeng.pinduoduo.app_default_home.util.i.d(this.X);
    }

    public int Q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, g, false, 20697);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.h.l(str);
    }

    public void R(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 20698).f1422a) {
            return;
        }
        this.U.F(z);
    }

    public void S() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20699).f1422a) {
            return;
        }
        this.h.G();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public List<HomeBodyEntity> a() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20610);
        if (c.f1422a) {
            return (List) c.b;
        }
        return p().m();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public int b(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20683);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.U.u(i);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public String c(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20680);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.U.s(i);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public int d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20539);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.h.g();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20689).f1422a) {
            return;
        }
        this.U.w();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.a.b.d
    public void f(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, g, false, 20691).f1422a) {
            return;
        }
        this.U.x(i, str);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        Trackable r;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, g, false, 20576);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 5) {
                    arrayList.add(new com.xunmeng.pinduoduo.app_default_home.j("rec_footer"));
                } else if (itemViewType != 9998) {
                    if (b < this.h.g()) {
                        r = this.h.r(b);
                    } else {
                        r = p().r(b - d());
                    }
                    if (r != null) {
                        arrayList.add(r);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    @Deprecated
    public int getDataPosition(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20555);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return r(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20538);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return d() + p().g() + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20568);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < getItemCount() - 1) {
            if (i < this.h.g()) {
                return this.h.h(i);
            }
            return p().h(i - d());
        } else if (isFirstPageLoaded()) {
            if (getHasMorePage()) {
                return 9998;
            }
            return 5;
        } else {
            return 9997;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getPreLoadingOffset() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20558);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.T.b();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20562);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !w();
    }

    public void k(boolean z, VisibleType visibleType) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, g, false, 20502).f1422a) {
            return;
        }
        this.h.i(z, visibleType);
        this.U.f(z, visibleType);
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20504).f1422a) {
            return;
        }
        String ah = ah();
        if (!TextUtils.equals(ah, this.Z)) {
            PLog.logI("PddHome.DefaultHomeParentAdapter", "scroll up! listId = " + ah, "0");
            this.Z = ah;
            NewEventTrackerUtils.with(this.V).pageElSn(99595).append("max_visible_idx", r(com.xunmeng.pinduoduo.app_default_home.util.i.d(this.X))).op(EventStat.Op.DOWN_SLIDE).track();
        }
    }

    public void m() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20516).f1422a) {
            return;
        }
        HandlerBuilder.getMainHandler(ThreadBiz.Home).removeCallbacks(this.ag);
        HandlerBuilder.getMainHandler(ThreadBiz.Home).postDelayed("DefaultHomeParentAdapter#onRecyclerViewScrolled", this.ag, 200L);
    }

    public void n() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20521).f1422a) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.X.getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000721R", "0");
            ((StaggeredGridLayoutManager) layoutManager).o();
            this.X.invalidateItemDecorations();
        }
    }

    public void o(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, g, false, 20536).f1422a) {
            return;
        }
        this.aa = i;
        this.ab = i2;
        com.xunmeng.pinduoduo.app_default_home.holder.c cVar = this.Y;
        if (cVar != null) {
            cVar.b(i, i2);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, g, false, 20541).f1422a) {
            return;
        }
        ai(viewHolder, i);
        if (i < this.h.g()) {
            this.h.p(viewHolder, i);
            if (i == this.h.g() - 1) {
                this.j = true;
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_default_home.holder.c) {
            ((com.xunmeng.pinduoduo.app_default_home.holder.c) viewHolder).b(this.aa, this.ab);
        } else {
            p().p(viewHolder, i - d());
            if (i == d()) {
                com.xunmeng.pinduoduo.home.base.d.a.c("impr_ratio_default_home", this.X, i);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, g, false, 20540).f1422a) {
            return;
        }
        try {
            super.onBindViewHolder(viewHolder, i);
        } catch (Exception e) {
            if (!NewAppConfig.debuggable()) {
                com.xunmeng.pinduoduo.app_default_home.util.i.b();
                PLog.e("PddHome.DefaultHomeParentAdapter", e);
                ITracker.error().e(30016).b(true).d(1).f(com.xunmeng.pinduoduo.aop_defensor.l.s(e)).l();
                return;
            }
            throw e;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, g, false, 20524);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (i == 5) {
            com.xunmeng.pinduoduo.app_default_home.holder.c a2 = com.xunmeng.pinduoduo.app_default_home.holder.c.a(viewGroup);
            this.Y = a2;
            ((StaggeredGridLayoutManager.b) a2.itemView.getLayoutParams()).c(true);
            return this.Y;
        }
        PLog.logI("PddHome.DefaultHomeParentAdapter", "onCreateHolder type:" + i, "0");
        RecyclerView.ViewHolder o = this.h.o(viewGroup, i);
        if (o == null) {
            if (com.xunmeng.pinduoduo.app_default_home.util.b.k() && !this.ae) {
                if (!com.xunmeng.pinduoduo.app_default_home.d.a.a().f()) {
                    com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_first_body_create");
                }
                this.ae = true;
            }
            return p().o(viewGroup, i);
        }
        return o;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, g, false, 20551).f1422a) {
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
        this.h.v(viewHolder);
        this.U.ag(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, g, false, 20552).f1422a) {
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
        this.h.w(viewHolder);
        this.U.ah(viewHolder);
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 20550).f1422a) {
            return;
        }
        this.h.x();
        this.U.ai();
    }

    public int r(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20557);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i - d();
    }

    public List<String> s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20586);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        List<String> m = this.h.m();
        if (m != null) {
            arrayList.addAll(m);
        }
        List<String> i = this.U.i();
        if (i != null) {
            arrayList.addAll(i);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void setHasMorePage(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 20554).f1422a) {
            return;
        }
        super.setHasMorePage(z);
        if (!z) {
            onBindLoadingFooter(this.loadingFooterHolder);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void setPreLoadingOffset(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 20560).f1422a) {
            return;
        }
        this.T.c(i);
    }

    public void t(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, g, false, 20592).f1422a) {
            return;
        }
        this.h.n(message0);
        this.U.j(message0);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, g, false, 20580).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.app_default_home.j) {
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "97600");
                    EventTrackSafetyUtils.trackEvent(this.V, EventStat.Event.GENERAL_IMPR, hashMap);
                } else if (!this.h.B(trackable)) {
                    p().T(trackable);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, g, false, 20708).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public RecyclerView.ItemDecoration u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20596);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.p.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7186a;

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition;
                if (com.android.efix.d.c(new Object[]{rect, view, recyclerView, state}, this, f7186a, false, 20477).f1422a || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) < 0) {
                    return;
                }
                int itemViewType = p.this.getItemViewType(childAdapterPosition);
                int e = ((StaggeredGridLayoutManager.b) view.getLayoutParams()).e();
                if (childAdapterPosition < p.this.h.g()) {
                    p.this.h.q(childAdapterPosition, e, itemViewType, rect, false);
                } else if (childAdapterPosition >= p.this.d()) {
                    p.this.p().q(childAdapterPosition - p.this.d(), e, itemViewType, rect, p.this.h.A());
                }
            }
        };
    }

    public boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20601);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getItemCount() <= 2;
    }

    public boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20603);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return p().n();
    }

    public boolean x() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20606);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int g2 = this.h.g();
        if (com.xunmeng.pinduoduo.home.base.util.a.h()) {
            i = 2;
        } else {
            i = 1;
        }
        return g2 <= i;
    }

    public HomePageData y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20608);
        if (c.f1422a) {
            return (HomePageData) c.b;
        }
        return this.h.t();
    }

    public int z() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, g, false, 20611);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return p().ad();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context, PDDFragment pDDFragment, RecyclerView recyclerView, com.xunmeng.pinduoduo.app_default_home.util.e eVar, com.xunmeng.pinduoduo.app_default_home.g gVar) {
        this.aa = 0;
        this.V = context;
        this.W = pDDFragment;
        this.T = eVar;
        this.X = recyclerView;
        this.h = new com.xunmeng.pinduoduo.app_default_home.dualcolumn.header.g(context, pDDFragment, this, recyclerView, gVar);
        this.U = new com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g(context, pDDFragment, this, recyclerView);
        recyclerView.addOnScrollListener(this.af);
        this.aa = context.getResources().getColor(R.color.pdd_res_0x7f060351);
    }

    public com.xunmeng.pinduoduo.app_default_home.threeColumn.a p() {
        return this.U;
    }
}
