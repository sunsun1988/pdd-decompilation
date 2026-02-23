package com.xunmeng.pinduoduo.chat.biz.lego.dialog;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.chat.base.lego.ao;
import com.xunmeng.pinduoduo.chat.biz.lego.LegoReportHelper;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.legoFunction.nh;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class av extends a implements MessageReceiver, com.xunmeng.pinduoduo.chat.base.lego.ao {
    LegoReportHelper.LegoRecord d;
    public com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a e;
    private View p;
    private Context q;
    private BaseProps r;
    private LegoView s;
    private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ak t = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ak();
    private com.xunmeng.pinduoduo.lego.v8.core.c u;
    private com.xunmeng.pinduoduo.chat.foundation.legoFunction.a v;

    private void A(String str) {
        Fragment fragment;
        HashMap<String, Object> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mProps", this.r);
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.r.getMap(), "fragment");
        if (h instanceof Fragment) {
            fragment = (Fragment) h;
        } else {
            fragment = null;
        }
        this.v = new nh() { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.av.1
            @Override // com.xunmeng.pinduoduo.chat.base.lego.b
            public HashMap<Integer, Integer> l() {
                return com.xunmeng.pinduoduo.chat.base.lego.b.b;
            }
        };
        new am.a().h(this.s).k(str).l(this.v).m(this).j(this.q).i(fragment).n(hashMap).o().a();
    }

    private void B(String str) {
        try {
            Parser.Node node = (Parser.Node) m.b.a(this.v).g(bf.f9344a).b();
            if (node == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("qr_scan_result", str);
            this.s.getLegoContext().cf().k(node, jSONObject);
        } catch (Exception e) {
            PLog.logE("ChatLegoDialogView", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject l(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    private void w(FrameLayout frameLayout) {
        try {
            String str = com.pushsdk.a.d;
            JsonObject jsonObject = (JsonObject) m.a.a(this.r).g(ay.f9336a).g(az.f9337a).g(ba.f9339a).g(bb.f9340a).b();
            if (jsonObject != null && jsonObject.has("lego_bg_color")) {
                str = x(jsonObject.get("lego_bg_color").getAsJsonArray());
            }
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v.c(frameLayout, com.xunmeng.pinduoduo.chat.foundation.utils.j.a(str), 0, 0.0f);
            }
        } catch (Exception e) {
            PLog.i("ChatLegoDialogView", "set lego bg color error: ", e);
        }
    }

    private String x(com.google.gson.g gVar) {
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

    private void y() {
        this.t.f10516a = new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.bc

            /* renamed from: a  reason: collision with root package name */
            private final av f9341a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f9341a.k(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9341a = this;
            }
        };
    }

    private void z() {
        JsonObject jsonObject;
        Set<Map.Entry<String, JsonElement>> entrySet;
        String str = (String) m.b.a(this.v).g(bd.f9342a).b();
        if (!TextUtils.isEmpty(str) && (jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class)) != null && (entrySet = jsonObject.entrySet()) != null && entrySet.size() > 0) {
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.q);
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                with.append(entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, entry.getKey()));
            }
            with.click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.base.lego.ao
    public void a(ao.a aVar) {
        if (TextUtils.equals(aVar.f8999a, "function_event_close_half_layer")) {
            U().handleEvent(Event.obtain("common_dialog_close_click", null));
        } else if (TextUtils.equals(aVar.f8999a, "function_event_dialog_show_loading")) {
            h();
        } else if (TextUtils.equals(aVar.f8999a, "function_event_dialog_hide_loading")) {
            i();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.dialog.a
    public void b(String str, String str2, JsonObject jsonObject, String str3) {
        this.t.e();
        LegoReportHelper.LegoRecord legoRecord = new LegoReportHelper.LegoRecord("lego_render_take_time", str3);
        try {
            A(str2);
            final com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            nVar.g("app_chat_scene_lego_flavor");
            if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                this.s.setConfig(nVar);
            } else {
                com.xunmeng.pinduoduo.lego.v8.core.c legoContext = this.s.getLegoContext();
                this.u = legoContext;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(legoContext, new com.xunmeng.pinduoduo.chat.api.foundation.c(nVar) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.be

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.lego.service.n f9343a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.lego.v8.core.c) obj).bt(this.f9343a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9343a = nVar;
                    }
                });
            }
            this.s.j(str);
            this.s.l(jsonObject);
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

    @Override // com.xunmeng.pinduoduo.chat.biz.lego.dialog.a
    public void c(String str, Object obj) {
        this.t.f(str, obj);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public View f(Context context, View view, BaseProps baseProps) {
        String str;
        this.q = context;
        this.r = baseProps;
        Object b = m.a.a(baseProps).g(aw.f9334a).g(ax.f9335a).b();
        if (b instanceof String) {
            str = b.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        this.d = new LegoReportHelper.LegoRecord("lego_load_take_time", str);
        this.p = this.t.b(context, view, baseProps);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0147, null);
        FrameLayout frameLayout = (FrameLayout) N.findViewById(R.id.pdd_res_0x7f09072a);
        w(frameLayout);
        LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.q, ILegoModuleService.Biz.CHAT, "app_chat_scene_lego_flavor");
        this.s = c;
        frameLayout.addView(c, new FrameLayout.LayoutParams(-1, -2));
        this.t.d(N);
        y();
        MessageCenter.getInstance().register(this, "chat_input_express_number");
        return this.p;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void h() {
        this.t.g();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a.a
    public void i() {
        this.t.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_dialog_close_click", event.name)) {
            z();
        }
        return dispatchEvent(event);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -1456807276) {
            if (i == 1295985504 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "MSG_PARSE_CODE_ERROR")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "chat_input_express_number")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                ToastUtil.showCustomToast("扫码失败");
                return;
            }
            return;
        }
        try {
            if (message0.payload != null) {
                Object obj = message0.payload.get("result");
                if (obj instanceof String) {
                    B((String) obj);
                }
            }
        } catch (JSONException e) {
            PLog.logE("ChatLegoDialogView", "SCAN_CODE_FINISH " + e.getMessage(), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b
    public void g() {
        super.g();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.u;
        if (cVar != null) {
            cVar.bT();
        }
    }
}
