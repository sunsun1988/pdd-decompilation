package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.common.ChatLegoFunctionRegister;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.BaseFloor;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.ChatFloorInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.utils.an;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.HashSet;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a {

    /* renamed from: a  reason: collision with root package name */
    public View f10435a;
    private Context q;
    private FrameLayout r;
    private LegoView s;
    private a.AbstractC0525a t;
    private HashSet<Integer> u = new HashSet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object e(List list, Context context) throws Exception {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object h(List list, Context context) throws Exception {
        if (list != null && list.size() >= 2) {
            String b = an.b((String) list.get(1));
            if (!TextUtils.isEmpty(b)) {
                return "data:image/png;base64," + b;
            }
            return null;
        }
        return null;
    }

    private void v() {
        ChatLegoFunctionRegister chatLegoFunctionRegister = new ChatLegoFunctionRegister();
        this.u.add(3001);
        this.s.k(3001, chatLegoFunctionRegister.b());
        this.u.add(3002);
        this.s.k(3002, f.b);
        this.u.add(3003);
        this.s.k(3003, new com.xunmeng.pinduoduo.lego.service.a(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.g
            private final a b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return this.b.f(list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.u.add(3004);
        this.s.k(3004, chatLegoFunctionRegister.D(null));
        this.u.add(3005);
        this.s.k(3005, chatLegoFunctionRegister.a(this.u));
        this.u.add(3006);
        LegoView legoView = this.s;
        legoView.k(3006, chatLegoFunctionRegister.f(legoView.getContext()));
        this.u.add(3007);
        LegoView legoView2 = this.s;
        legoView2.k(3007, chatLegoFunctionRegister.g(legoView2.getContext()));
        this.u.add(3008);
        this.s.k(3008, h.b);
        this.u.add(3009);
        LegoView legoView3 = this.s;
        legoView3.k(3009, chatLegoFunctionRegister.h(legoView3.getContext()));
    }

    public void b(Context context, ViewGroup viewGroup, a.AbstractC0525a abstractC0525a) {
        this.q = context;
        this.t = abstractC0525a;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0131, viewGroup, false);
        this.f10435a = inflate;
        this.r = (FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f09072a);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void d(LifecycleOwner lifecycleOwner) {
        m.a(this.s, i.f10440a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object f(List list, Context context) throws Exception {
        if (list != null && list.size() >= 1) {
            try {
                final ClickAction clickAction = (ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.a(list.get(0).toString(), ClickAction.class);
                m.a(this.t, new com.xunmeng.pinduoduo.chat.api.foundation.c(clickAction) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.j

                    /* renamed from: a  reason: collision with root package name */
                    private final ClickAction f10441a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((a.AbstractC0525a) obj).c(this.f10441a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10441a = clickAction;
                    }
                });
                return null;
            } catch (Exception e) {
                PLog.logE("LegoFloorView", Log.getStackTraceString(e), "0");
                return null;
            }
        }
        return null;
    }

    public void c(ChatFloorInfo chatFloorInfo, final JsonObject jsonObject) {
        String template = chatFloorInfo.getTemplate();
        if (this.s == null) {
            long currentTimeMillis = System.currentTimeMillis();
            com.xunmeng.pinduoduo.lego.v8.view.c b = com.xunmeng.pinduoduo.lego.v8.view.c.b();
            Context context = this.q;
            ILegoModuleService.Biz biz = ILegoModuleService.Biz.CHAT;
            LegoView c = b.c(context, biz, "app_chat_scene_lego_built_in_floor_" + template);
            this.s = c;
            this.r.addView(c, new FrameLayout.LayoutParams(-1, -2));
            long currentTimeMillis2 = System.currentTimeMillis();
            PLog.logI("LegoFloorView", "onCreate Time %s " + (currentTimeMillis2 - currentTimeMillis), "0");
        }
        v();
        n nVar = new n();
        nVar.i(false);
        nVar.g("app_chat_scene_lego_built_in_floor_" + template);
        if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
            this.s.setConfig(nVar);
        } else {
            this.s.getLegoContext().bt(nVar);
        }
        try {
            long currentTimeMillis3 = System.currentTimeMillis();
            this.s.j(com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.b(template));
            if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                JsonObject d = com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.d(com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e.a(template));
                m.b.a(d).g(b.f10436a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.c

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f10437a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f10437a.add("updateStyle", (JsonElement) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10437a = jsonObject;
                    }
                });
                m.b.a(d).g(d.f10438a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.a.e

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f10439a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f10439a.add("template", (JsonElement) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10439a = jsonObject;
                    }
                });
            }
            this.s.l(jsonObject);
            long currentTimeMillis4 = System.currentTimeMillis();
            PLog.logI("LegoFloorView", "onBinder Time %s " + (currentTimeMillis4 - currentTimeMillis3), "0");
        } catch (Exception e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072W8\u0005\u0007%s", "0", l.s(e));
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public int n(boolean z, int i) {
        return com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.b.c(this, z, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void p(Message message, BaseFloor baseFloor, a.AbstractC0525a abstractC0525a) {
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.b.e(this, message, baseFloor, abstractC0525a);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void o(Context context, View view) {
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.b.d(this, context, view);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void m(LifecycleOwner lifecycleOwner) {
        com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.b.a(this, lifecycleOwner);
    }
}
