package com.xunmeng.pinduoduo.notificationbox.c;

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.notificationbox.entity.DynamicLegoInfo;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends com.xunmeng.pinduoduo.notificationbox.a.a<a> {
    private final Map<String, Integer> i = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends com.xunmeng.pinduoduo.notificationbox.a.b {
        private FrameLayout J;
        private LegoView K;
        private NotificationItem L;
        private TextView M;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.notificationbox.c.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public interface InterfaceC0755a {
            void onClick(View view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* loaded from: classes5.dex */
        public static class b extends ClickableSpan {

            /* renamed from: a  reason: collision with root package name */
            private int f18434a;
            private int b;
            private InterfaceC0755a c;

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (view instanceof TextView) {
                    ((TextView) view).setHighlightColor(this.b);
                }
                InterfaceC0755a interfaceC0755a = this.c;
                if (interfaceC0755a != null) {
                    interfaceC0755a.onClick(view);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                textPaint.setColor(this.f18434a);
                textPaint.setUnderlineText(false);
            }

            public b(int i, int i2, InterfaceC0755a interfaceC0755a) {
                this.f18434a = i;
                this.b = i2;
                this.c = interfaceC0755a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject B(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        private void N(String str) {
            new am.a().h(this.K).k(str).l(new com.xunmeng.pinduoduo.notificationbox.a.d() { // from class: com.xunmeng.pinduoduo.notificationbox.c.e.a.1
                @Override // com.xunmeng.pinduoduo.chat.base.lego.b
                public HashMap<Integer, Integer> l() {
                    return com.xunmeng.pinduoduo.chat.base.lego.b.h;
                }
            }).j(this.J.getContext()).o().a();
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: a */
        public void bindData(NotificationItem notificationItem) {
            boolean z;
            this.L = notificationItem;
            DynamicLegoInfo dynamicLegoInfo = (DynamicLegoInfo) m.b.a(notificationItem).g(i.f18438a).b();
            if (VersionUtils.versionCompare(VersionUtils.getVersionName(this.J.getContext()), (String) m.b.a(dynamicLegoInfo).g(j.f18439a).g(u.f18450a).c(com.pushsdk.a.d))) {
                this.J.removeAllViews();
                TextView textView = (TextView) com.xunmeng.pinduoduo.aop_defensor.l.N(this.J.getContext(), R.layout.pdd_res_0x7f0c0389, this.J).findViewById(R.id.pdd_res_0x7f091c33);
                String string = ImString.getString((int) R.string.app_notification_box_type_not_support);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf("请点击升级拼多多App");
                if (indexOf != -1) {
                    spannableStringBuilder.setSpan(new b(this.J.getContext().getResources().getColor(R.color.pdd_res_0x7f060186), this.J.getContext().getResources().getColor(17170445), af.f18403a), indexOf, com.xunmeng.pinduoduo.aop_defensor.l.m("请点击升级拼多多App") + indexOf, 33);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
                    return;
                }
                return;
            }
            try {
                String str = (String) m.b.a(dynamicLegoInfo).g(ai.f18406a).g(aj.f18407a).c(com.pushsdk.a.d);
                if (com.xunmeng.pinduoduo.chat.base.lego.bn.c().b) {
                    String str2 = (String) m.b.a(dynamicLegoInfo).g(ak.f18408a).g(al.f18409a).g(am.f18410a).g(an.f18411a).g(k.f18440a).b();
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    if (!isEmpty) {
                        str = str2;
                    }
                    z = !isEmpty;
                    String str3 = (String) m.b.a(dynamicLegoInfo).g(l.f18441a).b();
                    if (!TextUtils.isEmpty(str3)) {
                        JsonObject a2 = com.xunmeng.pinduoduo.chat.base.lego.ba.a("msgbox", str3);
                        if (((Long) m.b.a(a2).g(m.f18442a).g(n.f18443a).g(o.f18444a).c(0L)).longValue() > ((Long) m.b.a(dynamicLegoInfo).g(p.f18445a).g(q.f18446a).g(r.f18447a).c(0L)).longValue()) {
                            String str4 = (String) m.b.a(a2).g(s.f18448a).g(t.f18449a).b();
                            if (!TextUtils.isEmpty(str4)) {
                                str = str4;
                                z = true;
                            }
                        }
                    }
                } else {
                    z = false;
                }
                JsonObject jsonObject = (JsonObject) m.b.a(dynamicLegoInfo).g(v.f18451a).c(new JsonObject());
                if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
                    m.a a3 = m.b.a(com.xunmeng.pinduoduo.chat.api.debug.a.g((String) m.b.a(dynamicLegoInfo).g(w.f18452a).c(com.pushsdk.a.d)));
                    String str5 = (String) a3.g(x.f18453a).g(y.f18454a).g(z.f18455a).g(aa.f18398a).c(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str5)) {
                        str = str5;
                        z = true;
                    }
                    JsonObject jsonObject2 = (JsonObject) a3.g(ab.f18399a).g(ac.f18400a).c(new JsonObject());
                    if (!jsonObject2.entrySet().isEmpty()) {
                        jsonObject = jsonObject2;
                    }
                }
                if (!z && com.xunmeng.pinduoduo.chat.base.c.a.k()) {
                    this.J.removeAllViews();
                    this.M = (TextView) View.inflate(this.J.getContext(), R.layout.pdd_res_0x7f0c038f, this.J).findViewById(R.id.pdd_res_0x7f091adb);
                    String string2 = ImString.getString((int) R.string.app_chat_reload_msg_tip);
                    int indexOf2 = string2.indexOf("请点击刷新消息");
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string2);
                    spannableStringBuilder2.setSpan(new b(this.J.getContext().getResources().getColor(R.color.pdd_res_0x7f060186), this.J.getContext().getResources().getColor(17170445), ad.f18401a), indexOf2, indexOf2 + 7, 33);
                    this.M.setMovementMethod(LinkMovementMethod.getInstance());
                    this.M.setText(spannableStringBuilder2);
                    return;
                }
                if (this.M != null && com.xunmeng.pinduoduo.chat.base.c.a.k()) {
                    this.M.setVisibility(8);
                }
                LegoView legoView = this.K;
                if (legoView == null || this.J.indexOfChild(legoView) == -1) {
                    LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.J.getContext(), ILegoModuleService.Biz.CHAT, "app_notification_box_scene_lego_cell");
                    this.K = c;
                    this.J.addView(c, new FrameLayout.LayoutParams(-1, -2));
                    N((String) m.b.a(dynamicLegoInfo).g(ae.f18402a).b());
                    com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
                    nVar.g("app_notification_box_scene_lego_cell");
                    nVar.i(false);
                    if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                        this.K.setConfig(nVar);
                    } else {
                        this.K.getLegoContext().bt(nVar);
                    }
                }
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonObject);
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("maxWidth", Integer.valueOf(ScreenUtil.px2dip(ScreenUtil.getDisplayWidthV2(this.itemView.getContext())) - 24));
                jsonObject4.addProperty("platform", "Android");
                jsonObject3.add("deviceInfo", jsonObject4);
                this.K.j(str);
                this.K.l(jsonObject3);
            } catch (Exception e) {
                PLog.e("LegoDynamicCardBinder", "render lego error, ", e);
            }
        }

        public a(View view) {
            super(view);
            this.J = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906b9);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void G(View view) {
            if (view.getContext() instanceof Activity) {
                com.xunmeng.pinduoduo.volantis.a.g(view.getContext()).p((Activity) view.getContext());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void n(View view) {
            if (!com.xunmeng.pinduoduo.chat.base.c.a.m() && !com.xunmeng.pinduoduo.util.aa.b(1200L)) {
                ((com.xunmeng.pinduoduo.chat.base.lego.aq) com.xunmeng.pinduoduo.chat.api.foundation.o.a(com.xunmeng.pinduoduo.chat.base.lego.aq.class)).b(ag.f18404a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void o(Boolean bool) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                com.xunmeng.pinduoduo.chat.base.lego.av.b().e(ah.f18405a);
            } else {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void p(Boolean bool) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                MessageCenter.getInstance().send(new Message0("msg_flow_notify_dataset_changed"));
            }
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public boolean j() {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    public int d(NotificationItem notificationItem, com.xunmeng.pinduoduo.notificationbox.a.i iVar) {
        String str = "msg_box_lego_card_" + ((String) m.b.a(notificationItem).g(f.f18435a).g(g.f18436a).g(h.f18437a).c(com.pushsdk.a.d));
        if (!this.i.containsKey(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.i, str, Integer.valueOf(iVar.a()));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.i, str));
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: e */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(com.xunmeng.pinduoduo.notificationbox.a.b.d(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c038e, false));
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public void c(a aVar, NotificationItem notificationItem) {
        aVar.bindData(notificationItem);
    }
}
