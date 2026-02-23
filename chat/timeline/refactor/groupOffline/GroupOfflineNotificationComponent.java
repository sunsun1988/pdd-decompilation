package com.xunmeng.pinduoduo.chat.timeline.refactor.groupOffline;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.aj;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatPureLegoView;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GroupOfflineNotificationComponent extends AbsUIComponent<MsgPageProps> {
    private MsgPageProps props;
    private View rootView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject lambda$renderLego$2$GroupOfflineNotificationComponent(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject lambda$renderLego$5$GroupOfflineNotificationComponent(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderLego */
    public void bridge$lambda$0$GroupOfflineNotificationComponent(JsonObject jsonObject) {
        if (jsonObject != null) {
            JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(e.f12986a).g(f.f12987a).g(g.f12988a).b();
            String str = (String) m.b.a(jsonObject2).g(h.f12989a).g(i.f12990a).c(com.pushsdk.a.d);
            String str2 = (String) m.b.a(jsonObject2).g(j.f12991a).g(k.f12992a).g(l.f12993a).g(c.f12984a).g(d.f12985a).c(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str2)) {
                ChatPureLegoView b = ChatPureLegoView.b("GroupOfflineNotificationComponent", this.rootView.getContext(), str2);
                ((FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090716)).addView(b, new FrameLayout.LayoutParams(-2, -2));
                jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, (Number) 22);
                b.c(jsonObject);
                dispatchSingleEvent(Event.obtain("msg_flow_sroll_to_bottom", null));
            }
        }
    }

    private void start() {
        aj ajVar = new aj();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, (Number) 2);
        jsonObject.addProperty("group_id", (String) m.b.a(this.props).g(a.f12982a).c(com.pushsdk.a.d));
        ajVar.a(jsonObject, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.refactor.groupOffline.b

            /* renamed from: a  reason: collision with root package name */
            private final GroupOfflineNotificationComponent f12983a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12983a.bridge$lambda$0$GroupOfflineNotificationComponent((JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12983a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.props = msgPageProps;
        this.mUIView = view;
        this.rootView = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0114, (ViewGroup) view);
        start();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "GroupOfflineNotificationComponent";
    }
}
