package com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.a;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BubblePanelComponent extends AbsUIComponent<MsgPageProps> {
    private View rootView;
    private String title;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject lambda$showView$7$BubblePanelComponent(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showView$14$BubblePanelComponent(int i, JsonObject jsonObject) {
        try {
            String str = (String) m.b.a(jsonObject).g(v.f12059a).g(w.f12060a).c(com.pushsdk.a.d);
            String str2 = (String) m.b.a(jsonObject).g(x.f12061a).g(y.f12062a).c(com.pushsdk.a.d);
            String str3 = (String) m.b.a(jsonObject).g(c.f12041a).g(d.f12042a).c(com.pushsdk.a.d);
            JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(e.f12043a).g(f.f12044a).g(g.f12045a).b();
            String str4 = (String) m.b.a(jsonObject2).g(h.f12046a).g(i.f12047a).c(com.pushsdk.a.d);
            String str5 = (String) m.b.a(jsonObject2).g(j.f12048a).g(k.f12049a).c(com.pushsdk.a.d);
            JsonObject jsonObject3 = (JsonObject) m.b.a(jsonObject).g(l.f12050a).g(n.f12052a).g(o.f12053a).g(p.f12054a).b();
            if (jsonObject3 != null && jsonObject3.entrySet().size() > 0) {
                FrameLayout frameLayout = (FrameLayout) this.rootView;
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.add("apiData", (JsonElement) m.b.a(jsonObject).g(q.f12055a).b());
                JsonObject jsonObject5 = new JsonObject();
                jsonObject5.addProperty("conv_uid", (String) m.b.a(getProps()).g(r.f12056a).c(com.pushsdk.a.d));
                jsonObject5.addProperty("chat_type_id", Integer.valueOf(i));
                jsonObject4.add("userInfo", jsonObject5);
                if (!TextUtils.isEmpty(str4)) {
                    com.xunmeng.pinduoduo.chat.foundation.a.a().f(str, frameLayout, str4, jsonObject4, getProps(), str5);
                }
            }
            PLog.logI("BubblePanelComponent", "misc-bubble response: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), "0");
        } catch (Exception e) {
            PLog.e("BubblePanelComponent", "misc-bubble response parse error, ", e);
        }
    }

    public void showView() {
        final JsonObject jsonObject = new JsonObject();
        final int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(getProps()).g(a.f12034a).g(b.f12040a).g(m.f12051a).c(0));
        jsonObject.addProperty("chat_type_id", Integer.valueOf(b));
        m.b.a(getProps()).g(s.f12057a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.t

            /* renamed from: a  reason: collision with root package name */
            private final JsonObject f12058a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12058a.add(BaseFragment.EXTRA_KEY_PROPS, (JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12058a = jsonObject;
            }
        });
        com.xunmeng.pinduoduo.chat.foundation.a.a().e(jsonObject, new a.InterfaceC0534a(this, b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.bubble.u
            private final BubblePanelComponent b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.InterfaceC0534a
            public void a(JsonObject jsonObject2) {
                this.b.lambda$showView$14$BubblePanelComponent(this.c, jsonObject2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = b;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.rootView = view;
        showView();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentDestroy() {
        super.onComponentDestroy();
        com.xunmeng.pinduoduo.chat.foundation.a.a().g();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "BubblePanelComponent";
    }
}
