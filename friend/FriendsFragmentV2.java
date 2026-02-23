package com.xunmeng.pinduoduo.friend;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.Pair;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SimpleItemAnimator;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.friend.FriendsFragmentV2;
import com.xunmeng.pinduoduo.friend.adapter.v;
import com.xunmeng.pinduoduo.friend.entity.FriendListResponse;
import com.xunmeng.pinduoduo.friend.entity.FriendsPageResponse;
import com.xunmeng.pinduoduo.friend.entity.RecommendFriendResponse;
import com.xunmeng.pinduoduo.friend.service.IFriendInternalService;
import com.xunmeng.pinduoduo.social.common.entity.BatchQueryRecFriendData;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.side.SideBar;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.social.common.util.an;
import com.xunmeng.pinduoduo.social.common.view.ScrollLinearLayoutManager;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.a.c;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.RequestScene;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FriendsFragmentV2 extends PDDFragment implements BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.friend.adapter.ap, v.a, com.xunmeng.pinduoduo.friend.listener.d, com.xunmeng.pinduoduo.friend.view.d {
    private int W;
    private com.xunmeng.pinduoduo.friend.adapter.v X;
    private com.xunmeng.pinduoduo.friend.f.a Y;
    private ScrollLinearLayoutManager Z;

    /* renamed from: a  reason: collision with root package name */
    ProductListView f15316a;
    private SideBar aa;
    private TextView ab;
    private TextView ac;
    private boolean ae;
    private ImpressionTracker af;
    private TimelineService ag;
    private IFriendInternalService ah;
    private int ai;
    private List<FriendInfo> aj;
    private boolean ak;
    private boolean al;
    private boolean ap;
    private FriendsPageResponse aq;
    private String ar;
    @EventTrackInfo(key = "page_name", value = "my_friends")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10061")
    private String pageSn;
    @EventTrackInfo(key = "soc_from")
    private int sourceFrom;
    private String ad = com.pushsdk.a.d;
    private final SimpleItemAnimator am = new com.xunmeng.pinduoduo.friend.a.a().m(new DecelerateInterpolator(2.0f));
    private final DefaultItemAnimator an = new DefaultItemAnimator();
    private final com.xunmeng.pinduoduo.friend.b.a ao = new com.xunmeng.pinduoduo.friend.b.a();
    private com.xunmeng.pinduoduo.social.common.util.an as = new com.xunmeng.pinduoduo.social.common.util.an();
    private com.xunmeng.pinduoduo.friend.view.c at = new com.xunmeng.pinduoduo.friend.view.c();
    private final RecyclerView.OnScrollListener au = new AnonymousClass2();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.FriendsFragmentV2$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 extends RecyclerView.OnScrollListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(FriendInfo friendInfo) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(FriendsFragmentV2.this.ac, com.xunmeng.pinduoduo.social.common.util.bv.a(friendInfo.getDisplayName()).toUpperCase());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(FriendInfo friendInfo) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(FriendsFragmentV2.this.ac, com.xunmeng.pinduoduo.social.common.util.bv.a(friendInfo.getDisplayName()).toUpperCase());
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            FriendsFragmentV2.this.aK();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager)) {
                return;
            }
            int F = FriendsFragmentV2.this.X.F(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
            if (F > 0) {
                FriendsFragmentV2.this.ac.setVisibility(0);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(FriendsFragmentV2.this.X.A(), F)).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.friend.cc
                    private final FriendsFragmentV2.AnonymousClass2 b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.c((FriendInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                View childAt = FriendsFragmentV2.this.f15316a.getChildAt(0);
                int height = (childAt.getHeight() + childAt.getTop()) - ScreenUtil.dip2px(24.0f);
                if (height < 0 && F < FriendsFragmentV2.this.X.D() - 1 && FriendsFragmentV2.this.aL(F + 1)) {
                    FriendsFragmentV2.this.ac.setY(height);
                } else {
                    FriendsFragmentV2.this.ac.setY(0.0f);
                }
            } else if (F == 0) {
                View childAt2 = FriendsFragmentV2.this.f15316a.getChildAt(0);
                if (childAt2.getTop() + ScreenUtil.dip2px(44.0f) > 0) {
                    FriendsFragmentV2.this.ac.setVisibility(8);
                    return;
                }
                FriendsFragmentV2.this.ac.setVisibility(0);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(FriendsFragmentV2.this.X.A(), F)).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.friend.cd
                    private final FriendsFragmentV2.AnonymousClass2 b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.b((FriendInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                int height2 = (childAt2.getHeight() + childAt2.getTop()) - ScreenUtil.dip2px(24.0f);
                if (height2 < 0 && F < FriendsFragmentV2.this.X.D() - 1 && FriendsFragmentV2.this.aL(F + 1)) {
                    FriendsFragmentV2.this.ac.setY(height2);
                } else {
                    FriendsFragmentV2.this.ac.setY(0.0f);
                }
            } else {
                FriendsFragmentV2.this.ac.setVisibility(8);
            }
        }
    }

    private void aH() {
        this.ak = false;
        this.Y.i(this, 1);
    }

    private void aI() {
        if (com.xunmeng.pinduoduo.friend.i.g.b(false)) {
            return;
        }
        HttpCall.get().tag(requestTag()).url(com.xunmeng.pinduoduo.friend.constant.a.v()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(new HashMap<>()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.friend.FriendsFragmentV2.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    FriendsFragmentV2.this.X.p(jSONObject.optBoolean("show_notify", false), jSONObject.optString("jump_url", com.pushsdk.a.d), jSONObject.optString("notify_text"));
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aL(int i) {
        if (i == 0) {
            return true;
        }
        return !com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.social.common.util.bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.X.A(), i - 1)).getDisplayName()).toUpperCase(), com.xunmeng.pinduoduo.social.common.util.bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.X.A(), i)).getDisplayName()).toUpperCase());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        aF(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        aF(false);
    }

    public void r(FriendListResponse friendListResponse) {
        this.ap = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073vf", "0");
        if (this.f15316a.getAdapter() == null) {
            this.f15316a.setAdapter(this.X);
            hideLoading();
        }
        this.X.setHasMorePage(false);
        this.f15316a.stopRefresh();
        this.X.stopLoadingMore(true);
        this.X.r(friendListResponse.getOldFriendList());
        this.X.t(friendListResponse.getNewFriendList());
        this.X.v(friendListResponse.getStarFriendsList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void J(a.C0904a c0904a, Pair pair) {
        if (pair != null && pair.first != 0 && pair.second != 0) {
            c0904a.l((String) pair.first, ((an.a) pair.second).c);
        }
    }

    private void aA() {
        TimelineService timelineService = this.ag;
        if (timelineService != null) {
            timelineService.getTimelinePublish(getContext(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.friend.bb

                /* renamed from: a  reason: collision with root package name */
                private final FriendsFragmentV2 f15394a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f15394a.i((android.util.Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15394a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    private void aC(ForwardProps forwardProps) {
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.sourceFrom = jSONObject.optInt("soc_from");
                this.W = jSONObject.optInt("social_from");
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vO\u0005\u0007%s", "0", Integer.valueOf(this.sourceFrom));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private void aE() {
        this.ag = (TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class);
        this.ah = (IFriendInternalService) Router.build("route_app_im_service").getModuleService(IFriendInternalService.class);
        this.f15316a.addItemDecoration(this.ao);
        this.f15316a.setVerticalScrollBarEnabled(false);
        this.f15316a.setOnRefreshListener(this);
        this.f15316a.addOnScrollListener(this.au);
        this.f15316a.getRecycledViewPool().c(13, 12);
        this.f15316a.getRecycledViewPool().c(26, 12);
        this.f15316a.getRecycledViewPool().c(21, 12);
        this.X.setOnLoadMoreListener(this);
        this.X.f = this;
    }

    private void aG() {
        this.Y.b(getContext());
    }

    private void aJ(Message0 message0) {
        String optString = message0.payload.optString("scid");
        String optString2 = message0.payload.optString("remark_name");
        if (!TextUtils.isEmpty(optString)) {
            List<FriendInfo> A = this.X.A();
            int i = 0;
            while (true) {
                if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(A)) {
                    break;
                }
                FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(A, i);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, friendInfo.getScid())) {
                    friendInfo.setDisplayName(optString2);
                    this.X.x();
                    this.X.I();
                    break;
                }
                i++;
            }
            List<FriendInfo> y = this.X.y();
            int i2 = 0;
            while (true) {
                if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(y)) {
                    break;
                }
                FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(y, i2);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, friendInfo2.getScid())) {
                    friendInfo2.setDisplayName(optString2);
                    this.X.notifyDataSetChanged();
                    break;
                }
                i2++;
            }
            List<FriendInfo> z = this.X.z();
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(z); i3++) {
                FriendInfo friendInfo3 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(z, i3);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, friendInfo3.getScid())) {
                    friendInfo3.setDisplayName(optString2);
                    this.X.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aK() {
        this.aa.f(this.f15316a, this.X.G(), new SideBar.a(this) { // from class: com.xunmeng.pinduoduo.friend.bf
            private final FriendsFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.social.common.side.SideBar.a
            public SideBarIndex.IBarIndex a(int i) {
                return this.b.D(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void aM() {
        com.xunmeng.pinduoduo.timeline.a.c cVar = new com.xunmeng.pinduoduo.timeline.a.c(getContext());
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.b_0");
        cVar.f22910a = new c.a(this) { // from class: com.xunmeng.pinduoduo.friend.bg
            private final FriendsFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.timeline.a.c.a
            public void a() {
                this.b.C();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        cVar.show();
    }

    private void aO() {
        com.xunmeng.pinduoduo.social.common.util.o.a(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.friend.bh
            private final FriendsFragmentV2 c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                this.c.B(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = this;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        });
    }

    private void av() {
        PLog.logI("Pdd.FriendsFragmentV2", "socialFrom: " + this.W, "0");
        if (com.xunmeng.pinduoduo.social.common.util.d.a(this.W)) {
            aw();
        } else {
            aA();
        }
    }

    private void aw() {
        this.as.a("cache_fetch_time").e();
        aG();
        this.as.a("request_cost").e();
        aF(false);
    }

    private void ay(RecommendFriendResponse recommendFriendResponse) {
        this.X.j(recommendFriendResponse.getStyleType());
        this.X.k(recommendFriendResponse.getList(), true);
        this.ad = recommendFriendResponse.getLastScid();
    }

    private void az() {
        boolean z;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073vg", "0");
        if (this.aj != null) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aj);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo.isShowAnimation()) {
                    arrayList.add(friendInfo);
                } else {
                    arrayList2.add(friendInfo);
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0 && !this.ak && this.X.E() > 0 && this.al) {
                z = true;
            } else {
                z = false;
            }
            this.al = false;
            PLog.logI("Pdd.FriendsFragmentV2", "showNewFriendsView function hasNewUnreadApplication: " + this.ak + "newFriendList.size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.aj) + "showed new friends size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.X.y()) + "showed old friends size: " + this.X.D(), "0");
            this.f15316a.setItemAnimator(this.an);
            this.X.t(arrayList2);
            this.aj = null;
            if (z) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsFragmentV2#smoothMoveToPosition", new Runnable(this) { // from class: com.xunmeng.pinduoduo.friend.cb

                    /* renamed from: a  reason: collision with root package name */
                    private final FriendsFragmentV2 f15409a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f15409a.H();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15409a = this;
                    }
                }, 300L);
                this.am.setAddDuration(500L);
                this.am.setSupportsChangeAnimations(false);
                this.f15316a.setItemAnimator(this.am);
                ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsFragmentV2#addNewFriends", new Runnable() { // from class: com.xunmeng.pinduoduo.friend.FriendsFragmentV2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (FriendsFragmentV2.this.isAdded()) {
                            if (FriendsFragmentV2.this.f15316a.getScrollState() == 2) {
                                PLog.logI("Pdd.FriendsFragmentV2", "mFriendsList scroll state=" + FriendsFragmentV2.this.f15316a.getScrollState(), "0");
                                ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsFragmentV2#addNewFriendsAgain", this, 100L);
                                return;
                            }
                            FriendsFragmentV2.this.X.s(arrayList, true);
                        }
                    }
                }, 800);
            } else {
                this.X.s(arrayList, false);
            }
            com.xunmeng.pinduoduo.friend.d.a.b().v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(boolean z) {
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wX", "0");
            aD();
            this.X.K();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wY", "0");
        this.X.K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ SideBarIndex.IBarIndex D(int i) {
        int F = this.X.F(i);
        if (F >= 0 && F < com.xunmeng.pinduoduo.aop_defensor.l.u(this.X.A())) {
            String upperCase = com.xunmeng.pinduoduo.social.common.util.bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.X.A(), F)).getDisplayName()).toUpperCase();
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.X.J()); i2++) {
                SideBarIndex.IBarIndex iBarIndex = (SideBarIndex.IBarIndex) com.xunmeng.pinduoduo.aop_defensor.l.y(this.X.J(), i2);
                if ((iBarIndex instanceof SideBarIndex.CharBarIndex) && com.xunmeng.pinduoduo.aop_defensor.l.R(((SideBarIndex.CharBarIndex) iBarIndex).getWord(), upperCase)) {
                    return iBarIndex;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E() {
        this.Y.f(this, this.ad, getListId(), RequestScene.AplyFrdHpBanner.scene);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(int i) {
        new com.xunmeng.pinduoduo.friend.i.l().c(this.f15316a, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(com.xunmeng.pinduoduo.amui.cache.a aVar) {
        FriendsPageResponse friendsPageResponse = this.aq;
        if (friendsPageResponse != null) {
            RecommendFriendResponse recFriendsInfo = friendsPageResponse.getRecFriendsInfo();
            if (recFriendsInfo != null) {
                recFriendsInfo.setList(com.xunmeng.pinduoduo.friend.i.d.d((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).h(bq.f15401a).h(br.f15402a).j(null), 20));
            }
            FriendsPageResponse.ApplyCount applyCount = this.aq.getApplyCount();
            if (applyCount != null) {
                applyCount.setHasReadCount(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).h(bs.f15403a).j(0)));
                applyCount.setCount(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).h(bt.f15404a).j(0)));
            }
            FriendListResponse receiveApplyList = this.aq.getReceiveApplyList();
            if (receiveApplyList != null) {
                receiveApplyList.setList((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).h(bu.f15405a).j(null));
            }
            aVar.e(com.xunmeng.pinduoduo.friend.i.d.a(), JSONFormatUtils.toJson(this.aq));
            return;
        }
        aVar.l(com.xunmeng.pinduoduo.friend.i.d.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(float f, float f2) {
        this.ab.setVisibility(8);
        aK();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(float f, float f2, float f3, SideBarIndex.IBarIndex iBarIndex) {
        if (iBarIndex.equals(SideBar.b)) {
            this.ab.setVisibility(4);
        } else if (iBarIndex instanceof SideBarIndex.CharBarIndex) {
            SideBarIndex.CharBarIndex charBarIndex = (SideBarIndex.CharBarIndex) iBarIndex;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, charBarIndex.getWord());
            this.ab.setY((this.aa.getTop() + f3) - ScreenUtil.dip2px(27.0f));
            this.ab.setVisibility(0);
            String word = charBarIndex.getWord();
            List<FriendInfo> A = this.X.A();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(A); i++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(word, com.xunmeng.pinduoduo.social.common.util.bv.a(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(A, i)).getDisplayName()).toUpperCase())) {
                    this.Z.scrollToPositionWithOffset(i + this.X.G(), 0);
                    return;
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.ap
    public void b(FriendInfo friendInfo) {
        if (friendInfo != null) {
            com.xunmeng.pinduoduo.friend.d.a.b().w(getContext(), friendInfo.getScid(), false, "unread_application_list");
            EventTrackSafetyUtils.with(getContext()).pageElSn(2151756).append("scid", friendInfo.getScid()).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        com.xunmeng.pinduoduo.friend.f.b bVar = new com.xunmeng.pinduoduo.friend.f.b();
        this.Y = bVar;
        return bVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pdd_av_foundation.pdd_av_gallery_api.l
    public String getListId() {
        String str = this.ar;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    void h() {
        if (this.f15316a != null && this.Z.findFirstVisibleItemPosition() > 10) {
            this.f15316a.scrollToPosition(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.view.d
    public void m(FriendsPageResponse friendsPageResponse) {
        int i;
        int i2;
        this.aq = friendsPageResponse;
        FriendsPageResponse.ModifyBindNotifyInfo modifyBindNotifyInfo = friendsPageResponse.getModifyBindNotifyInfo();
        if (modifyBindNotifyInfo != null && !com.xunmeng.pinduoduo.friend.i.g.b(false)) {
            this.X.p(modifyBindNotifyInfo.isShowNotify(), modifyBindNotifyInfo.getJumpUrl(), modifyBindNotifyInfo.getNotifyText());
        }
        RecommendFriendResponse recFriendsInfo = friendsPageResponse.getRecFriendsInfo();
        if (recFriendsInfo == null) {
            recFriendsInfo = new RecommendFriendResponse();
        }
        if (recFriendsInfo.getStyleType() == 1) {
            for (int i3 = 0; i3 < Math.min(8, com.xunmeng.pinduoduo.aop_defensor.l.u(recFriendsInfo.getList())); i3++) {
                FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(recFriendsInfo.getList(), i3);
                if (friendInfo != null) {
                    friendInfo.setSelected(true);
                }
            }
            ay(recFriendsInfo);
        } else {
            p(recFriendsInfo, recFriendsInfo.isHasMore(), true);
        }
        FriendListResponse receiveApplyList = friendsPageResponse.getReceiveApplyList();
        if (receiveApplyList == null) {
            receiveApplyList = new FriendListResponse();
        }
        d(receiveApplyList, false);
        FriendsPageResponse.ApplyCount applyCount = friendsPageResponse.getApplyCount();
        com.xunmeng.pinduoduo.friend.adapter.v vVar = this.X;
        if (applyCount != null) {
            i = applyCount.getHasReadCount();
        } else {
            i = 0;
        }
        if (applyCount != null) {
            i2 = applyCount.getCount();
        } else {
            i2 = 0;
        }
        vVar.n(i, i2);
        FriendListResponse friendsInfo = friendsPageResponse.getFriendsInfo();
        if (friendsInfo != null) {
            q(friendsInfo, false);
        }
        this.as.a("request_cost").f(true);
    }

    @Override // com.xunmeng.pinduoduo.friend.view.d
    public void o(int i) {
        if (this.ap) {
            com.xunmeng.pinduoduo.friend.i.k.a();
        } else {
            showErrorStateView(i);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073v6", "0");
        }
        if (this.f15316a.getAdapter() == null) {
            this.f15316a.setAdapter(this.X);
            hideLoading();
        }
        this.f15316a.stopRefresh();
        this.X.stopLoadingMore(false);
        this.as.a("request_cost").f(false);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073we", "0");
    }

    @Override // com.xunmeng.pinduoduo.friend.view.e
    public void p(RecommendFriendResponse recommendFriendResponse, boolean z, boolean z2) {
        this.X.k(recommendFriendResponse.getList(), z2);
        this.ad = recommendFriendResponse.getLastScid();
        this.ae = z;
        if (z2 && com.xunmeng.pinduoduo.aop_defensor.l.u(recommendFriendResponse.getList()) < 20 && z) {
            this.Y.f(this, this.ad, getListId(), RequestScene.AplyFrdHpBanner.scene);
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.v.a
    public void s(List<SideBarIndex.IBarIndex> list) {
        SideBar sideBar = this.aa;
        if (sideBar != null) {
            sideBar.d(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public void t(boolean z) {
        if (this.ae) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wf", "0");
            ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsFragmentV2#onRefreshRecFriends", new Runnable(this) { // from class: com.xunmeng.pinduoduo.friend.be

                /* renamed from: a  reason: collision with root package name */
                private final FriendsFragmentV2 f15396a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15396a.E();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15396a = this;
                }
            }, 300L);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wl", "0");
        if (z) {
            this.X.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(final BatchQueryRecFriendData batchQueryRecFriendData) {
        com.xunmeng.pinduoduo.friend.view.c cVar = this.at;
        if (cVar != null) {
            cVar.f15518a = true;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "FriendsFragmentV2#requestNewLittleRecFriend", new Runnable(this, batchQueryRecFriendData) { // from class: com.xunmeng.pinduoduo.friend.bm

            /* renamed from: a  reason: collision with root package name */
            private final FriendsFragmentV2 f15400a;
            private final BatchQueryRecFriendData b;

            @Override // java.lang.Runnable
            public void run() {
                this.f15400a.y(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15400a = this;
                this.b = batchQueryRecFriendData;
            }
        });
    }

    private void aB(ForwardProps forwardProps) {
        if (!com.aimi.android.common.auth.b.K()) {
            if (forwardProps != null) {
                com.xunmeng.pinduoduo.api_login.b.a.a().b().i(getActivity(), forwardProps);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073vI", "0");
            }
            finish();
        }
    }

    private void aD() {
        com.xunmeng.pinduoduo.social.common.b.a(getContext(), 10100);
    }

    private void aF(boolean z) {
        k(z);
        this.Y.a(this, getListId());
    }

    private void aN() {
        if (com.xunmeng.pinduoduo.social.common.util.o.c()) {
            aM();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073wm", "0");
        aD();
    }

    private void aP() {
        HttpCall.get().tag(requestTag()).url(com.xunmeng.pinduoduo.t.a.t()).method("get").header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.friend.FriendsFragmentV2.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null && FriendsFragmentV2.this.isAdded() && FriendsFragmentV2.this.X != null) {
                    int optInt = jSONObject.optInt("has_read_count");
                    int optInt2 = jSONObject.optInt("count");
                    PLog.logI("Pdd.FriendsFragmentV2", "loadApplicationCount has_read_count: " + optInt, "0");
                    FriendsFragmentV2.this.X.n(optInt, optInt2);
                }
            }
        }).build().execute();
    }

    private void ax() {
        String str;
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity instanceof BaseActivity) {
                str = ((BaseActivity) activity).getReturnUrl();
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.friend.g.a.a(getContext(), this.ai, 2, null);
            }
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void z(BatchQueryRecFriendData batchQueryRecFriendData, com.xunmeng.pinduoduo.friend.adapter.v vVar) {
        vVar.k(batchQueryRecFriendData.getFriendInfoList(), true);
        vVar.f15371a.setHasSendRequest(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C() {
        if (isAdded()) {
            aO();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G() {
        com.xunmeng.pinduoduo.friend.c.a.a(getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        final int w;
        if (isAdded() && (w = this.X.w()) >= 0) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, w) { // from class: com.xunmeng.pinduoduo.friend.bp
                private final FriendsFragmentV2 b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.I(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = w;
                }
            }).c("Pdd.FriendsFragmentV2");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view) {
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.ap
    public void c(FriendInfo friendInfo) {
        SocialFriendOperatorRecord.a().b((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(friendInfo).h(bi.f15397a).j(com.pushsdk.a.d), "accept", "friend_list_receive");
        com.xunmeng.pinduoduo.friend.d.a.b().g(getContext(), friendInfo, "FRIEND_PAGE_RECEIVED_APPLICATION_LIST");
        EventTrackSafetyUtils.with(getContext()).pageElSn(99791).append("scid", friendInfo.getScid()).click().track();
    }

    @Override // com.xunmeng.pinduoduo.friend.view.a
    public void d(FriendListResponse friendListResponse, boolean z) {
        boolean z2;
        List<FriendInfo> list = friendListResponse.getList();
        com.xunmeng.pinduoduo.friend.i.f.d(list);
        com.xunmeng.pinduoduo.friend.i.f.b(list);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(friendListResponse.getList()) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.ak = z2;
        this.X.o(friendListResponse.getList(), this);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99563);
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "friend_req_list");
            EventTrackSafetyUtils.trackEvent(getContext(), EventStat.Event.FRIENDS_REQUEST_IMPR, pageMap);
        }
    }

    public void i(android.util.Pair<JSONObject, Integer> pair) {
        int i;
        if (isAdded() && this.X != null) {
            if (pair != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            } else {
                i = 0;
            }
            this.ai = i;
            PLog.logI("Pdd.FriendsFragmentV2", "timelineEntranceStatus: " + this.ai, "0");
            if (com.xunmeng.pinduoduo.friend.i.m.a(this.ai)) {
                ax();
            } else {
                aw();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0269, (ViewGroup) null);
        this.f15316a = (ProductListView) inflate.findViewById(R.id.pdd_res_0x7f091229);
        this.ab = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09088e);
        this.aa = (SideBar) inflate.findViewById(R.id.pdd_res_0x7f09153e);
        this.ac = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091bff);
        inflate.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.az

            /* renamed from: a  reason: collision with root package name */
            private final FriendsFragmentV2 f15390a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15390a.P(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15390a = this;
            }
        });
        inflate.findViewById(R.id.tv_title).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.friend.ba

            /* renamed from: a  reason: collision with root package name */
            private final FriendsFragmentV2 f15393a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15393a.O(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15393a = this;
            }
        });
        this.X = new com.xunmeng.pinduoduo.friend.adapter.v(this, this.f15316a, this, this);
        ScrollLinearLayoutManager scrollLinearLayoutManager = new ScrollLinearLayoutManager(getContext());
        this.Z = scrollLinearLayoutManager;
        scrollLinearLayoutManager.d(0.025f);
        this.f15316a.setLayoutManager(this.Z);
        ProductListView productListView = this.f15316a;
        com.xunmeng.pinduoduo.friend.adapter.v vVar = this.X;
        this.af = new ImpressionTracker(new RecyclerViewTrackableManager(productListView, vVar, vVar));
        this.aa.setWordsChangeListener(new SideBar.c(this) { // from class: com.xunmeng.pinduoduo.friend.bl
            private final FriendsFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.social.common.side.SideBar.c
            public void a(float f, float f2, float f3, SideBarIndex.IBarIndex iBarIndex) {
                this.b.N(f, f2, f3, iBarIndex);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.aa.setTouchUpListener(new SideBar.b(this) { // from class: com.xunmeng.pinduoduo.friend.bv
            private final FriendsFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.social.common.side.SideBar.b
            public void a(float f, float f2) {
                this.b.M(f, f2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.aa.e(true);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.tv_title), ImString.get(R.string.im_title_my_friend));
        com.xunmeng.pinduoduo.aop_defensor.l.T(inflate.findViewById(R.id.pdd_res_0x7f090afc), 0);
        aE();
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public String j() {
        return getListId();
    }

    public void k(boolean z) {
        this.ar = com.xunmeng.pinduoduo.social.common.m.b.a().b(z);
    }

    @Override // com.xunmeng.pinduoduo.friend.view.d
    public void n(FriendsPageResponse friendsPageResponse) {
        int i;
        FriendsPageResponse.ModifyBindNotifyInfo modifyBindNotifyInfo = friendsPageResponse.getModifyBindNotifyInfo();
        int i2 = 0;
        if (modifyBindNotifyInfo != null && !com.xunmeng.pinduoduo.friend.i.g.b(false)) {
            this.X.p(modifyBindNotifyInfo.isShowNotify(), modifyBindNotifyInfo.getJumpUrl(), modifyBindNotifyInfo.getNotifyText());
        }
        RecommendFriendResponse recFriendsInfo = friendsPageResponse.getRecFriendsInfo();
        if (recFriendsInfo != null) {
            this.X.j(recFriendsInfo.getStyleType());
            this.X.k(recFriendsInfo.getList(), true);
        }
        FriendListResponse receiveApplyList = friendsPageResponse.getReceiveApplyList();
        if (receiveApplyList != null) {
            d(receiveApplyList, false);
        }
        FriendsPageResponse.ApplyCount applyCount = friendsPageResponse.getApplyCount();
        com.xunmeng.pinduoduo.friend.adapter.v vVar = this.X;
        if (applyCount != null) {
            i = applyCount.getHasReadCount();
        } else {
            i = 0;
        }
        if (applyCount != null) {
            i2 = applyCount.getCount();
        }
        vVar.n(i, i2);
        FriendListResponse friendsInfo = friendsPageResponse.getFriendsInfo();
        if (friendsInfo != null) {
            r(friendsInfo);
        }
        this.as.a("cache_fetch_time").f(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        showLoading(com.pushsdk.a.d, new String[0]);
        av();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1234) {
            aI();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            this.af.startTracking();
        } else {
            this.af.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        ArrayList arrayList = new ArrayList();
        arrayList.add("IM_FRIEND_ACCEPT_APPLICATION");
        arrayList.add("IM_FRIEND_RECEIVE_APPLICATION");
        arrayList.add("APP_IM_MOMENT_UPDATE_NOTIFICATION");
        arrayList.add("im_update_user_remark_name");
        arrayList.add("IM_ITEM_CLICK_TO_ACTIVE_APPLY");
        arrayList.add("IM_ITEM_CLICK_TO_CONTACT");
        arrayList.add("delete_application_record");
        arrayList.add("IM_ACCEPTED_ONE_FRIEND_APPLICATION");
        arrayList.add("IM_MARK_NEW_FRIEND_APPLICATION");
        arrayList.add("IM_GOT_NEW_CONTACT_FRIEND_INFO");
        arrayList.add("IM_ITEM_CLICK_TO_SCAN");
        arrayList.add("moments_msg_remove_nearby_authority");
        arrayList.add("msg_notify_refresh_after_nearby_data_fetched");
        arrayList.add("kPDDFriendsLowRecommendModuleUpdateNotification");
        registerEvent(arrayList);
        this.al = true;
        Bundle arguments = getArguments();
        if (arguments != null) {
            forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        } else {
            forwardProps = null;
        }
        aB(forwardProps);
        aC(forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(bw.f15406a).h(bx.f15407a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.friend.by
            private final FriendsFragmentV2 b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.K((com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (com.xunmeng.pinduoduo.social.common.util.ci.f()) {
            final a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a("friends", "friends_page");
            a.b.h(this.as.b()).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(a2) { // from class: com.xunmeng.pinduoduo.friend.bz
                private final a.C0904a b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    FriendsFragmentV2.J(this.b, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = a2;
                }
            });
            a2.i("cache_fetched_success", this.as.a("cache_fetch_time").d);
            a2.i("request_success", this.as.a("request_cost").d);
            a2.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        com.xunmeng.pinduoduo.friend.adapter.v vVar;
        BatchQueryRecFriendData batchQueryRecFriendData;
        super.onReceive(message0);
        if (message0 != null && message0.payload != null) {
            String str = message0.name;
            String optString = message0.payload.optString(Consts.PAGE_SOURCE);
            PLog.logI("Pdd.FriendsFragmentV2", "onReceive " + str + " source " + optString, "0");
            String str2 = message0.name;
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str2)) {
                case -1137472200:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "kPDDFriendsLowRecommendModuleUpdateNotification")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1119291207:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_ITEM_CLICK_TO_SCAN")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1059876210:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_FRIEND_RECEIVE_APPLICATION")) {
                        c = 1;
                        break;
                    }
                    break;
                case -991478747:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_ACCEPTED_ONE_FRIEND_APPLICATION")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -903533551:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "im_update_user_remark_name")) {
                        c = 2;
                        break;
                    }
                    break;
                case -683863227:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_MARK_NEW_FRIEND_APPLICATION")) {
                        c = 6;
                        break;
                    }
                    break;
                case -445791471:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_ITEM_CLICK_TO_ACTIVE_APPLY")) {
                        c = 5;
                        break;
                    }
                    break;
                case 39755060:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "delete_application_record")) {
                        c = 7;
                        break;
                    }
                    break;
                case 362380356:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_ITEM_CLICK_TO_CONTACT")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1723436867:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_GOT_NEW_CONTACT_FRIEND_INFO")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1734027359:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "IM_FRIEND_ACCEPT_APPLICATION")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 1:
                    aH();
                    return;
                case 2:
                    aJ(message0);
                    return;
                case 3:
                    if (TextUtils.equals("friend_page", message0.payload.optString("from"))) {
                        aN();
                        return;
                    }
                    return;
                case 4:
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsFragmentV2#IM_ITEM_CLICK_TO_SCAN", new Runnable(this) { // from class: com.xunmeng.pinduoduo.friend.bc

                        /* renamed from: a  reason: collision with root package name */
                        private final FriendsFragmentV2 f15395a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f15395a.G();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15395a = this;
                        }
                    }, 5L);
                    return;
                case 5:
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).f(bd.b);
                    return;
                case 6:
                    if (isAdded() && (vVar = this.X) != null) {
                        vVar.q();
                        aP();
                        return;
                    }
                    return;
                case 7:
                case '\b':
                    if (isAdded()) {
                        aP();
                        return;
                    }
                    return;
                case '\t':
                    if (isAdded()) {
                        onRetry();
                        return;
                    }
                    return;
                case '\n':
                    if (isAdded() && this.X != null && (batchQueryRecFriendData = (BatchQueryRecFriendData) JSONFormatUtils.fromJson(message0.payload.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), BatchQueryRecFriendData.class)) != null) {
                        this.X.k(batchQueryRecFriendData.getFriendInfoList(), true);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public void q(FriendListResponse friendListResponse, boolean z) {
        dismissErrorStateView();
        if (this.f15316a.getAdapter() == null) {
            this.f15316a.setAdapter(this.X);
            hideLoading();
        }
        this.X.setHasMorePage(false);
        this.f15316a.stopRefresh();
        this.X.stopLoadingMore(true);
        this.X.r(friendListResponse.getOldFriendList());
        this.X.v(friendListResponse.getStarFriendsList());
        this.aj = friendListResponse.getNewFriendList();
        PLog.logI("Pdd.FriendsFragmentV2", "new friend size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.aj), "0");
        az();
        ArrayList arrayList = new ArrayList(friendListResponse.getOldFriendList());
        arrayList.addAll(friendListResponse.getNewFriendList());
        ITimelineFriendsInternalService iTimelineFriendsInternalService = (ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class);
        a.b h = a.b.h(arrayList);
        iTimelineFriendsInternalService.getClass();
        h.l(ca.b(iTimelineFriendsInternalService));
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public void v(List<FriendInfo> list, List<FriendInfo> list2) {
        final List j = a.b.h(list2).m(bj.f15398a).j();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (FriendInfo friendInfo : list) {
                if (friendInfo != null && !TextUtils.isEmpty(friendInfo.getScid())) {
                    if (friendInfo.isSelected()) {
                        if (friendInfo.getFriendShipStatus() == 5) {
                            jSONArray2.put(friendInfo.getScid());
                        } else {
                            jSONArray.put(friendInfo.getScid());
                        }
                    } else if (friendInfo.getFriendShipStatus() == 5) {
                        jSONArray3.put(friendInfo.getScid());
                    }
                }
            }
            jSONObject.put("add_scid_list", jSONArray);
            jSONObject.put("accept_scid_list", jSONArray2);
            jSONObject.put("mark_read_scid_list", jSONArray3);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "FRIEND_PAGE_LOW_FRIEND_MODULE");
        } catch (Exception e) {
            PLog.e("Pdd.FriendsFragmentV2", e);
        }
        this.at.f15518a = false;
        com.xunmeng.pinduoduo.social.common.util.ab.a(null, jSONObject.toString(), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.friend.FriendsFragmentV2.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                ActivityToastUtil.showActivityToast(FriendsFragmentV2.this.getActivity(), ImString.get(R.string.app_friend_friend_list_page_rec_holder_successed_text));
                if (FriendsFragmentV2.this.isAdded() && FriendsFragmentV2.this.at != null) {
                    FriendsFragmentV2.this.at.c(j);
                    FriendsFragmentV2.this.w();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                if (FriendsFragmentV2.this.isAdded()) {
                    ActivityToastUtil.showActivityToast(FriendsFragmentV2.this.getActivity(), ImString.get(R.string.no_network));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (FriendsFragmentV2.this.isAdded()) {
                    ActivityToastUtil.showActivityToast(FriendsFragmentV2.this.getActivity(), ImString.get(R.string.no_network));
                }
            }
        });
    }

    public void w() {
        com.xunmeng.pinduoduo.social.common.util.ab.b(getContext(), getListId(), RequestScene.AplyFrdHpBanner.scene, 8, this.ad, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.friend.bk

            /* renamed from: a  reason: collision with root package name */
            private final FriendsFragmentV2 f15399a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f15399a.x((BatchQueryRecFriendData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15399a = this;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(final BatchQueryRecFriendData batchQueryRecFriendData) {
        if (!isAdded()) {
            return;
        }
        final List<String> b = this.at.b();
        if (batchQueryRecFriendData == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wN", "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(b) { // from class: com.xunmeng.pinduoduo.friend.bn
                private final List b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.friend.adapter.v) obj).L(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = b;
                }
            });
            return;
        }
        this.ad = batchQueryRecFriendData.getLastScid();
        List<FriendInfo> friendInfoList = batchQueryRecFriendData.getFriendInfoList();
        if (!friendInfoList.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(friendInfoList);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo == null) {
                    V.remove();
                } else if (b.contains(friendInfo.getScid())) {
                    V.remove();
                }
            }
        }
        for (int i = 0; i < Math.min(8, com.xunmeng.pinduoduo.aop_defensor.l.u(friendInfoList)); i++) {
            FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(friendInfoList, i);
            if (friendInfo2 != null) {
                friendInfo2.setSelected(true);
            }
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.X).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(batchQueryRecFriendData) { // from class: com.xunmeng.pinduoduo.friend.bo
            private final BatchQueryRecFriendData b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                FriendsFragmentV2.z(this.b, (com.xunmeng.pinduoduo.friend.adapter.v) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = batchQueryRecFriendData;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(View view) {
        h();
    }

    @Override // com.xunmeng.pinduoduo.friend.view.e
    public void V(int i) {
        com.xunmeng.pinduoduo.friend.view.f.a(this, i);
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.ap
    public void d(FriendInfo friendInfo) {
    }

    @Override // com.xunmeng.pinduoduo.friend.view.a
    public void f(int i) {
        com.xunmeng.pinduoduo.friend.view.b.a(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public String l() {
        return this.ad;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.friend.listener.d
    public com.xunmeng.pinduoduo.friend.view.c u() {
        return this.at;
    }

    @Override // com.xunmeng.pinduoduo.friend.view.a
    public void e(FriendListResponse friendListResponse, int i) {
        com.xunmeng.pinduoduo.friend.view.b.c(this, friendListResponse, i);
    }

    @Override // com.xunmeng.pinduoduo.friend.view.a
    public void g(int i, int i2) {
        com.xunmeng.pinduoduo.friend.view.b.b(this, i, i2);
    }
}
