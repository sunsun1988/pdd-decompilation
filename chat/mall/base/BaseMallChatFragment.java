package com.xunmeng.pinduoduo.chat.mall.base;

import android.arch.lifecycle.ViewModelProviders;
import android.graphics.Rect;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichText;
import com.xunmeng.pinduoduo.chat.api.entity.chat.RichTextItem;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.bean.ChatOrderItem;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.SyncTSRecord;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.AlertDialogEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatMallTag;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import com.xunmeng.pinduoduo.deprecated.chat.response.UiLayoutResponse;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class BaseMallChatFragment extends AbsMallChatFragment {
    private List<String> cE = new ArrayList(16);
    private List<String> cF = new ArrayList(16);
    protected GestureDetector ce = null;
    private boolean cI = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cD() {
        aW(null);
    }

    protected abstract void ck(Message0 message0);

    protected abstract void cl(ChatMallInfo chatMallInfo);

    protected abstract void cm(ChatMallInfo chatMallInfo);

    protected abstract void cn(JSONObject jSONObject, int i, JSONObject jSONObject2);

    protected abstract boolean co(Message message);

    protected abstract boolean cp(Event event);

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (af(Event.obtain("quit_page_multiselect_showing", false)) || af(Event.obtain("quit_page_inputPanel_showing", null))) {
            return true;
        }
        return super.onBackPressed();
    }

    private void cK(Message0 message0) {
        LstMessage lstMessage;
        RichText rich_text;
        String optString = message0.payload.optString("mall_id");
        try {
            if (this.mMallId.equals(optString) && (lstMessage = (LstMessage) message0.payload.get("message")) != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", lstMessage.getMsg_id(), Integer.valueOf(lstMessage.getType()), com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(lstMessage.getContent()));
                af(Event.obtain("msg_reset_title", null));
                if (lstMessage.is_system_hint()) {
                    this.P = 2;
                }
                if (lstMessage.getAutoClick() == 1 && lstMessage.isRichText() && (rich_text = lstMessage.getRich_text()) != null) {
                    Iterator<RichTextItem> it = rich_text.getContent().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        RichTextItem next = it.next();
                        if (next.getAutoExec() == 1) {
                            this.l.c(next.getClick_action());
                            break;
                        }
                    }
                }
                User to = lstMessage.getTo();
                if (to != null && to.getUid().equals(this.mMallId)) {
                    bz();
                }
                if (lstMessage.isMsgFinished() && this.z.getEtMsgLength() > 0) {
                    EventTrackSafetyUtils.with(this).click().pageElSn(276357).append("mall_id", optString).track();
                }
            }
        } catch (Exception e) {
            PLog.logE("BaseMallChatFragment", Log.getStackTraceString(e), "0");
        }
    }

    private GestureDetector cL() {
        if (this.ce == null) {
            this.ce = new GestureDetector(getActivity(), new GestureDetector.SimpleOnGestureListener() { // from class: com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    PLog.logD("BaseMallChatFragment", "GestureDetector onDoubleTap MotionEvent:" + motionEvent.toString(), "0");
                    return super.onDoubleTap(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    if (!BaseMallChatFragment.this.t) {
                        BaseMallChatFragment.this.t = true;
                    }
                    BaseMallChatFragment.this.z.onViewHolderBlankSingleClick();
                    return super.onScroll(motionEvent, motionEvent2, f, f2);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(MotionEvent motionEvent) {
                    BaseMallChatFragment.this.z.onSingleTapUp(motionEvent);
                    return super.onSingleTapUp(motionEvent);
                }
            });
        }
        return this.ce;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bv() {
        this.cE.add(BotMessageConstants.RECEIVE_ONE_MALL_PUSH);
        this.cE.add(BotMessageConstants.SYNC);
        this.cE.add(BotMessageConstants.RECEIVE_MALL_MESSAGE_LIST);
        this.cE.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        this.cE.add(BotMessageConstants.RECEIVE_MALL_REMAIN_MESSAGE_LIST);
        this.cE.add("system_msg");
        this.cE.add("change_multi_select_mode");
        this.cE.add("msg_flow_scroll_to_bottom");
        this.cE.add("msg_add_bubble_scroll_to_bottom");
        this.cF.add("user_queue_status");
        this.cF.add("check_mall_chat_enable");
        this.cF.add("message_chat_toast_on_ui");
        this.cF.add("hide_keyboard_and_panel_event");
        this.cF.add("msg_flow_notify_dataset_changed");
        registerEvent(this.cE);
        registerEvent(this.cF);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bw() {
        if (!com.xunmeng.pinduoduo.chat.sync.b.c.a("key_chat_sync", "in_mall_chat")) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().e(1, new SyncTSRecord("scene_shangjia", com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.i()));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void by(Message message) {
        if (message != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zy\u0005\u0007%s", "0", message.getMsgId());
            bs().deleteMessageList(Collections.singletonList(message));
            if (co(message)) {
                bz();
            }
        }
    }

    public void cf() {
        String str = (String) m.b.a(this.e).g(ay.f11494a).b();
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.aop_defensor.l.S("null", str)) {
            this.mMallId = str;
        }
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void ci(LstMessage lstMessage) {
        if (!TextUtils.isEmpty(this.g) && this.d != null) {
            new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).d(this.g);
            this.g = com.pushsdk.a.d;
        }
        if (this.m != null) {
            this.l.c(this.m);
        }
        boolean a2 = com.xunmeng.pinduoduo.chat.foundation.utils.d.a(lstMessage, this.mMallId);
        PLog.logI("BaseMallChatFragment", "shouldRequestFaq = " + a2 + " mIsRequestFaq " + this.i, "0");
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_requestFaq_5690", true)) {
            if (a2 && TextUtils.isEmpty(this.x) && !this.e.isContainsLogistic()) {
                a2 = true;
            } else {
                a2 = false;
            }
        }
        if (!this.i && a2) {
            if (TextUtils.equals(this.B, com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i())) {
                if (com.xunmeng.pinduoduo.chat.foundation.utils.z.s()) {
                    ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "BaseMallChatFragment#getAlmightyClientValue", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.bc

                        /* renamed from: a  reason: collision with root package name */
                        private final BaseMallChatFragment f11499a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f11499a.cs();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11499a = this;
                        }
                    });
                } else {
                    this.k.f(this.C.mallExtInfo.mallId, this.C.mallExtInfo.goodsId, this.C.mallExtInfo.orderSn, this.C.mallExtInfo.referPageSn, bB());
                }
            }
            this.i = true;
        }
    }

    public void cj(Message0 message0) {
        JSONObject optJSONObject;
        JSONObject jSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        UiLayoutResponse.UI ui;
        List<TopAction> bottom_button;
        if (message0 != null && (optJSONObject = message0.payload.optJSONObject("message")) != null) {
            PLog.logI("BaseMallChatFragment", "receive system msg " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(optJSONObject), "0");
            int optInt = optJSONObject.optInt("type");
            JSONObject optJSONObject4 = optJSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (optInt == 21 && optJSONObject4 != null) {
                cr(optInt, optJSONObject4);
            } else if (optInt == 22 && optJSONObject4 != null) {
                AlertDialogEntity alertDialogEntity = (AlertDialogEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(optJSONObject4.toString(), AlertDialogEntity.class);
                if (alertDialogEntity != null && com.xunmeng.pinduoduo.aop_defensor.l.R(alertDialogEntity.getMallId(), this.mMallId)) {
                    bb(alertDialogEntity);
                }
            } else if (optInt == 25) {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optJSONObject4.optString("mall_id", com.pushsdk.a.d), this.mMallId)) {
                    return;
                }
                String optString = optJSONObject4.optString("mall_last_read", com.pushsdk.a.d);
                String optString2 = optJSONObject4.optString("min_supported_msg_id", com.pushsdk.a.d);
                if (!TextUtils.isEmpty(optString2)) {
                    this.e.setMinSupportedMsgId(optString2);
                }
                if (!TextUtils.isEmpty(optString)) {
                    this.e.setLastOppositeReadMsgId(optString);
                    aU(null, false);
                }
            } else if (optInt == 24) {
                com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 92, 1);
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optJSONObject4.optString("mall_id", com.pushsdk.a.d), this.mMallId)) {
                    return;
                }
                ba(optJSONObject4);
            } else if (optInt == 27) {
                if (!isResumed()) {
                    return;
                }
                if ((!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_official_use_only_5970", true) || TextUtils.equals(this.mMallId, MConversation.getOfficialMallId())) && (jSONObject = message0.payload) != null && (optJSONObject2 = jSONObject.optJSONObject("message")) != null && (optJSONObject3 = optJSONObject2.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)) != null && (ui = (UiLayoutResponse.UI) com.xunmeng.pinduoduo.chat.api.foundation.f.a(optJSONObject3.toString(), UiLayoutResponse.UI.class)) != null && (bottom_button = ui.getBottom_button()) != null) {
                    af(Event.obtain("input_panel_refresh_top_action_list", bottom_button));
                }
            } else if (optInt == 60) {
                af(Event.obtain("msg_head_other_side_typing", optJSONObject4));
                com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a().b(optJSONObject4);
                com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a().c(this.mMallId);
            } else {
                cn(optJSONObject, optInt, optJSONObject4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cs() {
        this.k.f(this.C.mallExtInfo.mallId, this.C.mallExtInfo.goodsId, this.C.mallExtInfo.orderSn, this.C.mallExtInfo.referPageSn, bB());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cw() {
        this.d.scrollToPosition(this.f.getItemCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cy() {
        if (this.f != null) {
            this.f.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_sroll_to_bottom", event.name)) {
            aG();
            return true;
        }
        int i = 0;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_chat_msg_card_send_order_click", event.name)) {
            ChatOrderItem chatOrderItem = (ChatOrderItem) event.object;
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "type");
            if (event.extInfo.containsKey("position")) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "position"));
            }
            aJ(chatOrderItem, str, null, i);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_chat_msg_card_make_msg_view_visible", event.name)) {
            View view = (View) event.object;
            if (view == null) {
                return false;
            }
            Rect rect = new Rect();
            view.getLocalVisibleRect(rect);
            int height = view.getHeight() - rect.bottom;
            int indexOf = au().indexOf((Message) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "item"));
            if (height > 0 && indexOf > 0) {
                this.d.smoothScrollToPosition(indexOf + 1);
            }
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall_chat_msg_card_remove_message_item", event.name)) {
            by((Message) event.object);
            return true;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("message_chat_request_popup_and_show", event.name)) {
                aS((String) event.object);
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_sroll_to_bottom_if_lastitemvisible", event.name)) {
                if (this.d.getLastVisibleItem() >= this.f.getItemCount() - 1) {
                    aX();
                }
                return true;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_notify_dataset_changed", event.name)) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("BaseMallChatFragment#notifyDataSetChanged", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.bd

                    /* renamed from: a  reason: collision with root package name */
                    private final BaseMallChatFragment f11500a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11500a.cy();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11500a = this;
                    }
                });
                return true;
            }
            if (this.k != null && this.k.handleEvent(event)) {
                return true;
            }
            if ((this.z != null && this.z.handleEvent(event)) || af(event)) {
                return true;
            }
            if (this.U != null && this.U.d(event)) {
                return true;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("inputpanel_send_click_event", event.name)) {
                if ((event.object instanceof String) && !TextUtils.isEmpty((String) event.object)) {
                    new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.C).d((String) event.object);
                }
                return true;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_toggle_keyboard", event.name)) {
                if (this.z != null) {
                    this.z.showKeyboardOnEditText();
                }
                return true;
            } else if (cp(event)) {
                return true;
            } else {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R("show_or_hide_loading", event.name) || !(event.object instanceof Boolean)) {
                    return false;
                }
                aq(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object), com.pushsdk.a.d, LoadingType.BLACK.name);
                return true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ae  */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment.onCreate(android.os.Bundle):void");
    }

    private void cJ(Message0 message0) {
        List<Message> au;
        if (!com.xunmeng.pinduoduo.chat.foundation.utils.z.r() || message0 == null) {
            return;
        }
        String optString = message0.payload.optString("message_id");
        if (!TextUtils.isEmpty(optString) && (au = au()) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(au) != 0 && TextUtils.equals(optString, ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(au, com.xunmeng.pinduoduo.aop_defensor.l.u(au) - 1)).getMsgId()) && !this.w.c() && this.f != null) {
            HandlerBuilder.getMainHandler(ThreadBiz.Chat).postDelayed("BaseMallChatFragment#messageAddBubbleToBottom", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.bf

                /* renamed from: a  reason: collision with root package name */
                private final BaseMallChatFragment f11502a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11502a.cw();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11502a = this;
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel cu(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void cg() {
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().c(this.C.fragment)) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().d(this.C.fragment, false);
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.o.a().b(this.C.fragment).clear();
        }
        aN();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("BaseMallChatFragment#onLeftClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.bg

            /* renamed from: a  reason: collision with root package name */
            private final BaseMallChatFragment f11503a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11503a.cv();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11503a = this;
            }
        }, 300L);
    }

    @Override // com.xunmeng.pinduoduo.chat.service.chatInfo.c.b
    public void ch(final ChatInfo chatInfo) {
        if (!TextUtils.equals(chatInfo.getMallId(), this.mMallId)) {
            return;
        }
        m.b.a(this).g(bh.f11504a).g(bi.f11505a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(chatInfo) { // from class: com.xunmeng.pinduoduo.chat.mall.base.bj

            /* renamed from: a  reason: collision with root package name */
            private final ChatInfo f11506a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((MallChatViewModel) obj).h(this.f11506a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11506a = chatInfo;
            }
        });
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Z2", "0");
        if (this.e == null) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Z3", "0");
            return;
        }
        ChatMallInfo mallInfo = chatInfo.getMallInfo();
        if (mallInfo == null) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Z4", "0");
            return;
        }
        aj(chatInfo.getFunctionControl());
        cl(mallInfo);
        this.e.setMall_name(mallInfo.getMallName());
        this.e.setMedicineUpdateInfo(new ChatEntity.MedicineUpdateInfo(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(chatInfo).g(bk.f11507a).g(az.f11495a).c(true))));
        this.e.setForward(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(chatInfo).g(ba.f11497a).g(bb.f11498a).c(true)));
        if (chatInfo.getGroupInfo() != null) {
            this.e.setContainsLogistic(chatInfo.getGroupInfo().containsLogistic);
            this.e.setGroupName(chatInfo.getGroupInfo().name);
            this.e.setGroupAvatar(chatInfo.getGroupInfo().avatar);
        }
        if (!TextUtils.isEmpty(chatInfo.getPageTitle())) {
            this.e.setMall_name(chatInfo.getPageTitle());
        }
        PLog.logI("BaseMallChatFragment", "updateChatInfo->updateTitle:" + mallInfo.getMallName(), "0");
        af(Event.obtain("msg_only_head_update_title", null));
        cm(mallInfo);
        if (!TextUtils.equals(this.e.getMall_avatar(), mallInfo.getLogo())) {
            this.e.setMall_avatar(mallInfo.getLogo());
            aU(null, false);
        }
        handleEvent(Event.obtain("enter_page_update_chat_info_refresh", chatInfo));
        mallInfo.setMall_id(chatInfo.getMallId());
        ChatMallTag chatMallTag = mallInfo.getChatMallTag();
        if (chatMallTag == null) {
            return;
        }
        af(Event.obtain("msg_head_update_title_logo", chatMallTag));
        ax();
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.model.MallChatModel.IMessageListChange
    public void onMessageListAdd(List<Message> list, int i) {
        if (!isAdded()) {
            return;
        }
        bf(list, i);
        bl();
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_remove_countdown_5970", true)) {
            bz();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (getActivity() == null || getActivity().isFinishing() || message0 == null) {
            return;
        }
        String str = message0.name;
        PLog.logD("BaseMallChatFragment", "onReceive msg name is: " + str, "0");
        PLog.logD("BaseMallChatFragment", "onReceive msg payload is: " + message0.payload, "0");
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1110595724:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_add_bubble_scroll_to_bottom")) {
                    c = 5;
                    break;
                }
                break;
            case -978754643:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "message_chat_toast_on_ui")) {
                    c = 3;
                    break;
                }
                break;
            case -821042640:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_flow_scroll_to_bottom")) {
                    c = 4;
                    break;
                }
                break;
            case 118086448:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.RECEIVE_ONE_MALL_PUSH)) {
                    c = 0;
                    break;
                }
                break;
            case 643209585:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "system_msg")) {
                    c = 2;
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c != 4) {
                            if (c != 5) {
                                ck(message0);
                            } else {
                                cJ(message0);
                            }
                        } else if (TextUtils.equals(this.mMallId, message0.payload.optString("to")) || TextUtils.equals(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(com.aimi.android.common.auth.b.g(), this.mMallId), message0.payload.optString("to"))) {
                            aB();
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("BaseMallChatFragment#scrollToBottom", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.ax

                                /* renamed from: a  reason: collision with root package name */
                                private final BaseMallChatFragment f11493a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f11493a.cD();
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f11493a = this;
                                }
                            });
                        }
                    } else {
                        al(message0);
                    }
                } else {
                    cj(message0);
                }
            } else if (!com.aimi.android.common.auth.b.K()) {
                finish();
            }
        } else {
            cK(message0);
            if (this.P == 0) {
                cq();
            }
        }
        Y(message0);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (bt()) {
            return;
        }
        if (com.aimi.android.common.auth.b.K()) {
            if (!isHidden()) {
                registerEvent(this.cF);
            }
            aA(this.mMallId, true);
            sendPageChanged(true);
            if (this.y) {
                this.y = false;
                aG();
            }
            this.z.showDraft();
            if (this.cI) {
                am();
            }
        } else {
            finish();
        }
        ThreadPool.getInstance().delayTask(ThreadBiz.Chat, "BaseMallChatFragment#onStart", be.f11501a, 1000L);
        this.cI = true;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (!isHidden()) {
            unRegisterEvent(this.cF);
            aL();
        }
        super.onStop();
        aA(this.mMallId, false);
        if (com.aimi.android.common.auth.b.K() && bj() && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_mark_read_on_stop_5950", false)) {
            aB();
        }
        sendPageChanged(false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YV", "0");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == R.id.pdd_res_0x7f090ff0) {
            return cL().onTouchEvent(motionEvent);
        }
        return false;
    }

    public void cq() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cv() {
        aO();
    }

    public void cr(int i, JSONObject jSONObject) {
    }
}
