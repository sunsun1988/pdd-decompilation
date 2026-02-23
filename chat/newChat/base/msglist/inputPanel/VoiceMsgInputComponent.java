package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VolumeBroadcastReceiver;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.cd;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.VoiceMsgMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VoiceMsgInputComponent extends AbsUIComponent<MsgPageProps> implements VoiceMsgInputPanel.a, VolumeBroadcastReceiver.a {
    private View foregroundLayer;
    private boolean inflated = false;
    private boolean isStop;
    private MsgPageProps mProps;
    private boolean mRegistered;
    private VolumeBroadcastReceiver receiver;
    private View rootView;
    private VoiceMsgInputPanel voiceMsgInputPanel;
    private cd voiceMsgPresenter;

    private void inflateVoiceMsgInputPanel() {
        ((ViewStub) this.rootView.findViewById(R.id.pdd_res_0x7f091e46)).inflate();
        this.voiceMsgInputPanel = (VoiceMsgInputPanel) this.rootView.findViewById(R.id.pdd_res_0x7f091e4d);
        if (Build.VERSION.SDK_INT >= 16) {
            this.voiceMsgInputPanel.setMsgPageProps(this.mProps);
            this.voiceMsgInputPanel.setCallback(this);
        }
        this.voiceMsgPresenter = new cd(this, this.mProps);
        this.inflated = true;
    }

    private void registerReceiver() {
        try {
            if (Build.VERSION.SDK_INT >= 16 && !this.mRegistered && this.voiceMsgInputPanel != null) {
                this.receiver = new VolumeBroadcastReceiver(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                this.voiceMsgInputPanel.getContext().registerReceiver(this.receiver, intentFilter);
                this.mRegistered = true;
            }
        } catch (Exception e) {
            PLog.i("VoiceMsgComponent", "register receiver error: ", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VolumeBroadcastReceiver.a
    public int getCurrentMusicVolume() {
        VoiceMsgInputPanel voiceMsgInputPanel;
        if (Build.VERSION.SDK_INT >= 16 && (voiceMsgInputPanel = this.voiceMsgInputPanel) != null) {
            return voiceMsgInputPanel.getCurrentMusicVolume();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public boolean handleSingleEvent(Event event) {
        T t;
        T t2;
        int i;
        boolean z = false;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("inputpanel_toggle_voice_record", event.name)) {
            T t3 = event.object;
            if (t3 != 0 && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) t3)) {
                if (Build.VERSION.SDK_INT >= 16) {
                    if (!this.inflated) {
                        inflateVoiceMsgInputPanel();
                    }
                    this.voiceMsgInputPanel.s();
                    return true;
                }
            } else if (this.inflated) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, Consts.DURATION);
                if (h != null) {
                    i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) h);
                } else {
                    i = 0;
                }
                if (Build.VERSION.SDK_INT >= 16 && this.voiceMsgInputPanel.r()) {
                    this.voiceMsgInputPanel.t(i);
                    return true;
                }
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_before_play_voice_msg", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                this.voiceMsgInputPanel.u(event);
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("switch_screen_on_off", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                this.voiceMsgInputPanel.A();
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_request_audio_focus", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                this.voiceMsgInputPanel.p();
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_release_audio_focus", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                if (this.inflated) {
                    this.voiceMsgInputPanel.q();
                }
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_close_mute_tip_popup", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                if (this.voiceMsgInputPanel.v()) {
                    T t4 = event.object;
                    if (t4 != 0 && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) t4)) {
                        this.voiceMsgInputPanel.w();
                    } else {
                        this.voiceMsgInputPanel.x();
                    }
                    return true;
                }
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_judge_show_play_mode_tip", event.name)) {
            if (Build.VERSION.SDK_INT >= 16 && (t2 = event.object) != 0) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                VoiceMsgInputPanel voiceMsgInputPanel = this.voiceMsgInputPanel;
                if (2 == com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) t2)) {
                    z = true;
                }
                voiceMsgInputPanel.y(z);
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_switch_audio_manager_mode", event.name)) {
            if (Build.VERSION.SDK_INT >= 16 && (t = event.object) != 0) {
                if (!this.inflated) {
                    inflateVoiceMsgInputPanel();
                }
                this.voiceMsgInputPanel.z(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) t));
                return true;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_is_component_stop", event.name)) {
            if (Build.VERSION.SDK_INT >= 16) {
                return this.isStop;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_download_voice_msg", event.name)) {
            if (event.object instanceof Message) {
                VoiceMsgMessage.downloadAudio(this.mProps.getIdentifier(), (Message) event.object);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_loud_speaker_play_voice_msg", event.name)) {
            if (!this.inflated) {
                inflateVoiceMsgInputPanel();
            }
            T t5 = event.object;
            if (t5 instanceof Message) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c = 1;
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().b = false;
                dispatchSingleEvent(Event.obtain("msg_flow_judge_show_play_mode_tip", 1));
                dispatchSingleEvent(Event.obtain("msg_head_toggle_head_earphone_icon", false));
                if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o((Message) t5, 65).getMultiMediaStatus() == 6) {
                    dispatchSingleEvent(Event.obtain("msg_flow_click_play_voice_msg", t5));
                } else {
                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().j();
                }
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_earphone_play_voice_msg", event.name)) {
            if (!this.inflated) {
                inflateVoiceMsgInputPanel();
            }
            T t6 = event.object;
            if (t6 instanceof Message) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().c = 2;
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().b = true;
                dispatchSingleEvent(Event.obtain("msg_flow_judge_show_play_mode_tip", 2));
                dispatchSingleEvent(Event.obtain("msg_head_toggle_head_earphone_icon", true));
                if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().o((Message) t6, 65).getMultiMediaStatus() == 6) {
                    dispatchSingleEvent(Event.obtain("msg_flow_click_play_voice_msg", t6));
                } else {
                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().j();
                }
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("message_flow_card_stop_multi_media", event.name)) {
            pauseMultiMedia();
        }
        cd cdVar = this.voiceMsgPresenter;
        if (cdVar == null) {
            return false;
        }
        return cdVar.e(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$onComponentCreate$0$VoiceMsgInputComponent(View view, MotionEvent motionEvent) {
        if (this.foregroundLayer.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$toggleLayerVisibility$1$VoiceMsgInputComponent() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.foregroundLayer, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$toggleLayerVisibility$2$VoiceMsgInputComponent() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.foregroundLayer, 8);
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VolumeBroadcastReceiver.a
    public void onVolumeNotSilence() {
        VoiceMsgInputPanel voiceMsgInputPanel;
        if (Build.VERSION.SDK_INT >= 16 && (voiceMsgInputPanel = this.voiceMsgInputPanel) != null && voiceMsgInputPanel.v()) {
            this.voiceMsgInputPanel.w();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.a
    public void playAudio(Message message) {
        dispatchSingleEvent(Event.obtain("msg_flow_click_play_voice_msg", message));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.a
    public void toggleLayerVisibility(boolean z) {
        if (z) {
            dispatchSingleEvent(Event.obtain("msg_head_change_status_bar_color", true));
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "VoiceMsgInputComponent#visible", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.bv

                /* renamed from: a  reason: collision with root package name */
                private final VoiceMsgInputComponent f12268a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12268a.lambda$toggleLayerVisibility$1$VoiceMsgInputComponent();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12268a = this;
                }
            });
            return;
        }
        dispatchSingleEvent(Event.obtain("msg_head_change_status_bar_color", false));
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "VoiceMsgInputComponent#inVisible", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.bw

            /* renamed from: a  reason: collision with root package name */
            private final VoiceMsgInputComponent f12269a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12269a.lambda$toggleLayerVisibility$2$VoiceMsgInputComponent();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12269a = this;
            }
        });
    }

    public void unregisterReceiver() {
        VoiceMsgInputPanel voiceMsgInputPanel;
        try {
            if (Build.VERSION.SDK_INT >= 16 && this.mRegistered && (voiceMsgInputPanel = this.voiceMsgInputPanel) != null) {
                voiceMsgInputPanel.getContext().unregisterReceiver(this.receiver);
                this.mRegistered = false;
            }
        } catch (Exception e) {
            PLog.i("VoiceMsgComponent", "unregister receiver error: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void handleBroadcastEvent(Event event) {
        super.handleBroadcastEvent(event);
        cd cdVar = this.voiceMsgPresenter;
        if (cdVar != null) {
            cdVar.f(event);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent
    public void onComponentCreate(Context context, View view, MsgPageProps msgPageProps) {
        super.onComponentCreate(context, view, (View) msgPageProps);
        this.mUIView = view;
        this.mProps = msgPageProps;
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0165, (ViewGroup) view);
        this.rootView = N;
        View findViewById = N.findViewById(R.id.pdd_res_0x7f0907bc);
        this.foregroundLayer = findViewById;
        findViewById.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.bu

            /* renamed from: a  reason: collision with root package name */
            private final VoiceMsgInputComponent f12267a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f12267a.lambda$onComponentCreate$0$VoiceMsgInputComponent(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12267a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentPause() {
        VoiceMsgInputPanel voiceMsgInputPanel;
        super.onComponentPause();
        if (Build.VERSION.SDK_INT >= 16 && (voiceMsgInputPanel = this.voiceMsgInputPanel) != null) {
            voiceMsgInputPanel.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentResume() {
        super.onComponentResume();
        this.isStop = false;
        if (Build.VERSION.SDK_INT >= 16) {
            if (!this.inflated) {
                inflateVoiceMsgInputPanel();
            }
            this.voiceMsgInputPanel.n();
            registerReceiver();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    public void onComponentStop() {
        super.onComponentStop();
        this.isStop = true;
        unregisterReceiver();
        if (Build.VERSION.SDK_INT >= 16) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().j();
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.b.a().c();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.a
    public void pauseMultiMedia() {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.a.d().j();
        dispatchSingleEvent(Event.obtain("msg_head_close_play_method_tip", null));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.VoiceMsgInputPanel.a
    public void showPlayMethodTip(boolean z) {
        dispatchSingleEvent(Event.obtain("msg_head_show_play_method_tip", Boolean.valueOf(z)));
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.a
    public String getName() {
        return "VoiceMsgComponent";
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.VolumeBroadcastReceiver.a
    public boolean isComponentStop() {
        return this.isStop;
    }
}
