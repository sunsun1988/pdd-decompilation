package com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert;

import android.app.Dialog;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.chat.base.lego.ao;
import com.xunmeng.pinduoduo.chat.biz.lego.LegoReportHelper;
import com.xunmeng.pinduoduo.chat.biz.lego.common.ChatLegoFunctionRegister;
import com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.w;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.legoFunction.nh;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class w extends a implements MessageReceiver, com.xunmeng.pinduoduo.chat.base.lego.ao {
    private View V;
    private Context W;
    private BaseProps X;
    private LegoView Y;
    private com.xunmeng.pinduoduo.lego.v8.core.c Z;
    private View aa;
    private View ab;
    private String ac;
    private String ad;
    private String ae;
    private JsonObject af;
    private com.xunmeng.pinduoduo.chat.foundation.legoFunction.a ag;
    private Map<String, c.a<Message>> ah = new HashMap(1);
    private Dialog ai;
    LegoReportHelper.LegoRecord d;
    public Fragment e;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.w$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements c.a<Message> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9518a;
        final /* synthetic */ String b;

        AnonymousClass3(String str, String str2) {
            this.f9518a = str;
            this.b = str2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(String str) {
            w.this.m(str);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Message> list) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Message message = (Message) V.next();
                if (message != null && message.getType() == 31 && message.getLstMessage().getContext() != null && message.getLstMessage().getContext().has("update_type") && message.getLstMessage().getContext().get("update_type").getAsInt() == 3 && !TextUtils.isEmpty(message.getMsgId()) && com.xunmeng.pinduoduo.aop_defensor.l.R(message.getMsgId(), this.f9518a)) {
                    PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat);
                    final String str = this.b;
                    mainHandler.post("ChatLegoMessageBoxAlertView#addRevokeEventListener", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bq

                        /* renamed from: a  reason: collision with root package name */
                        private final w.AnonymousClass3 f9496a;
                        private final String b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f9496a.d(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f9496a = this;
                            this.b = str;
                        }
                    });
                    return;
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.a(this, list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Message> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject I(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void aj(final String str, String str2) {
        HashMap<String, Object> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mProps", this.X);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "rootView", this.V);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mallId", this.ac);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mMsgId", this.ad);
        this.ag = new nh() { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.w.2
            @Override // com.xunmeng.pinduoduo.chat.base.lego.b
            public HashMap<Integer, Integer> l() {
                if (TextUtils.equals(str, "dialog")) {
                    return com.xunmeng.pinduoduo.chat.base.lego.b.b;
                }
                if (TextUtils.equals(str, "page")) {
                    return com.xunmeng.pinduoduo.chat.base.lego.b.c;
                }
                return null;
            }
        };
        if (this.Y != null) {
            new am.a().h(this.Y).k(str2).l(this.ag).m(this).j(this.W).i(this.e).n(hashMap).o().a();
        }
    }

    private void ak() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ab, 0);
    }

    private void al() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.ab, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.ap x(Fragment fragment) {
        if (fragment instanceof com.xunmeng.pinduoduo.chat.base.lego.ap) {
            return (com.xunmeng.pinduoduo.chat.base.lego.ap) fragment;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        cVar.bs(new com.xunmeng.pinduoduo.chat.base.lego.al() { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.w.1
            @Override // com.xunmeng.pinduoduo.chat.base.lego.al, com.xunmeng.pinduoduo.meepo.core.base.Page
            public Fragment l() {
                return w.this.e;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(View view) {
        dispatchEvent(Event.obtain("common_load_fail_retry", null));
    }

    @Override // com.xunmeng.pinduoduo.chat.base.lego.ao
    public void a(final ao.a aVar) {
        if (TextUtils.equals(aVar.f8999a, "function_event_close_half_layer")) {
            U().handleEvent(Event.obtain("common_dialog_close_click", null));
        } else if (TextUtils.equals(aVar.f8999a, "function_event_dialog_form_to_submit")) {
            U().handleEvent(Event.obtain("lego_dialog_form_to_submit", aVar.b));
        } else if (TextUtils.equals(aVar.f8999a, "function_event_dialog_show_loading")) {
            h();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_dialog_hide_loading")) {
            i();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_set_page_context") && (aVar.b instanceof Map)) {
            m.b.a(this.e).g(av.f9474a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.aw

                /* renamed from: a  reason: collision with root package name */
                private final ao.a f9475a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.base.lego.ap) obj).a((Map) this.f9475a.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9475a = aVar;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.a
    public void b(String str, String str2, JsonObject jsonObject, String str3) {
        LegoView legoView;
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aa, 8);
        LegoReportHelper.LegoRecord legoRecord = new LegoReportHelper.LegoRecord("lego_render_take_time", str3);
        try {
            this.ae = str3;
            this.e = (Fragment) m.b.a(this.X).g(au.f9473a).g(bf.f9485a).g(bl.f9491a).b();
            JsonObject jsonObject2 = (JsonObject) m.a.a(this.X).g(bm.f9492a).g(bn.f9493a).g(bo.f9494a).g(bp.f9495a).g(z.f9521a).b();
            String str4 = (String) m.b.a(jsonObject).g(aa.f9453a).g(ab.f9454a).b();
            this.ac = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject2, "mall_id");
            this.ad = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject2, "msg_id");
            if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                MessageCenter.getInstance().register(this, "when_live_load_lego_template_update");
                m.a a2 = m.b.a(com.xunmeng.pinduoduo.chat.api.debug.a.f(str3));
                String str5 = (String) a2.g(ac.f9455a).g(ad.f9456a).g(ae.f9457a).g(af.f9458a).c(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str5)) {
                    str = str5;
                }
                str2 = (String) a2.g(ag.f9459a).g(ah.f9460a).g(ai.f9461a).g(ak.f9463a).c(str2);
                JsonObject jsonObject3 = (JsonObject) a2.g(al.f9464a).g(am.f9465a).c(new JsonObject());
                if (!jsonObject3.entrySet().isEmpty()) {
                    jsonObject.add("apiData", jsonObject3);
                }
            }
            aj(str4, str2);
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = (com.xunmeng.pinduoduo.lego.v8.core.c) m.b.a(this.Y).g(an.f9466a).b();
            this.Z = cVar;
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(cVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.ao

                /* renamed from: a  reason: collision with root package name */
                private final w f9467a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f9467a.B((com.xunmeng.pinduoduo.lego.v8.core.c) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9467a = this;
                }
            });
            final com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            nVar.g("app_chat_scene_message_box_alert_" + str3);
            if (com.xunmeng.pinduoduo.chat.base.c.a.p() && (legoView = this.Y) != null) {
                legoView.setConfig(nVar);
            } else {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.Z, new com.xunmeng.pinduoduo.chat.api.foundation.c(nVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.ap

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.lego.service.n f9468a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.lego.v8.core.c) obj).bt(this.f9468a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9468a = nVar;
                    }
                });
            }
            am(jsonObject);
            this.af = jsonObject;
            LegoView legoView2 = this.Y;
            if (legoView2 != null) {
                legoView2.j(str);
                this.Y.l(jsonObject);
            }
            LegoReportHelper.LegoRecord legoRecord2 = this.d;
            if (legoRecord2 != null) {
                legoRecord2.setValue(legoRecord2.getDiffTime(System.currentTimeMillis()));
                LegoReportHelper.a(this.d);
            }
            legoRecord.setValue(legoRecord.getDiffTime(System.currentTimeMillis()));
            LegoReportHelper.a(legoRecord);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.a
    public void c(String str, Object obj, boolean z) {
        if (z) {
            U().handleEvent(Event.obtain("common_dialog_close_click", null));
        } else {
            ak();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public View f(Context context, View view, BaseProps baseProps) {
        String str;
        this.V = view;
        this.W = context;
        this.X = baseProps;
        Object b = m.a.a(baseProps).g(x.f9519a).g(y.f9520a).b();
        if (b instanceof String) {
            str = b.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        this.d = new LegoReportHelper.LegoRecord("lego_load_take_time", str);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0108, null);
        this.aa = N.findViewById(R.id.pdd_res_0x7f090fc9);
        this.ab = N.findViewById(R.id.pdd_res_0x7f090eba);
        N.findViewById(R.id.pdd_res_0x7f0901e1).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.aj

            /* renamed from: a  reason: collision with root package name */
            private final w f9462a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9462a.N(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9462a = this;
            }
        });
        LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.W, ILegoModuleService.Biz.CHAT, "ChatLegoMessageBoxAlertView");
        this.Y = c;
        ((FrameLayout) N.findViewById(R.id.pdd_res_0x7f09072a)).addView(c, new FrameLayout.LayoutParams(-1, -1));
        return N;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void i() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aa, 8);
    }

    public void j() {
        View view = this.V;
        if (view != null) {
            view.setBackgroundColor(-1);
        }
    }

    public void k(boolean z, int i) {
        Parser.Node node = (Parser.Node) m.b.a(this.ag).g(aq.f9469a).b();
        if (node != null && this.Y != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                jSONObject.put("height", ScreenUtil.px2dip(i));
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072RI\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jSONObject));
                this.Y.getLegoContext().cf().k(node, jSONObject);
            } catch (Exception e) {
                PLog.e("ChatLegoMessageBoxAlertView", e);
            }
        }
    }

    public void m(final String str) {
        FragmentActivity activity = this.e.getActivity();
        List<PageStack> a2 = com.xunmeng.pinduoduo.api_router.a.a.a().a();
        if (activity != null && com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 0 && ((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, com.xunmeng.pinduoduo.aop_defensor.l.u(a2) - 1)).page_hash == com.xunmeng.pinduoduo.aop_defensor.l.q(activity)) {
            StandardDialog create = AlertDialogHelper.build(this.W).content("消息已被撤回").onCancel(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bi

                /* renamed from: a  reason: collision with root package name */
                private final w f9488a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9488a.p(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9488a = this;
                    this.b = str;
                }
            }).canceledOnTouchOutside(false).cancel("确定").showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bj

                /* renamed from: a  reason: collision with root package name */
                private final w f9489a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9489a.o(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9489a = this;
                    this.b = str;
                }
            }).create();
            this.ai = create;
            create.show();
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (TextUtils.equals(message0.name, "when_live_load_lego_template_update")) {
            new ChatLegoFunctionRegister().X(this.Y, message0, this.ae, this.af);
        }
    }

    private void am(JsonObject jsonObject) {
        final String str = (String) m.b.a(jsonObject).g(ax.f9476a).g(ay.f9477a).g(az.f9478a).g(ba.f9480a).c(com.pushsdk.a.d);
        String str2 = (String) m.b.a(jsonObject).g(bb.f9481a).g(bc.f9482a).g(bd.f9483a).g(be.f9484a).c(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            final AnonymousClass3 anonymousClass3 = new AnonymousClass3(str2, str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.ah, str, anonymousClass3);
            m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bg

                /* renamed from: a  reason: collision with root package name */
                private final String f9486a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x b;
                    b = ((com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a) obj).b(this.f9486a);
                    return b;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9486a = str;
                }
            }).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(anonymousClass3) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bh

                /* renamed from: a  reason: collision with root package name */
                private final c.a f9487a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x) obj).h(this.f9487a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9487a = anonymousClass3;
                }
            });
        }
    }

    private void an(final String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(str)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.bk

            /* renamed from: a  reason: collision with root package name */
            private final String f9490a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Integer valueOf;
                valueOf = Integer.valueOf(((ISDKOpenPoint) obj).getChatTypeId(this.f9490a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9490a = str;
            }
        }).c(-1)) != 10) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.a.a.g("pdd_moments_chat_new");
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public void g() {
        super.g();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.Z;
        if (cVar != null) {
            cVar.bT();
        }
        String str = (String) m.b.a(this.ag).g(ar.f9470a).b();
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.chat.biz.multiMedia.a.a.a().c(str);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.ah) > 0) {
            PLog.logI("ChatLegoMessageBoxAlertView", "eventListenerMap: " + this.ah.toString(), "0");
            for (final Map.Entry<String, c.a<Message>> entry : this.ah.entrySet()) {
                m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a()).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(entry) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.as

                    /* renamed from: a  reason: collision with root package name */
                    private final Map.Entry f9471a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x b;
                        b = ((com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a) obj).b((String) this.f9471a.getKey());
                        return b;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9471a = entry;
                    }
                }).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(entry) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert.at

                    /* renamed from: a  reason: collision with root package name */
                    private final Map.Entry f9472a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x) obj).i((c.a) this.f9472a.getValue());
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9472a = entry;
                    }
                });
            }
        }
        Dialog dialog = this.ai;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void h() {
        al();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.aa, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(String str, View view) {
        an(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(String str, View view) {
        an(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ForwardProps J(Object obj) {
        return (ForwardProps) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Fragment L(Object obj) {
        return (Fragment) obj;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public void l() {
        super.l();
    }
}
