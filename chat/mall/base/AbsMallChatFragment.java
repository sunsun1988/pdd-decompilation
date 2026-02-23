package com.xunmeng.pinduoduo.chat.mall.base;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.msgListPage.MsgListPageComponent;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.k;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.bean.ChatOrderItem;
import com.xunmeng.pinduoduo.chat.chatBiz.newmsgprompt.NewMsgPromptView;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.ChatMsgRecyclerView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment;
import com.xunmeng.pinduoduo.chat.mall.base.apm.MallChatApmViewModel;
import com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.c;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.deprecated.chat.entity.AlertDialogEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatOrderInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.Faq;
import com.xunmeng.pinduoduo.deprecated.chat.entity.OrderConsultConfirmEntity;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallChatModel;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallChatModelV2;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallSessionModel;
import com.xunmeng.pinduoduo.entity.GlobalEntity;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.popup.page.PopupLoadResult;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsMallChatFragment extends PDDFragment implements View.OnTouchListener, com.xunmeng.pinduoduo.chat.api.c.b, com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a, c.b, com.xunmeng.pinduoduo.deprecated.chat.b, com.xunmeng.pinduoduo.deprecated.chat.holder.message.d, MallChatModel.IMessageListChange, com.xunmeng.pinduoduo.popup.page.a {
    public static com.android.efix.a c;
    protected k.a A;
    protected String B;
    protected MsgPageProps C;
    protected boolean D;
    protected MallChatApmViewModel E;
    protected boolean F;
    protected com.xunmeng.pinduoduo.chat.biz.mallPromotion.f G;
    protected ChatInfo.FunctionControl K;
    protected NewMsgPromptView T;
    protected com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.c U;
    protected int V;
    protected boolean W;
    protected boolean X;
    private MsgListPageComponent ce;
    protected ChatMsgRecyclerView d;
    protected ChatEntity e;
    protected com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a f;
    protected String g;
    protected String h;
    protected com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a k;
    protected com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b l;
    protected ClickAction m;
    @EventTrackInfo(key = "mall_id")
    protected String mMallId;
    protected Message q;
    protected String s;
    protected boolean t;
    protected MallChatModel v;
    protected String x;
    protected IMallChatInputPanelView z;
    protected boolean i = false;
    protected MallSessionModel j = MallSessionModel.getInstance();
    protected boolean n = false;
    protected LstMessage o = null;
    protected LstMessage p = null;
    protected boolean r = false;
    protected boolean u = false;
    protected com.xunmeng.pinduoduo.chat.chatBiz.newmsgprompt.a w = new com.xunmeng.pinduoduo.chat.chatBiz.newmsgprompt.a(this);
    protected boolean y = false;
    protected com.xunmeng.pinduoduo.chat.biz.mallPromotion.z H = new com.xunmeng.pinduoduo.chat.biz.mallPromotion.z();
    protected String I = null;
    protected String J = com.pushsdk.a.d;
    protected int L = -1;
    protected int M = -1;
    protected int N = -1;
    protected com.xunmeng.pinduoduo.chat.chatBiz.manualQueue.g O = null;
    protected int P = 0;
    protected boolean R = false;
    protected boolean S = true;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11465a;
        final /* synthetic */ Message b;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, f11465a, false, 5202).f1422a) {
                return;
            }
            PddHandler workerHandler = ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat);
            final Message message = this.b;
            workerHandler.post("AbsMallChatFragment#onResendButtonPressed", new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.mall.base.au

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment.AnonymousClass3 f11490a;
                private final Message b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11490a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11490a = this;
                    this.b = message;
                }
            });
        }

        AnonymousClass3(Message message) {
            this.b = message;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(Message message) {
            new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(AbsMallChatFragment.this.C).i(message);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment$8  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass8 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11468a;
        final /* synthetic */ long b;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.foundation.c c;

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
            if (com.android.efix.d.c(new Object[]{str, obj}, this, f11468a, false, 5227).f1422a) {
                return;
            }
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
            final long j = this.b;
            final com.xunmeng.pinduoduo.chat.api.foundation.c cVar = this.c;
            mainHandler.postDelayed("AbsMallChatFragment#dialogLoadMore", new Runnable(this, j, cVar) { // from class: com.xunmeng.pinduoduo.chat.mall.base.aw

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment.AnonymousClass8 f11492a;
                private final long b;
                private final com.xunmeng.pinduoduo.chat.api.foundation.c c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11492a.h(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11492a = this;
                    this.b = j;
                    this.c = cVar;
                }
            }, 50L);
            PLog.logE("AbsMallChatFragment", "dialogLoadMoreData error " + str + " obj " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(obj), "0");
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: g */
        public void e(final Boolean bool) {
            if (com.android.efix.d.c(new Object[]{bool}, this, f11468a, false, 5225).f1422a) {
                return;
            }
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
            final long j = this.b;
            final com.xunmeng.pinduoduo.chat.api.foundation.c cVar = this.c;
            mainHandler.postDelayed("AbsMallChatFragment#dialogLoadMore", new Runnable(this, j, bool, cVar) { // from class: com.xunmeng.pinduoduo.chat.mall.base.av

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment.AnonymousClass8 f11491a;
                private final long b;
                private final Boolean c;
                private final com.xunmeng.pinduoduo.chat.api.foundation.c d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11491a.i(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11491a = this;
                    this.b = j;
                    this.c = bool;
                    this.d = cVar;
                }
            }, 50L);
        }

        AnonymousClass8(long j, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            this.b = j;
            this.c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(long j, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            AbsMallChatFragment.this.co(j, false, cVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(long j, Boolean bool, com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
            AbsMallChatFragment.this.co(j, com.xunmeng.pinduoduo.aop_defensor.p.g(bool), cVar);
        }
    }

    private void cf(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, c, false, 5187).f1422a) {
            return;
        }
        MsgListPageComponent msgListPageComponent = new MsgListPageComponent();
        this.ce = msgListPageComponent;
        msgListPageComponent.onComponentCreate((Context) getActivity(), view, this.C);
        View view2 = this.ce.mUIView;
        this.ce.addComponentSingleEventHandler(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ai

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11479a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f11479a.ac(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11479a = this;
            }
        });
        this.ce.addComponentBroadcastEventHandler(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ap

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11486a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f11486a.ad(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11486a = this;
            }
        });
        getLifecycle().a(this.ce);
    }

    private void cj(List<Message> list, List<Message> list2, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, list2, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5216).f1422a || list == null) {
            return;
        }
        PLog.logI("AbsMallChatFragment", this.mMallId + ", setData list size " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = this.f;
        if (aVar != null) {
            aVar.m(list);
        }
        aU(list2, z);
    }

    private void ck() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5241).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("AbsMallChatFragment#showNoMore", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11466a;

            @Override // java.lang.Runnable
            public void run() {
                if (!com.android.efix.d.c(new Object[0], this, f11466a, false, 5210).f1422a && AbsMallChatFragment.this.isAdded()) {
                    AbsMallChatFragment.this.d.i();
                }
            }
        }, 500L);
    }

    private boolean cl(LstMessage lstMessage, LstMessage lstMessage2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{lstMessage, lstMessage2}, this, c, false, 5268);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mark_read_on_equal_6000", true) || !TextUtils.equals(lstMessage.getMsg_id(), lstMessage2.getMsg_id())) {
            return false;
        }
        return true;
    }

    private boolean cm(List<Message> list, List<Message> list2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list, list2}, this, c, false, 5269);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return true;
        }
        Message message = (Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, com.xunmeng.pinduoduo.aop_defensor.l.u(list2) - 1);
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.d(message.getLstMessage(), ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).getLstMessage()) <= 0 && !cl(message.getLstMessage(), ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).getLstMessage())) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.e(message.getLstMessage()) && !com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.g(message.getLstMessage()) && !com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.h(message.getLstMessage())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730l", "0");
            return true;
        } else if (!this.w.c() || !com.xunmeng.pinduoduo.chat.mallsdk.g.a().c()) {
            return true;
        } else {
            bg(list2);
            return false;
        }
    }

    private void cn() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5270).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "AbsMallChatFragment#markReadOnNewMessageArrive", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.af

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11476a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11476a.bI();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11476a = this;
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void co(long j, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a aVar;
        if (com.android.efix.d.c(new Object[]{new Long(j), new Byte(z ? (byte) 1 : (byte) 0), cVar}, this, c, false, 5283).f1422a) {
            return;
        }
        List<Message> au = au();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(au) == 0) {
            cVar.accept(false);
            return;
        }
        int i = 0;
        while (true) {
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(au)) {
                if (j == com.xunmeng.pinduoduo.aop_defensor.p.c(((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(au, i)).getId())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            cVar.accept(true);
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(au) > 0 && j > com.xunmeng.pinduoduo.aop_defensor.p.c(((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(au, 0)).getId())) {
            z = false;
        }
        if (z && (aVar = this.k) != null) {
            aVar.b(new AnonymousClass8(j, cVar));
        } else {
            cVar.accept(false);
        }
    }

    private int cp(long j) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Long(j)}, this, c, false, 5284);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(au()); i++) {
            if (j == com.xunmeng.pinduoduo.aop_defensor.p.c(((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(au(), i)).getId())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void Q(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, c, false, 5291).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.b(this, map);
    }

    public void Y(Message0 message0) {
        MsgListPageComponent msgListPageComponent;
        if (!com.android.efix.d.c(new Object[]{message0}, this, c, false, 5183).f1422a && (msgListPageComponent = this.ce) != null) {
            msgListPageComponent.broadcastEvent(Event.obtain("msg_onreceived_message", message0));
        }
    }

    public void Z() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5184).f1422a) {
            return;
        }
        bs().setMallId(this.mMallId);
        bs().registerMessageListChange(this);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.c.b
    public boolean a(GlobalEntity globalEntity) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{globalEntity}, this, c, false, 5252);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (globalEntity == null) {
            return true;
        }
        String uid = globalEntity.getUid();
        if (TextUtils.isEmpty(uid)) {
            uid = (String) m.a.a(globalEntity.getExtra()).g(l.f11670a).g(n.f11672a).g(o.f11673a).g(p.f11674a).b();
        }
        return !TextUtils.equals(uid, this.mMallId);
    }

    public void aA(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5223).f1422a) {
            return;
        }
        Message0 message0 = new Message0(BotMessageConstants.CHATTING_MALL_ID);
        message0.put(GroupMemberFTSPO.UID, str);
        message0.put("chatting", Boolean.valueOf(z));
        MessageCenter.getInstance().send(message0);
    }

    public void aB() {
        String a2;
        if (com.android.efix.d.c(new Object[0], this, c, false, 5226).f1422a) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(bs().getMessageList());
        if (this.n && u > 0) {
            aC(u);
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "AbsMallChatFragment#markRead", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.d

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11662a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11662a.bZ();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11662a = this;
                }
            });
            for (int i = u - 1; i >= 0; i--) {
                Message message = (Message) com.xunmeng.pinduoduo.aop_defensor.l.y(bs().getMessageList(), i);
                if ((message instanceof MMessage) && ((MMessage) message).isSavedItem()) {
                    PLog.logI("AbsMallChatFragment", "markRead item:" + com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(message.getLstMessage().getContent()), "0");
                    StringBuilder sb = new StringBuilder();
                    sb.append("markRead mLatestMessage:");
                    LstMessage lstMessage = this.p;
                    if (lstMessage == null) {
                        a2 = "null";
                    } else {
                        a2 = com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(lstMessage.getContent());
                    }
                    sb.append(a2);
                    PLog.logI("AbsMallChatFragment", sb.toString(), "0");
                    LstMessage lstMessage2 = message.getLstMessage();
                    if (lstMessage2.equals(this.p)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YS", "0");
                    } else {
                        PLog.logI("AbsMallChatFragment", "updateOneConversationLastMessage: " + com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(lstMessage2.getContent()), "0");
                        this.p = lstMessage2;
                    }
                    this.p.setSendStatus(message.getStatus());
                    return;
                }
            }
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00072Z7", "0");
    }

    public void aC(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 5228).f1422a) {
            return;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            Message message = (Message) com.xunmeng.pinduoduo.aop_defensor.l.y(bs().getMessageList(), i2);
            LstMessage lstMessage = message.getLstMessage();
            boolean R = com.xunmeng.pinduoduo.aop_defensor.l.R(com.aimi.android.common.auth.b.g(), lstMessage.getTo().getUid());
            if ((message instanceof MMessage) && ((MMessage) message).isSavedItem() && R) {
                if (lstMessage.equals(this.o)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zl", "0");
                    return;
                }
                PLog.logI("AbsMallChatFragment", "markMessageRead " + com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(lstMessage.getContent()), "0");
                MallSessionModel.markMessageRead(lstMessage.getTs(), lstMessage.getMsg_id(), lstMessage.getMallId());
                this.o = lstMessage;
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void aD(View view, Message message) {
        if (com.android.efix.d.c(new Object[]{view, message}, this, c, false, 5232).f1422a) {
            return;
        }
        aN();
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a aVar = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a(this.mMallId, this.B, this, this, au(), (ArrayList) com.xunmeng.pinduoduo.deprecated.chat.b.b.f(au()), this.d);
        aVar.b(view, message);
        aVar.c(message);
    }

    public boolean aE(Message message) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{message}, this, c, false, 5233);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(message).g(e.f11663a).g(f.f11664a).c(-1)) == 1;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void aF(Message message, Object obj) {
        if (com.android.efix.d.c(new Object[]{message, obj}, this, c, false, 5234).f1422a || obj == null) {
            return;
        }
        if (obj instanceof Faq) {
            aM((Faq) obj);
        }
        if (obj instanceof com.xunmeng.pinduoduo.chat.foundation.utils.i) {
            com.xunmeng.pinduoduo.chat.foundation.utils.i iVar = (com.xunmeng.pinduoduo.chat.foundation.utils.i) obj;
            if (iVar.f() == 3 || iVar.f() == 1) {
                new com.xunmeng.pinduoduo.chat.chatBiz.a.t(getContext()).a(iVar, null);
                if (message != null && message.getLstMessage().getTraceContext() != null) {
                    NewEventTrackerUtils.with(getContext()).pageElSn(5415019).append("context", (Object) message.getLstMessage().getTraceContext()).click().track();
                }
            }
            if (iVar.f() == 2) {
                com.xunmeng.pinduoduo.chat.chatBiz.a.d dVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.d(this);
                List k = m.b.i(bs().getMessageList()).n(g.f11665a).k();
                int indexOf = k.indexOf(message.getMsgId());
                List subList = k.subList(Math.max(0, indexOf - 3), Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(k), indexOf + 3));
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", this.mMallId);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "logistics_number", iVar.f11378a);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_id_list", subList);
                dVar.a(iVar, hashMap);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void aG() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5236).f1422a) {
            return;
        }
        aX();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void aI(Message message) {
        if (com.android.efix.d.c(new Object[]{message}, this, c, false, 5238).f1422a) {
            return;
        }
        AlertDialogHelper.build(getContext()).title(ImString.getStringForAop(this, R.string.app_chat_resend_message_confirm)).confirm("重发").cancel("取消").showCloseBtn(true).onConfirm(new AnonymousClass3(message)).show();
    }

    public void aJ(ChatOrderItem chatOrderItem, String str, JsonElement jsonElement, int i) {
        if (!com.android.efix.d.c(new Object[]{chatOrderItem, str, jsonElement, new Integer(i)}, this, c, false, 5239).f1422a && chatOrderItem != null) {
            ChatOrderInfo chatOrderInfo = new ChatOrderInfo();
            chatOrderInfo.setGoodsID(chatOrderItem.getGoods_name());
            chatOrderInfo.setGoodsName(chatOrderItem.getGoods_name());
            chatOrderInfo.setGoodsPrice(SourceReFormat.normalReFormatPrice(chatOrderItem.getGoods_price()));
            chatOrderInfo.setGoodsThumbUrl(chatOrderItem.getThumb_url());
            chatOrderInfo.setTs(chatOrderItem.getOrder_time());
            String format = ImString.format(R.string.chat_order_card_content, chatOrderItem.getOrder_sn());
            if (TextUtils.isEmpty(str)) {
                chatOrderInfo.setSource("all");
            } else {
                chatOrderInfo.setSource(str);
            }
            chatOrderInfo.setOrderSequenceNo(chatOrderItem.getOrder_sn());
            chatOrderInfo.setOrderStatus(chatOrderItem.getOrderStatusPrompt());
            new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).g(format, chatOrderInfo, jsonElement);
            com.xunmeng.pinduoduo.chat.api.a.d.b().l(getContext(), chatOrderItem.getOrder_sn());
            by(this.q);
            this.q = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void aK(ChatOrderInfo chatOrderInfo, String str, String str2, JsonElement jsonElement) {
        if (com.android.efix.d.c(new Object[]{chatOrderInfo, str, str2, jsonElement}, this, c, false, 5240).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "all";
        }
        chatOrderInfo.setSource(str);
        new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).g(str2, chatOrderInfo, jsonElement);
        com.xunmeng.pinduoduo.chat.api.a.d.b().l(getContext(), chatOrderInfo.getOrderSequenceNo());
        by(this.q);
        this.q = null;
    }

    public void aL() {
        this.R = false;
    }

    public void aM(Faq faq) {
        if (!com.android.efix.d.c(new Object[]{faq}, this, c, false, 5243).f1422a && faq != null && !TextUtils.isEmpty(faq.getText())) {
            if (this.P == 2) {
                new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).d(faq.getText());
            } else {
                com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.a.b(faq.getText(), this.C);
            }
        }
    }

    public void aN() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5244).f1422a) {
            return;
        }
        hideSoftInputFromWindow(getActivity(), this.d);
    }

    public void aO() {
        FragmentActivity activity;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 5247).f1422a && (activity = getActivity()) != null) {
            activity.onBackPressed();
        }
    }

    public String aP() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5249);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return (String) m.b.a(this).g(h.f11666a).g(i.f11667a).c(com.pushsdk.a.d);
    }

    public String aQ() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5250);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return (String) m.b.a(this).g(j.f11668a).g(k.f11669a).c(com.pushsdk.a.d);
    }

    public void aS(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, c, false, 5251).f1422a && !TextUtils.isEmpty(str)) {
            requestPopupAndShow(new HashMap<String, Object>(str) { // from class: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.5
                public static com.android.efix.a efixTag;
                final /* synthetic */ String val$msgId;

                {
                    this.val$msgId = str;
                    put("msg_id", str);
                }
            }, new WhereCondition.a().a(3).d());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mallsdk.interfaces.a
    public void aT(Message message, boolean z) {
        com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a aVar;
        if (!com.android.efix.d.c(new Object[]{message, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5253).f1422a && (aVar = this.k) != null) {
            aVar.d(message, z);
        }
    }

    public void aU(List<Message> list, boolean z) {
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5254).f1422a && isAdded() && this.f != null) {
            aq(false, com.pushsdk.a.d, LoadingType.BLACK.name);
            ay(list, z);
        }
    }

    public void aV() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5255).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("AbsMallChatFragment#refreshMessageUiWorkThread", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.q

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11675a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11675a.bU();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11675a = this;
            }
        });
    }

    public void aW(List<Message> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 5256).f1422a) {
            return;
        }
        aq(false, com.pushsdk.a.d, LoadingType.BLACK.name);
        this.d.g();
        if (this.f == null) {
            return;
        }
        ay(list, false);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("AbsMallChatFragment", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.r

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11676a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11676a.bT();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11676a = this;
            }
        });
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_message_not_bottom_5710", true)) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("AbsMallChatFragment#updateList2Bottom", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.s

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11677a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11677a.bS();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11677a = this;
                }
            }, 100L);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void aX() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5257).f1422a) {
            return;
        }
        aq(false, com.pushsdk.a.d, LoadingType.BLACK.name);
        this.d.g();
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = this.f;
        if (aVar != null) {
            this.d.scrollToPosition(aVar.getItemCount() - 1);
        }
    }

    public void aY(int i) {
        int bottom;
        int childAdapterPosition;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 5259).f1422a) {
            return;
        }
        aq(false, com.pushsdk.a.d, LoadingType.BLACK.name);
        this.d.g();
        if (this.f == null) {
            return;
        }
        if (i > 0) {
            View childAt = this.d.getChildAt(0);
            if (childAt == null) {
                bottom = 0;
            } else {
                bottom = childAt.getBottom();
            }
            if (childAt == null) {
                childAdapterPosition = -1;
            } else {
                childAdapterPosition = this.d.getChildAdapterPosition(childAt);
            }
            ay(null, false);
            this.d.h(childAdapterPosition + i + 1, bottom);
            return;
        }
        ay(null, false);
    }

    public void aZ(List<Message> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 5260).f1422a) {
            return;
        }
        aq(false, com.pushsdk.a.d, LoadingType.BLACK.name);
        this.d.g();
        ay(list, false);
    }

    public void aa() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5185).f1422a) {
            return;
        }
        this.k = new com.xunmeng.pinduoduo.chat.mall.base.component.a.a.b(bs(), this, this.C);
        this.l = (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b) this.C.getClickActionContext();
        this.z = new MallChatInputPanelView(this.rootView, this, this.C);
        getLifecycle().a(this.z);
    }

    public boolean ac(Event event) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{event}, this, c, false, 5188);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IMallChatInputPanelView iMallChatInputPanelView = this.z;
        if (iMallChatInputPanelView == null || !iMallChatInputPanelView.handleSingleEvent(event)) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_right_click", event.name)) {
                cH();
                return true;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_sroll_to_bottom", event.name)) {
                aG();
                return true;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_official_update_inputpanel_hint", event.name)) {
                bA();
                return true;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_chat_intercept_back_press", event.name)) {
                    this.W = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object);
                }
                return false;
            }
        }
        return true;
    }

    public boolean ad(Event event) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{event}, this, c, false, 5189);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        IMallChatInputPanelView iMallChatInputPanelView = this.z;
        if (iMallChatInputPanelView != null) {
            iMallChatInputPanelView.handleBroadcastEvent(event);
        }
        com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a aVar = this.k;
        if (aVar != null) {
            aVar.g(event);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("fragment_back_pressed", event.name)) {
            cg();
        }
        return true;
    }

    public abstract com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p ae();

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public boolean af(Event event) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{event}, this, c, false, 5190);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        MsgListPageComponent msgListPageComponent = this.ce;
        if (msgListPageComponent == null) {
            return false;
        }
        return msgListPageComponent.dispatchSingleEvent(event);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public boolean ag(Event event) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{event}, this, c, false, 5191);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        MsgListPageComponent msgListPageComponent = this.ce;
        if (msgListPageComponent == null) {
            return false;
        }
        msgListPageComponent.broadcastEvent(event);
        return true;
    }

    public void ah() {
        String goods_id;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 5193).f1422a && this.G == null && this.rootView != null && getActivity() != null) {
            com.xunmeng.pinduoduo.chat.biz.mallPromotion.f fVar = new com.xunmeng.pinduoduo.chat.biz.mallPromotion.f(getActivity(), this.mMallId, bu(), new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e() { // from class: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f11463a;

                @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
                public boolean handleEvent(Event event) {
                    com.android.efix.e c2 = com.android.efix.d.c(new Object[]{event}, this, f11463a, false, 5200);
                    if (c2.f1422a) {
                        return ((Boolean) c2.b).booleanValue();
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_head_switch_head_bottom_divider_visibility", event.name)) {
                        return AbsMallChatFragment.this.af(event);
                    }
                    return AbsMallChatFragment.this.handleEvent(event);
                }
            });
            this.G = fVar;
            fVar.c(this.H);
            this.G.e((LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090eaa), (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09073c), (LinearLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090ed4), this.d);
            this.G.b = this.f;
            com.xunmeng.pinduoduo.chat.biz.mallPromotion.f fVar2 = this.G;
            String aP = aP();
            ChatEntity chatEntity = this.e;
            if (chatEntity == null) {
                goods_id = null;
            } else {
                goods_id = chatEntity.getGoods_id();
            }
            fVar2.d(aP, goods_id, ai());
        }
    }

    public String ai() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5194);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return (String) m.a.a(this.e).g(aq.f11487a).b();
    }

    public void aj(ChatInfo.FunctionControl functionControl) {
        if (com.android.efix.d.c(new Object[]{functionControl}, this, c, false, 5196).f1422a || functionControl == null) {
            return;
        }
        this.K = functionControl;
        if (!functionControl.isRightNavItem()) {
            af(Event.obtain("msg_head_switch_head_right_visibility", false));
        }
        af(Event.obtain("fragment_chat_info_update_config", functionControl));
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void ak(Event event) {
        if (com.android.efix.d.c(new Object[]{event}, this, c, false, 5199).f1422a) {
            return;
        }
        handleEvent(event);
    }

    public void al(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, c, false, 5201).f1422a) {
            return;
        }
        String optString = message0.payload.optString("toast_text");
        if (!TextUtils.isEmpty(optString)) {
            ToastUtil.showActivityToast(getActivity(), optString);
        }
    }

    public void am() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5203).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mall_id", this.mMallId);
        com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.a("query_mall_last_read", jsonObject, JsonObject.class, new a.InterfaceC0543a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.as
            private final AbsMallChatFragment b;

            @Override // com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.InterfaceC0543a
            public void a(NetworkWrap.b bVar, Object obj) {
                this.b.ca(bVar, (JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void an(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, c, false, 5204).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.S("null", this.mMallId) || TextUtils.isEmpty(this.mMallId)) {
            String bundle2 = bundle.toString();
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bundle", bundle2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_name", aP());
            com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(13).g(hashMap).l();
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072YC\u0005\u0007%s", "0", bundle);
        }
        if (!bt()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.chat.mallsdk.b.b.a(), this.mMallId) || com.xunmeng.pinduoduo.aop_defensor.l.R("320267938", this.mMallId)) {
                this.J = this.mMallId;
                String officialMallId = MConversation.getOfficialMallId();
                this.mMallId = officialMallId;
                ChatEntity chatEntity = this.e;
                if (chatEntity != null) {
                    chatEntity.setMall_id(officialMallId);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public boolean ao() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5206);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return isAdded();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void ap() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5207).f1422a) {
            return;
        }
        finish();
    }

    public void aq(boolean z, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, str2}, this, c, false, 5208).f1422a) {
            return;
        }
        if (z) {
            showLoading(str, str2);
            ar(false);
            return;
        }
        hideLoading();
        ar(true);
    }

    public void ar(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5211).f1422a) {
            return;
        }
        af(Event.obtain("update_send_img_click_status", Boolean.valueOf(z)));
        this.d.setEnabled(z);
    }

    public void as() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5213).f1422a) {
            return;
        }
        this.d = (ChatMsgRecyclerView) this.rootView.findViewById(R.id.pdd_res_0x7f090ff0);
        this.O = new com.xunmeng.pinduoduo.chat.chatBiz.manualQueue.g((ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f09073c));
        this.d.setOnTouchListener(this);
    }

    public void at() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5214).f1422a) {
            return;
        }
        this.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.d.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11464a;

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f11464a, false, 5205).f1422a) {
                    return;
                }
                if (AbsMallChatFragment.this.L != i) {
                    AbsMallChatFragment.this.L = i;
                }
                if (i == 1) {
                    AbsMallChatFragment absMallChatFragment = AbsMallChatFragment.this;
                    absMallChatFragment.hideSoftInputFromWindow(absMallChatFragment.getActivity(), AbsMallChatFragment.this.d);
                }
                AbsMallChatFragment absMallChatFragment2 = AbsMallChatFragment.this;
                absMallChatFragment2.M = absMallChatFragment2.d.getFirstVisibleItem();
                if (AbsMallChatFragment.this.L == 0 && AbsMallChatFragment.this.S && !AbsMallChatFragment.this.u && AbsMallChatFragment.this.M < 5 && com.xunmeng.pinduoduo.aop_defensor.l.u(AbsMallChatFragment.this.au()) > 0) {
                    AbsMallChatFragment.this.u = true;
                    if (!AbsMallChatFragment.this.d.e()) {
                        AbsMallChatFragment.this.d.f();
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072YX", "0");
                    if (AbsMallChatFragment.this.k != null) {
                        AbsMallChatFragment.this.k.b(null);
                    }
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3 = 0;
                if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f11464a, false, 5212).f1422a) {
                    return;
                }
                AbsMallChatFragment absMallChatFragment = AbsMallChatFragment.this;
                absMallChatFragment.M = absMallChatFragment.d.getFirstVisibleItem();
                AbsMallChatFragment absMallChatFragment2 = AbsMallChatFragment.this;
                absMallChatFragment2.N = absMallChatFragment2.d.getLastVisibleItem();
                List<Message> au = AbsMallChatFragment.this.au();
                if (au != null) {
                    i3 = com.xunmeng.pinduoduo.aop_defensor.l.u(au);
                }
                if (AbsMallChatFragment.this.T != null && AbsMallChatFragment.this.N >= i3 - 1) {
                    AbsMallChatFragment.this.bh();
                }
                AbsMallChatFragment absMallChatFragment3 = AbsMallChatFragment.this;
                absMallChatFragment3.bk(absMallChatFragment3.N, i3);
                if (AbsMallChatFragment.this.A != null) {
                    AbsMallChatFragment.this.A.a(AbsMallChatFragment.this.M, AbsMallChatFragment.this.N);
                }
            }
        });
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = new com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a(getActivity(), new ArrayList(), this.e, getLifecycle(), this.C);
        this.f = aVar;
        aVar.e(this);
        this.d.setAdapter(this.f);
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.o()) {
            this.d.setItemAnimator(null);
        }
    }

    public List<Message> au() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5215);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = this.f;
        if (aVar != null && aVar.f() != null) {
            arrayList.addAll(this.f.f());
        }
        return arrayList;
    }

    public void av(List<Message> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 5217).f1422a || list == null) {
            return;
        }
        PLog.logI("AbsMallChatFragment", this.mMallId + ", setData list size " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = this.f;
        if (aVar != null) {
            aVar.m(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void aw() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5219).f1422a) {
            return;
        }
        aU(null, false);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void ax() {
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 5220).f1422a && (aVar = this.f) != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public void ay(List<Message> list, boolean z) {
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5221).f1422a && this.f != null) {
            if (com.xunmeng.pinduoduo.chat.foundation.utils.z.o() && !com.xunmeng.pinduoduo.chat.base.c.b.b(list) && !z) {
                List<Message> au = au();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) < com.xunmeng.pinduoduo.aop_defensor.l.u(au)) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V.hasNext()) {
                        Message message = (Message) V.next();
                        int i = 0;
                        while (true) {
                            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(au)) {
                                long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.b.a(message).g(at.f11489a).g(c.f11508a).c(-78L));
                                if (message != null && c2 == com.xunmeng.pinduoduo.aop_defensor.p.c(((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(au, i)).getId())) {
                                    break;
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (i != -1) {
                            this.f.notifyItemRangeChanged(i + 1, 1);
                        }
                    }
                    return;
                }
            }
            this.f.notifyDataSetChanged();
        }
    }

    public void az() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5222).f1422a) {
            return;
        }
        String uri = com.xunmeng.pinduoduo.aop_defensor.r.a(com.aimi.android.common.auth.b.p()).toString();
        ChatEntity chatEntity = this.e;
        if (chatEntity != null) {
            chatEntity.setUser_avatar(uri);
            this.e.setUser_nickname(com.aimi.android.common.auth.b.v());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a
    public void b(Message message, ClickAction clickAction) {
        if (com.android.efix.d.c(new Object[]{message, clickAction}, this, c, false, 5235).f1422a) {
            return;
        }
        this.l.d(clickAction, message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bU() {
        aU(null, false);
    }

    public void ba(JSONObject jSONObject) {
        OrderConsultConfirmEntity orderConsultConfirmEntity;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, c, false, 5261).f1422a && (orderConsultConfirmEntity = (OrderConsultConfirmEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jSONObject.toString(), OrderConsultConfirmEntity.class)) != null) {
            LstMessage bn = bn(-8, com.pushsdk.a.d);
            bn.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(orderConsultConfirmEntity), JsonObject.class));
            Message a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(bn, 1));
            bs().addItem(a2);
            this.q = a2;
        }
    }

    public void bb(AlertDialogEntity alertDialogEntity) {
        if (com.android.efix.d.c(new Object[]{alertDialogEntity}, this, c, false, 5262).f1422a) {
            return;
        }
        List<RichTextItem> btnList = alertDialogEntity.getBtnList();
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d(btnList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(btnList) > 0) {
            final RichTextItem richTextItem = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(btnList, 0);
            AlertDialogHelper.Builder onCloseBtnClickListener = AlertDialogHelper.build(getActivity()).title(alertDialogEntity.getTitle()).content(alertDialogEntity.getContent()).cancel(richTextItem.getText()).onCancel(new View.OnClickListener(this, richTextItem) { // from class: com.xunmeng.pinduoduo.chat.mall.base.t

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11678a;
                private final RichTextItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f11678a.bR(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11678a = this;
                    this.b = richTextItem;
                }
            }).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(this, richTextItem) { // from class: com.xunmeng.pinduoduo.chat.mall.base.u

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11679a;
                private final RichTextItem b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f11679a.bQ(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11679a = this;
                    this.b = richTextItem;
                }
            });
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(btnList) > 1) {
                final RichTextItem richTextItem2 = (RichTextItem) com.xunmeng.pinduoduo.aop_defensor.l.y(btnList, 1);
                onCloseBtnClickListener.confirm(richTextItem2.getText()).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.6

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f11467a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!com.android.efix.d.c(new Object[]{view}, this, f11467a, false, 5209).f1422a && AbsMallChatFragment.this.isAdded()) {
                            AbsMallChatFragment.this.l.c(richTextItem2.getClick_action());
                        }
                    }
                });
            }
            onCloseBtnClickListener.cancelable(false).canceledOnTouchOutside(false);
            onCloseBtnClickListener.show();
        }
    }

    public void bc(final JsonObject jsonObject) {
        if (com.android.efix.d.c(new Object[]{jsonObject}, this, c, false, 5263).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.O, new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.mall.base.v

            /* renamed from: a  reason: collision with root package name */
            private final JsonObject f11680a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.manualQueue.g) obj).a(this.f11680a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11680a = jsonObject;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void be() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.be():void");
    }

    public void bf(List<Message> list, int i) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, c, false, 5267).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007304\u0005\u0007%d", "0", Integer.valueOf(i));
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean cm = cm(au(), list);
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007305\u0005\u0007%s", "0", Boolean.valueOf(cm));
        com.xunmeng.pinduoduo.chat.foundation.utils.d.j(list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Message message = (Message) V.next();
            this.index++;
        }
        if (!z && i != 3) {
            com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a().c(this.mMallId);
        }
        av(bs().getMessageList());
        if (cm) {
            aW(list);
            if (this.D) {
                aC(com.xunmeng.pinduoduo.aop_defensor.l.u(bs().getMessageList()));
            }
        } else if (z) {
            aY(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        } else {
            aZ(list);
        }
        if (!this.F) {
            this.F = true;
            m.b.a(this.E).f(ae.f11475a);
        }
        if (z) {
            this.u = false;
        }
        if (cm && !this.n) {
            this.n = true;
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_mark_read_modify_5950", false)) {
                aB();
            }
        }
        if (cm && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_mark_read_when_new_message_5950", true)) {
            cn();
        }
        if (cm && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_remove_countdown_5970", true)) {
            bz();
        }
        bA();
    }

    public void bg(List<Message> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 5272).f1422a) {
            return;
        }
        if (this.T == null) {
            this.T = new NewMsgPromptView(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ScreenUtil.dip2px(34.0f));
            layoutParams.bottomMargin = ScreenUtil.dip2px(12.0f);
            layoutParams.gravity = 85;
            this.T.setLayoutParams(layoutParams);
            this.T.setVisibility(8);
            this.T.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(7.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(7.0f));
            this.T.setBackgroundResource(R.drawable.pdd_res_0x7f070114);
            if (Build.VERSION.SDK_INT >= 28 && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_set_new_msg_prompt_shadow_5790", true)) {
                this.T.setElevation(8.0f);
                this.T.setOutlineAmbientShadowColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#DADADA"));
                this.T.setOutlineSpotShadowColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#DADADA"));
            }
            ((ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f09073c)).addView(this.T);
            this.T.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ag

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11477a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f11477a.bH(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11477a = this;
                }
            });
        }
        this.T.n(m.b.i(list).n(ah.f11478a).k());
        this.T.o(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.au.b(this.C));
    }

    public void bh() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5273).f1422a) {
            return;
        }
        bi();
        aB();
    }

    public void bi() {
        NewMsgPromptView newMsgPromptView;
        if (!com.android.efix.d.c(new Object[0], this, c, false, 5274).f1422a && (newMsgPromptView = this.T) != null) {
            newMsgPromptView.p();
            this.A = null;
            this.T = null;
        }
    }

    public boolean bj() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5275);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        NewMsgPromptView newMsgPromptView = this.T;
        return newMsgPromptView == null || newMsgPromptView.getNewMsgCount() <= 0;
    }

    public void bl() {
        if (!com.android.efix.d.c(new Object[0], this, c, false, 5276).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_message_list_5960", true)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "AbsMallChatFragment#copyMessageListToViewModel", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.aj

                /* renamed from: a  reason: collision with root package name */
                private final AbsMallChatFragment f11480a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11480a.bD();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11480a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public Context bm() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5279);
        if (c2.f1422a) {
            return (Context) c2.b;
        }
        return getContext();
    }

    public LstMessage bn(int i, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i), str}, this, c, false, 5281);
        if (c2.f1422a) {
            return (LstMessage) c2.b;
        }
        LstMessage lstMessage = LstMessage.getInstance(this.mMallId);
        lstMessage.setRefer_page_name(aP());
        lstMessage.setJumpFromMall(aR());
        lstMessage.setType(i);
        lstMessage.setContent(str);
        return lstMessage;
    }

    public void bo(String str) {
        Message m;
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 5282).f1422a || !com.xunmeng.pinduoduo.chat.foundation.utils.z.e() || (m = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.B).m(str, this.C.uid)) == null) {
            return;
        }
        final long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c(m.getId());
        co(c2, true, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, c2) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ak

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11481a;
            private final long b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11481a.bC(this.b, (Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11481a = this;
                this.b = c2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public List<Message> bp() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5285);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        return au();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void bq(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5286).f1422a) {
            return;
        }
        this.S = z;
        if (!z && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_fix_loading_6100", true)) {
            ck();
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public int br() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5288);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return getSupportSoftInputHeight(getActivity());
    }

    public MallChatModel bs() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5289);
        if (c2.f1422a) {
            return (MallChatModel) c2.b;
        }
        if (this.v == null) {
            this.v = new MallChatModelV2(this);
        }
        return this.v;
    }

    public boolean bt() {
        boolean z;
        boolean z2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5290);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (getActivity() != null && !getActivity().isFinishing()) {
            z = false;
        } else {
            z = true;
        }
        if (this.e != null && !TextUtils.isEmpty(this.mMallId)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && z2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730P", "0");
            finish();
            ToastUtil.showCustomToast(ImString.get(R.string.app_chat_mall_chat_mall_id_empty_error_toast));
            PLog.logI("AbsMallChatFragment", "invalid mall_id, " + ImString.get(R.string.mall_invalid_id), "0");
        }
        return z || z2;
    }

    public abstract void bz();

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cA() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5292);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.popup.page.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public void cB(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, c, false, 5293).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.page.b.d(this, map);
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public PopupLoadResult cC(PopupInfoModel popupInfoModel) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{popupInfoModel}, this, c, false, 5294);
        if (c2.f1422a) {
            return (PopupLoadResult) c2.b;
        }
        return com.xunmeng.pinduoduo.popup.page.b.e(this, popupInfoModel);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean checkLeavePopup() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 5246);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_override_check_popup_6190", true)) {
            if (super.checkLeavePopup()) {
                this.X = true;
                return true;
            } else if (!this.W || this.X) {
                return false;
            } else {
                af(Event.obtain("mall_chat_show_retain_dialog", null));
                return true;
            }
        }
        return super.checkLeavePopup();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, c, false, 5197).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (bt()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.c(this.s);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.b.e();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, c, false, 5242).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (bt()) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "requestCode", Integer.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "resultCode", Integer.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "intent", intent);
        MsgListPageComponent msgListPageComponent = this.ce;
        if (msgListPageComponent != null) {
            msgListPageComponent.broadcastEvent(Event.obtain("msg_on_activity_result", null, hashMap));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5271).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        this.D = z;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730A\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(bj()));
        if (z && bj()) {
            aB();
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, c, false, 5192).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        af(Event.obtain("fragment_on_configuration_change", configuration));
        if (configuration.screenWidthDp != this.V) {
            this.V = configuration.screenWidthDp;
            ak(Event.obtain("msg_flow_notify_dataset_changed", null));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5229).f1422a) {
            return;
        }
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) > 1) {
            PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, com.xunmeng.pinduoduo.aop_defensor.l.u(b) - 1);
        }
        com.xunmeng.pinduoduo.chat.api.foundation.d.b(c.b.class, this);
        com.xunmeng.pinduoduo.chat.mall.base.component.a.b.a aVar = this.f;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
        this.j.removeCachedOrder(this.mMallId);
        MallChatModel mallChatModel = this.v;
        if (mallChatModel != null) {
            mallChatModel.destory(this);
        }
        this.w.d();
        com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a aVar2 = this.k;
        if (aVar2 != null) {
            aVar2.detachView(true);
        }
        com.xunmeng.pinduoduo.chat.biz.multiMedia.bd.a().d(this.mMallId);
        com.xunmeng.pinduoduo.chat.mallsdk.g.a().e(this);
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.c cVar = this.U;
        if (cVar != null) {
            cVar.e();
        }
        getLifecycle().b(this.ce);
        super.onDestroy();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5265).f1422a) {
            return;
        }
        super.onDestroyView();
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().j();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5245).f1422a) {
            return;
        }
        super.onFinished();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onInterceptSlide(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, c, false, 5280);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (i > 150) {
            af(Event.obtain("quit_page_multiselect_showing", false));
        }
        af(Event.obtain("event_page_slide", Integer.valueOf(i)));
        return super.onInterceptSlide(i);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.model.MallChatModel.IMessageListChange
    public void onMessageListRemove(List<Message> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, c, false, 5277).f1422a || !isAdded()) {
            return;
        }
        cj(bs().getMessageList(), null, false);
        bl();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.model.MallChatModel.IMessageListChange
    public void onMessageListUpdate(List<Message> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 5278).f1422a || list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0 || !isAdded()) {
            return;
        }
        cj(bs().getMessageList(), list, z);
        bl();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5198).f1422a) {
            return;
        }
        super.onResume();
        com.xunmeng.pinduoduo.chat.base.a.a.b().e(this.mMallId);
        m.b.a(this.E).f(ar.f11488a);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, c, false, 5230).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        PLog.logD(com.pushsdk.a.d, "\u0005\u00072ZB", "0");
        bundle.putString("KEY_MALL_ID", this.mMallId);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onSwipeToFinish() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5264).f1422a) {
            return;
        }
        super.onSwipeToFinish();
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.b().j();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, c, false, 5195).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        if (bt()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.a();
    }

    @Override // android.support.v4.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, c, false, 5231).f1422a) {
            return;
        }
        super.onViewStateRestored(bundle);
        PLog.logD(com.pushsdk.a.d, "\u0005\u00072ZC", "0");
        if (bundle != null) {
            this.mMallId = bundle.getString("KEY_MALL_ID");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 5224).f1422a) {
            return;
        }
        if (this.pageContext.isEmpty()) {
            getPageContext();
        }
        ChatEntity chatEntity = this.e;
        if (chatEntity != null && !TextUtils.isEmpty(chatEntity.getGoods_id())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "refer_goods_id", this.e.getGoods_id());
        }
        super.statPV(this.pageContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject bJ(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject bO(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String bX(Map map) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "refer_page_sn");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String bY(Map map) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "refer_page_name");
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g aH() {
        if (this.rootView instanceof com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g) {
            return (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.g) this.rootView;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bS() {
        this.d.scrollToPosition(this.f.getItemCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bT() {
        this.d.scrollToPosition(this.f.getItemCount() - 1);
    }

    public void bk(int i, int i2) {
        this.w.f10447a = i;
        this.w.b = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void ca(com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.b r4, com.google.gson.JsonObject r5) {
        /*
            r3 = this;
            if (r5 != 0) goto L3
            return
        L3:
            r4 = 0
            java.lang.String r0 = "mall_last_read"
            boolean r1 = r5.has(r0)
            r2 = 1
            if (r1 == 0) goto L29
            com.google.gson.JsonElement r0 = r5.get(r0)
            java.lang.String r0 = r0.getAsString()
            com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity r1 = r3.e
            if (r1 == 0) goto L29
            java.lang.String r1 = r1.getLastOppositeReadMsgId()
            boolean r1 = android.text.TextUtils.equals(r0, r1)
            if (r1 != 0) goto L29
            com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity r4 = r3.e
            r4.setLastOppositeReadMsgId(r0)
            r4 = 1
        L29:
            java.lang.String r0 = "min_supported_msg_id"
            boolean r1 = r5.has(r0)
            if (r1 == 0) goto L4d
            com.google.gson.JsonElement r5 = r5.get(r0)
            java.lang.String r5 = r5.getAsString()
            com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity r0 = r3.e
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.getMinSupportedMsgId()
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 != 0) goto L4d
            com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity r4 = r3.e
            r4.setMinSupportedMsgId(r5)
            goto L4e
        L4d:
            r2 = r4
        L4e:
            if (r2 == 0) goto L53
            r3.aV()
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment.ca(com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap$b, com.google.gson.JsonObject):void");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, c, false, 5186);
        if (c2.f1422a) {
            return (View) c2.b;
        }
        if (bt()) {
            return null;
        }
        m.b.a(this.E).f(a.f11470a);
        View inflate = layoutInflater.inflate(ab(), viewGroup, false);
        this.rootView = inflate;
        aa();
        cf(this.rootView);
        as();
        bv();
        bw();
        at();
        Z();
        bx();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "AbsMallChatFragment#updateChatInfo", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.b

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11496a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11496a.cc();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11496a = this;
            }
        });
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.d.b().e();
        this.U = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.c(this, this, this.e, this.x, aQ(), bs());
        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "AbsMallChatFragment#clearAllNotification", m.f11671a, 1000L);
        m.b.a(this.E).f(x.f11682a);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel bF(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bC(long j, Boolean bool) {
        int cp = cp(j);
        if (cp != -1) {
            this.d.h(cp + 1, ScreenUtil.dip2px(16.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bD() {
        final List<Message> messageList = bs().getMessageList();
        m.b.a(this).g(al.f11482a).g(am.f11483a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(messageList) { // from class: com.xunmeng.pinduoduo.chat.mall.base.an

            /* renamed from: a  reason: collision with root package name */
            private final List f11484a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((MallChatViewModel) obj).j(this.f11484a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11484a = messageList;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bI() {
        if (com.aimi.android.common.g.c.f().g()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007317", "0");
        } else {
            aB();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bQ(RichTextItem richTextItem, View view) {
        if (isAdded()) {
            this.l.c(richTextItem.getClick_action());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bR(RichTextItem richTextItem, View view) {
        if (isAdded()) {
            this.l.c(richTextItem.getClick_action());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bZ() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.B).u(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(this.mMallId, com.aimi.android.common.auth.b.g()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cc() {
        be();
        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "AbsMallChatFragment#loadPromation", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ao

            /* renamed from: a  reason: collision with root package name */
            private final AbsMallChatFragment f11485a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11485a.ah();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11485a = this;
            }
        }, 200L);
        am();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ForwardProps bL(Serializable serializable) {
        return (ForwardProps) serializable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bH(View view) {
        aG();
    }

    public void bd(int i) {
        this.P = i;
    }

    public void by(Message message) {
    }

    public String aR() {
        return this.J;
    }

    public int ab() {
        return R.layout.pdd_res_0x7f0c0106;
    }

    public void bA() {
    }

    public JsonObject bB() {
        return null;
    }

    public boolean bu() {
        return false;
    }

    public void bv() {
    }

    public void bw() {
    }

    public void bx() {
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public MvpBasePresenter createPresenter() {
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.popup.page.a
    public boolean cz() {
        return false;
    }
}
