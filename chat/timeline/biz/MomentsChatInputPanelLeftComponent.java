package com.xunmeng.pinduoduo.chat.timeline.biz;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.widget.ChatFlexibleIconView;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatInputPanelLeftComponent extends AbsUIComponent<MsgPageProps> {
    private boolean isVoiceIcon;
    private View mParentView;
    private ChatFlexibleIconView voiceMsgIcon;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        if (event != null && l.R("input_panel_reset_voice_msg_icon", event.name)) {
            resetVoiceMsgIcon();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: addGoodsActionInPanel */
    public void bridge$lambda$0$MomentsChatInputPanelLeftComponent() {
        ImageAction.Builder type = new ImageAction.Builder().logoRes("\ue952").logoResSize(28).name(ImString.getString((int) R.string.app_timeline_chat_edit_action_name_v5)).type(15);
        type.icon(R.drawable.pdd_res_0x7f070171);
        dispatchSingleEvent(Event.obtain("input_panel_add_image_action_to_head", type.build()));
    }

    private void resetVoiceMsgIcon() {
        m.a(this.voiceMsgIcon, c.f12930a);
        this.isVoiceIcon = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        if (event != null && l.R("msg_inputpanel_keyboard_show", event.name)) {
            resetVoiceMsgIcon();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initVoiceMsg$2$MomentsChatInputPanelLeftComponent(View view) {
        if (this.isVoiceIcon) {
            dispatchSingleEvent(Event.obtain("input_panel_click_voice_msg_icon", null));
            m.a(this.voiceMsgIcon, d.f12931a);
            this.isVoiceIcon = false;
            return;
        }
        dispatchSingleEvent(Event.obtain("input_panel_toggle_keyboard", null));
        m.a(this.voiceMsgIcon, e.f12932a);
        this.isVoiceIcon = true;
    }

    private void initVoiceMsg(View view) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_single_liaoliao_voice_msg_5950", false) && Build.VERSION.SDK_INT >= 21) {
            l.N(view.getContext(), R.layout.pdd_res_0x7f0c0627, (ViewGroup) view);
            view.findViewById(R.id.pdd_res_0x7f090eb1).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.b

                /* renamed from: a  reason: collision with root package name */
                private final MomentsChatInputPanelLeftComponent f12929a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f12929a.lambda$initVoiceMsg$2$MomentsChatInputPanelLeftComponent(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12929a = this;
                }
            });
            ((FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090b7f)).setVisibility(8);
            ChatFlexibleIconView chatFlexibleIconView = (ChatFlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090a0a);
            this.voiceMsgIcon = chatFlexibleIconView;
            chatFlexibleIconView.setVisibility(0);
            this.voiceMsgIcon.setText("\ue61e");
            this.isVoiceIcon = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mUIView = view;
        this.mParentView = view;
        initVoiceMsg(view);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MomentsChatInputPanelLeftComponent#addGoodsActionInPanel", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.biz.a

            /* renamed from: a  reason: collision with root package name */
            private final MomentsChatInputPanelLeftComponent f12916a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12916a.bridge$lambda$0$MomentsChatInputPanelLeftComponent();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12916a = this;
            }
        }, 150L);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "MomentsChatInputPanelLeftComponent";
    }
}
