package com.xunmeng.pinduoduo.chat.maicai;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VoiceToWordInputPanelLeftComponent extends AbsUIComponent<MsgPageProps> {
    private View mParentView;
    private ImageView voiceToWordIcon;

    private void switchIcon(int i) {
        if (i == 4) {
            this.voiceToWordIcon.setImageResource(R.drawable.pdd_res_0x7f07015e);
        } else {
            this.voiceToWordIcon.setImageResource(R.drawable.pdd_res_0x7f070181);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initVoiceToWord$3$VoiceToWordInputPanelLeftComponent(View view) {
        dispatchSingleEvent(Event.obtain("input_panel_click_voice_to_word_icon", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$1$VoiceToWordInputPanelLeftComponent(Integer num) {
        if (num != null) {
            switchIcon(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$2$VoiceToWordInputPanelLeftComponent(MsgPageProps msgPageProps, MutableLiveData mutableLiveData) {
        mutableLiveData.observe(msgPageProps.fragment.getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.chat.maicai.z

            /* renamed from: a  reason: collision with root package name */
            private final VoiceToWordInputPanelLeftComponent f11462a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f11462a.lambda$onComponentCreate$1$VoiceToWordInputPanelLeftComponent((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11462a = this;
            }
        });
    }

    private void initVoiceToWord(View view) {
        com.xunmeng.pinduoduo.aop_defensor.l.N(view.getContext(), R.layout.pdd_res_0x7f0c02da, (ViewGroup) view);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090eb1);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.maicai.y

                /* renamed from: a  reason: collision with root package name */
                private final VoiceToWordInputPanelLeftComponent f11461a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f11461a.lambda$initVoiceToWord$3$VoiceToWordInputPanelLeftComponent(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11461a = this;
                }
            });
        }
        this.voiceToWordIcon = (ImageView) this.mParentView.findViewById(R.id.pdd_res_0x7f090420);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel lambda$onComponentCreate$0$VoiceToWordInputPanelLeftComponent(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, final MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mUIView = view;
        this.mParentView = view;
        initVoiceToWord(view);
        m.b.a(msgPageProps.fragment).g(u.f11457a).g(v.f11458a).g(w.f11459a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, msgPageProps) { // from class: com.xunmeng.pinduoduo.chat.maicai.x

            /* renamed from: a  reason: collision with root package name */
            private final VoiceToWordInputPanelLeftComponent f11460a;
            private final MsgPageProps b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11460a.lambda$onComponentCreate$2$VoiceToWordInputPanelLeftComponent(this.b, (MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11460a = this;
                this.b = msgPageProps;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "VoiceToWordInputPanelLeftComponent";
    }
}
