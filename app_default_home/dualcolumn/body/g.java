package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.RoundedCornerFrameLayout;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_default_home.HomeBodyViewModel;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.p;
import com.xunmeng.pinduoduo.app_default_home.e.k;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.util.m;
import com.xunmeng.pinduoduo.app_default_home.util.n;
import com.xunmeng.pinduoduo.app_default_home.util.o;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends com.xunmeng.pinduoduo.app_default_home.threeColumn.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7145a;
    private final LayoutInflater aj;
    private Context ak;
    private com.xunmeng.android_ui.c.a.c al;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a am;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a an;
    private HomeBodyViewModel ao;
    private boolean ap;
    private com.xunmeng.pinduoduo.app_dynamic_view.b.c aq;
    private a ar;
    private final com.xunmeng.pinduoduo.app_dynamic_view.b.a as;
    private int at;
    private RecyclerView.OnScrollListener au;
    private com.xunmeng.android_ui.b.c av;
    private com.xunmeng.android_ui.b.a aw;
    private HomeBodyEntity ax;
    public p b;
    public PDDFragment c;
    public final RecyclerView d;
    public List<HomeBodyEntity> e;

    private int aA(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, f7145a, false, 20565);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!(view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            return 0;
        }
        return ((StaggeredGridLayoutManager.b) view.getLayoutParams()).e();
    }

    private boolean aB(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20578);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i == 0) {
            return true;
        }
        if (i != 1 || l.u(this.e) <= 0) {
            return false;
        }
        return !((HomeBodyEntity) l.y(this.e, 0)).fullSpan;
    }

    private int aC(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f7145a, false, 20607);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < l.u(this.e); i++) {
                HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, i);
                if (homeBodyEntity != null && TextUtils.equals(str, homeBodyEntity.getTemplateSn())) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "show_sku") != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void aD(java.util.List<java.lang.Object> r8, android.content.Context r9, final com.xunmeng.pinduoduo.app_dynamic_view.f.b r10) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.aD(java.util.List, android.content.Context, com.xunmeng.pinduoduo.app_dynamic_view.f.b):void");
    }

    private HomeBodyEntity aE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7145a, false, 20625);
        if (c.f1422a) {
            return (HomeBodyEntity) c.b;
        }
        if (this.ax == null) {
            this.ax = HomeBodyEntity.generateLoadingViewData();
        }
        return this.ax;
    }

    private void aF(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20635).f1422a) {
            return;
        }
        this.al.i();
        this.b.notifyItemInserted(i);
    }

    private void aG(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7145a, false, 20636).f1422a) {
            return;
        }
        this.al.i();
        this.b.notifyItemRangeInserted(i, i2);
    }

    private boolean aH(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20646);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(this.d);
        int d = com.xunmeng.pinduoduo.app_default_home.util.i.d(this.d);
        PLog.logI("PddHome.SubGoodsAdapter", "isVisible  pos = " + i + ", firstVisiblePos = " + e + ", lastVisiblePos " + d + ", getItemCount = " + this.b.getItemCount(), "0");
        return e >= 0 && d >= e && i >= e && i <= d;
    }

    private void aI(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20648).f1422a) {
            return;
        }
        if (i < 0) {
            PLog.logE("PddHome.SubGoodsAdapter", "removeItemInBodyList() invalid, posInBodyList is " + i, "0");
            return;
        }
        PLog.logI("PddHome.SubGoodsAdapter", "removeItemInBodyList() posInBodyList is " + i, "0");
        int C = this.b.C(i);
        this.e.remove(i);
        B(C);
        int b = o.b(this.e, i);
        if (b >= 0 && b < l.u(this.e)) {
            A(this.b.C(b), l.u(this.e) - b);
        } else {
            y();
        }
    }

    private void aJ(JSONObject jSONObject, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        HomeBodyEntity homeBodyEntity;
        int i;
        if (!com.android.efix.d.c(new Object[]{jSONObject, bVar}, this, f7145a, false, 20656).f1422a && (this.c instanceof com.xunmeng.pinduoduo.app_default_home.i)) {
            Map<String, String> map = null;
            try {
                map = com.xunmeng.pinduoduo.app_default_home.util.i.n(jSONObject.getJSONObject("params"));
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            int r = this.b.r(bVar.getAdapterPosition());
            if (r < 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007248", "0");
                r = bVar.y();
            }
            if (r >= 0 && r < l.u(this.e) && (homeBodyEntity = (HomeBodyEntity) l.y(this.e, r)) != null) {
                homeBodyEntity.selectRefreshTimes++;
                int N = ((com.xunmeng.pinduoduo.app_default_home.i) this.c).N();
                if (homeBodyEntity.fullSpan) {
                    int i2 = r + 1;
                    int u = i2 - u(r);
                    if (u > 0) {
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "cur_impr_pos", String.valueOf(N));
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "max_feeds_id", s(N));
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "select_refresh_times", String.valueOf(homeBodyEntity.selectRefreshTimes));
                        com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "last_page_feeds_id", s(r));
                        ((com.xunmeng.pinduoduo.app_default_home.i) this.c).W(i2, r, u, map);
                        return;
                    }
                    return;
                }
                if (aA(bVar.itemView) == 0 && r != l.u(this.e) - 1) {
                    i = r + 1;
                } else {
                    i = r;
                }
                int u2 = (i + 1) - u(i);
                if (u2 > 0) {
                    com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "cur_impr_pos", String.valueOf(N));
                    com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "max_feeds_id", s(N));
                    com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "select_refresh_times", String.valueOf(homeBodyEntity.selectRefreshTimes));
                    com.xunmeng.pinduoduo.app_default_home.util.i.m(map, "last_page_feeds_id", s(i));
                    ((com.xunmeng.pinduoduo.app_default_home.i) this.c).W(r + 1, i, u2, map);
                }
            }
        }
    }

    private void aK(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f7145a, false, 20657).f1422a) {
            return;
        }
        Map<String, String> map = null;
        try {
            map = com.xunmeng.pinduoduo.app_default_home.util.i.n(jSONObject.getJSONObject("params"));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        PDDFragment pDDFragment = this.c;
        if (pDDFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) {
            ((com.xunmeng.pinduoduo.app_default_home.i) pDDFragment).W(-1, 0, 0, map);
        }
    }

    private void ay(List<HomeBodyEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f7145a, false, 20543).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) V.next();
            if (homeBodyEntity.fromCache && homeBodyEntity.type == 1 && homeBodyEntity.dynamicViewEntity != null && com.xunmeng.pinduoduo.home.base.util.i.b(homeBodyEntity.dynamicViewEntity)) {
                V.remove();
            }
        }
    }

    private void az(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f7145a, false, 20563).f1422a && (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    public void A(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7145a, false, 20632).f1422a) {
            return;
        }
        this.al.i();
        this.b.notifyItemRangeChanged(i, i2);
    }

    public void B(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20641).f1422a) {
            return;
        }
        this.al.i();
        if (!aH(i)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000723w", "0");
            this.b.notifyItemRemoved(i);
        }
    }

    public void C() {
        if (com.android.efix.d.c(new Object[0], this, f7145a, false, 20647).f1422a) {
            return;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000723K", "0");
            return;
        }
        int e = com.xunmeng.pinduoduo.app_default_home.util.i.e(recyclerView);
        int d = com.xunmeng.pinduoduo.app_default_home.util.i.d(this.d);
        if (e >= 0 && d >= this.b.d() && d >= e) {
            while (e <= d) {
                RecyclerView.ViewHolder findViewHolderForLayoutPosition = this.d.findViewHolderForLayoutPosition(e);
                if (findViewHolderForLayoutPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                    int r = this.b.r(e);
                    if (r >= 0 && r < l.u(this.e)) {
                        HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, r);
                        if (homeBodyEntity != null && TextUtils.equals("pdd.home.recommend.live_card.double_column", homeBodyEntity.getTemplateSn())) {
                            ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForLayoutPosition).aj();
                            return;
                        }
                    } else {
                        PLog.logE("PddHome.SubGoodsAdapter", "checkStartLiveCard invalid pos: data idx = " + r, "0");
                    }
                }
                e++;
            }
            return;
        }
        PLog.logE("PddHome.SubGoodsAdapter", "checkStartLiveCard invalid pos: first = " + e + ", last = " + d, "0");
    }

    public void E(final JSONObject jSONObject, final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        final HomeBodyEntity homeBodyEntity;
        if (!com.android.efix.d.c(new Object[]{jSONObject, bVar}, this, f7145a, false, 20653).f1422a && (homeBodyEntity = (HomeBodyEntity) JSONFormatUtils.fromJson(jSONObject.optString("card", com.pushsdk.a.d), HomeBodyEntity.class)) != null) {
            homeBodyEntity.parseData();
            homeBodyEntity.notTakeOffset = true;
            if (homeBodyEntity.isValid()) {
                com.xunmeng.pinduoduo.app_default_home.util.i.o("SubBodyAdapter#consumeInsertCard", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.7

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f7151a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f7151a, false, 20517).f1422a) {
                            return;
                        }
                        int optInt = jSONObject.optInt("idx", -1);
                        PLog.logI("PddHome.SubGoodsAdapter", "consumeInsertCard, insertCard idx = " + optInt, "0");
                        if (optInt == -1) {
                            optInt = g.this.b.r(bVar.getAdapterPosition());
                        }
                        if (optInt < 0) {
                            optInt = bVar.y();
                        }
                        g.this.t(optInt, homeBodyEntity, false);
                    }
                });
            }
        }
    }

    public void F(boolean z) {
        com.xunmeng.pinduoduo.app_dynamic_view.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7145a, false, 20659).f1422a && (cVar = this.aq) != null) {
            cVar.c(null);
        }
    }

    public void f(boolean z, VisibleType visibleType) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f7145a, false, 20523).f1422a && !z) {
            this.al.i();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public int g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7145a, false, 20525);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return l.u(this.e);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public int h(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20535);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i >= 0 && i < l.u(this.e)) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, i);
            int i2 = homeBodyEntity.type;
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 || TextUtils.equals("pdd.home.recommend.browser_mission.single_column", homeBodyEntity.getTemplateSn())) {
                        return 9997;
                    }
                    if (homeBodyEntity.fullSpan) {
                        return this.an.b(homeBodyEntity.dynamicViewEntity);
                    }
                    return this.am.b(homeBodyEntity.dynamicViewEntity);
                } else if (com.aimi.android.common.auth.b.S()) {
                    return 4002;
                } else {
                    if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
                        if (i == 0) {
                            return 4000;
                        }
                        if (i == 1) {
                            return 4001;
                        }
                        return 4;
                    }
                    return 4;
                }
            }
            return 130;
        }
        String str = "getGoodsViewType invalid idx " + i + " size=" + l.u(this.e);
        PLog.logE("PddHome.SubGoodsAdapter", str, "0");
        com.xunmeng.pinduoduo.app_default_home.util.d.c(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, str, Arrays.toString(Thread.currentThread().getStackTrace()));
        return 9997;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.threeColumn.a
    public void k(HomeBodyData homeBodyData, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        if (com.android.efix.d.c(new Object[]{homeBodyData, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0)}, this, f7145a, false, 20545).f1422a) {
            return;
        }
        super.k(homeBodyData, z, z2, str, z3, z4);
        List<HomeBodyEntity> bodyEntityList = homeBodyData.getBodyEntityList();
        if (z && l.u(bodyEntityList) == 0) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000721P", "0");
            return;
        }
        if (z4 && com.xunmeng.pinduoduo.home.base.util.i.a()) {
            ay(bodyEntityList);
        }
        this.O = str;
        int u = l.u(this.e);
        if (z) {
            this.P = -1;
            this.e.clear();
            if (a.d() && !com.aimi.android.common.auth.b.S()) {
                this.ar.f(homeBodyData);
            }
        }
        if (this.ar.b || this.ar.c) {
            this.ar.i(bodyEntityList);
        }
        int u2 = l.u(this.e);
        com.xunmeng.pinduoduo.app_default_home.util.i.q(this.e, bodyEntityList);
        if (bodyEntityList.isEmpty() && !z4 && com.xunmeng.pinduoduo.app_default_home.util.c.i()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007227", "0");
            HashMap hashMap = new HashMap(2);
            HashMap hashMap2 = new HashMap(1);
            l.I(hashMap, "org", homeBodyData.getOrg());
            l.I(hashMap, "list_id", str);
            l.I(hashMap2, "offset", Long.valueOf(u2));
            com.xunmeng.pinduoduo.app_default_home.util.d.f(116, "empty after remove duplicate", hashMap, hashMap2);
        }
        this.e.addAll(bodyEntityList);
        int b = o.b(this.e, u2);
        this.b.setHasMorePage(z3);
        if (this.b.getHasMorePage()) {
            if (!z2 && !z) {
                PLog.logI("PddHome.SubGoodsAdapter", "setHomeBodyEntityList notifyInserted startIdx = " + b + ", itemCount = " + (l.u(this.e) - b), "0");
                aG(this.b.C(b), l.u(this.e) - b);
            } else if (com.xunmeng.pinduoduo.app_default_home.util.b.s() && l.u(this.e) - b > 0) {
                int max = Math.max(u, l.u(this.e)) - b;
                A(this.b.C(b), max);
                PLog.logI("PddHome.SubGoodsAdapter", "setHomeBodyEntityList notifyItemRangeChanged startIdx = " + b + ", itemCount = " + max, "0");
            } else {
                y();
            }
        } else {
            y();
        }
        if (z && !z4 && !this.ap) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "SubGoodsAdapter#setHomeBodyEntityList", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.h

                /* renamed from: a  reason: collision with root package name */
                private final g f7152a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7152a.I();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7152a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.threeColumn.a
    public boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7145a, false, 20549);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(this.e) == 0;
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f7145a, false, 20556);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (!this.ap) {
            com.xunmeng.pinduoduo.app_default_home.d.a.a().b("home_body_do_frame");
            this.ap = true;
        }
        if (i >= 30000) {
            final com.xunmeng.pinduoduo.app_default_home.dynamic.b a2 = com.xunmeng.pinduoduo.app_default_home.dynamic.b.a(this.aj, viewGroup, i, this.c);
            a2.d(this.aq, new com.xunmeng.pinduoduo.lego.service.a(this, a2) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.i
                private final g b;
                private final com.xunmeng.pinduoduo.app_default_home.dynamic.b c;

                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List list, Context context) {
                    return this.b.H(this.c, list, context);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = a2;
                }
            });
            return a2;
        } else if (i != 4) {
            if (i != 130) {
                switch (i) {
                    case 4000:
                        c c2 = d.c(this.aj, viewGroup, this.c);
                        k.a().b("first_product", new com.xunmeng.pinduoduo.app_default_home.e.l(c2));
                        return c2;
                    case 4001:
                        c c3 = d.c(this.aj, viewGroup, this.c);
                        k.a().b("second_product", new com.xunmeng.pinduoduo.app_default_home.e.l(c3));
                        return c3;
                    case 4002:
                        return d.d(this.aj, viewGroup);
                    default:
                        return null;
                }
            }
            View inflate = this.aj.inflate(R.layout.pdd_res_0x7f0c00bc, viewGroup, false);
            az(inflate);
            return new LoadingFooterHolder(inflate);
        } else {
            return d.c(this.aj, viewGroup, this.c);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public void p(final RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        int i2;
        int i3;
        int i4 = 0;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f7145a, false, 20566).f1422a) {
            return;
        }
        if (viewHolder instanceof c) {
            if (this.ao == null) {
                this.ao = (HomeBodyViewModel) ViewModelProviders.of(this.c).get(HomeBodyViewModel.class);
            }
            c cVar = (c) viewHolder;
            d.f(cVar, (HomeBodyEntity) l.y(this.e, i), i, this.S, this.ao, (com.xunmeng.pinduoduo.app_default_home.h) this.c, this.P, this.ar.c);
            if (a.d()) {
                cVar.M(this.ar.b);
            }
            if (this.at == -1 && com.xunmeng.pinduoduo.app_default_home.util.b.i() && !cVar.e()) {
                this.at = 0;
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "SubBodyAdapter#onBindHolder", new Runnable(this, viewHolder) { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.j

                    /* renamed from: a  reason: collision with root package name */
                    private final g f7153a;
                    private final RecyclerView.ViewHolder b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7153a.G(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7153a = this;
                        this.b = viewHolder;
                    }
                }, 1000L);
            }
        } else if (viewHolder instanceof b) {
            d.e((b) viewHolder, (HomeBodyEntity) l.y(this.e, i), this.S);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, i);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
            if (homeBodyEntity.fullSpan) {
                i2 = ScreenUtil.getDisplayWidth(this.ak);
                i3 = m.c(homeBodyEntity.dynamicViewEntity, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(i2, 0)).b();
            } else {
                int displayWidth = ((ScreenUtil.getDisplayWidth(this.ak) / 2) - ScreenUtil.dip2px(7.0f)) + ScreenUtil.dip2px(3.5f);
                int e = com.xunmeng.pinduoduo.app_dynamic_view.e.d.e(displayWidth, homeBodyEntity.dynamicViewEntity);
                if (e == 0) {
                    e = d.b() + displayWidth;
                    int i5 = this.at;
                    if (i5 > 0 && Math.abs(e - i5) <= 2) {
                        i3 = this.at;
                        i2 = displayWidth;
                    }
                }
                i2 = displayWidth;
                i3 = e;
            }
            if (aB(i)) {
                i4 = ScreenUtil.dip2px(7.0f) - ScreenUtil.dip2px(3.5f);
            }
            int i6 = i3 + i4;
            bVar.v(i2, i6, i4);
            PLog.logI("PddHome.SubGoodsAdapter", "onBindHolder idx = " + i + ", width = " + i2 + ", height = " + i6 + ", topDecoration = " + i4, "0");
            bVar.x(i);
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.app_default_home.util.c.m())) {
                bVar.ad(this.as);
            }
            bVar.G(n.e(homeBodyEntity, ae()));
            bVar.bindData(homeBodyEntity.dynamicViewEntity);
        } else if (viewHolder instanceof LoadingFooterHolder) {
            LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
            HomeBodyEntity homeBodyEntity2 = (HomeBodyEntity) l.y(this.e, i);
            Context context = this.ak;
            if (homeBodyEntity2 == null) {
                str = null;
            } else {
                str = homeBodyEntity2.loadingText;
            }
            o.c(context, loadingFooterHolder, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public void q(int i, int i2, int i3, Rect rect, boolean z) {
        int i4;
        int i5;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), rect, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7145a, false, 20577).f1422a) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(7.0f) - ScreenUtil.dip2px(3.5f);
        if (i3 != 4 && i3 != 4000 && i3 != 4001 && i3 != 4002 && (i3 < 30000 || i3 >= 40000)) {
            if (i3 >= 40000 && aB(i)) {
                i4 = dip2px;
            } else {
                i4 = 0;
            }
            i5 = 0;
        } else {
            if (aB(i) && !z) {
                i4 = dip2px;
            } else {
                i4 = 0;
            }
            if (i2 == 0) {
                i5 = 0;
                rect.set(dip2px, i4, i5, 0);
            }
            i5 = dip2px;
        }
        dip2px = 0;
        rect.set(dip2px, i4, i5, 0);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.dualcolumn.s
    public Trackable r(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20579);
        if (c.f1422a) {
            return (Trackable) c.b;
        }
        int h = h(i);
        if (h >= 30000) {
            DynamicViewEntity dynamicViewEntity = ((HomeBodyEntity) l.y(this.e, i)).dynamicViewEntity;
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.d.findViewHolderForAdapterPosition(this.b.C(i));
            if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition;
                return new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.ak, dynamicViewEntity, bVar.af(), bVar.F(), i, ae());
            }
        }
        if (h != 4) {
            switch (h) {
                case 4000:
                case 4001:
                case 4002:
                    break;
                default:
                    return null;
            }
        }
        GoodsTrackable goodsTrackable = new GoodsTrackable(((HomeBodyEntity) l.y(this.e, i)).goods, i, ae());
        goodsTrackable.setGoodsViewTrackInfo(com.xunmeng.android_ui.util.m.c(this.d, this.b.C(i)));
        return goodsTrackable;
    }

    public String s(int i) {
        HomeBodyEntity homeBodyEntity;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20590);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!this.e.isEmpty() && i >= 0 && i < l.u(this.e) && (homeBodyEntity = (HomeBodyEntity) l.y(this.e, i)) != null) {
            return homeBodyEntity.getFeedsId();
        }
        return null;
    }

    public void t(int i, HomeBodyEntity homeBodyEntity, boolean z) {
        int i2;
        int indexOf;
        int i3;
        HomeBodyEntity homeBodyEntity2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), homeBodyEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, f7145a, false, 20598).f1422a) {
            return;
        }
        if (homeBodyEntity == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000722l", "0");
        } else if (homeBodyEntity.type != 1) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000722m", "0");
        } else {
            int indexOf2 = this.e.indexOf(homeBodyEntity);
            if (indexOf2 >= 0 && indexOf2 < l.u(this.e)) {
                PLog.logI("PddHome.SubGoodsAdapter", "findSameFeedsIdCard, idx = " + indexOf2, "0");
                return;
            }
            if (z && (i2 = aC(homeBodyEntity.getTemplateSn())) >= 0 && i2 < l.u(this.e)) {
                int C = this.b.C(i2);
                this.e.remove(i2);
                B(C);
                PLog.logI("PddHome.SubGoodsAdapter", "insertBodyEntityAtIndex, sameTypeCardIdx = " + i2, "0");
                if (i2 < i) {
                    i--;
                }
            } else {
                i2 = Integer.MAX_VALUE;
            }
            if (i >= 0 && i <= l.u(this.e)) {
                l.C(this.e, i, homeBodyEntity);
                aF(this.b.C(i));
                PLog.logI("PddHome.SubGoodsAdapter", "insertBodyEntityAtIndex, insertIdx = " + i, "0");
                i2 = Math.min(i, i2);
            }
            if (i2 != Integer.MAX_VALUE) {
                int b = o.b(this.e, i2);
                String templateSn = homeBodyEntity.getTemplateSn();
                if (!z && homeBodyEntity.fullSpan && !TextUtils.isEmpty(templateSn) && (indexOf = this.e.indexOf(homeBodyEntity)) >= 0 && (i3 = indexOf + 1) < l.u(this.e) && (homeBodyEntity2 = (HomeBodyEntity) l.y(this.e, i3)) != null && TextUtils.equals(homeBodyEntity2.getTemplateSn(), templateSn)) {
                    PLog.logI("PddHome.SubGoodsAdapter", "findSameLineCard, idx = " + indexOf + ", template_sn = " + templateSn, "0");
                    this.e.remove(i3);
                    y();
                } else if (b >= 0 && b < l.u(this.e)) {
                    PLog.logI("PddHome.SubGoodsAdapter", "insertBodyEntityAtIndex, startIdx = " + b + ", insertIdx = " + i, "0");
                    A(this.b.C(b), l.u(this.e) - b);
                } else {
                    y();
                }
            }
        }
    }

    public int u(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20609);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < 0 || i >= l.u(this.e)) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 <= i; i3++) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, i3);
            if (homeBodyEntity != null && homeBodyEntity.notTakeOffset) {
                i2++;
            }
        }
        return i2;
    }

    public int v(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20612);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (i < 0 || i > l.u(this.e)) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) l.y(this.e, i3);
            if (homeBodyEntity != null && homeBodyEntity.fullSpan) {
                i2++;
            }
        }
        return i2;
    }

    public int w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7145a, false, 20619);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int indexOf = this.e.indexOf(this.ax);
        if (indexOf >= 0 && indexOf < l.u(this.e)) {
            this.e.remove(indexOf);
            B(this.b.C(indexOf));
            int b = o.b(this.e, indexOf);
            if (b >= 0 && b < l.u(this.e)) {
                PLog.logI("PddHome.SubGoodsAdapter", "removeLoadingMiddleView, startIdx = " + b, "0");
                A(this.b.C(b), l.u(this.e) - b);
            } else {
                y();
            }
        }
        return indexOf;
    }

    public void x(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f7145a, false, 20621).f1422a) {
            return;
        }
        if (i < 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722Y", "0");
            return;
        }
        int w = w();
        if (w >= 0 && w < l.u(this.e)) {
            if (w < i) {
                i--;
                PLog.logI("PddHome.SubGoodsAdapter", "addLoadingMiddleView, remove above loading view, idx = " + w, "0");
            }
        } else {
            w = Integer.MAX_VALUE;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723d", "0");
        HomeBodyEntity aE = aE();
        aE.loadingText = str;
        if (i >= 0 && i <= l.u(this.e)) {
            l.C(this.e, i, aE);
            aF(this.b.C(i));
            PLog.logI("PddHome.SubGoodsAdapter", "addLoadingMiddleView, insertIdx = " + i, "0");
            w = Math.min(i, w);
        }
        if (w != Integer.MAX_VALUE) {
            int b = o.b(this.e, w);
            if (b >= 0 && b < l.u(this.e)) {
                PLog.logI("PddHome.SubGoodsAdapter", "addLoadingMiddleView, startIdx = " + b + ", insertIdx = " + i, "0");
                A(this.b.C(b), l.u(this.e) - b);
                return;
            }
            y();
        }
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, f7145a, false, 20627).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723v", "0");
        this.al.i();
        this.b.notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.threeColumn.a
    public void z(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7145a, false, 20631).f1422a) {
            return;
        }
        this.al.i();
        this.b.notifyItemChanged(i);
    }

    public void D(JSONObject jSONObject, final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        final HomeBodyData homeBodyData;
        if (com.android.efix.d.c(new Object[]{jSONObject, bVar}, this, f7145a, false, 20652).f1422a) {
            return;
        }
        String optString = jSONObject.optString("response");
        final String optString2 = jSONObject.optString("replace_rule");
        String optString3 = jSONObject.optString("parse_type");
        if (!TextUtils.isEmpty(optString) && (this.c instanceof com.xunmeng.pinduoduo.app_default_home.i)) {
            HomeBodyData homeBodyData2 = null;
            try {
                if (TextUtils.equals(optString3, "simple_parse")) {
                    homeBodyData = (HomeBodyData) JSONFormatUtils.fromJson(optString, HomeBodyData.class);
                    if (homeBodyData != null) {
                        try {
                            homeBodyData.parse(false);
                            homeBodyData.setOrg(com.xunmeng.pinduoduo.app_default_home.g.b().I());
                            homeBodyData.setHasMore(true);
                        } catch (Throwable th) {
                            th = th;
                            homeBodyData2 = homeBodyData;
                            PLog.logE("PddHome.SubGoodsAdapter", "consumeReplaceGoods, parseHomeBodyData exception" + l.r(th), "0");
                            homeBodyData = homeBodyData2;
                            if (homeBodyData == null) {
                            }
                            PLog.logE(com.pushsdk.a.d, "\u0005\u0007247", "0");
                        }
                    }
                } else {
                    homeBodyData = com.xunmeng.pinduoduo.app_default_home.dualcolumn.k.h(optString);
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (homeBodyData == null && !TextUtils.isEmpty(ae())) {
                com.xunmeng.pinduoduo.app_default_home.util.i.o("SubBodyAdapter#consumeReplaceGoods", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.6

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f7150a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f7150a, false, 20511).f1422a) {
                            return;
                        }
                        int r = g.this.b.r(bVar.getAdapterPosition());
                        if (r < 0) {
                            r = bVar.y();
                        }
                        if (TextUtils.equals(optString2, "max_visible_or_impr")) {
                            r = Math.max(r, ((com.xunmeng.pinduoduo.app_default_home.i) g.this.c).N());
                        } else {
                            if (g.this.b.r(com.xunmeng.pinduoduo.app_default_home.util.i.e(g.this.d) - 1) >= r) {
                                r = ((com.xunmeng.pinduoduo.app_default_home.i) g.this.c).N();
                            }
                        }
                        PLog.logI("PddHome.SubGoodsAdapter", "consumeReplaceGoods, replace_goods, replace_idx = " + r, "0");
                        if (r >= 0 && r < l.u(g.this.e)) {
                            PLog.logI("PddHome.SubGoodsAdapter", "consumeReplaceGoods, dealWithDeleteAndInsertStrategy, idx = " + r, "0");
                            ((com.xunmeng.pinduoduo.app_default_home.i) g.this.c).K(homeBodyData, r, g.this.ae(), null);
                        }
                    }
                });
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u0007247", "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(RecyclerView.ViewHolder viewHolder) {
        this.at = viewHolder.itemView.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I() {
        if (!this.ap && (this.c instanceof com.xunmeng.pinduoduo.app_default_home.h)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000724m", "0");
            com.xunmeng.pinduoduo.app_default_home.d.a.a().d("body_not_in_screen", "1");
            ((com.xunmeng.pinduoduo.app_default_home.h) this.c).Y();
        }
    }

    public g(Context context, PDDFragment pDDFragment, p pVar, RecyclerView recyclerView) {
        super(context, pDDFragment, pVar, recyclerView);
        this.e = new ArrayList();
        this.as = new com.xunmeng.pinduoduo.app_default_home.dynamic.a();
        this.at = -1;
        this.au = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7146a;

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                if (com.android.efix.d.c(new Object[]{recyclerView2, new Integer(i)}, this, f7146a, false, 20491).f1422a) {
                    return;
                }
                super.onScrollStateChanged(recyclerView2, i);
                if (i == 0) {
                    g.this.C();
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                if (com.android.efix.d.c(new Object[]{recyclerView2, new Integer(i), new Integer(i2)}, this, f7146a, false, 20498).f1422a) {
                    return;
                }
                super.onScrolled(recyclerView2, i, i2);
            }
        };
        this.av = new com.xunmeng.android_ui.b.c() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f7147a;

            @Override // com.xunmeng.android_ui.b.c
            public int c(int i) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7147a, false, 20496);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                return g.this.b.r(i);
            }

            @Override // com.xunmeng.android_ui.b.c
            public Goods d(int i) {
                HomeBodyEntity homeBodyEntity;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f7147a, false, 20508);
                if (c.f1422a) {
                    return (Goods) c.b;
                }
                int r = g.this.b.r(i);
                if (r >= 0 && r < l.u(g.this.e) && (homeBodyEntity = (HomeBodyEntity) l.y(g.this.e, r)) != null) {
                    return homeBodyEntity.goods;
                }
                return null;
            }

            @Override // com.xunmeng.android_ui.b.c
            public com.xunmeng.android_ui.a e() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7147a, false, 20510);
                if (c.f1422a) {
                    return (com.xunmeng.android_ui.a) c.b;
                }
                View inflate = LayoutInflater.from(g.this.d.getContext()).inflate(R.layout.pdd_res_0x7f0c01ca, (ViewGroup) null);
                ((RoundedCornerFrameLayout) inflate).b(ScreenUtil.dip2px(4.0f));
                return new com.xunmeng.android_ui.a(inflate, true);
            }

            @Override // com.xunmeng.android_ui.b.c
            public boolean f() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f7147a, false, 20527);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.android_ui.b.d.b(this);
            }

            @Override // com.xunmeng.android_ui.b.c
            public void g(ViewGroup viewGroup) {
                if (com.android.efix.d.c(new Object[]{viewGroup}, this, f7147a, false, 20529).f1422a) {
                    return;
                }
                com.xunmeng.android_ui.b.d.c(this, viewGroup);
            }

            @Override // com.xunmeng.android_ui.b.c
            public boolean h(RecyclerView.ViewHolder viewHolder) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{viewHolder}, this, f7147a, false, 20531);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.android_ui.b.d.d(this, viewHolder);
            }
        };
        this.aw = new com.xunmeng.android_ui.b.a() { // from class: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.g.3
            public static com.android.efix.a c;

            @Override // com.xunmeng.android_ui.b.a
            public void a(int i, String str, Goods goods) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), str, goods}, this, c, false, 20499).f1422a && g.this.c.isAdded()) {
                    int r = g.this.b.r(i);
                    if (r >= 0 && r < l.u(g.this.e)) {
                        HomeGoods homeGoods = ((HomeBodyEntity) l.y(g.this.e, r)).goods;
                        if (homeGoods != null && goods.equals(homeGoods)) {
                            PLog.logI("PddHome.SubGoodsAdapter", "deleteGoods is dataPosition = " + r + ", goodsId = " + goods.goods_id, "0");
                            g.this.e.remove(r);
                            g.this.B(i);
                            int b = o.b(g.this.e, r);
                            PLog.logI("PddHome.SubGoodsAdapter", "deleteGoods startIdx = " + b + ", size = " + l.u(g.this.e), "0");
                            if (b >= 0 && b < l.u(g.this.e)) {
                                g gVar = g.this;
                                gVar.A(gVar.b.C(b), l.u(g.this.e) - b);
                            } else {
                                g.this.y();
                            }
                            ToastUtil.showActivityToast((FragmentActivity) g.this.d.getContext(), str);
                            return;
                        }
                        return;
                    }
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000721L", "0");
                }
            }

            @Override // com.xunmeng.android_ui.b.a
            public void b(int i, String str, Goods goods) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i), str, goods}, this, c, false, 20522).f1422a && g.this.c.isAdded()) {
                    ToastUtil.showActivityToast((FragmentActivity) g.this.d.getContext(), str);
                }
            }
        };
        this.b = pVar;
        this.c = pDDFragment;
        this.d = recyclerView;
        this.ak = context;
        this.aj = (LayoutInflater) l.P(context, "layout_inflater");
        com.xunmeng.android_ui.c.a.c cVar = new com.xunmeng.android_ui.c.a.c(recyclerView, pVar, this.av, this.aw, "new_homepage");
        this.al = cVar;
        cVar.b = ScreenUtil.dip2px(3.5f);
        this.al.h(4);
        this.al.h(4000);
        this.al.h(4001);
        this.al.h(4002);
        this.am = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT, 100);
        this.an = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(40000, 100);
        recyclerView.addOnScrollListener(this.au);
        this.aq = new com.xunmeng.pinduoduo.app_default_home.request.k(pDDFragment);
        this.ar = new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object H(com.xunmeng.pinduoduo.app_default_home.dynamic.b bVar, List list, Context context) throws Exception {
        aD(list, context, bVar);
        return null;
    }

    public void j(Message0 message0) {
    }

    public List<String> i() {
        return null;
    }

    public void l() {
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.threeColumn.a
    public List<HomeBodyEntity> m() {
        return this.e;
    }
}
