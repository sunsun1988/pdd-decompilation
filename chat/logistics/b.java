package com.xunmeng.pinduoduo.chat.logistics;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.q;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.logistics.b;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ServiceCountDownEntity;
import com.xunmeng.pinduoduo.deprecated.chat.response.UiLayoutResponse;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f11413a;
    public com.xunmeng.pinduoduo.chat.logistics.a b;
    public String c;
    private LogisticsChatProps r;
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a s = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.c
        private final b b;

        @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a
        public void a(JsonObject jsonObject) {
            this.b.q(jsonObject);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private a t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.logistics.b$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends NetworkWrap.a<JsonObject> {
        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: f */
        public void a(NetworkWrap.b bVar, JsonObject jsonObject) {
            JsonObject jsonObject2;
            Object[] objArr = new Object[1];
            if (jsonObject == null) {
                jsonObject2 = com.pushsdk.a.d;
            } else {
                jsonObject2 = jsonObject;
            }
            objArr[0] = jsonObject2;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072YY\u0005\u0007%s", "0", objArr);
            if (jsonObject != null) {
                b.this.b.c((LogisticsChatProps) com.xunmeng.pinduoduo.chat.api.foundation.f.a(jsonObject.toString(), LogisticsChatProps.class));
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "LogisticsChatPresenter#requestData", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.l

                    /* renamed from: a  reason: collision with root package name */
                    private final b.AnonymousClass1 f11424a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11424a.g();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11424a = this;
                    }
                });
            }
        }

        AnonymousClass1(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g() {
            b.this.e(Event.obtain("msg_flow_notify_dataset_changed", null));
            b.this.e(Event.obtain("msg_flow_sroll_to_bottom", null));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements c.a<Message> {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean d(Message message) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(b.this.f11413a.uid, message.getCid(b.this.f11413a.selfUserId));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(List list) {
            b.this.g(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.n

                /* renamed from: a  reason: collision with root package name */
                private final b.a f11426a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f11426a.d((Message) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11426a = this;
                }
            }).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.o

                /* renamed from: a  reason: collision with root package name */
                private final b.a f11427a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f11427a.c((Message) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11427a = this;
                }
            }).k());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean c(Message message) {
            if (message.getFrom() != null && TextUtils.equals(message.getFrom(), b.this.f11413a.uid)) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(final List<Message> list) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "LogisticsChatPresenter#onAdd", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.logistics.m

                /* renamed from: a  reason: collision with root package name */
                private final b.a f11425a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11425a.b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11425a = this;
                    this.b = list;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.c(this, list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void q(JsonObject jsonObject) {
        if (jsonObject != null && jsonObject.has("type")) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yw\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            JsonElement jsonElement = jsonObject.get("type");
            JsonObject asJsonObject = jsonObject.getAsJsonObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (jsonElement.isJsonPrimitive() && asJsonObject != null) {
                int asInt = jsonElement.getAsInt();
                if (v(asJsonObject)) {
                    if (asInt == 27) {
                        final UiLayoutResponse.UI ui = (UiLayoutResponse.UI) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject, UiLayoutResponse.UI.class);
                        if (ui != null && ui.getBottom_button() != null) {
                            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "LogisticsChatPresenter#handleMessagePush", new Runnable(this, ui) { // from class: com.xunmeng.pinduoduo.chat.logistics.d

                                /* renamed from: a  reason: collision with root package name */
                                private final b f11415a;
                                private final UiLayoutResponse.UI b;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f11415a.p(this.b);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f11415a = this;
                                    this.b = ui;
                                }
                            });
                        }
                    } else if (asInt == 23) {
                        final ServiceCountDownEntity serviceCountDownEntity = (ServiceCountDownEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(asJsonObject.toString(), ServiceCountDownEntity.class);
                        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.b, new com.xunmeng.pinduoduo.chat.api.foundation.c(serviceCountDownEntity) { // from class: com.xunmeng.pinduoduo.chat.logistics.e

                            /* renamed from: a  reason: collision with root package name */
                            private final ServiceCountDownEntity f11416a;

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                            public void accept(Object obj) {
                                ((a) obj).d(this.f11416a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f11416a = serviceCountDownEntity;
                            }
                        });
                    }
                }
            }
        }
    }

    private boolean v(JsonObject jsonObject) {
        LogisticsChatProps logisticsChatProps;
        if (jsonObject.has("conv_id") && jsonObject.has("chat_type_id") && (logisticsChatProps = this.r) != null && TextUtils.equals(logisticsChatProps.logisticsId, jsonObject.get("conv_id").getAsString()) && jsonObject.get("chat_type_id").getAsInt() == 12) {
            return true;
        }
        return false;
    }

    private void w(String str, Map<String, String> map, String str2, String str3, String str4, int i) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("order_sn", str4);
        jsonObject.addProperty("logistics_id", str3);
        jsonObject.addProperty(Consts.PAGE_SOURCE, str);
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str2, JsonObject.class);
        if (jsonObject2 == null) {
            jsonObject2 = new JsonObject();
        }
        if (jsonObject2 != null && map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jsonObject2.addProperty(entry.getKey(), entry.getValue());
            }
            jsonObject.add("refer_page_context", jsonObject2);
        }
        if (i > 0) {
            jsonObject.addProperty("consultation_type", Integer.valueOf(i));
        }
        NetworkWrap.c("/api/artery/session/start_logistics_consultation", jsonObject, new AnonymousClass1(JsonObject.class));
    }

    private String x(String str, boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(q.b(str, "_"));
        String str2 = com.pushsdk.a.d;
        while (V.hasNext()) {
            String str3 = (String) V.next();
            if (TextUtils.isDigitsOnly(str3)) {
                if (TextUtils.isEmpty(str2)) {
                    if (!z) {
                        return y(str3);
                    }
                    return str3;
                }
                return str2;
            } else if (TextUtils.isEmpty(str2)) {
                str2 = str3;
            } else {
                str2 = str2 + "_" + str3;
            }
        }
        return str2;
    }

    public void d() {
        if (this.s != null) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().k(3, this.s);
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.f11413a.identifier).i(this.t);
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "LogisticsChatPresenter#onDestroy", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.f

            /* renamed from: a  reason: collision with root package name */
            private final b f11417a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11417a.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11417a = this;
            }
        });
    }

    public void e(final Event event) {
        m.a.a(this.b).g(g.f11418a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(event) { // from class: com.xunmeng.pinduoduo.chat.logistics.h

            /* renamed from: a  reason: collision with root package name */
            private final Event f11419a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((AbsUIComponent) obj).dispatchSingleEvent(this.f11419a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11419a = event;
            }
        });
    }

    public void f(Bundle bundle, Context context) {
        ForwardProps forwardProps;
        if (bundle != null && bundle.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class);
            String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "logistics_id");
            String j2 = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "context");
            String j3 = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "order_sn");
            this.c = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "back_url");
            int q = com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "consultation_type");
            Map<String, String> map = null;
            if (context instanceof com.aimi.android.common.interfaces.c) {
                map = ((com.aimi.android.common.interfaces.c) context).getReferPageContext();
            }
            w(i(true, context), map, j2, j, j3, q);
        }
    }

    public void h(LogisticsChatProps logisticsChatProps) {
        if (logisticsChatProps == null) {
            return;
        }
        this.r = logisticsChatProps;
    }

    public String i(boolean z, Context context) {
        if (context instanceof com.aimi.android.common.interfaces.c) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) context).getReferPageContext(), "refer_page_id");
            if (!TextUtils.isEmpty(str) && str.contains("_")) {
                return x(str, z);
            }
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(int i) {
        this.b.e(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(UiLayoutResponse.UI ui) {
        e(Event.obtain("input_panel_refresh_top_action_list", ui));
    }

    public b(MsgPageProps msgPageProps, com.xunmeng.pinduoduo.chat.logistics.a aVar) {
        this.f11413a = msgPageProps;
        this.b = aVar;
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().j(3, this.s);
        this.t = new a();
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.f11413a.identifier).h(this.t);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String y(String str) {
        char c;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case 46730196:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10014")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 46730262:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10038")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 46730263:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10039")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 46730290:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10045")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 46730292:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10047")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 46730317:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "10051")) {
                    c = 5;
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
                        if (c != 4) {
                            if (c != 5) {
                                return com.pushsdk.a.d;
                            }
                            return "new_chat_list";
                        }
                        return "express_complaint";
                    }
                    return "complaint_detail";
                }
                return "order_detail";
            }
            return "goods_detail";
        }
        return "mall";
    }

    public void g(List<Message> list) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.i

            /* renamed from: a  reason: collision with root package name */
            private final b f11421a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11421a.j((Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11421a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Message message) {
        LogisticsMessage logisticsMessage = (LogisticsMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), LogisticsMessage.class);
        if (logisticsMessage != null) {
            final int sessionStatus = logisticsMessage.getSessionStatus();
            LogisticsChatProps logisticsChatProps = this.r;
            if (logisticsChatProps == null || logisticsChatProps.sessionStatus != sessionStatus) {
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "LogisticsChatPresenter#refreshSessionStatus", new Runnable(this, sessionStatus) { // from class: com.xunmeng.pinduoduo.chat.logistics.j

                    /* renamed from: a  reason: collision with root package name */
                    private final b f11422a;
                    private final int b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11422a.k(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11422a = this;
                        this.b = sessionStatus;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f11413a.identifier).k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.logistics.k

            /* renamed from: a  reason: collision with root package name */
            private final b f11423a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11423a.n((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11423a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(Conversation conversation) {
        if (!TextUtils.equals(conversation.getUid(), this.f11413a.uid)) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f11413a.identifier).u(conversation.getUid());
        }
    }
}
