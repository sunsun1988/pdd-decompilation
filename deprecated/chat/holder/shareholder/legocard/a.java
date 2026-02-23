package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.chat.base.lego.ao;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.NewBubbleConstraintLayout;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.legoFunction.nh;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.LegoCardContext;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.props.LegoCardProps;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.chat.base.lego.ao {
    public static com.android.efix.a b;
    private ViewGroup P;
    private LegoView Q;
    private TextView R;
    private com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a S;
    private Message T;
    private Message U;
    private com.xunmeng.pinduoduo.chat.foundation.legoFunction.a V;
    private int W;
    public ViewGroup c;
    public int d;
    public LegoCardProps e;
    public LegoCardContext f;
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.e g;
    public String h;
    private boolean X = true;
    public boolean i = false;
    private boolean Y = false;
    public boolean j = true;

    private boolean aa(int i) {
        return i == 1 || i == 5;
    }

    private void ab(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 5942).f1422a) {
            return;
        }
        try {
            Parser.Node node = (Parser.Node) m.b.a(this.V).g(v.f14295a).b();
            if (node == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, z);
            this.Q.getLegoContext().cf().k(node, jSONObject);
        } catch (Exception e) {
            PLog.logE("LegoCardView", Log.getStackTraceString(e), "0");
        }
    }

    private void ac(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 5943).f1422a) {
            return;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "messageListItem", this.T);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "clickAction", this.S);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mProps", this.e);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "eventHandler", this.g);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "legoCardContext", this.f);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "selfUid", this.h);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mMessage", this.U);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "rootView", m.b.a(this.e).g(w.f14296a).g(x.f14297a).b());
        this.V = new nh() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.a.1
            @Override // com.xunmeng.pinduoduo.chat.base.lego.b
            public HashMap<Integer, Integer> l() {
                return com.xunmeng.pinduoduo.chat.base.lego.b.d;
            }
        };
        new am.a().h(this.Q).k(str).l(this.V).m(this).j(this.P.getContext()).i((PDDFragment) m.b.a(this.f).g(z.f14299a).b()).n(hashMap).o().a();
    }

    @Override // com.xunmeng.pinduoduo.chat.base.lego.ao
    public void a(ao.a aVar) {
        if (!com.android.efix.d.c(new Object[]{aVar}, this, b, false, 5946).f1422a && TextUtils.equals(aVar.f8999a, "function_event_card_set_bubble_color") && (aVar.b instanceof String)) {
            ViewGroup viewGroup = this.c;
            if (viewGroup instanceof NewBubbleConstraintLayout) {
                ((NewBubbleConstraintLayout) viewGroup).setBubbleColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#" + ((String) aVar.b)));
            }
        }
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 5935).f1422a) {
            return;
        }
        ab("recycled", true);
    }

    public void n(Message message, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar) {
        if (com.android.efix.d.c(new Object[]{message, aVar}, this, b, false, 5936).f1422a) {
            return;
        }
        this.U = message;
        this.S = aVar;
        this.T = message;
        o(message.getLstMessage());
    }

    public void p(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 5938).f1422a) {
            return;
        }
        ab("action_transparent", z);
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 5939).f1422a) {
            return;
        }
        ab("action_onclick", true);
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 5940).f1422a) {
            return;
        }
        ab("quote_onclick", true);
    }

    public void s() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 5941).f1422a) {
            return;
        }
        ab("action_impr", true);
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 5945).f1422a) {
            return;
        }
        try {
            ab("action_destroy", true);
            m.b.a(this.Q).f(aa.f14212a);
        } catch (Exception e) {
            PLog.e("LegoCardView", "legoView destroy error, ", e);
        }
    }

    private String Z(int i) {
        if (i == 1) {
            return "main";
        }
        if (i == 2) {
            return "forward_preview";
        }
        if (i == 3) {
            return "forward_detail";
        }
        if (i == 4) {
            return "quote_detail";
        }
        return i == 5 ? "attach" : "main";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject z(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ JsonElement A(JsonObject jsonObject) {
        return jsonObject.get(Z(this.W));
    }

    public void o(LstMessage lstMessage) {
        String str;
        JsonObject jsonObject;
        int i;
        if (com.android.efix.d.c(new Object[]{lstMessage}, this, b, false, 5937).f1422a) {
            return;
        }
        final JsonObject jsonObject2 = (JsonObject) m.b.a(lstMessage).g(b.f14237a).b();
        JsonObject jsonObject3 = (JsonObject) m.b.a(lstMessage).g(c.f14263a).b();
        if (jsonObject2 != null && jsonObject2.has("template") && jsonObject2.has(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)) {
            String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject2, "key");
            if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                m.a a2 = m.b.a(com.xunmeng.pinduoduo.chat.api.debug.a.e(j));
                a2.g(n.f14286a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject2) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.y

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f14298a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f14298a.add("template", (JsonElement) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14298a = jsonObject2;
                    }
                });
                a2.g(ad.f14215a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject2) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.ae

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f14216a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f14216a.add(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, (JsonElement) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14216a = jsonObject2;
                    }
                });
            }
            JsonObject asJsonObject = jsonObject2.get("template").getAsJsonObject();
            JsonObject a3 = com.xunmeng.pinduoduo.chat.base.lego.ba.a(User.ROLE_USER, j);
            if (a3 != null && com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.b.a(a3).g(ai.f14220a).g(d.f14276a).g(e.f14277a).c(0L)) > com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.b.a(asJsonObject).g(af.f14217a).g(ag.f14218a).g(ah.f14219a).c(0L))) {
                asJsonObject = a3;
            }
            String str2 = (String) m.b.a(asJsonObject).g(f.f14278a).g(g.f14279a).b();
            String str3 = (String) m.b.a(asJsonObject).g(h.f14280a).g(i.f14281a).c("0");
            if (VersionUtils.versionCompare(VersionUtils.getVersionName(this.P.getContext()), str3)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073hv\u0005\u0007%s\u0005\u0007%s", "0", VersionUtils.getVersionName(this.P.getContext()), str3);
                if (this.W == 5) {
                    return;
                }
                this.P.removeAllViews();
                final View N = com.xunmeng.pinduoduo.aop_defensor.l.N(this.P.getContext(), R.layout.pdd_res_0x7f0c071f, this.P);
                TextView textView = (TextView) N.findViewById(R.id.pdd_res_0x7f091c33);
                int i2 = this.d;
                if (i2 > 0) {
                    textView.setMaxWidth(i2);
                }
                com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.c(N.getContext(), ImString.getString((int) R.string.app_chat_type_not_support), textView, new c.a(N) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.j

                    /* renamed from: a  reason: collision with root package name */
                    private final View f14282a;

                    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.a
                    public void onClick(View view) {
                        a.F(this.f14282a, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14282a = N;
                    }
                }, lstMessage.getContent());
                return;
            }
            String str4 = (String) m.b.a(asJsonObject).g(k.f14283a).g(l.f14284a).c(com.pushsdk.a.d);
            if (!TextUtils.equals(str4, "1")) {
                int i3 = this.W;
                if (i3 == 1) {
                    this.P.removeAllViews();
                    View N2 = com.xunmeng.pinduoduo.aop_defensor.l.N(this.P.getContext(), R.layout.pdd_res_0x7f0c071f, this.P);
                    this.R = (TextView) N2.findViewById(R.id.pdd_res_0x7f091c33);
                    if (this.d > 0) {
                        N2.getLayoutParams().width = this.d - ScreenUtil.dip2px(5.0f);
                    }
                    com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.a.c.d(N2.getContext(), this.R, m.f14285a);
                    return;
                } else if (i3 == 2 || i3 == 4) {
                    this.P.removeAllViews();
                    View N3 = com.xunmeng.pinduoduo.aop_defensor.l.N(this.P.getContext(), R.layout.pdd_res_0x7f0c071f, this.P);
                    if (this.d > 0) {
                        N3.getLayoutParams().width = this.d - ScreenUtil.dip2px(5.0f);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) N3.findViewById(R.id.pdd_res_0x7f091c33), lstMessage.getContent());
                    return;
                }
            }
            if (this.W == 5 && (TextUtils.isEmpty((String) m.b.a(asJsonObject).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.o

                /* renamed from: a  reason: collision with root package name */
                private final a f14287a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f14287a.A((JsonObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14287a = this;
                }
            }).g(p.f14288a).c(com.pushsdk.a.d)) || !TextUtils.equals(str4, "1"))) {
                this.P.setVisibility(8);
                return;
            }
            TextView textView2 = this.R;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            LegoView legoView = this.Q;
            if (legoView != null && this.P.indexOfChild(legoView) != -1) {
                jsonObject = asJsonObject;
                str = com.pushsdk.a.d;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                com.xunmeng.pinduoduo.lego.v8.view.c b2 = com.xunmeng.pinduoduo.lego.v8.view.c.b();
                Context context = this.P.getContext();
                ILegoModuleService.Biz biz = ILegoModuleService.Biz.CHAT;
                str = com.pushsdk.a.d;
                StringBuilder sb = new StringBuilder();
                sb.append("app_chat_scene_lego_cell_");
                sb.append(j);
                sb.append("-");
                jsonObject = asJsonObject;
                sb.append(Z(this.W));
                LegoView c = b2.c(context, biz, sb.toString());
                this.Q = c;
                this.P.addView(c, new FrameLayout.LayoutParams(-1, -2));
                long currentTimeMillis2 = System.currentTimeMillis();
                PLog.logI("LegoCardView", "onCreate Time %s " + (currentTimeMillis2 - currentTimeMillis), "0");
            }
            this.Q.setTopMatchParent(this.j);
            ac(str2);
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.g("app_chat_scene_lego_cell_" + j + "-" + Z(this.W));
            nVar.i(false);
            if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                this.Q.setConfig(nVar);
            } else {
                this.Q.getLegoContext().bt(nVar);
            }
            try {
                long currentTimeMillis3 = System.currentTimeMillis();
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.add(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonObject2.get(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA).getAsJsonObject());
                jsonObject4.add("message", com.xunmeng.pinduoduo.chat.api.foundation.f.f(lstMessage));
                if (jsonObject3 != null) {
                    jsonObject4.add("context", jsonObject3);
                }
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty("platform", "Android");
                jsonObject5.addProperty("appVersion", VersionUtils.getVersionName(this.P.getContext()));
                if (!TextUtils.isEmpty(this.h)) {
                    jsonObject5.addProperty("localUid", this.h);
                }
                jsonObject5.addProperty("localName", com.aimi.android.common.auth.b.v());
                jsonObject5.addProperty("localAvatar", com.aimi.android.common.auth.b.p());
                int i4 = this.d;
                if (i4 > 0) {
                    if (this.X) {
                        i4 -= ScreenUtil.dip2px(5.0f);
                    }
                    jsonObject5.addProperty("maxWidth", Integer.valueOf(ScreenUtil.px2dip(i4)));
                } else {
                    ViewGroup viewGroup = this.c;
                    if (viewGroup != null) {
                        if (this.X) {
                            i = viewGroup.getLayoutParams().width - ScreenUtil.dip2px(5.0f);
                        } else {
                            i = viewGroup.getLayoutParams().width;
                        }
                        jsonObject5.addProperty("maxWidth", Integer.valueOf(ScreenUtil.px2dip(i)));
                    }
                }
                jsonObject5.addProperty("outgoing", Boolean.valueOf(this.i));
                jsonObject4.add("deviceInfo", jsonObject5);
                jsonObject4.add("extension", (JsonElement) m.b.a(this.U).g(q.f14290a).g(r.f14291a).g(s.f14292a).b());
                this.Q.j((String) m.b.a(jsonObject).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.t

                    /* renamed from: a  reason: collision with root package name */
                    private final a f14293a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        return this.f14293a.y((JsonObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14293a = this;
                    }
                }).g(u.f14294a).c(com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_lego_str_default_5990", true) ? "bTIBAAAAAAEAAAAAAQAAAQAe" : str));
                this.Q.l(jsonObject4);
                long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
                PLog.logI("LegoCardView", "onBinder Time %s " + currentTimeMillis4, "0");
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_report_lego_time_6160", true)) {
                    cm.a(lstMessage.getTemplateName(), currentTimeMillis4);
                }
            } catch (Exception e) {
                PLog.logI(str, "\u0005\u00073hS\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            }
            if (!this.Y && !aa(this.W)) {
                s();
                this.Y = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ JsonElement y(JsonObject jsonObject) {
        return jsonObject.get(Z(this.W));
    }

    public a(int i) {
        this.W = 0;
        this.W = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void B(View view) {
        if (!com.xunmeng.pinduoduo.chat.base.c.a.m() && !com.xunmeng.pinduoduo.util.aa.b(1200L)) {
            ((com.xunmeng.pinduoduo.chat.base.lego.aq) com.xunmeng.pinduoduo.chat.api.foundation.o.a(com.xunmeng.pinduoduo.chat.base.lego.aq.class)).b(ab.f14213a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void C(Boolean bool) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            com.xunmeng.pinduoduo.chat.base.lego.av.b().e(ac.f14214a);
        } else {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void D(Boolean bool) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            MessageCenter.getInstance().send(new Message0("msg_flow_notify_dataset_changed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void F(View view, View view2) {
        if (view.getContext() instanceof Activity) {
            com.xunmeng.pinduoduo.volantis.a.g(view.getContext()).p((Activity) view.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void u(LegoView legoView) {
        legoView.n();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073hU", "0");
    }

    public void k(ViewGroup viewGroup) {
        this.P = viewGroup;
    }

    public void m(boolean z) {
        this.X = z;
    }
}
