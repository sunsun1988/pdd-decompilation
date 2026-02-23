package com.xunmeng.pinduoduo.chat.biz.lego.floatLayer;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.chat.base.lego.ao;
import com.xunmeng.pinduoduo.chat.biz.lego.LegoReportHelper;
import com.xunmeng.pinduoduo.chat.biz.lego.common.ChatLegoFunctionRegister;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.legoFunction.nh;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ad extends a implements MessageReceiver, com.xunmeng.pinduoduo.chat.base.lego.ao {
    private View V;
    private Context W;
    private BaseProps X;
    private LegoView Y;
    private com.xunmeng.pinduoduo.lego.v8.core.c aa;
    private String ac;
    private JsonObject ad;
    LegoReportHelper.LegoRecord d;
    public com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a e;
    public com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a j;
    private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.n Z = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.n();
    private final LoadingViewHolder ab = new LoadingViewHolder();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject G(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void ae(FrameLayout frameLayout) {
        try {
            String str = com.pushsdk.a.d;
            JsonObject jsonObject = (JsonObject) m.a.a(this.X).g(ag.f9376a).g(ah.f9377a).g(ai.f9378a).g(aj.f9379a).b();
            if (jsonObject != null && jsonObject.has("lego_bg_color")) {
                str = af(jsonObject.get("lego_bg_color").getAsJsonArray());
            }
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(frameLayout, com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str), 0, 0.0f);
            }
        } catch (Exception e) {
            PLog.e("ChatLegoFloatLayerView", "set lego bg color error: ", e);
        }
    }

    private String af(com.google.gson.g gVar) {
        StringBuilder sb = new StringBuilder();
        if (gVar != null) {
            int asInt = gVar.g(0).getAsInt();
            int asInt2 = gVar.g(1).getAsInt();
            int asInt3 = gVar.g(2).getAsInt();
            sb.append("#");
            sb.append(Integer.toHexString((int) (gVar.g(3).getAsDouble() * 255.0d)));
            sb.append(Integer.toHexString(asInt));
            sb.append(Integer.toHexString(asInt2));
            sb.append(Integer.toHexString(asInt3));
        }
        return sb.toString();
    }

    private void ah() {
        this.Z.b = new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ak

            /* renamed from: a  reason: collision with root package name */
            private final ad f9380a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f9380a.F(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9380a = this;
            }
        };
    }

    private void ai(String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mProps", this.X);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "clickActionContext", this.e);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "clickAction", this.j);
        Fragment fragment = (Fragment) m.b.a(this.e).g(be.f9400a).b();
        Fragment fragment2 = (Fragment) m.b.a(this.X).g(bf.f9401a).g(bg.f9402a).g(bh.f9403a).b();
        nh nhVar = new nh() { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ad.1
            @Override // com.xunmeng.pinduoduo.chat.base.lego.b
            public HashMap<Integer, Integer> l() {
                return com.xunmeng.pinduoduo.chat.base.lego.b.f9012a;
            }
        };
        if (this.Y != null) {
            am.a j = new am.a().h(this.Y).k(str).l(nhVar).m(this).j(this.W);
            if (fragment == null) {
                fragment = fragment2;
            }
            j.i(fragment).n(hashMap).o().a();
        }
    }

    private void al(Pair<HashMap<String, String>, Parser.Node> pair) {
        final Parser.Node node = (Parser.Node) pair.second;
        final HashMap hashMap = (HashMap) pair.first;
        final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m.b.a(this.X).g(br.f9412a).g(bs.f9413a).g(bt.f9414a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, node, hashMap) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bu

            /* renamed from: a  reason: collision with root package name */
            private final ad f9415a;
            private final String b;
            private final Parser.Node c;
            private final HashMap d;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9415a.k(this.b, this.c, this.d, (com.xunmeng.pinduoduo.chat.api.d.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9415a = this;
                this.b = str;
                this.c = node;
                this.d = hashMap;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.api.d.b m(Object obj) {
        if (obj instanceof com.xunmeng.pinduoduo.chat.api.d.b) {
            return (com.xunmeng.pinduoduo.chat.api.d.b) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.ap p(Object obj) {
        if (obj instanceof com.xunmeng.pinduoduo.chat.base.lego.ap) {
            return (com.xunmeng.pinduoduo.chat.base.lego.ap) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String s(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Fragment u(Object obj) {
        if (obj instanceof Fragment) {
            return (Fragment) obj;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.base.lego.ao
    public void a(final ao.a aVar) {
        if (TextUtils.equals(aVar.f8999a, "function_event_close_half_layer")) {
            U().handleEvent(Event.obtain("common_dialog_close_click", null));
        } else if (TextUtils.equals(aVar.f8999a, "function_event_set_half_layer_title")) {
            if (aVar.b instanceof String) {
                this.Z.o((String) aVar.b);
            }
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_show_loading")) {
            h();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_hide_loading")) {
            i();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_show_empty")) {
            this.Z.k((String) m.b.a(aVar.b).g(bk.f9405a).c(com.pushsdk.a.d));
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_hide_empty")) {
            this.Z.j();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_show_error")) {
            this.Z.l(com.pushsdk.a.d, null);
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_push_lego")) {
            if (aVar.b instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) aVar.b;
                BaseProps baseProps = new BaseProps();
                baseProps.setMap(this.X.getMap());
                String optString = jSONObject.optString("lego_name");
                String optString2 = jSONObject.optString("lego_param");
                String optString3 = jSONObject.optString("lego_user_info");
                com.xunmeng.pinduoduo.aop_defensor.l.I(baseProps.getMap(), "name", optString);
                com.xunmeng.pinduoduo.aop_defensor.l.I(baseProps.getMap(), "params", optString2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(baseProps.getMap(), "userInfo", optString3);
                ChatLegoFloatLayerComponent chatLegoFloatLayerComponent = new ChatLegoFloatLayerComponent();
                chatLegoFloatLayerComponent.clickActionContext = this.e;
                U().A(chatLegoFloatLayerComponent, baseProps, true);
            }
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_pop_lego")) {
            U().C();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_set_hide_callback")) {
            if (aVar.b instanceof Runnable) {
                m.b.a(U().z).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bl

                    /* renamed from: a  reason: collision with root package name */
                    private final ao.a f9406a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ag) obj).c((Runnable) this.f9406a.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9406a = aVar;
                    }
                });
            }
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_show_full_loading")) {
            aj();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_half_layer_show_hide_loading")) {
            ak();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_set_page_context")) {
            if (aVar.b instanceof Map) {
                m.b.a(this.X).g(bn.f9408a).g(bo.f9409a).g(bp.f9410a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bq

                    /* renamed from: a  reason: collision with root package name */
                    private final ao.a f9411a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.chat.base.lego.ap) obj).a((Map) this.f9411a.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9411a = aVar;
                    }
                });
            }
        } else if (TextUtils.equals(aVar.f8999a, "function_event_start_activity_for_result") && (aVar.b instanceof Pair)) {
            al((Pair) aVar.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.a
    public void b(String str, String str2, JsonObject jsonObject, String str3) {
        LegoView legoView;
        this.ac = str3;
        this.Z.j();
        LegoReportHelper.LegoRecord legoRecord = new LegoReportHelper.LegoRecord("lego_render_take_time", str3);
        final String str4 = (String) m.b.a(jsonObject).g(al.f9381a).g(am.f9382a).b();
        m.b.a(jsonObject).g(an.f9383a).g(ao.f9384a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str4) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.ap

            /* renamed from: a  reason: collision with root package name */
            private final ad f9385a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9385a.C(this.b, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9385a = this;
                this.b = str4;
            }
        });
        if (ag()) {
            this.Z.i();
        }
        try {
            if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                MessageCenter.getInstance().register(this, "when_live_load_lego_template_update");
                JsonObject f = com.xunmeng.pinduoduo.chat.api.debug.a.f(str3);
                String str5 = (String) m.b.a(f).g(ar.f9387a).g(as.f9388a).g(at.f9389a).g(au.f9390a).c(com.pushsdk.a.d);
                JsonObject jsonObject2 = (JsonObject) m.b.a(f).g(av.f9391a).g(aw.f9392a).c(new JsonObject());
                if (!TextUtils.isEmpty(str5)) {
                    str = str5;
                }
                str2 = (String) m.b.a(f).g(ax.f9393a).g(ay.f9394a).g(az.f9395a).g(ba.f9396a).c(str2);
                if (!jsonObject2.entrySet().isEmpty()) {
                    jsonObject.add("apiData", jsonObject2);
                }
            }
            ai(str2);
            this.ad = jsonObject;
            final com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            nVar.g("app_chat_scene_lego_half_overlay_" + str3);
            if (com.xunmeng.pinduoduo.chat.base.c.a.p() && (legoView = this.Y) != null) {
                legoView.setConfig(nVar);
            } else {
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = (com.xunmeng.pinduoduo.lego.v8.core.c) m.b.a(this.Y).g(bc.f9398a).b();
                this.aa = cVar;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(cVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(nVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bd

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.lego.service.n f9399a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.lego.v8.core.c) obj).bt(this.f9399a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9399a = nVar;
                    }
                });
            }
            LegoView legoView2 = this.Y;
            if (legoView2 != null) {
                legoView2.j(str);
                this.Y.l(jsonObject);
            }
            if (!TextUtils.isEmpty(str4)) {
                com.xunmeng.pinduoduo.lego.v8.view.c b = com.xunmeng.pinduoduo.lego.v8.view.c.b();
                Context context = this.W;
                ILegoModuleService.Biz biz = ILegoModuleService.Biz.CHAT;
                LegoView c = b.c(context, biz, "app_chat_scene_lego_half_overlay_" + str3 + "-title");
                this.Z.p(c);
                c.j(str4);
                if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                    c.setConfig(nVar);
                } else {
                    c.getLegoContext().bt(nVar);
                }
                c.l(jsonObject);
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

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.a
    public void c(String str, Object obj) {
        this.Z.l(str, obj);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public View f(Context context, View view, BaseProps baseProps) {
        String str;
        this.W = context;
        this.X = baseProps;
        Object b = m.a.a(baseProps).g(ae.f9374a).g(af.f9375a).b();
        if (b instanceof String) {
            str = b.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        this.d = new LegoReportHelper.LegoRecord("lego_load_take_time", str);
        boolean z = false;
        Object b2 = m.a.a(baseProps).g(aq.f9386a).g(bb.f9397a).b();
        if ((b2 instanceof String) && TextUtils.equals("wrap_content", (String) b2)) {
            z = true;
        }
        Object b3 = m.b.a(baseProps).g(bm.f9407a).g(bw.f9416a).b();
        if (b3 instanceof Integer) {
            this.V = this.Z.e(context, view, baseProps, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) b3));
        } else {
            this.V = this.Z.d(context, view, baseProps, z);
        }
        this.V.setFocusable(true);
        this.V.setFocusableInTouchMode(true);
        ah();
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0130, null);
        FrameLayout frameLayout = (FrameLayout) N.findViewById(R.id.pdd_res_0x7f09072a);
        ae(frameLayout);
        LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.W, ILegoModuleService.Biz.CHAT, "ChatLegoFloatLayerView");
        this.Y = c;
        frameLayout.addView(c, new FrameLayout.LayoutParams(-1, -1));
        this.Z.h(N);
        Object b4 = m.a.a(baseProps).g(bx.f9417a).g(by.f9418a).b();
        if ((b4 instanceof String) && TextUtils.equals("true", (String) b4)) {
            this.Z.q(8);
        }
        Object b5 = m.a.a(baseProps).g(bz.f9419a).g(ca.f9421a).b();
        if ((b5 instanceof String) && TextUtils.equals("true", (String) b5)) {
            this.Z.r(8);
        }
        return this.V;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void h() {
        this.Z.m();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void i() {
        this.Z.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, final Parser.Node node, HashMap hashMap, com.xunmeng.pinduoduo.chat.api.d.b bVar) {
        bVar.b(new com.xunmeng.pinduoduo.chat.biz.lego.b(str), new com.xunmeng.pinduoduo.chat.api.d.a(this, node) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bv
            private final ad b;
            private final Parser.Node c;

            @Override // com.xunmeng.pinduoduo.chat.api.d.a
            public void a(Object obj) {
                this.b.l(this.c, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = node;
            }
        }).a(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Parser.Node node, JSONObject jSONObject) {
        try {
            this.Y.getLegoContext().cf().k(node, jSONObject);
        } catch (Exception e) {
            PLog.logE("ChatLegoFloatLayerView", "startActivityForResult : execute error is " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (TextUtils.equals(message0.name, "when_live_load_lego_template_update")) {
            new ChatLegoFunctionRegister().X(this.Y, message0, this.ac, this.ad);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t() {
        this.ab.showLoading(this.V, com.pushsdk.a.d, LoadingType.BLACK);
    }

    private boolean ag() {
        return U().B();
    }

    private void aj() {
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ChatLegoFloatLayerView#showLoadingView", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.floatLayer.bi

            /* renamed from: a  reason: collision with root package name */
            private final ad f9404a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9404a.t();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9404a = this;
            }
        });
    }

    private void ak() {
        ThreadPool threadPool = ThreadPool.getInstance();
        ThreadBiz threadBiz = ThreadBiz.Chat;
        LoadingViewHolder loadingViewHolder = this.ab;
        loadingViewHolder.getClass();
        threadPool.uiTask(threadBiz, "ChatLegoFloatLayerView#hideLoadingView", bj.a(loadingViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.Z.o(str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean F(Event event) {
        return dispatchEvent(event);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public void g() {
        super.g();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.aa;
        if (cVar != null) {
            cVar.bT();
        }
        LegoView legoView = this.Y;
        if (legoView != null) {
            legoView.n();
        }
    }
}
