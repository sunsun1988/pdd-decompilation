package com.xunmeng.pinduoduo.social.topic.dialog;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.arch.lifecycle.Observer;
import android.os.Bundle;
import android.support.design.widget.BottomSheetBehavior;
import android.support.design.widget.CoordinatorLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.ManualPV;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.MomentWithNewComment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.view.TopicQuicklyCommentView;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.social.topic.viewmodel.TopicCommentViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
@ManualPV
/* loaded from: classes6.dex */
public class TopicCommentDetailBottomSheetFragment extends BaseTopicCommentFragment<com.xunmeng.pinduoduo.social.topic.a.m, com.xunmeng.pinduoduo.social.topic.base.j, TopicCommentViewModel> implements View.OnClickListener, BaseLoadingListAdapter.OnLoadMoreListener, com.xunmeng.pinduoduo.social.topic.service.l, com.xunmeng.pinduoduo.social.topic.service.n {
    private static final int ae = com.xunmeng.pinduoduo.aop_defensor.l.i("TopicCommentDetailBottomSheetDialog");
    private int aA;
    private TopicMoment af;
    private TextView ag;
    private RelativeLayout ah;
    private boolean ai;
    private String aj;
    private String ak;
    private ErrorStateView al;
    private com.xunmeng.pinduoduo.social.topic.e.a am;
    private LoadingViewHolder an;
    private ProductListView ao;
    private com.xunmeng.pinduoduo.social.topic.a.m ap;
    private ImpressionTracker aq;
    private ViewStub ar;
    private View as;
    private FrameLayout at;
    private View au;
    private String av = null;
    private String aw = null;
    private float ax = 0.0f;
    private boolean ay;
    private boolean az;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(Boolean bool) {
        aE(false);
    }

    private void aC() {
        com.xunmeng.pinduoduo.social.topic.e.a aVar = new com.xunmeng.pinduoduo.social.topic.e.a();
        this.am = aVar;
        aVar.b = this;
        this.an = new LoadingViewHolder();
    }

    private void aE(boolean z) {
        TextView textView = this.ag;
        if (textView == null) {
            return;
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_social_topic_all_comment_empty));
            return;
        }
        CommentInfo commentInfo = (CommentInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.af).h(g.f22579a).j(null);
        if (commentInfo != null && commentInfo.getCommentCount() > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, ImString.getString(R.string.app_social_topic_all_comment, com.xunmeng.pinduoduo.social.topic.b.e.v(commentInfo)));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ag, ImString.getString((int) R.string.app_social_topic_all_comment_empty));
        }
    }

    private void aF(final CommentInfo commentInfo) {
        TopicMoment topicMoment;
        if (commentInfo != null && (topicMoment = this.af) != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(h.f22580a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(commentInfo) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.i
                private final CommentInfo b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((CommentInfo) obj).setLastCursor(this.b.getLastCursor());
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = commentInfo;
                }
            });
        }
    }

    private void aH() {
        if (this.ay) {
            return;
        }
        aI();
        this.ay = true;
    }

    private void aI() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView, 0);
        ArrayList arrayList = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        if (v() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            arrayList.add(ofFloat);
        }
        if (t() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(t(), "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            arrayList.add(ofFloat2);
        }
        if (!arrayList.isEmpty()) {
            animatorSet.playTogether(arrayList);
            animatorSet.addListener(N());
            animatorSet.start();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.l
    public void A(CommentInfo commentInfo, Comment comment, int i) {
        if (commentInfo != null && comment != null) {
            if (commentInfo.getCommentInfoList().isEmpty() && !TextUtils.isEmpty(commentInfo.getLastCursor())) {
                D(comment, i, comment.getLastCursor(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(k.f22581a).h(l.f22582a).j(null), this.aw);
                return;
            }
            com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
            if (mVar != null) {
                mVar.Q(comment, commentInfo);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.l
    public void B(String str, int i) {
        PLog.logI("TopicCommentDetailBottomSheetDialog", " load child failed , error message is " + str, "0");
        ToastUtil.showCustomToast(ImString.get(R.string.app_social_topic_network_error));
    }

    public void C(String str, boolean z, String str2) {
        boolean z2;
        com.xunmeng.pinduoduo.social.topic.e.a aVar = this.am;
        if (aVar != null && aVar.f22589a) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            return;
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            String str3 = StringUtil.get32UUID();
            if (z) {
                this.an.showLoading(this.ah);
                this.am.c(str3, str, true, str2, null, null);
                return;
            }
            this.am.c(str3, str, false, str2, null, null);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755z", "0");
    }

    public void D(Comment comment, int i, String str, String str2, String str3) {
        boolean z;
        com.xunmeng.pinduoduo.social.topic.e.a aVar = this.am;
        if (aVar != null && aVar.f22589a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        String str4 = StringUtil.get32UUID();
        com.xunmeng.pinduoduo.social.topic.e.a aVar2 = this.am;
        if (aVar2 != null) {
            aVar2.d(str4, str, comment, i, str2, str3);
        }
    }

    public void E() {
        ProductListView productListView = this.ao;
        if (productListView != null) {
            productListView.setVisibility(8);
        }
        FrameLayout frameLayout = this.at;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.au;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        if (this.as == null) {
            this.as = this.ar.inflate();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.as, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) this.as.findViewById(R.id.pdd_res_0x7f091dd5), ImString.getString((int) R.string.app_social_topic_delete_notice_bg));
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.n
    public void F(Comment comment, int i, String str, String str2) {
        if (comment == null) {
            return;
        }
        D(comment, i, comment.getLastCursor(), str, this.aw);
    }

    public void H(Comment comment) {
        if (this.af != null && this.ap != null && comment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007567", "0", Integer.valueOf(comment.getCommentType()));
            Comment parentComment = comment.getParentComment();
            if (this.n != 0 && parentComment != null) {
                CommentReadyResource commentReadyResource = new CommentReadyResource();
                commentReadyResource.setTopicMoment(this.af).setPostComment(parentComment).setInitShowEmojiPanel(false).setShowMask(true).setRelayComment(comment).setScene(this.aA).setSource(10).setParentComment(parentComment).setCommentLevel(2);
                ((TopicCommentViewModel) this.n).O().postValue(commentReadyResource);
            }
        }
    }

    public void I(Pair<Integer, Integer> pair) {
        ProductListView productListView;
        if (pair.first == null) {
            return;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.first);
        if (b != 0) {
            if (b != 2) {
                if (b == 3 && (productListView = this.ao) != null) {
                    boolean z = !productListView.canScrollVertically(-1);
                    if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second) < 0 && !z) {
                        this.ao.smoothScrollBy(0, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second));
                    }
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TopicCommentDetailBottomSheetDialog#scroll_delay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.m

                        /* renamed from: a  reason: collision with root package name */
                        private final TopicCommentDetailBottomSheetFragment f22583a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f22583a.P();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22583a = this;
                        }
                    }, com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.topic_comment_scroll_interval", "300"), 300L));
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
            if (mVar != null) {
                mVar.z = false;
                this.ap.notifyDataSetChanged();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.social.topic.a.m mVar2 = this.ap;
        if (mVar2 != null) {
            mVar2.z = true;
            this.ap.notifyDataSetChanged();
        }
        ProductListView productListView2 = this.ao;
        if (productListView2 != null) {
            productListView2.smoothScrollBy(0, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second), new DecelerateInterpolator());
        }
    }

    public void J(Comment comment, TopicMoment topicMoment) {
        if (comment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000756b", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000756c\u0005\u0007%s", "0", Integer.valueOf(comment.getCommentLevel()));
        try {
            ProductListView productListView = this.ao;
            if (productListView != null) {
                productListView.setVisibility(0);
            }
            com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
            if (mVar != null) {
                mVar.S(comment, topicMoment);
            }
        } catch (Exception e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000756d\u0005\u0007%s", "0", Integer.valueOf(comment.getCommentLevel()));
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment
    /* renamed from: K */
    public com.xunmeng.pinduoduo.social.topic.a.m e() {
        com.xunmeng.pinduoduo.social.topic.a.m mVar = new com.xunmeng.pinduoduo.social.topic.a.m(getContext());
        this.ap = mVar;
        mVar.setOnLoadMoreListener(this);
        this.ap.setHasMorePage(true);
        this.ap.N = this;
        this.ap.setPreLoading(true);
        this.ap.setPreLoadingOffset(10);
        return this.ap;
    }

    protected final void M() {
        if (this.az) {
            L();
            return;
        }
        this.az = true;
        if (v() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(220L);
            ofFloat.start();
        }
        if (u() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u(), "translationY", 0.0f, ScreenUtil.getDisplayHeight());
            ofFloat2.setDuration(220L);
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.topic.dialog.TopicCommentDetailBottomSheetFragment.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TopicCommentDetailBottomSheetFragment.this.L();
                }
            });
            ofFloat2.start();
            return;
        }
        L();
    }

    protected Animator.AnimatorListener N() {
        return new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.topic.dialog.TopicCommentDetailBottomSheetFragment.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TopicCommentDetailBottomSheetFragment.this.af != null && TopicCommentDetailBottomSheetFragment.this.ap != null) {
                    TopicCommentDetailBottomSheetFragment.this.ap.A(TopicCommentDetailBottomSheetFragment.this.af, TopicCommentDetailBottomSheetFragment.this.aj, TopicCommentDetailBottomSheetFragment.this.ai);
                    CommentInfo commentInfo = TopicCommentDetailBottomSheetFragment.this.af.getCommentInfo();
                    if (commentInfo.getCommentInfoList().isEmpty()) {
                        TopicCommentDetailBottomSheetFragment topicCommentDetailBottomSheetFragment = TopicCommentDetailBottomSheetFragment.this;
                        topicCommentDetailBottomSheetFragment.C(topicCommentDetailBottomSheetFragment.av, true, TopicCommentDetailBottomSheetFragment.this.aw);
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentInfoList()) < 20) {
                        TopicCommentDetailBottomSheetFragment topicCommentDetailBottomSheetFragment2 = TopicCommentDetailBottomSheetFragment.this;
                        topicCommentDetailBottomSheetFragment2.C(topicCommentDetailBottomSheetFragment2.av, false, TopicCommentDetailBottomSheetFragment.this.aw);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(View view) {
        CommentReadyResource commentReadyResource = new CommentReadyResource();
        commentReadyResource.setInitShowEmojiPanel(false).setShowMask(true).setScene(this.aA).setSource(10).setTopicMoment(this.af).setCommentLevel(1);
        if (this.n != 0) {
            ((TopicCommentViewModel) this.n).O().postValue(commentReadyResource);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P() {
        com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
        if (mVar != null) {
            mVar.z = false;
            this.ap.F();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(int i, ErrorStateView errorStateView) {
        ErrorState errorState;
        this.al.setVisibility(0);
        ErrorStateView errorStateView2 = this.al;
        if (i == 0) {
            errorState = ErrorState.NETWORK_OFF;
        } else {
            errorState = ErrorState.FAILED;
        }
        errorStateView2.updateState(errorState);
        this.al.setOnRetryListener(new OnRetryListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.e

            /* renamed from: a  reason: collision with root package name */
            private final TopicCommentDetailBottomSheetFragment f22577a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
            public void onRetry() {
                this.f22577a.S();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22577a = this;
            }
        });
        this.al.setNetworkOffInfoIconOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.f

            /* renamed from: a  reason: collision with root package name */
            private final TopicCommentDetailBottomSheetFragment f22578a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22578a.R(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22578a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(View view) {
        Router.build("error_info").go(getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S() {
        if (this.am != null) {
            String str = StringUtil.get32UUID();
            TopicMoment topicMoment = this.af;
            if (topicMoment != null && !TextUtils.isEmpty(topicMoment.getPostSn())) {
                this.am.c(str, null, true, this.af.getPostSn(), this.aj, this.ak);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(Pair pair) {
        if (pair != null) {
            I(pair);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment
    protected void f(MomentWithNewComment momentWithNewComment) {
        ErrorStateView errorStateView = this.al;
        if (errorStateView != null) {
            errorStateView.setVisibility(8);
        }
        TopicMoment topicMoment = momentWithNewComment.getTopicMoment();
        if (topicMoment != null && !TextUtils.isEmpty(this.aw) && TextUtils.equals(this.aw, topicMoment.getPostSn())) {
            J(momentWithNewComment.getNewComment(), topicMoment);
        }
        aE(false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        ImpressionTracker impressionTracker = this.aq;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        boolean z;
        ProductListView productListView = this.ao;
        if (productListView != null) {
            productListView.stopScroll();
        }
        com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
        if (mVar != null && mVar.getHasMorePage()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return;
        }
        C(this.av, false, this.aw);
    }

    protected View t() {
        return this.rootView.findViewById(R.id.pdd_res_0x7f0906ae);
    }

    protected View u() {
        return this.rootView.findViewById(R.id.pdd_res_0x7f0906ae);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.l
    public void x(CommentInfo commentInfo, boolean z, Pair<List<Comment>, Comment> pair) {
        this.an.hideLoading();
        if (commentInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007551", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007552\u0005\u0007%s", "0", Thread.currentThread().getName());
        ErrorStateView errorStateView = this.al;
        if (errorStateView != null) {
            errorStateView.setVisibility(8);
        }
        y(commentInfo, z, pair);
    }

    public void y(CommentInfo commentInfo, boolean z, Pair<List<Comment>, Comment> pair) {
        ProductListView productListView = this.ao;
        if (productListView != null) {
            productListView.setVisibility(0);
        }
        this.av = commentInfo.getLastCursor();
        com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
        if (mVar != null) {
            mVar.stopLoadingMore(true);
            this.ap.setHasMorePage(true ^ TextUtils.isEmpty(this.av));
        }
        List<Comment> commentInfoList = commentInfo.getCommentInfoList();
        PLog.logI("TopicCommentDetailBottomSheetDialog", " load parent success , parent last cursor is " + this.av + " , comment size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfoList), "0");
        if (commentInfo.getCommentInfoList().isEmpty() && !TextUtils.isEmpty(commentInfo.getLastCursor())) {
            C(this.av, false, this.aw);
            return;
        }
        com.xunmeng.pinduoduo.social.topic.a.m mVar2 = this.ap;
        if (mVar2 != null) {
            mVar2.P(commentInfo, (List) pair.first);
        }
        aF(commentInfo);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.l
    public void z(boolean z, String str, final int i) {
        com.xunmeng.pinduoduo.social.topic.a.m mVar;
        if (z) {
            this.an.hideLoading();
        } else {
            com.xunmeng.pinduoduo.social.topic.a.m mVar2 = this.ap;
            if (mVar2 != null) {
                mVar2.stopLoadingMore(false);
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755v", "0");
        if (i == 52001) {
            aE(true);
            E();
        } else if (z && (mVar = this.ap) != null && mVar.G()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.al).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, i) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.j
                private final TopicCommentDetailBottomSheetFragment b;
                private final int c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.Q(this.c, (ErrorStateView) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = i;
                }
            });
            ProductListView productListView = this.ao;
            if (productListView != null) {
                productListView.setVisibility(8);
            }
        } else {
            ToastUtil.showCustomToast(ImString.get(R.string.app_social_topic_network_error));
        }
    }

    private void aB(o oVar) {
        getPageContext().putAll(oVar.e());
    }

    private void aD(BaseTopicViewModel<?> baseTopicViewModel, CommentReadyResource commentReadyResource) {
        if (commentReadyResource.isKeyboardPop() && baseTopicViewModel != null) {
            baseTopicViewModel.O().postValue(commentReadyResource);
        }
        com.xunmeng.pinduoduo.social.common.l.b a2 = com.xunmeng.pinduoduo.social.common.l.b.a();
        int i = ae;
        a2.d("topic_update_comment_count_title", i, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.a

            /* renamed from: a  reason: collision with root package name */
            private final TopicCommentDetailBottomSheetFragment f22574a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f22574a.V((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22574a = this;
            }
        });
        com.xunmeng.pinduoduo.social.common.l.b.a().d("topic_comment_scroll_by_location", i, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.b

            /* renamed from: a  reason: collision with root package name */
            private final TopicCommentDetailBottomSheetFragment f22575a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f22575a.U((Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22575a = this;
            }
        });
        aC();
    }

    private void aG(TopicMoment topicMoment) {
        CommentInfo commentInfo = (CommentInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(n.f22584a).j(null);
        if (commentInfo != null) {
            this.aw = topicMoment.getPostSn();
            String lastCursor = commentInfo.getLastCursor();
            this.av = lastCursor;
            com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
            if (mVar != null) {
                mVar.setHasMorePage(!TextUtils.isEmpty(lastCursor));
            }
            ProductListView productListView = this.ao;
            if (productListView != null) {
                productListView.setVisibility(0);
            }
            PLog.logI("TopicCommentDetailBottomSheetDialog", "show dialog and first to load comment , last cursor is " + this.av + " and post sn is " + this.aw + " and comment list is " + com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentInfoList()), "0");
        }
    }

    public final void L() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(d.b);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment
    protected void d(View view) {
        this.ah = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0906ae);
        this.au = view.findViewById(R.id.pdd_res_0x7f091e1e);
        this.al = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        this.at = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a2);
        TopicQuicklyCommentView topicQuicklyCommentView = (TopicQuicklyCommentView) view.findViewById(R.id.pdd_res_0x7f091e0c);
        ProductListView productListView = (ProductListView) view.findViewById(R.id.pdd_res_0x7f091453);
        this.ao = productListView;
        productListView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.ao.setAdapter(this.ap);
        this.ao.setItemAnimator(null);
        ProductListView productListView2 = this.ao;
        com.xunmeng.pinduoduo.social.topic.a.m mVar = this.ap;
        this.aq = new ImpressionTracker(new RecyclerViewTrackableManager(productListView2, mVar, mVar));
        ViewGroup.LayoutParams layoutParams = this.ah.getLayoutParams();
        layoutParams.height = w();
        this.ah.setLayoutParams(layoutParams);
        BottomSheetBehavior P = BottomSheetBehavior.P(this.ah);
        P.x(w());
        P.z(true);
        P.I(3);
        P.H(new BottomSheetBehavior.a() { // from class: com.xunmeng.pinduoduo.social.topic.dialog.TopicCommentDetailBottomSheetFragment.1
            @Override // android.support.design.widget.BottomSheetBehavior.a
            public void a(View view2, int i) {
                if (i == 5) {
                    TopicCommentDetailBottomSheetFragment.this.M();
                } else if (i == 2 && TopicCommentDetailBottomSheetFragment.this.ax <= -0.1d) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000754R\u0005\u0007%s", "0", Float.valueOf(TopicCommentDetailBottomSheetFragment.this.ax));
                    TopicCommentDetailBottomSheetFragment.this.M();
                }
            }

            @Override // android.support.design.widget.BottomSheetBehavior.a
            public void b(View view2, float f) {
                try {
                    TopicCommentDetailBottomSheetFragment.this.ax = f;
                    if (f <= -0.9f) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007555\u0005\u0007%s", "0", Float.valueOf(f));
                        TopicCommentDetailBottomSheetFragment.this.M();
                    }
                } catch (Exception e) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u0007556", "0");
                    ThrowableExtension.printStackTrace(e);
                }
            }
        });
        this.ar = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e79);
        this.ag = (TextView) view.findViewById(R.id.pdd_res_0x7f091bed);
        aE(false);
        ((FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917c1)).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.dialog.c

            /* renamed from: a  reason: collision with root package name */
            private final TopicCommentDetailBottomSheetFragment f22576a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22576a.O(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22576a = this;
            }
        });
        this.ah.setOnClickListener(this);
        ((CoordinatorLayout) view.findViewById(R.id.pdd_res_0x7f0906ba)).setOnClickListener(this);
        ((FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090bfc)).setOnClickListener(this);
        aG(this.af);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000756G\u0005\u0007%s\u0005\u0007%s", "0", this.af, this.n);
        TopicQuicklyCommentView.a p = new TopicQuicklyCommentView.a().m(R.color.pdd_res_0x7f060232).l(R.color.pdd_res_0x7f060207).q(4).p(false);
        topicQuicklyCommentView.setViewModel(this.n);
        topicQuicklyCommentView.C(this.af, p, this.aA);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090bfc) {
            M();
        } else if (id != R.id.pdd_res_0x7f0906ae && id == R.id.pdd_res_0x7f0906ba) {
            M();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment, com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment, com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754U", "0");
        com.xunmeng.pinduoduo.social.topic.e.a aVar = this.am;
        if (aVar != null) {
            aVar.e();
        }
        com.xunmeng.pinduoduo.social.common.l.b a2 = com.xunmeng.pinduoduo.social.common.l.b.a();
        int i = ae;
        a2.e("topic_update_comment_count_title", i);
        com.xunmeng.pinduoduo.social.common.l.b.a().e("topic_comment_scroll_by_location", i);
        com.xunmeng.pinduoduo.social.topic.d.d.b().e();
        ImpressionTracker impressionTracker = this.aq;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        aH();
        if (this.af != null) {
            al.a(getContext(), this.af).pageElSn(6565191).impr().track();
        }
    }

    public void s() {
        o oVar = com.xunmeng.pinduoduo.social.topic.d.d.b().f22566a;
        if (oVar != null) {
            CommentReadyResource commentReadyResource = oVar.f22585a;
            this.af = commentReadyResource.getTopicMoment();
            this.aj = oVar.b;
            this.ak = oVar.c;
            this.ai = oVar.d;
            this.aA = commentReadyResource.getScene();
            aD(this.n, commentReadyResource);
            aB(oVar);
        }
    }

    protected int w() {
        int screenHeight = (int) ScreenUtil.getScreenHeight();
        return screenHeight - (screenHeight / 5);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.n
    public void G(Comment comment) {
        H(comment);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseTopicCommentFragment
    protected int c() {
        return R.layout.pdd_res_0x7f0c05a2;
    }

    protected View v() {
        return this.rootView;
    }
}
