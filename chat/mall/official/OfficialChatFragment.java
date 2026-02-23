package com.xunmeng.pinduoduo.chat.mall.official;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.bean.OfficialCommentServerStatus;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.foundation.utils.aa;
import com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment;
import com.xunmeng.pinduoduo.chat.mall.official.component.OfficialAnnouncementComponent;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatMallInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CustomerServiceEntranceInfo;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ServiceCountDownEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OfficialChatFragment extends BaseMallChatFragment {
    private Message db;
    @EventTrackInfo(key = "page_name", value = "talk")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "10041")
    private String pageSn;
    @EventTrackInfo(key = "mall_id", value = com.pushsdk.a.d)
    private String trackMallId;
    private List<String> cZ = new ArrayList(16);
    private List<String> da = new ArrayList(16);
    private aa dc = aa.f11352a;
    private boolean dd = false;
    private ScheduledFuture de = null;
    private ScheduledFuture df = null;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 extends NetworkWrapV2.a<JsonObject> {
        AnonymousClass5(Class cls) {
            super(cls);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: f */
        public void a(NetworkWrapV2.b bVar, JsonObject jsonObject) {
            PLog.logI("OfficialChatFragment", "getUserQueueProgressV2 response: " + jsonObject, "0");
            if (bVar == null && jsonObject != null) {
                OfficialChatFragment.this.bc(jsonObject);
                OfficialChatFragment.this.dd = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(q.f11826a).g(r.f11827a).c(false));
                if (OfficialChatFragment.this.dd) {
                    OfficialChatFragment.this.dk(2);
                    return;
                }
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zo", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dk(int i) {
        if (i != 1) {
            if (i == 2 && this.df == null) {
                this.df = this.dc.b(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.official.h

                    /* renamed from: a  reason: collision with root package name */
                    private final OfficialChatFragment f11818a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11818a.cI();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11818a = this;
                    }
                }, 0L, com.xunmeng.pinduoduo.deprecated.chat.a.a.d(), TimeUnit.SECONDS);
            }
        } else if (this.de == null) {
            this.de = this.dc.b(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.official.g

                /* renamed from: a  reason: collision with root package name */
                private final OfficialChatFragment f11817a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11817a.cq();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11817a = this;
                }
            }, 0L, 60L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject cR(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void dh(Message0 message0) {
        String optString = message0.payload.optString(CommentInfo.CARD_COMMENT);
        String optString2 = message0.payload.optString("msg_id");
        message0.payload.optString("note_msg_id");
        String optString3 = message0.payload.optString("server_status");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(bs().getMessageList());
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            final Message message = (Message) V.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(message.getLstMessage().getMsg_id(), optString2)) {
                if (message.getLstMessage().getType() == 50) {
                    OfficialCommentServerStatus officialCommentServerStatus = (OfficialCommentServerStatus) com.xunmeng.pinduoduo.chat.api.foundation.f.a(optString3, OfficialCommentServerStatus.class);
                    if (officialCommentServerStatus == null) {
                        return;
                    }
                    message.getLstMessage().setInfo(officialCommentServerStatus.info);
                    message.getLstMessage().setSubState(officialCommentServerStatus.sub_state);
                } else {
                    CommentInfo commentInfo = (CommentInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.d(message.getLstMessage().getInfo(), CommentInfo.class);
                    commentInfo.setIs_display(false);
                    commentInfo.setActionType(3);
                    commentInfo.setIsHideNote(1);
                    message.getLstMessage().setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(commentInfo), JsonObject.class));
                }
                com.xunmeng.pinduoduo.chat.sync.a.a.b().c(new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.mall.official.n

                    /* renamed from: a  reason: collision with root package name */
                    private final OfficialChatFragment f11824a;
                    private final Message b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11824a.cN(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11824a = this;
                        this.b = message;
                    }
                });
            }
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_comment_duplicated_5060", true)) {
            di(optString, optString2);
        }
    }

    private void dj() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mall_id", this.mMallId);
        NetworkWrapV2.b("/api/cusco/queue/get_queue_processing_status", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new AnonymousClass5(JsonObject.class));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p ae() {
        return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.2
            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o b() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.2.2
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.o
                    public AbsUIComponent f() {
                        return new OfficialAnnouncementComponent();
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r c() {
                return new com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.2.3
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean c() {
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r
                    public boolean h() {
                        return false;
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public s e() {
                return new s() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.2.1
                    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.s
                    public List<AbsUIComponent> b() {
                        return new ArrayList();
                    }
                };
            }

            @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.p
            public com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.q d() {
                return null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bw() {
        this.j.sendCmd(this.mMallId, "unlock_order");
        this.j.sendCmd(this.mMallId, "get_pre_push_msg");
        super.bw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bx() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZV", "0");
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "OfficialChatFragment#loadMessageInit", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.4
            @Override // java.lang.Runnable
            public void run() {
                OfficialChatFragment.this.j.sendCommonManualEntrance(OfficialChatFragment.this.mMallId);
            }
        });
        this.k.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bz() {
        Message message = this.db;
        if (message != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zx\u0005\u0007%s", "0", message.getMsgId());
            bs().deleteMessageList(Collections.singletonList(this.db));
            this.db = null;
        }
    }

    public void cE(Message0 message0) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007301", "0");
        if (!TextUtils.equals(this.mMallId, com.xunmeng.pinduoduo.chat.base.c.r.a())) {
            return;
        }
        String optString = message0.payload.optString("result");
        String optString2 = message0.payload.optString("need_push", "false");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", optString) && com.xunmeng.pinduoduo.aop_defensor.l.R("true", optString2)) {
            CustomerServiceEntranceInfo customerServiceEntranceInfo = (CustomerServiceEntranceInfo) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message0.payload.toString(), CustomerServiceEntranceInfo.class);
            PLog.logI("OfficialChatFragment", "onReceiveManualEntrance btn size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(customerServiceEntranceInfo.getBtnList()), "0");
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(customerServiceEntranceInfo.getBtnList()) < 3) {
                return;
            }
            this.v.addItem(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(bn(-5, message0.payload.toString()), 1)));
        }
    }

    public void cF() {
        if (com.xunmeng.pinduoduo.deprecated.chat.a.a.f(this.mMallId)) {
            dj();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cI() {
        if (this.dd) {
            cF();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cL(NetworkWrap.b bVar, JsonObject jsonObject) {
        if (jsonObject != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730q\u0005\u0007%s", "0", jsonObject.toString());
            if (jsonObject.has("response") && com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "success")) {
                bd(com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "status"));
                dk(1);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected void ck(final Message0 message0) {
        char c;
        String str = message0.name;
        PLog.logD("OfficialChatFragment", "onReceive msg name is: " + str, "0");
        PLog.logD("OfficialChatFragment", "onReceive msg payload is: " + message0.payload, "0");
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -1151217964:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "user_queue_status")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1080103996:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "get_common_manual_entrance")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 771879543:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "mallCommentStatusChanged")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1623159658:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_flow_notify_dataset_changed")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        m.b.a(this.k).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(message0) { // from class: com.xunmeng.pinduoduo.chat.mall.official.m

                            /* renamed from: a  reason: collision with root package name */
                            private final Message0 f11823a;

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                            public void accept(Object obj) {
                                ((com.xunmeng.pinduoduo.chat.mall.base.component.a.a.a) obj).e(this.f11823a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f11823a = message0;
                            }
                        });
                        return;
                    } else {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("OfficialChatFragment#receiveMessage", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.official.l

                            /* renamed from: a  reason: collision with root package name */
                            private final OfficialChatFragment f11822a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f11822a.ax();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f11822a = this;
                            }
                        });
                        return;
                    }
                }
                JSONObject jSONObject = message0.payload;
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("ok", jSONObject.optString("result"))) {
                    bd(jSONObject.optInt("status"));
                    dk(1);
                    return;
                }
                return;
            }
            dh(message0);
            return;
        }
        cE(message0);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected void cn(JSONObject jSONObject, int i, JSONObject jSONObject2) {
        if (jSONObject2 != null && i == 23) {
            String optString = jSONObject2.optString("mall_id", com.pushsdk.a.d);
            String optString2 = jSONObject.optString("msg_id");
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(optString, this.mMallId)) {
                return;
            }
            dg(jSONObject2, optString2);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected boolean co(Message message) {
        if (message != null) {
            return message.equals(this.db);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cr(int i, JSONObject jSONObject) {
        if (i == 21 && jSONObject != null) {
            PLog.logI("OfficialChatFragment", "handle queue hint system msg, data is: " + jSONObject, "0");
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jSONObject.toString(), JsonObject.class);
            if (TextUtils.equals((String) m.b.a(jsonObject).g(c.f11801a).g(d.f11814a).b(), this.mMallId)) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(e.f11815a).g(f.f11816a).c(false))) {
                    this.dd = true;
                }
                bc(jsonObject);
                dk(2);
            }
        }
    }

    private void dg(JSONObject jSONObject, String str) {
        ServiceCountDownEntity serviceCountDownEntity = (ServiceCountDownEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jSONObject.toString(), ServiceCountDownEntity.class);
        if (serviceCountDownEntity != null) {
            if (serviceCountDownEntity.getPopCountDown() != 1) {
                bz();
                return;
            }
            LstMessage bn = bn(-7, com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                bn.setMsg_id(str);
            }
            bn.setInfo((JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(serviceCountDownEntity), JsonObject.class));
            Message a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(bn, 1));
            bs().addItem(a2);
            this.db = a2;
        }
    }

    private void di(final String str, final String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "OfficialChatFragment#addTextMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.3
            @Override // java.lang.Runnable
            public void run() {
                LstMessage bn = OfficialChatFragment.this.bn(0, str);
                bn.setMsg_id(str2);
                Message a2 = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.f.a(com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.g.c(bn, 1));
                ((MMessage) a2).setCmd("send_message");
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(OfficialChatFragment.this.B).y(null, a2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bA() {
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(bp()) - 1; u >= 0; u--) {
            LstMessage lstMessage = ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(bp(), u)).getLstMessage();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), lstMessage.getFrom().getUid()) && !lstMessage.isIgnoreMessage()) {
                if (lstMessage.getIdentity() != 2) {
                    af(Event.obtain("input_panel_set_hint_when_empty", ImString.get(R.string.app_chat_identity_robot_edit_hint)));
                    return;
                } else {
                    af(Event.obtain("input_panel_set_hint_when_empty", ImString.get(R.string.app_chat_identity_human_edit_hint)));
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment
    public void bv() {
        super.bv();
        this.cZ.add("mallCommentStatusChanged");
        this.da.add("get_common_manual_entrance");
        registerEvent(this.cZ);
        registerEvent(this.da);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.d
    public void cG(View view, Message message, int i) {
        com.xunmeng.pinduoduo.chat.chatBiz.a.k.a(this);
        com.xunmeng.pinduoduo.chat.foundation.utils.d.i(getContext(), this.mMallId, 911702, i);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.b
    public void cH() {
        EventTrackSafetyUtils.with(getContext()).pageElSn(911749).appendSafely("mall_id", this.mMallId).click().track();
        com.xunmeng.pinduoduo.router.e.j(getContext(), com.xunmeng.pinduoduo.chat.foundation.utils.n.n());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cM() {
        cq();
        cF();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cN(Message message) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.B).t(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    public void cq() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), this.mMallId)) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_request_queue_status_5280", true)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("mall_id", this.mMallId);
                com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.a("user_queue_status", jsonObject, JsonObject.class, new a.InterfaceC0543a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.official.p
                    private final OfficialChatFragment b;

                    @Override // com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.InterfaceC0543a
                    public void a(NetworkWrap.b bVar, Object obj) {
                        this.b.cL(bVar, (JsonObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cmd", "user_queue_status");
                jSONObject.put("mall_id", this.mMallId);
                com.xunmeng.pinduoduo.chat.mallsdk.httpCall.b.a.a(jSONObject);
            } catch (Exception e) {
                PLog.logE("OfficialChatFragment", Log.getStackTraceString(e), "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.trackMallId = this.mMallId;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zq", "0");
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_official_support_page_sn_630", true)) {
            try {
                final String str = (String) m.b.a(getForwardProps()).g(a.f11799a).g(b.f11800a).g(i.f11819a).g(j.f11820a).b();
                List list = (List) com.xunmeng.pinduoduo.chat.api.foundation.f.b(com.xunmeng.pinduoduo.apollo.a.l().y("chat.official_chat_support_page_sn", com.pushsdk.a.d), new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.chat.mall.official.OfficialChatFragment.1
                }.getType());
                if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.chat.base.c.b.b(list) && com.xunmeng.pinduoduo.chat.base.c.b.b(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(str) { // from class: com.xunmeng.pinduoduo.chat.mall.official.k

                    /* renamed from: a  reason: collision with root package name */
                    private final String f11821a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        boolean equals;
                        equals = TextUtils.equals((String) obj, this.f11821a);
                        return equals;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11821a = str;
                    }
                }).k())) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("refer_page_sn", str);
                    ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).o(33).p(str).B(hashMap).F());
                    if (NewAppConfig.c()) {
                        ToastUtil.showCustomToast("该页面不支持跳转到平台客服，请提交omega审批");
                        finish();
                    }
                }
            } catch (Exception e) {
                PLog.logE("OfficialChatFragment", "onCreate parse refer page sn error: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.dc.c(this.de);
        this.dc.c(this.df);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.AbsMallChatFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bt()) {
            return;
        }
        if (isAdded()) {
            t.a(90465, 18, 1);
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("AbsMallChatFragment#initBottomContainer", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.official.o

            /* renamed from: a  reason: collision with root package name */
            private final OfficialChatFragment f11825a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11825a.cM();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11825a = this;
            }
        }, 500L);
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected void cl(ChatMallInfo chatMallInfo) {
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected void cm(ChatMallInfo chatMallInfo) {
    }

    @Override // com.xunmeng.pinduoduo.chat.mall.base.BaseMallChatFragment
    protected boolean cp(Event event) {
        return false;
    }
}
