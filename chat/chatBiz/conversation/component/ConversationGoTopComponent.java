package com.xunmeng.pinduoduo.chat.chatBiz.conversation.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.business_ui.components.btn.ui.ShadowFrameLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ConversationGoTopComponent extends AbsUIComponent<ConvPageProps> {
    private ShadowFrameLayout mGoTopView;
    private View rootView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$showGo2Top$1$ConversationGoTopComponent(boolean z, ShadowFrameLayout shadowFrameLayout) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        shadowFrameLayout.setVisibility(i);
    }

    private void showGo2Top(final boolean z) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mGoTopView, new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.b

            /* renamed from: a  reason: collision with root package name */
            private final boolean f10277a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ConversationGoTopComponent.lambda$showGo2Top$1$ConversationGoTopComponent(this.f10277a, (ShadowFrameLayout) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10277a = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("go_top_change_visibility", event.name)) {
            showGo2Top(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object));
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$0$ConversationGoTopComponent(View view) {
        dispatchSingleEvent(Event.obtain("list_go_to_top_position", 18));
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, ConvPageProps convPageProps) {
        super.onComponentCreate(context, view, (View) convPageProps);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0d83, (ViewGroup) view);
        this.rootView = N;
        this.mUIView = N;
        ShadowFrameLayout shadowFrameLayout = (ShadowFrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090856);
        this.mGoTopView = shadowFrameLayout;
        shadowFrameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.a

            /* renamed from: a  reason: collision with root package name */
            private final ConversationGoTopComponent f10273a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f10273a.lambda$onComponentCreate$0$ConversationGoTopComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10273a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "ConversationGoTopComponent";
    }
}
