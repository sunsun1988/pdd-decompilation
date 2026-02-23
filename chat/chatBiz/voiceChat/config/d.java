package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.mediaengine.rtc.RtcDefine;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pddrtc.PddRtc;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.CallInfo;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements b {
    private Map<String, Integer> e = new HashMap<String, Integer>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.MallVoipConsumer$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put("event_flow_control_click", 669337);
            put("event_cancel_call_click", 669339);
            put("event_turn_on_mute", 669340);
            put("event_turn_off_mute", 669341);
            put("event_turn_on_speaker", 669342);
            put("event_turn_off_speaker", 669343);
            put("event_flow_view", 669338);
        }
    };
    private Map<String, Integer> f = new HashMap<String, Integer>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.MallVoipConsumer$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put("event_flow_control_click", 6183345);
            put("event_cancel_call_click", 6183347);
            put("event_reject_call", 6183347);
            put("event_close_user_avatar", 6183346);
            put("event_flow_view", 6183348);
            put("event_mall_video_explain", 6183344);
            put("event_turn_on_mute", 7198171);
            put("event_turn_off_mute", 7198171);
        }
    };

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public RtcDefine.RtcInitParams a(CallInfo callInfo) {
        RtcDefine.RtcInitParams rtcInitParams = new RtcDefine.RtcInitParams();
        PddRtc.RtcUidParam rtcUidParam = new PddRtc.RtcUidParam();
        rtcUidParam.bizUid = callInfo.bizSelfUid;
        rtcUidParam.bizType = 0;
        rtcUidParam.bizExtraId = null;
        int i = 1;
        if (callInfo.rtcCallType == 0 && com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.h() && ((ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class)).isImproveCallQualitySetting()) {
            rtcInitParams.useMobileNetwork = true;
        }
        if (!TextUtils.isEmpty(callInfo.selfRoomUserId)) {
            rtcInitParams.userID = callInfo.selfRoomUserId;
        } else {
            rtcInitParams.userID = PddRtc.packRtcUid(rtcUidParam);
        }
        rtcInitParams.serviceName = callInfo.getRtcDefinedService();
        rtcInitParams.signalServer = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
        rtcInitParams.chatType = callInfo.rtcCallType;
        rtcInitParams.userType = 1;
        rtcInitParams.appID = 5;
        if (callInfo.isCallIn) {
            i = 2;
        }
        rtcInitParams.roleType = i;
        return rtcInitParams;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public String d(String str) {
        if (l.R("event_user_reject", str)) {
            return ImString.getString((int) R.string.app_chat_voice_toast_refuse);
        }
        if (l.R("event_wait_other", str)) {
            return "正在等待商家接听…";
        }
        return com.pushsdk.a.d;
    }

    private Integer g(String str) {
        if (p.b().c().r == 0) {
            return (Integer) l.h(this.e, str);
        }
        return (Integer) l.h(this.f, str);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public void b(Context context, String str, Map<String, String> map) {
        int i;
        Integer g = g(str);
        if (g != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(g);
        } else {
            i = 0;
        }
        if (i > 0) {
            NewEventTrackerUtils.with(context).pageElSn(i).append(map).append("mall_id", p.b().c().f).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b
    public void c(Context context, String str, Map<String, String> map) {
        int i;
        Integer g = g(str);
        if (g != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(g);
        } else {
            i = 0;
        }
        if (i > 0) {
            NewEventTrackerUtils.with(context).pageElSn(i).append("mall_id", p.b().c().f).impr().track();
        }
    }
}
