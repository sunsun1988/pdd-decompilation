package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.k;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au;
import com.xunmeng.pinduoduo.chat.chatBiz.newmsgprompt.NewMsgPromptView;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.ChatMsgRecyclerView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.h;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.view.NewMsgUpPromptView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MsgFlowComponent extends AbsMsgFlowComponent implements MessageReceiver, com.xunmeng.pinduoduo.chat.foundation.baseComponent.d, h.a {
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.view.a mAdapter;
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.a mPresenter;
    public k.a mScrollListener;
    public MsgPageProps msgPageProps;
    public NewMsgPromptView newMsgPromptView;
    private NewMsgUpPromptView newMsgPromptViewUp;
    public ChatMsgRecyclerView recycleListView;
    public int mScrollState = -1;
    public int mFirstVisibleItem = -1;
    public boolean mHasMoreLocalData = true;
    public boolean isAutoRefreshing = false;
    private h mDataModel = new h();
    public Context mContext;
    private final GestureDetector gestureDetector = new GestureDetector(this.mContext, new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            PLog.logD("MsgFlowComponent", "GestureDetector onDoubleTap MotionEvent:" + motionEvent.toString(), "0");
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (f2 < -6.0f) {
                MsgFlowComponent.this.msgPageProps.fragment.hideSoftInputFromWindow(MsgFlowComponent.this.mContext, MsgFlowComponent.this.recycleListView);
                MsgFlowComponent.this.broadcastEvent(Event.obtain("msg_inputpanel_hide_panel", null));
            }
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            MsgFlowComponent.this.broadcastEvent(Event.obtain("msg_inputpanel_hide_panel", null));
            return super.onSingleTapUp(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return super.onDown(motionEvent);
        }
    });

    private int getTargetMsgIndex(long j) {
        for (int i = 0; i < l.u(getMessageList()); i++) {
            if (j == p.c(((Message) l.y(getMessageList(), i)).getId())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.h.a
    public void onLoadInit(List<Message> list, List<Long> list2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730Z\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.u(list)), list2);
        this.mAdapter.p(list, false);
        notifyDataRangeChange(list2);
    }

    private Message getFirstVisibleMessage() {
        int firstVisibleItem = this.recycleListView.getFirstVisibleItem() - 1;
        if (firstVisibleItem >= 0 && firstVisibleItem < l.u(getMessageList())) {
            return (Message) l.y(getMessageList(), firstVisibleItem);
        }
        return null;
    }

    private void start() {
        this.mDataModel.h(this);
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.a aVar = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.a(this, this.mDataModel, getProps());
        this.mPresenter = aVar;
        aVar.h();
        MessageCenter.getInstance().register(this, "msg_flow_notify_dataset_changed");
    }

    public void conversationChange(Conversation conversation) {
        this.mAdapter.q(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.AbsMsgFlowComponent
    public boolean couldCoverWithPageBanner(int i) {
        if (this.recycleListView.getLastVisibleItem() < this.mAdapter.getItemCount() - 1) {
            return true;
        }
        ChatMsgRecyclerView chatMsgRecyclerView = this.recycleListView;
        View childAt = chatMsgRecyclerView.getChildAt((chatMsgRecyclerView.getChildCount() - 1) - 1);
        if (childAt == null || childAt.getBottom() + i >= this.recycleListView.getHeight()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.d
    public boolean dispatchEvent(Event event) {
        return this.mPresenter.j(event);
    }

    public Activity getActivity() {
        return (FragmentActivity) this.mContext;
    }

    public int getLastVisibleItemPosition() {
        return this.recycleListView.getLastVisibleItem();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.AbsMsgFlowComponent
    public List<Message> getMessageList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mAdapter.f());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (event == null) {
            return false;
        }
        if (l.R("msg_set_recycler_header_offset", event.name)) {
            if (event.object instanceof Integer) {
                this.mAdapter.g(p.b((Integer) event.object));
            }
            return true;
        } else if (l.R("msg_reduce_recycler_header_to_height", event.name)) {
            if (event.object instanceof Integer) {
                this.mAdapter.h(p.b((Integer) event.object));
            }
            return true;
        } else if (l.R("msg_ser_recycler_header_offset_update", event.name)) {
            if (event.object instanceof Integer) {
                this.mAdapter.i(p.b((Integer) event.object));
            }
            return true;
        } else {
            return this.mPresenter.k(event);
        }
    }

    public void hideNewMsgPrompt() {
        NewMsgPromptView newMsgPromptView = this.newMsgPromptView;
        if (newMsgPromptView != null) {
            newMsgPromptView.p();
            this.newMsgPromptView = null;
            this.mPresenter.z();
        }
    }

    public boolean isCardInScreen(int i) {
        RecyclerView.LayoutManager layoutManager = this.recycleListView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return false;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition() - 1;
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (i < findFirstCompletelyVisibleItemPosition || i > findLastCompletelyVisibleItemPosition) {
            return false;
        }
        return true;
    }

    public boolean isInputBottomContainerShowing() {
        return ((InputPanelComponent) findComponent("InputPanelComponent")).isBottomContainerShowing();
    }

    public boolean isLastItemVisible() {
        if (((LinearLayoutManager) this.recycleListView.getLayoutManager()).findLastVisibleItemPosition() >= l.u(this.mAdapter.f())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$initListView$0$MsgFlowComponent(View view, MotionEvent motionEvent) {
        return this.gestureDetector.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onReceive$4$MsgFlowComponent() {
        m.a(this.mAdapter, f.f12589a);
    }

    public void noMoreData() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731v", "0");
        this.mHasMoreLocalData = false;
        this.recycleListView.i();
    }

    public void notifyDataRangeChange(int i, int i2) {
        this.mAdapter.notifyItemRangeChanged(i, i2);
    }

    public void notifyDataRangeChange(List<Long> list) {
        if (list != null && l.u(list) != 0) {
            List<Message> messageList = getMessageList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Long l = (Long) V.next();
                int i = 0;
                while (true) {
                    if (i < l.u(messageList)) {
                        if (l != null && p.c(l) == p.c(((Message) l.y(messageList, i)).getId())) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i != -1) {
                    notifyDataRangeChange(i + 1, 1);
                }
            }
        }
    }

    public void notifyDataSetChange() {
        this.mAdapter.notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.h.a
    public void onLoadInit(List<Message> list) {
        PLog.logI("MsgFlowComponent", "loadInit list size " + l.u(list), "0");
        this.mAdapter.p(list, true);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.h.a
    public void onLoadMore(List<Message> list, int i) {
        int bottom;
        int childAdapterPosition;
        PLog.logI("MsgFlowComponent", "loadMore list size " + l.u(list), "0");
        if (i > 0) {
            View childAt = this.recycleListView.getChildAt(0);
            if (childAt == null) {
                bottom = 0;
            } else {
                bottom = childAt.getBottom();
            }
            if (childAt == null) {
                childAdapterPosition = -1;
            } else {
                childAdapterPosition = this.recycleListView.getChildAdapterPosition(childAt);
            }
            this.mAdapter.p(list, true);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731r\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(childAdapterPosition), Integer.valueOf(bottom));
            this.recycleListView.h(childAdapterPosition + i + 1, bottom);
            return;
        }
        this.mAdapter.p(list, true);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (TextUtils.equals("msg_flow_notify_dataset_changed", message0.name)) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MsgFlowComponent#onReceive", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.e

                /* renamed from: a  reason: collision with root package name */
                private final MsgFlowComponent f12588a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12588a.lambda$onReceive$4$MsgFlowComponent();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12588a = this;
                }
            });
        }
    }

    public void scrollToBottom() {
        this.recycleListView.a();
    }

    public void scrollToPosition(int i) {
        this.recycleListView.smoothScrollToPosition(i);
    }

    public void shouldHideNewUpMsgPrompt() {
        Message firstVisibleMessage;
        if (this.newMsgPromptViewUp != null && (firstVisibleMessage = getFirstVisibleMessage()) != null && p.c(firstVisibleMessage.getId()) <= this.newMsgPromptViewUp.getDismissTargetId()) {
            this.newMsgPromptViewUp.o();
            this.newMsgPromptViewUp = null;
        }
    }

    public void showAlertDialog(String str, View.OnClickListener onClickListener) {
        AlertDialogHelper.build(this.mContext).title(str).confirm("重发").cancel("取消").showCloseBtn(true).onConfirm(onClickListener).show();
    }

    public void showNewMsgPrompt(List<Message> list) {
        if (this.newMsgPromptViewUp != null) {
            return;
        }
        if (this.newMsgPromptView == null) {
            this.newMsgPromptView = (NewMsgPromptView) this.mUIView.findViewById(R.id.pdd_res_0x7f0912cc);
            if (Build.VERSION.SDK_INT >= 21) {
                this.newMsgPromptView.setElevation(ScreenUtil.dip2px(8.0f));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.newMsgPromptView.setOutlineAmbientShadowColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#DADADA"));
                this.newMsgPromptView.setOutlineSpotShadowColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#DADADA"));
            }
            this.newMsgPromptView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b

                /* renamed from: a  reason: collision with root package name */
                private final MsgFlowComponent f12300a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12300a.lambda$showNewMsgPrompt$1$MsgFlowComponent(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12300a = this;
                }
            });
        }
        this.newMsgPromptView.n(m.b.i(list).n(c.f12586a).k());
        this.newMsgPromptView.o(au.c(this.msgPageProps));
    }

    public void showNewMsgUpPrompt(int i, final long j) {
        if (this.newMsgPromptViewUp == null) {
            this.newMsgPromptViewUp = (NewMsgUpPromptView) this.mUIView.findViewById(R.id.pdd_res_0x7f0912ce);
            if (Build.VERSION.SDK_INT >= 21) {
                this.newMsgPromptViewUp.setElevation(ScreenUtil.dip2px(8.0f));
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.newMsgPromptViewUp.setOutlineAmbientShadowColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#DADADA"));
                this.newMsgPromptViewUp.setOutlineSpotShadowColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#DADADA"));
            }
            this.newMsgPromptViewUp.setDismissTargetId(j);
            this.newMsgPromptViewUp.setOnClickListener(new View.OnClickListener(this, j) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.d

                /* renamed from: a  reason: collision with root package name */
                private final MsgFlowComponent f12587a;
                private final long b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f12587a.lambda$showNewMsgUpPrompt$3$MsgFlowComponent(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12587a = this;
                    this.b = j;
                }
            });
        }
        this.newMsgPromptViewUp.n(i);
    }

    public void smoothScrollToPositionAtMiddle(int i) {
        ChatMsgRecyclerView chatMsgRecyclerView = this.recycleListView;
        chatMsgRecyclerView.h(i, chatMsgRecyclerView.computeVerticalScrollExtent() / 2);
    }

    public void stopRefresh() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731T", "0");
        this.isAutoRefreshing = false;
        this.recycleListView.g();
    }

    private void initListView(View view, final MsgPageProps msgPageProps) {
        this.recycleListView = (ChatMsgRecyclerView) view.findViewById(R.id.pdd_res_0x7f090198);
        this.mAdapter = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.view.a(((FragmentActivity) this.mContext).getLifecycle(), msgPageProps, this);
        this.recycleListView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        this.recycleListView.setNestedScrollingEnabled(false);
        ((DefaultItemAnimator) this.recycleListView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.recycleListView.setItemAnimator(null);
        this.recycleListView.setAdapter(this.mAdapter);
        this.recycleListView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (MsgFlowComponent.this.mScrollState != i) {
                    MsgFlowComponent.this.mScrollState = i;
                }
                if (i == 1) {
                    msgPageProps.fragment.hideSoftInputFromWindow(MsgFlowComponent.this.mContext, MsgFlowComponent.this.recycleListView);
                }
                if (MsgFlowComponent.this.mScrollState == 0 && MsgFlowComponent.this.mHasMoreLocalData) {
                    MsgFlowComponent msgFlowComponent = MsgFlowComponent.this;
                    msgFlowComponent.mFirstVisibleItem = msgFlowComponent.recycleListView.getFirstVisibleItem();
                    if (!MsgFlowComponent.this.isAutoRefreshing && MsgFlowComponent.this.mFirstVisibleItem == 0) {
                        MsgFlowComponent.this.isAutoRefreshing = true;
                        if (!MsgFlowComponent.this.recycleListView.e()) {
                            MsgFlowComponent.this.recycleListView.f();
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000730Y", "0");
                        MsgFlowComponent.this.mPresenter.o();
                    }
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int lastVisibleItem = MsgFlowComponent.this.recycleListView.getLastVisibleItem();
                int u = l.u(MsgFlowComponent.this.mAdapter.f());
                if (MsgFlowComponent.this.newMsgPromptView != null && lastVisibleItem >= u - 1) {
                    MsgFlowComponent.this.hideNewMsgPrompt();
                }
                MsgFlowComponent.this.shouldHideNewUpMsgPrompt();
                MsgFlowComponent.this.mPresenter.s(lastVisibleItem);
                if (MsgFlowComponent.this.mScrollListener != null) {
                    MsgFlowComponent.this.mScrollListener.a(MsgFlowComponent.this.recycleListView.getFirstVisibleItem(), lastVisibleItem);
                }
            }
        });
        this.recycleListView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a

            /* renamed from: a  reason: collision with root package name */
            private final MsgFlowComponent f12299a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f12299a.lambda$initListView$0$MsgFlowComponent(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12299a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        super.handleBroadcastEvent(event);
        this.mPresenter.l(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showNewMsgPrompt$1$MsgFlowComponent(View view) {
        scrollToBottom();
        hideNewMsgPrompt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showNewMsgUpPrompt$2$MsgFlowComponent(Long l) {
        int targetMsgIndex = getTargetMsgIndex(p.c(l));
        if (targetMsgIndex != -1) {
            this.recycleListView.h(targetMsgIndex + 1, ScreenUtil.dip2px(16.0f));
        }
        NewMsgUpPromptView newMsgUpPromptView = this.newMsgPromptViewUp;
        if (newMsgUpPromptView != null) {
            newMsgUpPromptView.o();
            this.newMsgPromptViewUp = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showNewMsgUpPrompt$3$MsgFlowComponent(long j, View view) {
        if (aa.a()) {
            return;
        }
        this.mPresenter.A(j, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.g

            /* renamed from: a  reason: collision with root package name */
            private final MsgFlowComponent f12590a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12590a.lambda$showNewMsgUpPrompt$2$MsgFlowComponent((Long) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12590a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        View N = l.N(context, R.layout.pdd_res_0x7f0c00ec, (ViewGroup) view);
        this.mUIView = N;
        this.mContext = context;
        this.msgPageProps = msgPageProps;
        initListView(N, msgPageProps);
        start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        this.mPresenter.m();
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentPause() {
        super.onComponentPause();
        this.mPresenter.v();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.mPresenter.i();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_refresh_all_msglist_on_resume_5910", true)) {
            notifyDataSetChange();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentStart() {
        super.onComponentStart();
        this.mPresenter.t();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentStop() {
        super.onComponentStop();
        this.mPresenter.u();
    }

    public void shouldShowNewMsgUpPrompt(int i, long j) {
        int targetMsgIndex = getTargetMsgIndex(j);
        if (targetMsgIndex == -1 || targetMsgIndex + 1 < this.recycleListView.getFirstVisibleItem()) {
            showNewMsgUpPrompt(i, j);
        }
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.g getMsgRecyclerHeaderHolder() {
        return this.mAdapter;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MsgFlowComponent";
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.AbsMsgFlowComponent
    public RecyclerView getRecyclerView() {
        return this.recycleListView;
    }
}
