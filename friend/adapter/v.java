package com.xunmeng.pinduoduo.friend.adapter;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.adapter.v;
import com.xunmeng.pinduoduo.friend.entity.ItemTypeTrackable;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendsInfoTrackable;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.social.common.util.bv;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v extends BaseLoadingListAdapter implements ITrack {
    private RecyclerView W;
    private com.xunmeng.pinduoduo.friend.j.m X;
    private com.xunmeng.pinduoduo.friend.j.y Y;
    private com.xunmeng.pinduoduo.friend.listener.d Z;
    private ap ac;
    private ChildRecyclerViewTrackableStateManager ad;
    private LifecycleOwner ae;
    private boolean af;
    private boolean ag;
    private String ah;
    private String ai;
    private Context aj;
    private PDDFragment ak;
    private boolean al;
    private boolean am;
    private ItemFlex ao;
    private final com.xunmeng.pinduoduo.friend.listener.a ap;
    public boolean b;
    public a f;

    /* renamed from: a  reason: collision with root package name */
    public RecommendFriendResponse f15371a = new RecommendFriendResponse();
    public List<FriendInfo> c = new ArrayList();
    public List<FriendInfo> d = new ArrayList();
    public List<FriendInfo> e = new ArrayList();
    private List<FriendInfo> aa = new ArrayList();
    private List<SideBarIndex.IBarIndex> ab = new ArrayList();
    public List<FriendInfo> g = new ArrayList();
    public int h = 0;
    public int i = 0;
    private final boolean an = com.xunmeng.pinduoduo.friend.i.b.c();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.adapter.v$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.friend.listener.a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            v.this.b = true;
            v.this.notifyDataSetChanged();
        }

        @Override // com.xunmeng.pinduoduo.friend.listener.a
        public void b() {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).post("FriendListAdapter#clearRecommends", new Runnable(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ah

                /* renamed from: a  reason: collision with root package name */
                private final v.AnonymousClass1 f15334a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15334a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15334a = this;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void s(List<SideBarIndex.IBarIndex> list);
    }

    private String ar() {
        return ImString.format(R.string.im_msg_no_more_friend, Integer.valueOf(E()));
    }

    public boolean H(int i) {
        if (i == 0) {
            return true;
        }
        return !com.xunmeng.pinduoduo.aop_defensor.l.R(bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i - 1)).getDisplayName()).toUpperCase(), bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).getDisplayName()).toUpperCase());
    }

    public void K() {
        this.al = false;
        int positionStart = this.ao.getPositionStart(18);
        if (positionStart >= 0) {
            notifyItemChanged(positionStart);
            PLog.logI("PDD.FriendListAdapter", "notifyItemChanged in notifyAddContactFriendChanged, pos: " + positionStart, "0");
        }
    }

    public void t(List<FriendInfo> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073w5\u0005\u0007%s", "0", list);
        if (list != null) {
            this.e.clear();
            com.xunmeng.pinduoduo.friend.i.f.c(list, 2);
            this.e.addAll(list);
            notifyDataSetChanged();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073ww", "0");
        }
    }

    public void v(List<FriendInfo> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073w5\u0005\u0007%s", "0", list);
        this.c.clear();
        if (list != null) {
            com.xunmeng.pinduoduo.friend.i.f.c(list, 1);
            this.c.addAll(list);
            notifyDataSetChanged();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073x5", "0");
        }
    }

    private void aq(List<FriendInfo> list) {
        CollectionUtils.removeDuplicate(this.e, list);
        com.xunmeng.pinduoduo.friend.i.f.c(list, 2);
        this.e.addAll(0, list);
    }

    public int C() {
        RecommendFriendResponse recommendFriendResponse = this.f15371a;
        if (recommendFriendResponse == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(recommendFriendResponse.getList());
    }

    public int D() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d);
    }

    public int E() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) + com.xunmeng.pinduoduo.aop_defensor.l.u(this.e);
    }

    public int G() {
        return this.ao.getPositionStart(13);
    }

    public void I() {
        this.ab.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
        while (V.hasNext()) {
            SideBarIndex.CharBarIndex charBarIndex = new SideBarIndex.CharBarIndex(bv.a(((FriendInfo) V.next()).getDisplayName()).toUpperCase());
            if (!this.ab.contains(charBarIndex)) {
                this.ab.add(charBarIndex);
            }
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.s(this.ab);
        }
        notifyDataSetChanged();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073xE", "0");
    }

    public void L(List<String> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073xN", "0");
        if (list != null && !list.isEmpty()) {
            RecommendFriendResponse recommendFriendResponse = this.f15371a;
            if (recommendFriendResponse != null && !recommendFriendResponse.getList().isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f15371a.getList());
                while (V.hasNext()) {
                    FriendInfo friendInfo = (FriendInfo) V.next();
                    if (friendInfo == null || list.contains(friendInfo.getScid())) {
                        V.remove();
                    }
                }
                notifyDataSetChanged();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073xO", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean Q() {
        return !this.e.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean R() {
        return !this.c.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean S() {
        if (this.an && C() > 0 && this.f15371a.getStyleType() == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean U() {
        if (this.am && !com.xunmeng.pinduoduo.social.common.util.o.d()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 11 && itemViewType != 12 && itemViewType != 29) {
                    if (itemViewType == 13) {
                        int positionStart2 = b - this.ao.getPositionStart(13);
                        if (positionStart2 >= 0 && positionStart2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d)) {
                            arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, positionStart2)));
                        }
                    } else if (itemViewType == 21 && (positionStart = b - this.ao.getPositionStart(21)) >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.e)) {
                        arrayList.add(new RecommendFriendsInfoTrackable((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, positionStart)));
                    }
                } else {
                    arrayList.add(new ItemTypeTrackable(Integer.valueOf(itemViewType)));
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.ao.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.ao.getItemViewType(i);
    }

    public void j(int i) {
        this.f15371a.setStyleType(i);
    }

    public void k(List<FriendInfo> list, boolean z) {
        if (list != null) {
            this.af = z;
            if (z) {
                this.f15371a.getList().clear();
                m();
            }
            this.f15371a.getList().addAll(list);
            CollectionUtils.removeDuplicate(this.f15371a.getList());
            this.b = true;
            notifyDataSetChanged();
        }
    }

    public void l() {
        this.f15371a.getList().clear();
        notifyDataSetChanged();
    }

    public void m() {
        if (this.ad == null) {
            ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
            this.ad = childRecyclerViewTrackableStateManager;
            childRecyclerViewTrackableStateManager.setParentRecyclerView(this.W);
            this.ad.setBindFragment(this.ak);
        }
    }

    public void n(int i, int i2) {
        if (this.h != i || this.i != i2) {
            this.h = i;
            this.i = i2;
            int positionStart = this.ao.getPositionStart(11);
            if (positionStart >= 0) {
                notifyItemChanged(positionStart);
                PLog.logI("PDD.FriendListAdapter", "notifyItemChanged in setHasReadCount, st:" + positionStart, "0");
            }
        }
    }

    public void o(List<FriendInfo> list, ap apVar) {
        if (list != null) {
            this.ac = apVar;
            if (!com.xunmeng.pinduoduo.friend.i.f.e(this.g, list)) {
                this.g = list;
                notifyDataSetChanged();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vx", "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int positionStart;
        int i2;
        int i3;
        int itemViewType = this.ao.getItemViewType(i);
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.q) {
            com.xunmeng.pinduoduo.friend.j.q qVar = (com.xunmeng.pinduoduo.friend.j.q) viewHolder;
            int F = F(i);
            if (F >= 0 && F < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d)) {
                FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, F);
                String upperCase = bv.a(friendInfo.getDisplayName()).toUpperCase();
                qVar.j(friendInfo);
                if (H(F)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(qVar.h, upperCase);
                    qVar.h.setVisibility(0);
                } else {
                    qVar.h.setVisibility(8);
                }
                if (F != com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) - 1 && !H(F + 1)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(qVar.g, 0);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(qVar.g, 8);
                }
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.t) {
            com.xunmeng.pinduoduo.friend.j.t tVar = (com.xunmeng.pinduoduo.friend.j.t) viewHolder;
            if (itemViewType == 21) {
                int positionStart2 = this.ao.getPositionStart(21);
                if (positionStart2 >= 0 && (i3 = i - positionStart2) >= 0 && i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.e)) {
                    tVar.i((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i3));
                    if (i3 == com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) - 1) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(tVar.g, 8);
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(tVar.g, 0);
                    }
                }
            } else if (itemViewType == 26 && (positionStart = this.ao.getPositionStart(26)) >= 0 && (i2 = i - positionStart) >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                tVar.i((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i2));
                if (i2 == com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) - 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(tVar.g, 8);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(tVar.g, 0);
                }
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.y) {
            if (this.b) {
                this.Y.b(this.f15371a, this.af, true, this.ap);
                this.b = false;
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.af) {
            ((com.xunmeng.pinduoduo.friend.j.af) viewHolder).d(this.f15371a);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.m) {
            com.xunmeng.pinduoduo.friend.j.m mVar = (com.xunmeng.pinduoduo.friend.j.m) viewHolder;
            this.X = mVar;
            mVar.h(this.g, this.h, this.i, this.ac);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.ap) {
            com.xunmeng.pinduoduo.friend.j.ap apVar = (com.xunmeng.pinduoduo.friend.j.ap) viewHolder;
            int screenHeight = ((int) ScreenUtil.getScreenHeight()) - ((int) this.aj.getResources().getDimension(R.dimen.pdd_res_0x7f0800e2));
            if (BarUtils.g(this.aj.getResources())) {
                screenHeight -= ScreenUtil.getNavBarHeight(this.aj);
            }
            com.xunmeng.pinduoduo.friend.j.y yVar = this.Y;
            if (yVar != null) {
                screenHeight -= yVar.itemView.getMeasuredHeight() + ScreenUtil.dip2px(8.0f);
            }
            int dip2px = screenHeight - ScreenUtil.dip2px(284.0f);
            if (dip2px < ScreenUtil.dip2px(400.0f)) {
                dip2px = ScreenUtil.dip2px(400.0f);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073xc", "0");
            }
            apVar.b(dip2px);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.ao) {
            if (viewHolder.getItemViewType() == 18) {
                ((com.xunmeng.pinduoduo.friend.j.ao) viewHolder).k = this.al;
            }
            ((com.xunmeng.pinduoduo.friend.j.ao) viewHolder).q(viewHolder.getItemViewType());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.aj) {
            this.aa.clear();
            this.aa.addAll(this.e);
            this.aa.addAll(this.d);
            ((com.xunmeng.pinduoduo.friend.j.aj) viewHolder).c(this.aa);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.ai) {
            ((com.xunmeng.pinduoduo.friend.j.ai) viewHolder).b(this.ao, i);
        }
    }

    public void p(boolean z, String str, String str2) {
        if (this.ag == z) {
            return;
        }
        this.ag = z;
        this.ah = str;
        this.ai = str2;
        notifyDataSetChanged();
    }

    public void q() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) > 0) {
            this.g.clear();
            notifyDataSetChanged();
        }
    }

    public void r(List<FriendInfo> list) {
        if (list != null) {
            this.d.clear();
            com.xunmeng.pinduoduo.friend.i.f.c(list, 3);
            this.d.addAll(list);
            com.xunmeng.pinduoduo.friend.i.f.a(this.d);
            CollectionUtils.removeDuplicate(this.d);
            x();
            I();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073vY\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.d)));
        }
    }

    public void s(List<FriendInfo> list, boolean z) {
        if (list != null) {
            aq(list);
            int positionStart = this.ao.getPositionStart(21);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            if (positionStart >= 0 && u > 0 && z) {
                PLog.logI("PDD.FriendListAdapter", "notifyItemRangeInserted in addNewFriends. st: " + positionStart + " size: " + u, "0");
                notifyItemRangeInserted(positionStart, u);
                int positionStart2 = this.ao.getPositionStart(27);
                if (positionStart2 >= 0) {
                    notifyItemChanged(positionStart2);
                }
                notifyItemRangeChanged(u, this.ao.getCount());
                return;
            }
            notifyDataSetChanged();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073w4", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof ItemTypeTrackable) {
                    ItemTypeTrackable itemTypeTrackable = (ItemTypeTrackable) trackable;
                    if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) itemTypeTrackable.t) == 11) {
                        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i++) {
                            EventTrackSafetyUtils.with(this.aj).pageElSn(2206746).append("scid", ((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i)).getScid()).append("item_index", i).impr().track();
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) itemTypeTrackable.t) == 12) {
                        EventTrackSafetyUtils.with(this.aj).pageElSn(99564).impr().track();
                    } else if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) itemTypeTrackable.t) == 29) {
                        EventTrackSafetyUtils.with(this.aj).pageElSn(7553870).impr().track();
                    }
                } else if (trackable instanceof RecommendFriendsInfoTrackable) {
                    FriendInfo friendInfo = (FriendInfo) trackable.t;
                    EventTrackSafetyUtils.with(this.aj).pageElSn(1840116).append("scid", friendInfo.getScid()).append("friend_type", friendInfo.getFriendType()).impr().track();
                }
            }
        }
    }

    public void u(List<FriendInfo> list, boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wx", "0");
        if (!list.isEmpty()) {
            if (z) {
                CollectionUtils.removeDuplicate(this.c, list);
                com.xunmeng.pinduoduo.friend.i.f.c(list, 1);
                this.c.addAll(list);
            } else {
                this.c.removeAll(list);
            }
            notifyDataSetChanged();
        }
    }

    public int w() {
        return this.ao.getPositionStart(27);
    }

    public void x() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) > 0) {
            Collections.sort(this.d, ag.f15333a);
        }
    }

    public v(PDDFragment pDDFragment, RecyclerView recyclerView, com.xunmeng.pinduoduo.friend.listener.d dVar, LifecycleOwner lifecycleOwner) {
        boolean z = false;
        ItemFlex itemFlex = new ItemFlex();
        this.ao = itemFlex;
        itemFlex.add(9999).add(24, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.w

            /* renamed from: a  reason: collision with root package name */
            private final v f15373a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15373a.V();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15373a = this;
            }
        }).add(18, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.x

            /* renamed from: a  reason: collision with root package name */
            private final v f15374a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15374a.U();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15374a = this;
            }
        }).add(22).add(19).add(11).add(12, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.z

            /* renamed from: a  reason: collision with root package name */
            private final v f15376a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15376a.T();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15376a = this;
            }
        }).addOrType(9997, 12).add(29, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.aa

            /* renamed from: a  reason: collision with root package name */
            private final v f15328a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15328a.S();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15328a = this;
            }
        }).add(20).add(28, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ab

            /* renamed from: a  reason: collision with root package name */
            private final v f15329a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15329a.R();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15329a = this;
            }
        }).add(26, this.c).add(27, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ac

            /* renamed from: a  reason: collision with root package name */
            private final v f15330a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15330a.Q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15330a = this;
            }
        }).add(21, this.e).add(13, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ad
            private final v b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.D();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(15, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.ae

            /* renamed from: a  reason: collision with root package name */
            private final v f15331a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15331a.P();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15331a = this;
            }
        }).add(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.af

            /* renamed from: a  reason: collision with root package name */
            private final v f15332a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f15332a.O();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15332a = this;
            }
        }).build();
        this.ap = new AnonymousClass1();
        this.aj = pDDFragment.getContext();
        this.ak = pDDFragment;
        this.ae = lifecycleOwner;
        this.Z = dVar;
        this.W = recyclerView;
        this.am = com.xunmeng.pinduoduo.social.common.util.y.f();
        if (com.xunmeng.pinduoduo.social.common.util.o.c() && !com.xunmeng.pinduoduo.social.common.util.y.h()) {
            z = true;
        }
        this.al = z;
        as(lifecycleOwner);
    }

    private void as(LifecycleOwner lifecycleOwner) {
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.FriendListAdapter$2
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
                    return;
                }
                int d = bVar.d();
                if (d != 2) {
                    if (d != 3) {
                        if (d == 4 || d == 8) {
                            v.this.e.remove(friendInfo);
                            v.this.d.remove(friendInfo);
                            v.this.c.remove(friendInfo);
                            v.this.I();
                            return;
                        }
                        return;
                    }
                    v.this.g.remove(friendInfo);
                    v.this.notifyDataSetChanged();
                    return;
                }
                v.this.g.remove(friendInfo);
                if (!v.this.e.contains(friendInfo)) {
                    friendInfo.setFriendType(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.C(v.this.e, 0, friendInfo);
                }
                v.this.notifyDataSetChanged();
                com.xunmeng.pinduoduo.friend.d.a.b().v();
            }
        });
        com.xunmeng.pinduoduo.social.common.star_friend.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.friend.adapter.FriendListAdapter$3
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                if (bVar instanceof com.xunmeng.pinduoduo.social.common.star_friend.a.b) {
                    com.xunmeng.pinduoduo.social.common.star_friend.a.b bVar2 = (com.xunmeng.pinduoduo.social.common.star_friend.a.b) bVar;
                    int d = bVar2.d();
                    ArrayList arrayList = new ArrayList(bVar2.h);
                    if (d == 1) {
                        v.this.u(arrayList, true);
                    } else if (d == 2) {
                        v.this.u(arrayList, false);
                    }
                }
            }
        });
    }

    public int F(int i) {
        int G = G();
        boolean z = true;
        if (!com.xunmeng.pinduoduo.friend.i.b.a() ? G() <= 0 : D() <= 0) {
            z = false;
        }
        if (z) {
            return i - G;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view) {
        String str;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0917a5) {
            com.xunmeng.pinduoduo.friend.i.g.a(false);
            this.ag = false;
            notifyDataSetChanged();
        } else if (id == R.id.pdd_res_0x7f091bab) {
            RouterService routerService = RouterService.getInstance();
            Context context = view.getContext();
            if (TextUtils.isEmpty(this.ah)) {
                str = com.xunmeng.pinduoduo.friend.constant.a.x();
            } else {
                str = this.ah;
            }
            routerService.builder(context, str).x(1234, this.ak).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean O() {
        if (D() <= 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean P() {
        if (D() == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(this.e) == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean T() {
        if (C() > 0 && this.f15371a.getStyleType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
        loadingFooterHolder.noMoreView.setGravity(17);
        loadingFooterHolder.noMoreView.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#f4f4f4"));
        if (E() > 0) {
            loadingFooterHolder.setNoMoreViewText(ar());
        } else {
            loadingFooterHolder.setNoMoreViewText(com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 11:
                return com.xunmeng.pinduoduo.friend.j.m.g(viewGroup);
            case 12:
                com.xunmeng.pinduoduo.friend.j.y a2 = com.xunmeng.pinduoduo.friend.j.y.a(viewGroup, this.ad, this.Z, this.ae);
                this.Y = a2;
                this.b = true;
                return a2;
            case 13:
                return com.xunmeng.pinduoduo.friend.j.q.i(viewGroup);
            case 14:
            case 16:
            case 17:
            case VideoShootType.VideoRecordMealByLego /* 23 */:
            case 25:
            default:
                return null;
            case 15:
                return com.xunmeng.pinduoduo.friend.j.ap.a(viewGroup);
            case 18:
            case 19:
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                return com.xunmeng.pinduoduo.friend.j.ao.p(viewGroup);
            case 20:
                return com.xunmeng.pinduoduo.friend.j.aj.b(viewGroup);
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
            case 26:
                return com.xunmeng.pinduoduo.friend.j.t.h(viewGroup);
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                com.xunmeng.pinduoduo.friend.j.j b = com.xunmeng.pinduoduo.friend.j.j.b(viewGroup, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.y

                    /* renamed from: a  reason: collision with root package name */
                    private final v f15375a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f15375a.M(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15375a = this;
                    }
                });
                if (!TextUtils.isEmpty(this.ai)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(b.f15488a, this.ai);
                }
                return b;
            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
            case 28:
                return com.xunmeng.pinduoduo.friend.j.ai.a(viewGroup);
            case 29:
                return com.xunmeng.pinduoduo.friend.j.af.c(viewGroup, this.ad, this.Z, this.ae);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) super.onCreateLoadingFooter(viewGroup);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) loadingFooterHolder.noMoreView.getLayoutParams();
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.topMargin = 0;
        loadingFooterHolder.footerLinearLayout.setLayoutParams(marginLayoutParams);
        loadingFooterHolder.setNoMoreViewText(com.pushsdk.a.d);
        return loadingFooterHolder;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<FriendInfo> A() {
        return this.d;
    }

    public List<FriendInfo> B() {
        return this.g;
    }

    public List<SideBarIndex.IBarIndex> J() {
        return this.ab;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean V() {
        return this.ag;
    }

    public List<FriendInfo> y() {
        return this.e;
    }

    public List<FriendInfo> z() {
        return this.c;
    }
}
