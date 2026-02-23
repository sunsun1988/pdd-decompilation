package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatBottomDialog;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MultiSelectComponent extends AbsUIComponent<MsgPageProps> {
    private a adapter;
    private boolean isInflated;
    private Context mContext;
    private View mParentView;
    private MsgPageProps mProps;

    private List<MultiSelectBottomEntity> getMultiSelectBottomList() {
        List<MultiSelectBottomEntity> list = (List) m.b.a(this.mProps).g(d.f12669a).g(g.f12720a).g(h.f12721a).b();
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MultiSelectBottomEntity(0, ImString.get(R.string.app_chat_multi_select_action_one)));
        arrayList.add(new MultiSelectBottomEntity(1, ImString.get(R.string.app_chat_multi_select_action_all)));
        arrayList.add(new MultiSelectBottomEntity(2, ImString.get(R.string.app_chat_multi_select_action_delete)));
        return arrayList;
    }

    private void hide() {
        if (this.isInflated) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mParentView, 8);
        }
    }

    private void onMsgDelete(Object obj) {
        Message message = (Message) obj;
        if (message != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.mProps.identifier).v(message, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.MultiSelectComponent.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str, Object obj2) {
                    ToastUtil.showCustomToast("消息删除失败");
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: d */
                public void a(Boolean bool) {
                }
            });
        }
    }

    private void onReceiveMessage(Event event) {
        Message0 message0 = (Message0) event.object;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_multi_select_mode", message0.name)) {
            broadcastEvent(Event.obtain("change_multi_select_mode", Boolean.valueOf(message0.payload.optBoolean("state"))));
        }
    }

    private void show() {
        if (!this.isInflated) {
            this.isInflated = true;
            com.xunmeng.pinduoduo.aop_defensor.l.N(this.mContext, R.layout.pdd_res_0x7f0c013f, (ViewGroup) this.mParentView);
            initView(this.mParentView);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.mParentView, 0);
        NewEventTrackerUtils.with(this.mParentView.getContext()).pageElSn(5541663).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(event.name, "multi_select_bottom_selected_list_null")) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object);
            a aVar = this.adapter;
            if (aVar != null) {
                aVar.d(g);
                return true;
            }
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("quit_page_multiselect_showing", event.name)) {
            return notifyBackPressed();
        } else {
            return super.handleSingleEvent(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onMultiMsgDelete$3$MultiSelectComponent(Set set) {
        MsgFlowComponent msgFlowComponent = (MsgFlowComponent) findComponent("MsgFlowComponent");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(msgFlowComponent.getMessageList());
        while (V.hasNext()) {
            Message message = (Message) V.next();
            if (set.contains(message.getId())) {
                onMsgDelete(message);
            }
        }
        msgFlowComponent.broadcastEvent(Event.obtain("change_multi_select_mode", false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onMultiMsgForward$5$MultiSelectComponent(Set set, boolean z) {
        List<Message> messageList;
        Selection.ChatShowType chatShowType;
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().d(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.mProps.identifier))) {
            messageList = (List) m.b.a(this.mProps.fragment).g(k.f12724a).g(l.f12725a).g(m.f12726a).g(n.f12727a).b();
        } else {
            messageList = ((MsgFlowComponent) findComponent("MsgFlowComponent")).getMessageList();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(messageList);
        while (V.hasNext()) {
            Message message = (Message) V.next();
            if (set.contains(message.getId()) && message.getStatus() == 1) {
                arrayList.add(message.getId());
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) == 0) {
            ToastUtil.showSafeToast(null, "发送失败的消息无法转发");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message_list", com.xunmeng.pinduoduo.aop_defensor.k.c(com.xunmeng.pinduoduo.chat.api.foundation.f.e(arrayList)));
            jSONObject.put("is_one_by_one", z);
            jSONObject.put("is_multi", true);
            jSONObject.put("self_id", this.mProps.selfUserId);
            jSONObject.put("from_identifier", this.mProps.identifier);
            Selection.Builder mainTitle = Selection.Builder.get().setMainTitle(ImString.getString((int) R.string.app_chat_forward_main_title));
            if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(this.mProps.identifier) == 2) {
                chatShowType = Selection.ChatShowType.MALL_OFFICIAL;
            } else {
                chatShowType = Selection.ChatShowType.MIXED;
            }
            mainTitle.setChatType(chatShowType).setBizType(Selection.BizType.CHAT_FORWARD, jSONObject).setSelectMode(Selection.SelectMode.MULTI_ONLY).setMaxCount(10).setCanSelectNone(false).scene("TRANSMIT_MESSAGE").build().b(this.mProps.fragment);
        } catch (JSONException e) {
            PLog.logE("MultiSelectComponent", Log.getStackTraceString(e), "0");
        }
    }

    private void initView(View view) {
        RecyclerView recyclerView = (RecyclerView) ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dfa)).findViewById(R.id.pdd_res_0x7f091471);
        a aVar = new a(this.mContext, getMultiSelectBottomList());
        this.adapter = aVar;
        aVar.f12666a = new a.b(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.c
            private final MultiSelectComponent b;

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.a.b
            public void a(int i) {
                this.b.lambda$initView$2$MultiSelectComponent(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        recyclerView.setAdapter(this.adapter);
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, this.adapter.getItemCount()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel lambda$onMultiMsgForward$4$MultiSelectComponent(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        super.handleBroadcastEvent(event);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_multi_select_mode", event.name)) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object)) {
                show();
            } else {
                hide();
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_onreceived_message", event.name)) {
            onReceiveMessage(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$0$MultiSelectComponent(com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar, View view) {
        cVar.dismiss();
        onMultiMsgDelete(o.a().b(this.mProps.fragment));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$2$MultiSelectComponent(int i) {
        if (o.a().b(this.mProps.fragment).size() == 0) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ChatBottomDialog chatBottomDialog = new ChatBottomDialog(getContext());
                    final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c(getContext(), chatBottomDialog);
                    com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.chatBiz.view.widget.BottomUpDialog");
                    com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c.a(cVar);
                    chatBottomDialog.a(new ChatBottomDialog.DialogTitleView(getContext(), ImString.get(R.string.app_chat_multi_select_action_delete_consult))).a(new ChatBottomDialog.DialogTextDivider(getContext())).a(new ChatBottomDialog.DialogTextView(getContext(), ImString.get(R.string.app_chat_btn_confirm_v1), new View.OnClickListener(this, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.e

                        /* renamed from: a  reason: collision with root package name */
                        private final MultiSelectComponent f12670a;
                        private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f12670a.lambda$initView$0$MultiSelectComponent(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12670a = this;
                            this.b = cVar;
                        }
                    })).a(new ChatBottomDialog.DialogDivider(getContext())).a(new ChatBottomDialog.DialogTextView(getContext(), ImString.get(R.string.app_chat_cancel), new View.OnClickListener(cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.f

                        /* renamed from: a  reason: collision with root package name */
                        private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c f12671a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f12671a.dismiss();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12671a = cVar;
                        }
                    }));
                    return;
                }
                return;
            }
            onMultiMsgForward(o.a().b(this.mProps.fragment), false);
            NewEventTrackerUtils.with(this.mParentView.getContext()).pageElSn(5541730).click().track();
            return;
        }
        onMultiMsgForward(o.a().b(this.mProps.fragment), true);
        NewEventTrackerUtils.with(this.mParentView.getContext()).pageElSn(5541729).click().track();
    }

    public boolean notifyBackPressed() {
        if (!o.a().c(this.mProps.fragment)) {
            return false;
        }
        broadcastEvent(Event.obtain("change_multi_select_mode", false));
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mContext = context;
        this.mProps = msgPageProps;
        this.mUIView = view;
        this.mParentView = view;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        if (o.a().c(this.mProps.fragment)) {
            o.a().d(this.mProps.fragment, false);
            o.a().b(this.mProps.fragment).clear();
        }
    }

    public void onMultiMsgDelete(final Set<Long> set) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MultiSelectComponent#msgDelete", new Runnable(this, set) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.i

            /* renamed from: a  reason: collision with root package name */
            private final MultiSelectComponent f12722a;
            private final Set b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12722a.lambda$onMultiMsgDelete$3$MultiSelectComponent(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12722a = this;
                this.b = set;
            }
        });
    }

    public void onMultiMsgForward(final Set<Long> set, final boolean z) {
        if (set.size() == 0) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MultiSelectComponent#msgForward", new Runnable(this, set, z) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.j

            /* renamed from: a  reason: collision with root package name */
            private final MultiSelectComponent f12723a;
            private final Set b;
            private final boolean c;

            @Override // java.lang.Runnable
            public void run() {
                this.f12723a.lambda$onMultiMsgForward$5$MultiSelectComponent(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12723a = this;
                this.b = set;
                this.c = z;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MultiSelectComponent";
    }
}
