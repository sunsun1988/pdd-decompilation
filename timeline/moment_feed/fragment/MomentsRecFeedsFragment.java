package com.xunmeng.pinduoduo.timeline.moment_feed.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.BarUtils;
import com.android.efix.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.comment.aa;
import com.xunmeng.pinduoduo.social.common.comment.y;
import com.xunmeng.pinduoduo.social.common.comment.z;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ak;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;
import com.xunmeng.pinduoduo.social.common.view.ScrollGridLayoutManager;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.moment_feed.presenter.MomentsRecFeedsPresenter;
import com.xunmeng.pinduoduo.timeline.moment_feed.service.MomentsRecFeedsServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.dd;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class MomentsRecFeedsFragment extends BaseSocialFragment<MomentsRecFeedsServiceImpl, com.xunmeng.pinduoduo.timeline.moment_feed.j.a, MomentsRecFeedsPresenter, com.xunmeng.pinduoduo.timeline.moment_feed.a.b> implements BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, com.xunmeng.pinduoduo.timeline.moment_feed.j.a {
    public static com.android.efix.a A;
    protected com.xunmeng.pinduoduo.timeline.moment_feed.d.a C = y();
    private GridLayoutManager W;
    private ImpressionTracker X;
    private com.xunmeng.pinduoduo.timeline.moment_feed.c.a Y;
    private PddTitleBar w;
    private RefreshRecyclerView x;

    private void Z(View view) {
        RecyclerView.ItemDecoration h;
        if (com.android.efix.d.c(new Object[]{view}, this, A, false, 16630).f1422a) {
            return;
        }
        this.x = (RefreshRecyclerView) view.findViewById(R.id.pdd_res_0x7f09122b);
        ScrollGridLayoutManager scrollGridLayoutManager = new ScrollGridLayoutManager(getContext(), 2);
        this.W = scrollGridLayoutManager;
        scrollGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment.2
            public static com.android.efix.a b;

            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                int i2;
                e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 16584);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                if (MomentsRecFeedsFragment.this.cG != null) {
                    i2 = ((com.xunmeng.pinduoduo.timeline.moment_feed.a.b) MomentsRecFeedsFragment.this.cG).getItemViewType(i);
                } else {
                    i2 = 952781;
                }
                if (i2 == 113010) {
                    return 1;
                }
                return MomentsRecFeedsFragment.this.W.getSpanCount();
            }
        });
        if (this.cG != 0) {
            ((com.xunmeng.pinduoduo.timeline.moment_feed.a.b) this.cG).setPreLoading(true);
            ((com.xunmeng.pinduoduo.timeline.moment_feed.a.b) this.cG).setOnLoadMoreListener(this);
        }
        RefreshRecyclerView refreshRecyclerView = this.x;
        if (refreshRecyclerView != null) {
            refreshRecyclerView.setPullRefreshEnabled(false);
            this.x.setOverScrollMode(2);
            this.x.setVerticalScrollBarEnabled(false);
            this.x.setLayoutManager(this.W);
            this.x.setLoadWhenScrollSlow(false);
            this.x.setAdapter(this.cG);
            this.x.setItemAnimator(null);
            this.x.setOnRefreshListener(this);
            this.x.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.fragment.a

                /* renamed from: a  reason: collision with root package name */
                private final MomentsRecFeedsFragment f23706a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f23706a.O(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23706a = this;
                }
            });
        }
        if (this.C.h() != null && (h = this.C.h()) != null) {
            this.x.addItemDecoration(h);
        }
        RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(this.x, this.cG, (ITrack) this.cG);
        recyclerViewTrackableManager.setTrackEndEnabled(true);
        this.X = new ImpressionTracker(recyclerViewTrackableManager);
    }

    private void aa(View view) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{view}, this, A, false, 16631).f1422a) {
            return;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09011d);
        PddTitleBar pddTitleBar = (PddTitleBar) view.findViewById(R.id.pdd_res_0x7f09051a);
        this.w = pddTitleBar;
        if (pddTitleBar != null) {
            pddTitleBar.setTitle(this.C.i());
            this.w.setTitleVisibility(true);
            this.w.setOnTitleBarListener(new com.xunmeng.pinduoduo.social.common.k.c() { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f23705a;

                @Override // com.xunmeng.pinduoduo.social.common.k.c, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                public void onBack(View view2) {
                    if (!com.android.efix.d.c(new Object[]{view2}, this, f23705a, false, 16588).f1422a && MomentsRecFeedsFragment.this.isAdded()) {
                        f.c(MomentsRecFeedsFragment.this.getActivity()).f(d.b);
                    }
                }
            });
        }
        boolean g = p.g((Boolean) f.c(getActivity()).h(b.f23707a).h(c.f23708a).j(false));
        int dip2px = ScreenUtil.dip2px(44.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) findViewById.getLayoutParams();
        if (g) {
            if (!com.xunmeng.pinduoduo.basekit.c.e.c(getActivity())) {
                i = BarUtils.l(getActivity());
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.w.getLayoutParams();
            marginLayoutParams2.topMargin = i;
            this.w.setLayoutParams(marginLayoutParams2);
            marginLayoutParams.topMargin = i + dip2px;
            findViewById.setLayoutParams(marginLayoutParams);
            if (com.xunmeng.pinduoduo.social.common.util.f.b(getActivity())) {
                com.xunmeng.pinduoduo.social.common.util.f.a(getActivity(), true);
                return;
            } else {
                BarUtils.n(getActivity().getWindow(), Integer.MIN_VALUE);
                return;
            }
        }
        marginLayoutParams.topMargin = dip2px;
        this.w.setPadding(0, 0, 0, 0);
    }

    private void ab(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 16632).f1422a) {
            return;
        }
        PLog.logI("MomentsGoodsRecFeedsFragment", "fetchData: loadType = " + i, "0");
        this.C.f(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: D */
    public MomentsRecFeedsPresenter an() {
        e c = com.android.efix.d.c(new Object[0], this, A, false, 16620);
        if (c.f1422a) {
            return (MomentsRecFeedsPresenter) c.b;
        }
        return new MomentsRecFeedsPresenter();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: E */
    public com.xunmeng.pinduoduo.timeline.moment_feed.a.b am() {
        e c = com.android.efix.d.c(new Object[0], this, A, false, 16621);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.timeline.moment_feed.a.b) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hv", "0");
        return this.C.g();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void H(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, A, false, 16629).f1422a && this.cG != 0 && i()) {
            dd.a(this.cG, ((com.xunmeng.pinduoduo.timeline.moment_feed.a.b) this.cG).ai(), str, str2);
        }
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16622).f1422a) {
            return;
        }
        showErrorStateView(-1);
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16623).f1422a) {
            return;
        }
        dismissErrorStateView();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void N() {
        com.xunmeng.pinduoduo.timeline.moment_feed.c.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 16627).f1422a && (aVar = this.Y) != null) {
            aVar.h();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public void R(String str) {
        com.xunmeng.pinduoduo.timeline.moment_feed.c.a aVar;
        if (!com.android.efix.d.c(new Object[]{str}, this, A, false, 16625).f1422a && (aVar = this.Y) != null) {
            aVar.i(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, A, false, 16611).f1422a) {
            return;
        }
        Z(view);
        aa(view);
        this.Y = new com.xunmeng.pinduoduo.timeline.moment_feed.c.a(this, (com.xunmeng.pinduoduo.timeline.moment_feed.a.b) this.cG);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void g(Moment moment, Comment comment, int i, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{moment, comment, new Integer(i), jSONObject}, this, A, false, 16624).f1422a) {
            return;
        }
        this.cK = jSONObject;
        com.xunmeng.pinduoduo.timeline.moment_feed.c.a aVar = this.Y;
        if (aVar != null) {
            aVar.g(moment, comment, i, jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.d
    public void j() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16619).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.moment_feed.c.a aVar = this.Y;
        if (aVar != null) {
            aVar.f();
        }
        db();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public void k(Moment moment, String str, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{moment, str, new Integer(i), new Integer(i2)}, this, A, false, 16626).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.comment.e.c(getContext(), aa.a(moment, null, str, null, i, i2), new z() { // from class: com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment.1
            @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
            /* renamed from: g */
            public void b(y yVar) {
                MomentsRecFeedsFragment.this.da();
            }
        });
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        com.xunmeng.pinduoduo.timeline.moment_feed.c.a aVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, A, false, 16609).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1083 && (aVar = this.Y) != null && intent != null) {
            aVar.d(intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 16614).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.X;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16615).f1422a) {
            return;
        }
        super.onDestroy();
        unRegisterEvent(ac());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16617).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075h1", "0");
        this.C.f(3);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 16634).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16613).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            if (this.cG != 0) {
                ak.a(getContext(), ((com.xunmeng.pinduoduo.timeline.moment_feed.a.b) this.cG).c());
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075gZ", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16618).f1422a) {
            return;
        }
        this.C.f(2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "moments_update_trend_by_force_refresh") != false) goto L12;
     */
    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r8) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.timeline.moment_feed.fragment.MomentsRecFeedsFragment.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16616).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075h0", "0");
        ab(2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, A, false, 16612).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        registerEvent(ac());
        ab(1);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int p() {
        e c = com.android.efix.d.c(new Object[0], this, A, false, 16628);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.Y != null && this.w != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hC", "0");
            return this.Y.e() - this.w.getBottom();
        }
        return super.p();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 16635).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 16633).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public abstract com.xunmeng.pinduoduo.timeline.moment_feed.d.a y();

    private String[] ac() {
        return new String[]{BotMessageConstants.MOMENTS_ADD_COMMENT, BotMessageConstants.MOMENTS_DELETE_COMMENT, BotMessageConstants.MOMENTS_ADD_LIKE, BotMessageConstants.MOMENTS_DELETE_LIKE, "moments_badge_update_like_and_comment", "PDDUpdateTimelineSingleGroupOrderStatusNotification", "moments_comment_selected_postcard_delete_changed", "im_update_user_remark_name", "im_change_profile_setting", BotMessageConstants.LOGIN_USER_INFO, BotMessageConstants.MOMENTS_PUBLISH_STATUS_CHANGED, "moments_update_work_spec_and_timeline", "app_rich_update_component_com.xunmeng.pinduoduo.emoji", "PDDMomentsCommentUpdateFromH5", "moments_normal_invite_friends_resp", BotMessageConstants.MOMENTS_DELETE_INTERACTION, "PDDTimelineRedPacketOpenedFromH5", "PDDTimelineRedPacketOpenedFromNative", "PDDTimelineRedPacketOpenedUniqueFromNative", "moments_update_trend_by_force_refresh", "MOMENTS_BATCH_ADD_LIKE", "MOMENTS_REFRESH_AT_INFO", "moments_add_local_comment", "PDDMomentsForceRefreshFromH5", "PDDMomentsRemoveFooterFromLego", "MSG_MY_OWN_AVATAR_CHANGED", "msg_timeline_ignore_single_mall_trends", "msg_timeline_ignore_all_mall_trends", "msg_timeline_ignore_all_mall_from_lego", "msg_timeline_follow_mall_trends"};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean O(View view, MotionEvent motionEvent) {
        j();
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: F */
    public RefreshRecyclerView al() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public int b() {
        return R.layout.pdd_res_0x7f0c0647;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }
}
