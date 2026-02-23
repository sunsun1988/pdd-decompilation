package com.xunmeng.pinduoduo.social.topic.component.element;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView$OnRefreshListener$$CC;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;
import com.xunmeng.pinduoduo.social.common.view.ScrollLinearLayoutManager;
import com.xunmeng.pinduoduo.social.common.vo.Status;
import com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment;
import com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.MomentWithNewComment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.guidance.tipmanager.TopicLikeTipManager;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialKeyboardWindowService;
import com.xunmeng.pinduoduo.timeline.guidance.base.AbstractTipManager;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.ci;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicMomentListComponent extends AbsTopicUiComponent implements BaseLoadingListAdapter.OnBindListener, BaseLoadingListAdapter.OnLoadMoreListener, ProductListView.OnRefreshListener, MessageReceiver {
    protected com.xunmeng.pinduoduo.social.topic.a.h adapter;
    private FrameLayout frameLayoutEmpty;
    private boolean hasAddEmptyComponent;
    private ImpressionTracker impressionTracker;
    public boolean lastScrollState;
    protected Runnable mRunnable;
    protected RefreshRecyclerView recyclerView;
    protected boolean refresh;
    private FrameLayout tipContainer;
    protected BaseTopicFragment<?, ?> topicFragment;
    private com.xunmeng.pinduoduo.social.topic.component.c.a topicPageInfo;
    protected BaseTopicViewModel<?> viewModel;
    private final ISocialKeyboardWindowService windowService = (ISocialKeyboardWindowService) Router.build("app_route_social_keyboard_service").getGlobalService(ISocialKeyboardWindowService.class);
    public final ch workDaoDelegate = ci.d();
    public final com.xunmeng.pinduoduo.social.topic.service.k onCommentStateChangedListener = new AnonymousClass1();
    public final com.xunmeng.pinduoduo.social.common.comment.v<com.xunmeng.pinduoduo.social.common.comment.ab> commentSendListener = new com.xunmeng.pinduoduo.social.common.comment.v<com.xunmeng.pinduoduo.social.common.comment.ab>() { // from class: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent.2
        @Override // com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: e */
        public void a(com.xunmeng.pinduoduo.social.common.comment.ab abVar) {
            TopicMoment topicMoment = abVar.v;
            Comment comment = abVar.f;
            if (topicMoment != null && comment != null) {
                TopicMomentListComponent.this.putNewMomentWithNewComment(new MomentWithNewComment(topicMoment, comment));
                com.xunmeng.pinduoduo.social.topic.b.e.j(comment, topicMoment.getPostSn(), topicMoment.getTopicId(), "moments_add");
            }
        }

        @Override // com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: f */
        public void b(com.xunmeng.pinduoduo.social.common.comment.ab abVar) {
            if (TopicMomentListComponent.this.topicFragment != null) {
                com.xunmeng.pinduoduo.social.topic.service.e.c(abVar, TopicMomentListComponent.this.topicFragment.getActivity(), abVar.w(), abVar.h, "TopicMomentListComponent");
                com.xunmeng.pinduoduo.social.topic.service.e.f(abVar, TopicMomentListComponent.this.topicFragment.getActivity(), abVar.y(), abVar.h, "TopicMomentListComponent");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754E", "0");
        }

        @Override // com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: g */
        public void c(com.xunmeng.pinduoduo.social.common.comment.ab abVar, HttpError httpError) {
            if (com.xunmeng.pinduoduo.social.common.h.d.c(abVar)) {
                com.xunmeng.pinduoduo.social.common.comment.x.g(abVar);
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.social.topic.service.k {
        @Override // com.xunmeng.pinduoduo.social.topic.service.k
        public void b(TopicMoment topicMoment, Comment comment, Comment comment2, int i, Comment comment3, String str, String str2, List<ConversationInfo> list) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754F\u0005\u0007%s\u0005\u0007%s", "0", topicMoment, str);
            Comment t = com.xunmeng.pinduoduo.social.topic.b.e.t(topicMoment, comment, comment2, i, comment3, str, str2, list);
            TopicMomentListComponent.this.putNewMomentWithNewComment(new MomentWithNewComment(topicMoment, t));
            com.xunmeng.pinduoduo.social.topic.b.e.j(t, topicMoment.getPostSn(), topicMoment.getTopicId(), "moments_add");
        }

        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.social.topic.service.k
        public void c(TopicMoment topicMoment, String str, String str2, String str3) {
            if (TopicMomentListComponent.this.isActive() && !TextUtils.isEmpty(str3)) {
                TopicMomentListComponent.this.workDaoDelegate.a(str3);
            }
        }

        @Override // com.xunmeng.pinduoduo.social.topic.service.k
        public void d(String str) {
            TopicMomentListComponent.this.workDaoDelegate.c(str, new ch.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.aq
                private final TopicMomentListComponent.AnonymousClass1 b;

                @Override // com.xunmeng.pinduoduo.timeline.service.ch.a
                public void a(Object obj) {
                    this.b.e((WorkSpec) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(WorkSpec workSpec) {
            if (TopicMomentListComponent.this.isActive()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000754M\u0005\u0007%s", "0", workSpec);
                if (com.xunmeng.pinduoduo.social.common.h.d.a(workSpec)) {
                    Message0 message0 = new Message0("moments_msg_work_spec_add");
                    message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, workSpec);
                    MessageCenter.getInstance().send(message0);
                    return;
                }
                com.xunmeng.pinduoduo.social.common.h.d.b(workSpec);
            }
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent$5  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass5 implements com.xunmeng.pinduoduo.timeline.extension.interfaces.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CommentReadyResource f22483a;
        final /* synthetic */ FragmentActivity b;

        AnonymousClass5(CommentReadyResource commentReadyResource, FragmentActivity fragmentActivity) {
            this.f22483a = commentReadyResource;
            this.b = fragmentActivity;
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.b
        public void d(JSONObject jSONObject) {
            if (TopicMomentListComponent.this.isActive()) {
                com.xunmeng.pinduoduo.social.common.l.b.a().b("topic_comment_scroll_by_location", new Pair(2, -1));
                if (com.xunmeng.pinduoduo.social.common.util.ci.ae()) {
                    com.xunmeng.pinduoduo.social.topic.b.e.s(jSONObject, this.f22483a, this.b, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(TopicMomentListComponent.this.topicFragment).h(at.f22499a).h(au.f22500a).j(com.pushsdk.a.d), false, true, TopicMomentListComponent.this.commentSendListener);
                } else {
                    com.xunmeng.pinduoduo.social.topic.b.e.r(jSONObject, this.f22483a, this.b, TopicMomentListComponent.this.onCommentStateChangedListener);
                }
                com.xunmeng.pinduoduo.social.topic.b.al.a(TopicMomentListComponent.this.mContext, this.f22483a.getTopicMoment()).pageElSn(6565156).click().track();
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.b
        public void e(JSONObject jSONObject) {
            if (!this.f22483a.isSend() && Math.abs(this.f22483a.getCurrentY()) > 0) {
                com.xunmeng.pinduoduo.social.common.l.b.a().b("topic_comment_scroll_by_location", new Pair(3, Integer.valueOf(-this.f22483a.getCurrentY())));
            }
            String optString = jSONObject.optString("draft");
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f22483a.getTopicMoment()).h(av.f22501a).j(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.social.topic.d.l.b().c(str, optString);
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.b
        public void f(int i) {
            int i2;
            int lastLocationY = this.f22483a.getLastLocationY();
            if (this.f22483a.isRelayComment()) {
                if (this.f22483a.getRelayComment() != null) {
                    i2 = this.f22483a.getRelayComment().getCurrentY();
                } else if (this.f22483a.getPostComment() != null) {
                    i2 = this.f22483a.getPostComment().getCurrentY();
                } else {
                    i2 = 0;
                }
                int i3 = i2 - i;
                if (lastLocationY > 0) {
                    com.xunmeng.pinduoduo.social.common.l.b.a().b("topic_comment_scroll_by_location", new Pair(1, Integer.valueOf(lastLocationY - i)));
                } else {
                    this.f22483a.setCurrentY(i3);
                    com.xunmeng.pinduoduo.social.common.l.b.a().b("topic_comment_scroll_by_location", new Pair(0, Integer.valueOf(i3)));
                }
            } else {
                RecyclerView recyclerView = TopicMomentListComponent.this.getRecyclerView();
                com.xunmeng.pinduoduo.social.topic.interfaces.a locationFetchListener = this.f22483a.getLocationFetchListener();
                if (recyclerView != null && locationFetchListener != null) {
                    int b = locationFetchListener.b() - i;
                    if (lastLocationY > 0) {
                        recyclerView.scrollBy(0, b);
                    } else {
                        recyclerView.smoothScrollBy(0, b, new DecelerateInterpolator());
                    }
                }
            }
            this.f22483a.setLastLocationY(i);
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.b
        public void g(String str) {
        }
    }

    public void onPullRefresh() {
        this.refresh = true;
        toRefresh();
    }

    private List<String> getMessageEvent() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(BotMessageConstants.LOGIN_USER_INFO);
        arrayList.add("PDD_topic_delete_post");
        arrayList.add("MOMENTS_MESSAGE_TAB_PRAISE");
        arrayList.add("TIMELINE_DELETE_EVALUATE_NOTIFY_TO_TOPIC");
        arrayList.add("MOMENTS_MESSAGE_TAB_SYNC_COMMENT");
        arrayList.add("PDD_MOMENT_MY_INFO_CHANGE");
        arrayList.add("im_update_user_remark_name");
        List<String> appendMessageEvent = appendMessageEvent();
        if (appendMessageEvent != null && !appendMessageEvent.isEmpty()) {
            arrayList.addAll(appendMessageEvent);
        }
        return arrayList;
    }

    private void subscribePostCommentToModel(final FragmentActivity fragmentActivity) {
        BaseTopicViewModel<?> baseTopicViewModel = this.viewModel;
        if (baseTopicViewModel != null && this.topicFragment != null) {
            baseTopicViewModel.O().observe(this.topicFragment, new Observer(this, fragmentActivity) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.ap

                /* renamed from: a  reason: collision with root package name */
                private final TopicMomentListComponent f22496a;
                private final FragmentActivity b;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f22496a.lambda$subscribePostCommentToModel$7$TopicMomentListComponent(this.b, (CommentReadyResource) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22496a = this;
                    this.b = fragmentActivity;
                }
            });
        }
    }

    private void subscribeQuicklyComment(final FragmentActivity fragmentActivity) {
        BaseTopicViewModel<?> baseTopicViewModel = this.viewModel;
        if (baseTopicViewModel != null && this.topicFragment != null) {
            baseTopicViewModel.P().observe(this.topicFragment, new Observer(this, fragmentActivity) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.t

                /* renamed from: a  reason: collision with root package name */
                private final TopicMomentListComponent f22531a;
                private final FragmentActivity b;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f22531a.lambda$subscribeQuicklyComment$8$TopicMomentListComponent(this.b, (com.xunmeng.pinduoduo.social.topic.entity.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22531a = this;
                    this.b = fragmentActivity;
                }
            });
        }
    }

    private void toTrackerMoment(boolean z) {
        ImpressionTracker impressionTracker = this.impressionTracker;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
        }
    }

    protected com.xunmeng.pinduoduo.social.topic.a.h createAdapter() {
        return new com.xunmeng.pinduoduo.social.topic.a.h(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void dismissErrorStateView() {
        BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
        if (baseTopicFragment != null) {
            baseTopicFragment.dismissErrorStateView();
        }
    }

    public void handleAddFriend(String str, int i) {
        if (this.adapter != null && isActive() && !TextUtils.isEmpty(str)) {
            this.adapter.p(str, i);
        }
    }

    public void handleNeedLoadMore() {
        BaseTopicViewModel<?> baseTopicViewModel;
        com.xunmeng.pinduoduo.social.topic.a.h hVar = this.adapter;
        if (hVar != null && com.xunmeng.pinduoduo.aop_defensor.l.u(hVar.m()) == 1 && this.adapter.getHasMorePage() && (baseTopicViewModel = this.viewModel) != null) {
            baseTopicViewModel.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(Event event) {
        if (TextUtils.equals(event.name, "component_event_from_message_center")) {
            Message0 message0 = (Message0) Event.getObject(event, Message0.class);
            if (message0 != null) {
                handleMessage(message0);
                return true;
            }
            return true;
        }
        return false;
    }

    protected void hideKeyboardDialog() {
        BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
        if (baseTopicFragment != null && !com.xunmeng.pinduoduo.util.a.d(baseTopicFragment.getActivity())) {
            this.windowService.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$observerPageVisibleChange$4$TopicMomentListComponent(Boolean bool) {
        if (bool != null) {
            onPageVisibleChange(com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$observerPageVisibleChange$5$TopicMomentListComponent(FragmentActivity fragmentActivity, MutableLiveData mutableLiveData) {
        mutableLiveData.observe(fragmentActivity, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.ag

            /* renamed from: a  reason: collision with root package name */
            private final TopicMomentListComponent f22490a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f22490a.lambda$observerPageVisibleChange$4$TopicMomentListComponent((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22490a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentActivityCreated$2$TopicMomentListComponent(com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        BaseTopicViewModel<?> baseTopicViewModel;
        if (bVar != null && this.adapter != null && (baseTopicViewModel = this.viewModel) != null) {
            baseTopicViewModel.g(bVar);
            if (bVar.f22251a == Status.LOADING) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755M", "0");
                return;
            }
            int v = this.viewModel.v(bVar);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755N\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(v), bVar.c);
            this.viewModel.G();
            this.adapter.c = true;
            TopicResponse topicResponse = (TopicResponse) bVar.c;
            dismissErrorStateView();
            if (v != 1) {
                if (v != 2) {
                    if (v != 3) {
                        if (v == 4) {
                            this.topicFragment.hideLoading();
                            this.adapter.stopLoadingMore(false);
                            return;
                        }
                        return;
                    }
                    this.topicFragment.hideLoading();
                    if (topicResponse != null) {
                        this.viewModel.Q(topicResponse.getCursor());
                        boolean z = !TextUtils.isEmpty(topicResponse.getCursor());
                        this.adapter.setHasMorePage(z);
                        if (topicResponse.getList().isEmpty()) {
                            if (z && this.viewModel.j() <= com.xunmeng.pinduoduo.social.topic.service.p.a().d()) {
                                this.viewModel.e();
                                return;
                            }
                            this.adapter.A(topicResponse.getList(), false);
                            this.adapter.stopLoadingMore(true);
                            if (this.adapter.m().isEmpty()) {
                                showTopicMomentEmptyView();
                                return;
                            }
                            return;
                        }
                        this.adapter.A(topicResponse.getList(), false);
                        this.adapter.stopLoadingMore(true);
                        return;
                    }
                    return;
                }
                RefreshRecyclerView refreshRecyclerView = this.recyclerView;
                if (refreshRecyclerView != null) {
                    refreshRecyclerView.stopRefresh();
                }
                this.topicFragment.hideLoading();
                if (this.refresh) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.topicFragment).h(ah.f22491a).f(ai.b);
                    return;
                } else {
                    handleDefaultLoadFailed(this.topicFragment);
                    return;
                }
            }
            this.topicFragment.hideLoading();
            initRefreshYellowTips(topicResponse);
            RefreshRecyclerView refreshRecyclerView2 = this.recyclerView;
            if (refreshRecyclerView2 != null) {
                refreshRecyclerView2.stopRefresh();
            }
            if (topicResponse == null) {
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755O", "0");
            updateResponseData(topicResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$subscribePostCommentToModel$7$TopicMomentListComponent(FragmentActivity fragmentActivity, CommentReadyResource commentReadyResource) {
        if (commentReadyResource != null) {
            this.windowService.show(fragmentActivity, com.xunmeng.pinduoduo.social.topic.b.e.q(commentReadyResource, ImString.get(R.string.app_social_topic_comment_default_hint)), new AnonymousClass5(commentReadyResource, fragmentActivity));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$subscribeQuicklyComment$8$TopicMomentListComponent(FragmentActivity fragmentActivity, com.xunmeng.pinduoduo.social.topic.entity.a aVar) {
        if (aVar != null && aVar.f22598a != null && !TextUtils.isEmpty(aVar.b)) {
            sendCommentQuickly((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.b).j(com.pushsdk.a.d), fragmentActivity, aVar.f22598a, aVar.c, aVar.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$subscribeUpdateCommentSnEvent$6$TopicMomentListComponent(FragmentActivity fragmentActivity, WorkSpec workSpec) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755L", "0");
        com.xunmeng.pinduoduo.social.topic.a.h hVar = this.adapter;
        if (hVar != null) {
            hVar.k(workSpec);
            if (workSpec != null) {
                com.xunmeng.pinduoduo.social.topic.service.e.b(workSpec, fragmentActivity, this.adapter.e(), "TopicMomentListComponent");
                com.xunmeng.pinduoduo.social.topic.service.e.e(workSpec, fragmentActivity, this.adapter.e(), "TopicMomentListComponent");
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754E", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void onLoadMore() {
        BaseTopicViewModel<?> baseTopicViewModel = this.viewModel;
        if (baseTopicViewModel != null) {
            baseTopicViewModel.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (com.xunmeng.pinduoduo.util.a.c(this.mContext) || TextUtils.isEmpty(message0.name)) {
            return;
        }
        handleMessage(message0);
    }

    public void putNewMomentWithNewComment(MomentWithNewComment momentWithNewComment) {
        com.xunmeng.pinduoduo.social.topic.a.h hVar = this.adapter;
        if (hVar != null) {
            hVar.u(momentWithNewComment.getTopicMoment());
        }
    }

    protected void registerGuideTips() {
        BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
        if (baseTopicFragment != null) {
            baseTopicFragment.p().start(this.topicFragment.getLifecycle(), this.recyclerView, this.tipContainer).addTipManager(new com.xunmeng.pinduoduo.timeline.guidance.base.r() { // from class: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent.3
                @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
                public AbstractTipManager<?> b() {
                    return new TopicLikeTipManager(new com.xunmeng.pinduoduo.social.topic.guidance.a.a());
                }

                @Override // com.xunmeng.pinduoduo.timeline.guidance.base.r
                public boolean c() {
                    return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) a.C0881a.a(TopicMomentListComponent.this.getProps().f22478a).g(ar.f22497a).g(as.f22498a).c(false));
                }
            }).end();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showErrorStateView() {
        BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
        if (baseTopicFragment != null) {
            baseTopicFragment.showErrorStateView(-1);
        }
    }

    protected void toRefresh() {
        BaseTopicViewModel<?> baseTopicViewModel = this.viewModel;
        if (baseTopicViewModel != null) {
            baseTopicViewModel.c();
        }
    }

    protected void updateResponseData(TopicResponse topicResponse) {
        BaseTopicViewModel<?> baseTopicViewModel = this.viewModel;
        if (baseTopicViewModel != null) {
            baseTopicViewModel.Q(topicResponse.getCursor());
        }
        boolean z = !TextUtils.isEmpty(topicResponse.getCursor());
        com.xunmeng.pinduoduo.social.topic.a.h hVar = this.adapter;
        if (hVar != null) {
            hVar.setHasMorePage(z);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754K\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(topicResponse.getList())), Boolean.valueOf(z));
        if (topicResponse.getList().isEmpty()) {
            if (z) {
                this.viewModel.e();
                return;
            } else if (!this.refresh) {
                showTopicMomentEmptyView();
                return;
            } else {
                return;
            }
        }
        RefreshRecyclerView refreshRecyclerView = this.recyclerView;
        if (refreshRecyclerView != null) {
            refreshRecyclerView.setVisibility(0);
        }
        FrameLayout frameLayout = this.frameLayoutEmpty;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        com.xunmeng.pinduoduo.social.topic.a.h hVar2 = this.adapter;
        if (hVar2 != null) {
            hVar2.A(topicResponse.getList(), true);
            notifyFetchDataSuccess(true);
        }
    }

    private void initView(View view) {
        this.recyclerView = (RefreshRecyclerView) view.findViewById(R.id.pdd_res_0x7f091233);
        ScrollLinearLayoutManager scrollLinearLayoutManager = new ScrollLinearLayoutManager(this.mContext);
        RefreshRecyclerView refreshRecyclerView = this.recyclerView;
        if (refreshRecyclerView != null) {
            refreshRecyclerView.setLayoutManager(scrollLinearLayoutManager);
            this.recyclerView.setOnRefreshListener(this);
            this.recyclerView.setLoadWhenScrollSlow(false);
            this.recyclerView.setPullRefreshEnabled(true);
            this.recyclerView.setItemAnimator(null);
            com.xunmeng.pinduoduo.social.topic.a.h hVar = getProps().c;
            this.adapter = hVar;
            if (hVar == null) {
                com.xunmeng.pinduoduo.social.topic.a.h createAdapter = createAdapter();
                this.adapter = createAdapter;
                createAdapter.G();
                PLog.logI(com.pushsdk.a.d, "\u0005\u000754G", "0");
            }
            BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
            if (baseTopicFragment != null) {
                baseTopicFragment.p().setAdapter(this.adapter);
            }
            this.adapter.z(this.viewModel);
            com.xunmeng.pinduoduo.social.topic.component.c.a aVar = this.topicPageInfo;
            if (aVar != null) {
                this.recyclerView.setPullRefreshEnabled(aVar.b);
            }
            this.recyclerView.setAdapter(this.adapter);
            this.tipContainer = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09077e);
            this.recyclerView.setTag(R.id.pdd_res_0x7f0902b9, getProps().h);
            this.adapter.setOnLoadMoreListener(this);
            this.adapter.setPreLoading(true);
            this.adapter.setPreLoadingOffset(com.xunmeng.pinduoduo.social.topic.service.p.a().c());
            this.adapter.setOnBindListener(this);
            RefreshRecyclerView refreshRecyclerView2 = this.recyclerView;
            com.xunmeng.pinduoduo.social.topic.a.h hVar2 = this.adapter;
            RecyclerViewTrackableManager recyclerViewTrackableManager = new RecyclerViewTrackableManager(refreshRecyclerView2, hVar2, hVar2);
            recyclerViewTrackableManager.setTrackEndEnabled(true);
            this.impressionTracker = new ImpressionTracker(recyclerViewTrackableManager);
            this.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent.4
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    super.onScrollStateChanged(recyclerView, i);
                    TopicMomentListComponent topicMomentListComponent = TopicMomentListComponent.this;
                    boolean z = true;
                    if (i != 1) {
                        z = false;
                    }
                    topicMomentListComponent.lastScrollState = z;
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    EventStat.Op op;
                    super.onScrolled(recyclerView, i, i2);
                    if (TopicMomentListComponent.this.lastScrollState) {
                        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(TopicMomentListComponent.this.mContext);
                        if (i2 < 0) {
                            op = EventStat.Op.DOWN_SLIDE;
                        } else {
                            op = EventStat.Op.UP_SLIDE;
                        }
                        with.op(op).track();
                        TopicMomentListComponent.this.lastScrollState = false;
                    }
                    TopicMomentListComponent.this.handleScrolled(recyclerView, i, i2);
                }
            });
            this.recyclerView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.r

                /* renamed from: a  reason: collision with root package name */
                private final TopicMomentListComponent f22529a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f22529a.lambda$initView$0$TopicMomentListComponent(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22529a = this;
                }
            });
        }
        this.frameLayoutEmpty = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906d0);
    }

    private void notifyFetchDataSuccess(boolean z) {
        dispatchSingleEvent(Event.obtain("component_event_page_fetch_data_success", Boolean.valueOf(z)));
    }

    private void observerPageVisibleChange(final FragmentActivity fragmentActivity) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(al.f22493a).h(am.f22494a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, fragmentActivity) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.an
            private final TopicMomentListComponent b;
            private final FragmentActivity c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$observerPageVisibleChange$5$TopicMomentListComponent(this.c, (MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = fragmentActivity;
            }
        });
    }

    private void registerFriendEvent(LifecycleOwner lifecycleOwner) {
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialOneForAllObserver() { // from class: com.xunmeng.pinduoduo.social.topic.component.element.TopicMomentListComponent.6
            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialOneForAllObserver
            public void onDataSetChanged(List<com.xunmeng.pinduoduo.social.common.event.b> list) {
                if (list != null && !list.isEmpty()) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        com.xunmeng.pinduoduo.social.common.event.b bVar = (com.xunmeng.pinduoduo.social.common.event.b) V.next();
                        String f = bVar.f();
                        int d = bVar.d();
                        if (d != 1) {
                            if (d != 2) {
                                if (d == 4) {
                                    TopicMomentListComponent.this.handleAddFriend(f, 3);
                                }
                            } else {
                                TopicMomentListComponent.this.handleAddFriend(f, 2);
                            }
                        } else {
                            TopicMomentListComponent.this.handleAddFriend(f, 1);
                        }
                    }
                }
            }
        });
    }

    private void registerMessage() {
        MessageCenter.getInstance().register(this, getMessageEvent());
    }

    private void sendCommentQuickly(String str, FragmentActivity fragmentActivity, TopicMoment topicMoment, int i, int i2) {
        if (isActive() && getActivity() != null) {
            if (com.xunmeng.pinduoduo.social.common.util.ci.ae()) {
                String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.topicFragment).h(u.f22532a).h(v.f22533a).j(com.pushsdk.a.d);
                com.xunmeng.pinduoduo.social.topic.b.e.p(str + str + str, topicMoment, fragmentActivity, str2, this.commentSendListener, i, i2);
            } else {
                com.xunmeng.pinduoduo.social.topic.b.e.o(str + str + str, topicMoment, fragmentActivity, this.onCommentStateChangedListener, i, i2);
            }
            com.xunmeng.pinduoduo.social.topic.b.al.a(this.mContext, topicMoment).pageElSn(6565155).click().track();
        }
    }

    private void subscribeAllLiveData() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(ad.f22488a).h(aj.f22492a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.ak
            private final TopicMomentListComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$subscribeAllLiveData$3$TopicMomentListComponent((FragmentActivity) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void subscribeUpdateCommentSnEvent(final FragmentActivity fragmentActivity) {
        com.xunmeng.pinduoduo.social.common.l.b.a().c("timeline_comment_update_work_spec", fragmentActivity, new Observer(this, fragmentActivity) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.ao

            /* renamed from: a  reason: collision with root package name */
            private final TopicMomentListComponent f22495a;
            private final FragmentActivity b;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f22495a.lambda$subscribeUpdateCommentSnEvent$6$TopicMomentListComponent(this.b, (WorkSpec) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22495a = this;
                this.b = fragmentActivity;
            }
        });
    }

    private void unRegisterMessage() {
        MessageCenter.getInstance().unregister(this, getMessageEvent());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleMessage(Message0 message0) {
        if (isActive() && this.adapter != null) {
            PLog.logD("TopicMomentListComponent", "receive message is " + message0.name, "0");
            String str = message0.name;
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case -1408412852:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_USER_INFO)) {
                        c = 1;
                        break;
                    }
                    break;
                case -1116268815:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TIMELINE_DELETE_EVALUATE_NOTIFY_TO_TOPIC")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1011085740:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDTopicRefreshOnLaunchPageFromH5")) {
                        c = 6;
                        break;
                    }
                    break;
                case -903533551:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "im_update_user_remark_name")) {
                        c = 2;
                        break;
                    }
                    break;
                case -624930071:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_MESSAGE_TAB_SYNC_COMMENT")) {
                        c = 0;
                        break;
                    }
                    break;
                case 773129717:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_topic_delete_post")) {
                        c = 4;
                        break;
                    }
                    break;
                case 934420542:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_MOMENT_MY_INFO_CHANGE")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1767513674:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MOMENTS_MESSAGE_TAB_PRAISE")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.adapter.s(message0);
                    return;
                case 1:
                    this.adapter.r(com.xunmeng.pinduoduo.timeline.extension.b.b.b(), com.xunmeng.pinduoduo.timeline.extension.b.a.b(), com.aimi.android.common.auth.b.p());
                    return;
                case 2:
                    this.adapter.q(message0);
                    return;
                case 3:
                    this.adapter.n(message0.payload);
                    return;
                case 4:
                    this.adapter.o(message0.payload);
                    if (this.adapter.m().isEmpty()) {
                        showTopicMomentEmptyView();
                        notifyFetchDataSuccess(false);
                        return;
                    }
                    handleNeedLoadMore();
                    return;
                case 5:
                    this.adapter.t(message0);
                    if (this.topicFragment != null && com.xunmeng.pinduoduo.social.topic.b.b.e()) {
                        this.topicFragment.p().hideAllPopup();
                        return;
                    }
                    return;
                case 6:
                    refreshHomeAfterPublish(message0);
                    return;
                case 7:
                    com.xunmeng.pinduoduo.social.topic.a.h hVar = this.adapter;
                    if (hVar != null) {
                        hVar.D();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public void handleScrolled(final RecyclerView recyclerView, final int i, final int i2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755i\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d", "0", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(aa.f22485a).h(ab.f22486a).j("tabId"), Integer.valueOf(i), Integer.valueOf(i2));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(ac.f22487a).h(ae.f22489a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(recyclerView, i, i2) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.af
            private final RecyclerView b;
            private final int c;
            private final int d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.social.topic.component.d.a) obj).c(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = recyclerView;
                this.c = i;
                this.d = i2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$initView$0$TopicMomentListComponent(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            hideKeyboardDialog();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$refreshAfterPublish$10$TopicMomentListComponent() {
        RefreshRecyclerView refreshRecyclerView;
        if (isActive() && (refreshRecyclerView = this.recyclerView) != null) {
            refreshRecyclerView.manuallyPullRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$subscribeAllLiveData$3$TopicMomentListComponent(FragmentActivity fragmentActivity) {
        subscribeUpdateCommentSnEvent(fragmentActivity);
        registerFriendEvent(fragmentActivity);
        observerPageVisibleChange(fragmentActivity);
        subscribePostCommentToModel(fragmentActivity);
        subscribeQuicklyComment(fragmentActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.topic.component.element.AbsTopicUiComponent
    public void onComponentActivityCreated() {
        super.onComponentActivityCreated();
        subscribeAllLiveData();
        if (this.viewModel != null && this.topicFragment != null) {
            LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> liveData = getProps().f;
            if (liveData != null) {
                liveData.observe(this.topicFragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.s

                    /* renamed from: a  reason: collision with root package name */
                    private final TopicMomentListComponent f22530a;

                    @Override // android.arch.lifecycle.Observer
                    public void onChanged(Object obj) {
                        this.f22530a.lambda$onComponentActivityCreated$2$TopicMomentListComponent((com.xunmeng.pinduoduo.social.common.vo.b) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22530a = this;
                    }
                });
                return;
            }
            throw new NullPointerException("live data can not null !");
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        View inflate = LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) view, true);
        this.viewModel = bVar.e;
        this.topicFragment = bVar.b;
        this.topicPageInfo = bVar.d;
        initView(inflate);
        registerMessage();
        registerGuideTips();
        this.mUiView = inflate;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsLifecycleUiComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        BaseTopicFragment<?, ?> baseTopicFragment = this.topicFragment;
        if (baseTopicFragment != null && baseTopicFragment.getActivity() != null) {
            com.xunmeng.pinduoduo.social.common.l.b.a().f("timeline_comment_update_work_spec", this.topicFragment.getActivity());
        }
        unRegisterMessage();
        ImpressionTracker impressionTracker = this.impressionTracker;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
        if (this.mRunnable != null) {
            ThreadPool.getInstance().removeUiTask(this.mRunnable);
        }
    }

    protected void refreshAfterPublish() {
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.social_topic_publish_delay_refresh_time", "2000"), 2000L);
        this.mRunnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.z

            /* renamed from: a  reason: collision with root package name */
            private final TopicMomentListComponent f22537a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22537a.lambda$refreshAfterPublish$10$TopicMomentListComponent();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22537a = this;
            }
        };
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TopicMomentListComponent#refreshAfterPublish", this.mRunnable, f);
    }

    public void showTopicMomentEmptyView() {
        AbsUiComponent absUiComponent = (AbsUiComponent) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps()).h(w.f22534a).h(x.f22535a).h(y.f22536a).j(null);
        if (absUiComponent == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755c", "0");
            showErrorStateView();
        } else if (this.frameLayoutEmpty == null) {
        } else {
            if (this.hasAddEmptyComponent) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000755d", "0");
                this.frameLayoutEmpty.setVisibility(0);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755e", "0");
            this.hasAddEmptyComponent = true;
            addChildComponent(absUiComponent, this.mContext, this.frameLayoutEmpty, getProps());
            this.frameLayoutEmpty.setVisibility(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnBindListener
    public void onBind(RecyclerView.Adapter adapter, int i) {
    }

    protected void handleDefaultLoadFailed(BaseTopicFragment<?, ?> baseTopicFragment) {
        showErrorStateView();
    }

    protected void initRefreshYellowTips(TopicResponse topicResponse) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPageVisibleChange(boolean z) {
        toTrackerMoment(z);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPassivePullRefresh(int i) {
        ProductListView$OnRefreshListener$$CC.onPassivePullRefresh(this, i);
    }

    protected void refreshHomeAfterPublish(Message0 message0) {
        refreshAfterPublish();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
    public void tellLoadMoreScene(int i) {
        BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
    }

    protected List<String> appendMessageEvent() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.pdd_res_0x7f0c05bf;
    }

    public String getName() {
        return "component_moments_list";
    }

    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void onPullRefreshComplete() {
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView.OnRefreshListener
    public void startAnimation() {
        ProductListView$OnRefreshListener$$CC.startAnimation(this);
    }
}
