package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.CheckClickActionRequest;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.CheckClickActionResult;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends ClickAction {
    private static final Map<Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a>, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.ad> j = new BaseClickAction$2();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends NetworkWrap.a<CheckClickActionResult> {
        final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.a.c e;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a f;
        final /* synthetic */ ClickAction g;
        final /* synthetic */ Message h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, ClickAction clickAction, Message message) {
            super(cls);
            this.e = cVar;
            this.f = aVar;
            this.g = clickAction;
            this.h = message;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: i */
        public void a(NetworkWrap.b bVar, CheckClickActionResult checkClickActionResult) {
            String string;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.e, l.f9981a);
            if (bVar == null && checkClickActionResult != null) {
                PLog.logI("BaseClickAction", "result: " + checkClickActionResult.toString(), "0");
                String str = (String) m.b.a(checkClickActionResult).g(p.f9985a).c(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str)) {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_click_action_callback_toast_params_6460", true)) {
                        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(checkClickActionResult).g(q.f9986a).g(r.f9987a).g(s.f9988a).c(false))) {
                            ToastUtil.showCustomToast(str);
                        } else {
                            ToastUtil.showActivityToast(this.f.f(), str);
                        }
                    } else {
                        ToastUtil.showActivityToast(this.f.f(), str);
                    }
                }
                m.a g = m.b.a(checkClickActionResult).g(t.f9989a);
                final ClickAction clickAction = this.g;
                final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar = this.f;
                final Message message = this.h;
                g.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(clickAction, aVar, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.u

                    /* renamed from: a  reason: collision with root package name */
                    private final ClickAction f9990a;
                    private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a b;
                    private final Message c;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        e.AnonymousClass1.n(this.f9990a, this.b, this.c, (Boolean) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9990a = clickAction;
                        this.b = aVar;
                        this.c = message;
                    }
                });
                m.a g2 = m.b.a(checkClickActionResult).g(v.f9991a);
                final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar2 = this.f;
                final Message message2 = this.h;
                g2.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar2, message2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.w

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a f9992a;
                    private final Message b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        e.f((ClickAction) obj, this.f9992a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9992a = aVar2;
                        this.b = message2;
                    }
                });
                m.a g3 = m.b.a(checkClickActionResult).g(n.f9983a);
                final Message message3 = this.h;
                final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar3 = this.f;
                g3.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(message3, aVar3) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.o

                    /* renamed from: a  reason: collision with root package name */
                    private final Message f9984a;
                    private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        e.AnonymousClass1.j(this.f9984a, this.b, (JsonObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9984a = message3;
                        this.b = aVar3;
                    }
                });
                return;
            }
            if (NewAppConfig.debuggable()) {
                string = (String) m.b.a(bVar).g(m.f9982a).c(ImString.getString((int) R.string.app_chat_like_network_error));
            } else {
                string = ImString.getString((int) R.string.app_chat_like_network_error);
            }
            ToastUtil.showActivityToast(this.f.f(), string);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072UL", "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void j(Message message, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, JsonObject jsonObject) {
            JsonObject e = e.e(jsonObject, message);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072V7\u0005\u0007%s\u0005\u0007%s", "0", message.getMsgId(), e.toString());
            LstMessage lstMessage = message.getLstMessage();
            if (e.d(jsonObject, message)) {
                e = com.xunmeng.pinduoduo.chat.api.foundation.f.i(message.getLstMessage().getInfo(), e);
            }
            lstMessage.setInfo(e);
            String str = null;
            if (jsonObject.has(LiveChatRichSpan.CONTENT_TYPE_CONTENT)) {
                str = jsonObject.get(LiveChatRichSpan.CONTENT_TYPE_CONTENT).getAsString();
            }
            if (!TextUtils.isEmpty(str)) {
                lstMessage.setContent(str);
            }
            String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "sub_state");
            if (!TextUtils.isEmpty(j)) {
                lstMessage.setSubState(j);
            }
            message.setLstMessage(lstMessage);
            aVar.i(message);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void n(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message, Boolean bool) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                e.f(clickAction, aVar, message);
            }
        }
    }

    private static boolean l(e eVar, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        try {
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.ad adVar = (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.ad) com.xunmeng.pinduoduo.aop_defensor.l.h(j, aVar.getClass());
            if (adVar == null) {
                return false;
            }
            return adVar.a(eVar, aVar, message);
        } catch (Exception e) {
            PLog.logE("BaseClickAction", Log.getStackTraceString(e), "0");
            return false;
        }
    }

    public static boolean d(JsonObject jsonObject, Message message) {
        boolean z;
        if (jsonObject.has("info") && jsonObject.has("sub_state")) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            m(message);
        }
        return z;
    }

    public static JsonObject e(JsonObject jsonObject, Message message) {
        if (jsonObject.has("info") && jsonObject.has("sub_state")) {
            return jsonObject.getAsJsonObject("info");
        }
        m(message);
        return jsonObject;
    }

    public static void f(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        PLog.logI("BaseClickAction", "execute click action " + clickAction.toString(), "0");
        e b = com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b(clickAction);
        if (!l(b, aVar, message)) {
            b.b(aVar, message);
        }
        if (b.getActionId() != -1 && (aVar instanceof com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b)) {
            NewEventTrackerUtils.with(aVar.e()).pageElSn(44999).append("type", b.getActionId()).click().track();
        }
    }

    private static void m(Message message) {
        if (!AbTest.isTrue("ab_chat_enable_click_action_report_6650", true)) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.t.b(90465, 100);
    }

    public static void c(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        k(clickAction, aVar, message);
        if (!TextUtils.isEmpty(clickAction.getButtonId()) && message != null) {
            com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = null;
            if (aVar.f9893a instanceof PDDFragment) {
                cVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.c((PDDFragment) aVar.f9893a);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072UT\u0005\u0007%s", "0", clickAction.getButtonId());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(CheckClickActionResult.class, cVar, aVar, clickAction, message);
            CheckClickActionRequest checkClickActionRequest = new CheckClickActionRequest();
            checkClickActionRequest.chat_type_id = aVar.h();
            if (aVar instanceof com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d) {
                checkClickActionRequest.target_uid = ((com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d) aVar).l;
            } else {
                checkClickActionRequest.target_uid = message.getLstMessage().getMallId();
            }
            checkClickActionRequest.msg_id = message.getMsgId();
            checkClickActionRequest.button_id = clickAction.getButtonId();
            checkClickActionRequest.client_status = new JsonObject();
            if (message.getLstMessage().getInfo() != null) {
                checkClickActionRequest.client_status.add("info", message.getLstMessage().getInfo());
            }
            if (message.getLstMessage().getSubState() != null) {
                checkClickActionRequest.client_status.addProperty("sub_state", message.getLstMessage().getSubState());
            }
            checkClickActionRequest.form_params = clickAction.getFormParams();
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(cVar, f.f9975a);
            HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
            com.xunmeng.pinduoduo.aop_defensor.l.K(b, "install-token", DeviceUtil.getUUID(aVar.e()));
            NetworkWrap.e("/api/rainbow/message/callback", com.xunmeng.pinduoduo.chat.api.foundation.f.e(checkClickActionRequest), b, anonymousClass1);
            return;
        }
        f(clickAction, aVar, message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(EventTrackSafetyUtils.Builder builder, LstMessage lstMessage) {
        builder.append("peer_id", lstMessage.getPeerId());
        builder.append("msg_id", lstMessage.getMsg_id());
        builder.append("template_name", lstMessage.getTemplateName());
        builder.append("source_id", lstMessage.getSourceId());
        builder.append("sub_state", lstMessage.getSubState());
    }

    private static void k(ClickAction clickAction, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(clickAction.getTraceId()).g(g.f9976a).c(0));
        if (b == 0) {
            return;
        }
        final EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(aVar.e()).pageElSn(b);
        m.b.a(message).g(h.f9977a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(pageElSn) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.i

            /* renamed from: a  reason: collision with root package name */
            private final EventTrackSafetyUtils.Builder f9978a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                e.i(this.f9978a, (LstMessage) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9978a = pageElSn;
            }
        });
        m.b.a(clickAction.getTraceContext()).g(j.f9979a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(pageElSn) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.k

            /* renamed from: a  reason: collision with root package name */
            private final EventTrackSafetyUtils.Builder f9980a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9980a.append("context", (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9980a = pageElSn;
            }
        });
        pageElSn.click().track();
    }

    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        ToastUtil.showActivityToast(aVar.f(), ImString.getString((int) R.string.chat_update_app_action_not_support), 17);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        return false;
    }
}
