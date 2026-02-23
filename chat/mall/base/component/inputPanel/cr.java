package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.k;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatPureLegoView;
import com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.cr;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class cr {
    private MsgPageProps q;
    private ViewGroup r;
    private String s;
    private Context t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.cr$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends k.a<JsonObject> {
        AnonymousClass1(Class cls) {
            super(cls);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.k.a
        /* renamed from: c */
        public void a(k.b bVar, JsonObject jsonObject) {
            boolean m = com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "success");
            final JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject, "result");
            if (m && g != null) {
                ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MallInputPanelTopLegoView#showTopLego", new Runnable(this, g) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.dk

                    /* renamed from: a  reason: collision with root package name */
                    private final cr.AnonymousClass1 f11641a;
                    private final JsonObject b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11641a.d(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11641a = this;
                        this.b = g;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(JsonObject jsonObject) {
            cr.this.b(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(PDDFragment pDDFragment) {
        if (pDDFragment instanceof com.xunmeng.pinduoduo.deprecated.chat.b) {
            ((com.xunmeng.pinduoduo.deprecated.chat.b) pDDFragment).aX();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject n(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void p() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mall_id", this.s);
        com.xunmeng.pinduoduo.chat.api.foundation.k.c("/api/azeroth/high_value/query_permanent_bar", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new AnonymousClass1(JsonObject.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void l(JsonObject jsonObject) {
        if (jsonObject.has("close")) {
            this.r.setVisibility(8);
        }
        if (jsonObject.has(ErrorPayload.STYLE_TOAST)) {
            final String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, ErrorPayload.STYLE_TOAST);
            m.b.a(this.q).g(dj.f11640a).g(cu.f11624a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(j) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.cv

                /* renamed from: a  reason: collision with root package name */
                private final String f11625a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ToastUtil.showActivityToast((FragmentActivity) obj, this.f11625a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11625a = j;
                }
            });
        }
        if (jsonObject.has("showloading")) {
            m.b.a(this.q).g(cw.f11626a).f(cx.f11627a);
        }
        if (jsonObject.has("hideloading")) {
            m.b.a(this.q).g(cy.f11628a).f(cz.f11629a);
        }
        if (jsonObject.has(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)) {
            final ClickAction clickAction = (ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.d(jsonObject.get(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION), ClickAction.class);
            m.b.a(this.q).g(da.f11631a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(clickAction) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.db

                /* renamed from: a  reason: collision with root package name */
                private final ClickAction f11632a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a) obj).c(this.f11632a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11632a = clickAction;
                }
            });
        }
    }

    public void b(JsonObject jsonObject) {
        PLog.logI("MallInputPanelTopLegoView", "handlePermanentBar data: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), "0");
        boolean m = com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "exist_permanent_bar");
        JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "permanent_bar_lego"), JsonObject.class);
        com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject2, "template");
        String str = (String) m.b.a(com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject2, "m2")).g(dd.f11634a).g(de.f11635a).g(df.f11636a).b();
        if (m && !TextUtils.isEmpty(str)) {
            ChatPureLegoView b = ChatPureLegoView.b("mall_input_panel_top_lego_bar", this.t, str);
            this.r.setVisibility(0);
            this.r.addView(b, new FrameLayout.LayoutParams(-1, -2));
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.add(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonObject);
            jsonObject3.addProperty("mall_id", this.s);
            b.d(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.dg

                /* renamed from: a  reason: collision with root package name */
                private final cr f11637a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11637a.l((JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11637a = this;
                }
            });
            b.c(jsonObject3);
            m.b.a(this.q).g(dh.f11638a).f(di.f11639a);
        }
    }

    public cr(MsgPageProps msgPageProps, ViewGroup viewGroup) {
        this.q = msgPageProps;
        this.r = viewGroup;
        this.s = msgPageProps.mallExtInfo.mallId;
        this.t = (Context) m.b.a(msgPageProps).g(cs.f11622a).g(ct.f11623a).b();
    }

    public void a() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallInputPanelTopLegoView#start", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.dc

            /* renamed from: a  reason: collision with root package name */
            private final cr f11633a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11633a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11633a = this;
            }
        });
    }
}
