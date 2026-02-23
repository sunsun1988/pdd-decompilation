package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.mediaengine.rtc.RtcDefine;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.CallInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements b {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public RtcDefine.RtcInitParams a(CallInfo callInfo) {
        RtcDefine.RtcInitParams rtcInitParams = new RtcDefine.RtcInitParams();
        int i = 1;
        if (callInfo.rtcCallType == 0 && com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.h() && ((ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class)).isImproveCallQualitySetting()) {
            rtcInitParams.useMobileNetwork = true;
        }
        rtcInitParams.userID = callInfo.selfRoomUserId;
        rtcInitParams.signalServer = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
        rtcInitParams.chatType = callInfo.rtcCallType;
        rtcInitParams.appID = 9;
        rtcInitParams.userType = 1;
        if (callInfo.isCallIn) {
            i = 2;
        }
        rtcInitParams.roleType = i;
        return rtcInitParams;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public void b(Context context, String str, Map<String, String> map) {
        int i;
        if (l.R("event_flow_control_click", str)) {
            i = 4641149;
        } else if (!l.R("event_cancel_call_click", str) && !l.R("event_reject_call", str)) {
            if (!l.R("event_turn_on_mute", str) && !l.R("event_turn_off_mute", str)) {
                if (!l.R("event_turn_on_speaker", str) && !l.R("event_turn_off_speaker", str)) {
                    if (l.R("event_switch_camera", str)) {
                        i = 4641151;
                    } else if (l.R("event_answer_phone", str)) {
                        i = 4641146;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 4641148;
                }
            } else {
                i = 4641147;
            }
        } else {
            i = 4641144;
        }
        if (i > 0) {
            NewEventTrackerUtils.with(context).append(map).pageElSn(i).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public String d(String str) {
        if (l.R("event_user_reject", str)) {
            return ImString.getString((int) R.string.app_chat_voice_toast_reject);
        }
        if (l.R("event_wait_other", str)) {
            return "正在等待对方接受邀请...";
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public void c(Context context, String str, Map<String, String> map) {
    }
}
