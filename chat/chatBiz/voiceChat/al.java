package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat;

import android.content.Context;
import android.os.Build;
import android.view.WindowManager;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.BaseVoipFloatView;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.VideoCallFloatView;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.voice.VoiceCallFloatView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class al {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f10613a;
    private static BaseVoipFloatView d;

    public static void b(Context context, boolean z) {
        int i;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        PLog.logI("chat_voice_android_VoiceChatFloatViewManager", "showCallFloatView:" + z, "0");
        WindowManager windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(applicationContext, "window");
        if (windowManager == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072Wt", "0");
        } else if (z && !f10613a) {
            BaseVoipFloatView baseVoipFloatView = d;
            if (baseVoipFloatView == null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.packageName = com.xunmeng.pinduoduo.aop_defensor.l.F(context);
                layoutParams.width = -2;
                layoutParams.height = -2;
                layoutParams.flags = 66344;
                layoutParams.format = 1;
                layoutParams.gravity = 51;
                if (p.b().c().r == 2) {
                    d = new VideoCallFloatView(context, windowManager);
                } else {
                    d = new VoiceCallFloatView(context, windowManager);
                }
                layoutParams.x = ScreenUtil.getDisplayWidth() - com.xunmeng.pinduoduo.aop_defensor.l.b(d.getFloatWH(), 0);
                layoutParams.y = ScreenUtil.dip2px(260.0f);
                if (Build.VERSION.SDK_INT >= 26) {
                    i = 2038;
                } else {
                    i = 2003;
                }
                layoutParams.type = i;
                d.setWindowManagerParams(layoutParams);
                com.xunmeng.pinduoduo.sensitive_api.a.a(windowManager, d, layoutParams, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceChatFloatViewManager");
            } else {
                baseVoipFloatView.g(p.b().c());
                BaseVoipFloatView baseVoipFloatView2 = d;
                com.xunmeng.pinduoduo.sensitive_api.a.a(windowManager, baseVoipFloatView2, baseVoipFloatView2.getWindowManagerParams(), "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceChatFloatViewManager");
            }
            d.f10669a = true;
            f10613a = true;
        } else if (!z && f10613a) {
            BaseVoipFloatView baseVoipFloatView3 = d;
            if (baseVoipFloatView3 != null) {
                baseVoipFloatView3.f10669a = false;
                windowManager.removeView(d);
                d.h();
                d = null;
            }
            f10613a = false;
        }
    }

    public static void c(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar) {
        BaseVoipFloatView baseVoipFloatView;
        if (f10613a && (baseVoipFloatView = d) != null) {
            baseVoipFloatView.g(iVar);
        }
    }
}
