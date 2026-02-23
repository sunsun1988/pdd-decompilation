package com.xunmeng.pinduoduo.timeline.moment_list.base;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.ak;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.b.bo;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.moment_list.dummy.DummyMomentsPresenter;
import com.xunmeng.pinduoduo.timeline.moment_list.dummy.DummyMomentsService;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseMomentListChildFragment extends BaseSocialFragment<DummyMomentsService, Object, DummyMomentsPresenter, com.xunmeng.pinduoduo.timeline.c.j> implements View.OnClickListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, j {
    public static com.android.efix.a w;
    protected JSONObject A;
    protected int C;
    protected f D = f.c(this, null);
    private Boolean Z;
    protected ProductListView x;
    protected ImpressionTracker y;

    private void aa() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16641).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075gM", "0");
        showLoading(com.pushsdk.a.d, new String[0]);
        this.D.i(false);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: E */
    public DummyMomentsPresenter an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16640);
        if (c.f1422a) {
            return (DummyMomentsPresenter) c.b;
        }
        return new DummyMomentsPresenter();
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment
    public void H_() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16639).f1422a) {
            return;
        }
        super.H_();
        this.D = f.c(this, this.A);
    }

    public abstract com.xunmeng.pinduoduo.timeline.c.j J();

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16642).f1422a) {
            return;
        }
        this.D.g();
    }

    public void L(final List<Moment> list, final boolean z, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, w, false, 16650).f1422a || !i()) {
            return;
        }
        dismissErrorStateView();
        hideLoading();
        PLog.logI("Timeline.MomentStarFriendChildFragment", " data list size: " + l.u(list) + " hasMore: " + z, "0");
        if (this.cG != 0) {
            this.cG.setHasMorePage(z);
            if (F() != null) {
                if (this.C == 9) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(F()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list, z2, z) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.base.d
                        private final List b;
                        private final boolean c;
                        private final boolean d;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((com.xunmeng.pinduoduo.timeline.moment_list.a.a) obj).f(this.b, this.c, this.d);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = list;
                            this.c = z2;
                            this.d = z;
                        }
                    });
                } else {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(F()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list, z2) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.base.e
                        private final List b;
                        private final boolean c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((com.xunmeng.pinduoduo.timeline.moment_list.a.a) obj).d(this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = list;
                            this.c = z2;
                        }
                    });
                }
            }
            this.cG.stopLoadingMore(true);
        }
        this.x.stopRefresh();
        if (z2 && z && list.isEmpty()) {
            onLoadMore();
        }
    }

    public void O(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 16651).f1422a || !i()) {
            return;
        }
        hideLoading();
        if (this.cG != 0) {
            this.cG.stopLoadingMore(false);
            this.x.stopRefresh();
            if (F() != null && F().b()) {
                bo.b();
            } else {
                showErrorStateView(i);
            }
        }
    }

    public String V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16654);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.D.k();
    }

    public boolean W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16656);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.Z == null) {
            this.Z = Boolean.valueOf(ap.aD());
        }
        return this.C == 9 && p.g(this.Z);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16653);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.D.j();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, w, false, 16643).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            ImpressionTracker impressionTracker = this.y;
            if (impressionTracker != null) {
                impressionTracker.startTracking();
                return;
            }
            return;
        }
        ImpressionTracker impressionTracker2 = this.y;
        if (impressionTracker2 != null) {
            impressionTracker2.stopTracking();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        if (com.android.efix.d.c(new Object[]{bundle}, this, w, false, 16637).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                this.A = jSONObject;
                this.C = jSONObject.optInt("page_controller_tag");
            } catch (Exception e) {
                PLog.e("Timeline.MomentStarFriendChildFragment", "onCreate", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.BaseTimelineFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16646).f1422a) {
            return;
        }
        super.onDestroy();
        aw.y((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(F()).h(c.f23719a).j(new ArrayList(0)));
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16644).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hb", "0");
        this.D.i(true);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 16659).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16645).f1422a) {
            return;
        }
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            if (this.cG != 0) {
                ak.a(getContext(), (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(F()).h(b.f23718a).j(new ArrayList(0)));
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075hc", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefresh() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16649).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hM", "0");
        this.D.i(false);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16648).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ho", "0");
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, w, false, 16636).f1422a) {
            return;
        }
        super.onReceive(message0);
        if (TextUtils.equals(message0.name, BotMessageConstants.MOMENTS_DELETE_INTERACTION)) {
            this.D.e(message0.payload);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (!com.android.efix.d.c(new Object[0], this, w, false, 16647).f1422a && i()) {
            aa();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, w, false, 16638).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        aa();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        if (com.android.efix.d.c(new Object[0], this, w, false, 16660).f1422a) {
            return;
        }
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment, com.xunmeng.pinduoduo.social.common.g.d
    public int t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, w, false, 16655);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.D.d();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, w, false, 16657).f1422a) {
            return;
        }
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    public com.xunmeng.pinduoduo.timeline.moment_list.a.a F() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    /* renamed from: P */
    public ProductListView al() {
        return this.x;
    }

    public int Q() {
        return this.C;
    }

    public f U() {
        return this.D;
    }

    @Override // com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment
    public com.xunmeng.pinduoduo.timeline.c.j am() {
        return null;
    }
}
