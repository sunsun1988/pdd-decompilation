package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat;

import android.app.Activity;
import android.os.Build;
import android.os.PowerManager;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.mediaengine.base.RtcVideoView;
import com.xunmeng.mediaengine.rtc.RtcDefine;
import com.xunmeng.pddrtc.PddRtc;
import com.xunmeng.pddrtc.PddRtc$PddRtcEventListener$$CC;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.CallInfo;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p extends com.xunmeng.pinduoduo.chat.api.foundation.a implements PddRtc.PddRtcEventListener {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i f10657a;
    private com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.a ac;
    private k ad;
    private com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.m ae;
    private PowerManager af;
    private PowerManager.WakeLock ag;
    private PowerManager.WakeLock ah;
    private b ab = new b();
    private com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.a.a ai = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.a.a();
    private final Runnable aj = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.q

        /* renamed from: a  reason: collision with root package name */
        private final p f10663a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10663a.Z();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10663a = this;
        }
    };
    private final Runnable ak = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.r

        /* renamed from: a  reason: collision with root package name */
        private final p f10664a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10664a.aa();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10664a = this;
        }
    };
    private final com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.a al = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.a();

    private void av(String str) {
        au(str, -1);
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onAudioSessionInterruption() {
        u(1, -1);
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onJoinRoom(String str, long j) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yd\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j));
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar = this.f10657a;
        if (iVar != null) {
            iVar.f10654a = 1;
            PLog.logI("chat_voice_android_VoiceCallManager", "onJoinRoom benren enter room state" + this.f10657a.f10654a, "0");
            al.c(this.f10657a);
            am();
        }
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar2 = this.f10657a;
        if (iVar2 != null && iVar2.n) {
            I();
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar3 = this.f10657a;
        if (iVar3 != null && iVar3.f10654a < 3) {
            F();
        }
        ap();
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onNetworkQuality(int i, int i2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zd\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (i > 2 || i2 > 2) {
            av("当前通话您的网络不佳");
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserMute(String str, boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YJ\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserState(final String str, int i) {
        int i2;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YK\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i));
        if (i == 3) {
            c().v(str);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.ai

                /* renamed from: a  reason: collision with root package name */
                private final String f10610a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((k) obj).a(this.f10610a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10610a = str;
                }
            });
        } else if (i == 1) {
            I();
            aq();
            ar();
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.aj

                /* renamed from: a  reason: collision with root package name */
                private final String f10611a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((k) obj).b(this.f10611a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10611a = str;
                }
            });
        } else if (i == 2) {
            aq();
            ar();
            com.xunmeng.pinduoduo.chat.api.a.a.h();
            c().f10654a = 4;
            com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar = this.f10657a;
            if (iVar != null && iVar.b <= 0) {
                this.f10657a.b = TimeStamp.getRealLocalTimeV2();
            }
            Object[] objArr = new Object[2];
            objArr[0] = str;
            com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar2 = this.f10657a;
            if (iVar2 != null) {
                i2 = iVar2.f10654a;
            } else {
                i2 = -1;
            }
            objArr[1] = Integer.valueOf(i2);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072YM\u0005\u0007%s", "0", objArr);
            al.c(b().c());
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.ak

                /* renamed from: a  reason: collision with root package name */
                private final String f10612a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((k) obj).c(this.f10612a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10612a = str;
                }
            });
        } else if (i == 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.s

                /* renamed from: a  reason: collision with root package name */
                private final String f10665a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((k) obj).d(this.f10665a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10665a = str;
                }
            });
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserVideoMute(final String str, final boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yg\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.ah

            /* renamed from: a  reason: collision with root package name */
            private final String f10609a;
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).f(this.f10609a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10609a = str;
                this.b = z;
            }
        });
    }

    public void t() {
        u(0, -1);
    }

    private void an() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072XK", "0");
        PowerManager.WakeLock wakeLock = this.ah;
        if (wakeLock != null && wakeLock.isHeld()) {
            com.xunmeng.pinduoduo.sensitive_api.p.a.c(this.ah, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceCallManager");
            this.ah = null;
        }
        PowerManager.WakeLock wakeLock2 = this.ag;
        if (wakeLock2 != null && wakeLock2.isHeld()) {
            com.xunmeng.pinduoduo.sensitive_api.p.a.c(this.ag, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceCallManager");
            this.ag = null;
        }
    }

    private void ao() {
        Activity f;
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.a aVar = this.ac;
        if (aVar != null) {
            Map<String, RtcVideoView> a2 = aVar.a();
            for (Map.Entry<String, RtcVideoView> entry : a2.entrySet()) {
                com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h hVar = (com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ab.d(), entry.getKey());
                if (hVar != null && !hVar.m) {
                    this.ab.r(entry.getKey(), entry.getValue());
                }
            }
            if (c().f10654a == 4) {
                for (Map.Entry<String, RtcVideoView> entry2 : a2.entrySet()) {
                    com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h hVar2 = (com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ab.d(), entry2.getKey());
                    if (hVar2 != null && !hVar2.m) {
                        this.ab.s(entry2.getKey());
                    }
                }
            }
            if (this.ac.g() && (f = this.ac.f()) != null && !PmmCheckPermission.needRequestPermissionPmm(f, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceCallManager", "renderPreview", "android.permission.CAMERA")) {
                this.ab.n(this.ac.e());
                if (w().f10704a) {
                    this.ab.o();
                }
            }
        }
    }

    private void aq() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730F", "0");
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).removeCallbacks(this.aj);
    }

    private void ar() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730F", "0");
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).removeCallbacks(this.ak);
    }

    private void au(final String str, final int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.ab

            /* renamed from: a  reason: collision with root package name */
            private final String f10603a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).t(this.f10603a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10603a = str;
                this.b = i;
            }
        });
    }

    public static p b() {
        return (p) com.xunmeng.pinduoduo.chat.api.foundation.o.a(p.class);
    }

    public void B(boolean z) {
        this.ab.q(z);
    }

    public void E(String str, RtcVideoView rtcVideoView) {
        this.ab.r(str, rtcVideoView);
        this.ab.s(str);
    }

    public void F() {
        this.al.b(false);
    }

    public void G() {
        this.al.b(true);
    }

    public void H() {
        this.al.d();
    }

    public void I() {
        this.al.e();
    }

    public void J() {
        this.al.g();
    }

    public void K() {
        this.ai.f();
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i c() {
        if (this.f10657a == null) {
            this.f10657a = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i();
        }
        return this.f10657a;
    }

    public int d(CallInfo callInfo, com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.config.b bVar) {
        String str = callInfo.bizSelfUid + "_" + callInfo.target_conv_id;
        PLog.logI("chat_voice_android_VoiceCallManager", "creat voiceCallManager sessonInfo = " + str, "0");
        this.af = (PowerManager) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "power");
        int b = this.ab.b(NewBaseApplication.b, str, bVar.a(callInfo), callInfo.bizType);
        this.ad = new g();
        return b;
    }

    public boolean e() {
        return this.ab.e();
    }

    public void f(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h hVar) {
        k kVar = this.ad;
        if (kVar != null) {
            kVar.q(hVar);
            return;
        }
        t();
        if (hVar != null) {
            hVar.i();
        }
    }

    public void g() {
        k kVar = this.ad;
        if (kVar != null) {
            kVar.r();
        }
    }

    public void h(final boolean z) {
        this.ab.g(z);
        c().m = z;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.ac

            /* renamed from: a  reason: collision with root package name */
            private final boolean f10604a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).u(this.f10604a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10604a = z;
            }
        });
    }

    public boolean i() {
        int f = this.al.f();
        if (f != 4 && f != 3) {
            c().l = f;
            return false;
        }
        return true;
    }

    public int j(int i) {
        return this.ab.h(i);
    }

    public void k(boolean z) {
        this.al.c(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void m() {
        if (this.ab != null) {
            t();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731i", "0");
            av(ImString.getString((int) R.string.app_chat_voice_account_offline));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void o() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731a", "0");
        this.ai.e();
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onAudioRouteChanged(int i) {
        PLog.logI("chat_voice_android_VoiceCallManager", "new Route:" + i, "0");
        c().l = i;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, y.f10711a);
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onError(int i, String str) {
        av("通话异常，请稍后再拨");
        PLog.logE(com.pushsdk.a.d, "\u0005\u000730g\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        t();
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onLeaveRoom(int i) {
        PLog.logI("chat_voice_android_VoiceCallManager", "onLeaveRoom  :" + i, "0");
        t();
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onMobilenetEnhanceMediadata() {
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.ad, ad.f10605a);
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onNetworkStateChange(String str, int i) {
        if (i == 0) {
            av("当前通话您的网络不佳");
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserAudioLevel(ArrayList<RtcDefine.RtcAudioLevelInfo> arrayList) {
        if (this.ad != null) {
            Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
            while (W.hasNext()) {
                RtcDefine.RtcAudioLevelInfo rtcAudioLevelInfo = (RtcDefine.RtcAudioLevelInfo) W.next();
                if (rtcAudioLevelInfo.audioLevel >= 7) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yf\u0005\u0007%s\u0005\u0007%d", "0", rtcAudioLevelInfo.userID, Integer.valueOf(rtcAudioLevelInfo.audioLevel));
                    this.ad.e(rtcAudioLevelInfo.userID);
                }
            }
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserBusy(final String str) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.w

            /* renamed from: a  reason: collision with root package name */
            private final String f10709a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).j(this.f10709a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10709a = str;
            }
        });
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserCancel(final String str, final int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.x

            /* renamed from: a  reason: collision with root package name */
            private final String f10710a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).k(this.f10710a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10710a = str;
                this.b = i;
            }
        });
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserEvent(String str, int i) {
        if (i == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zf", "0");
            au("当前通话对方网络不佳", 10000);
        } else if (i == 2) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZH", "0");
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserNoResponse(final String str) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.v

            /* renamed from: a  reason: collision with root package name */
            private final String f10668a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).i(this.f10668a, 0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10668a = str;
            }
        });
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserReject(final String str, final int i) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, i) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.u

            /* renamed from: a  reason: collision with root package name */
            private final String f10667a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).h(this.f10667a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10667a = str;
                this.b = i;
            }
        });
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onUserRing(final String str) {
        PLog.logI("chat_voice_android_VoiceCallManager", "onUserRing, userId=" + str, "0");
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.t

            /* renamed from: a  reason: collision with root package name */
            private final String f10666a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((k) obj).g(this.f10666a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10666a = str;
            }
        });
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onWarning(int i, String str) {
        if (i == 7) {
            av("麦克风被占用");
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZL\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        } else if (i == 8) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730a\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730b\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void p() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731h", "0");
        this.ai.c();
    }

    public int q() {
        int i;
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.i iVar;
        b bVar = this.ab;
        if (bVar != null && (iVar = this.f10657a) != null) {
            i = bVar.i(iVar.i, this.f10657a.h);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072WB\u0005\u0007%s\u0005\u0007%s", "0", this.f10657a.i, Integer.valueOf(i));
            if (i < 0) {
                t();
            } else {
                c().f10654a = 3;
            }
        } else {
            i = -1;
        }
        this.al.h();
        return i;
    }

    public void r() {
        this.ab.j(c().i, c().h);
    }

    public void u(int i, int i2) {
        PLog.logI("chat_voice_android_VoiceCallManager", "leave->VoiceCallContext.state:" + c().f10654a, "0");
        if (c().f10654a != -1) {
            H();
        } else {
            this.al.e();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("VoiceCallManager#leave", ae.f10606a, 1500L);
        if (c().n) {
            if (c().f10654a != 1 && c().f10654a != 2 && c().f10654a != 3) {
                if (c().f10654a == 4 && this.ab != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072X3", "0");
                    this.ab.m(i);
                }
            } else if (this.ab != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072WI", "0", c().h);
                av("通话结束");
                this.ab.k(c().h, i);
            }
        } else if (c().f10654a != 1 && c().f10654a != 2 && c().f10654a != 3) {
            if (c().f10654a == 4 && this.ab != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072X3", "0");
                this.ab.m(i);
            }
        } else if (this.ab != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072X4", "0", c().h);
            this.ab.l(c().h, i);
        }
        v();
    }

    public void v() {
        this.ab.f();
        this.ai.d();
        aq();
        ar();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.ad, af.f10607a);
        c().s();
        this.ae = null;
        this.ac = null;
        an();
        this.al.h();
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.b.d();
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.b.b();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_foreground_service_6080", true)) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "VoiceCallManager#stopForeGroundService", ag.f10608a, 1000L);
        } else {
            com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.notification.a.b();
        }
        this.ad = null;
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.m w() {
        if (this.ae == null) {
            this.ae = new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.m();
        }
        return this.ae;
    }

    public void x(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.a aVar) {
        if (this.ac == null) {
            this.ac = aVar;
            if (w().b == 0) {
                w().b = 1;
            }
            ao();
        }
    }

    public void z() {
        this.ab.u();
    }

    private void am() {
        PowerManager powerManager;
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_voip_call_wake_lock_5350", true)) {
            return;
        }
        if (this.ah == null && !c().t() && this.af != null && Build.VERSION.SDK_INT >= 21) {
            this.ah = com.xunmeng.pinduoduo.an.a.b.a(this.af, 268435488, "pdd:chat_voip_screen_wake_lock");
        }
        PowerManager.WakeLock wakeLock = this.ah;
        if (wakeLock != null && !wakeLock.isHeld()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072XF", "0");
            com.xunmeng.pinduoduo.sensitive_api.p.a.a(this.ah, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceCallManager");
        }
        if (this.ag == null && (powerManager = this.af) != null) {
            this.ag = com.xunmeng.pinduoduo.an.a.b.a(powerManager, 6, "pdd:chat_voip_cpu_wake_lock");
        }
        PowerManager.WakeLock wakeLock2 = this.ag;
        if (wakeLock2 != null && !wakeLock2.isHeld()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072XG", "0");
            com.xunmeng.pinduoduo.sensitive_api.p.a.a(this.ag, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.VoiceCallManager");
        }
    }

    private void ap() {
        aq();
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).postDelayed("VoiceCallManager#checkOutTimeNote", this.aj, 20000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: as */
    public void Z() {
        aq();
        if (c().f10654a >= 3) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730K", "0");
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.ad, z.f10712a);
        ar();
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).postDelayed("VoiceCallManager#checkOutTimeCancel", this.ak, 39000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: at */
    public void aa() {
        ar();
        if (c().f10654a >= 3) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730K", "0");
        av(ImString.getString((int) R.string.app_chat_voice_other_side_no_response));
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(this.ad, aa.f10602a);
    }

    public void A() {
        C();
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.a aVar = this.ac;
        if (aVar != null) {
            for (Map.Entry<String, RtcVideoView> entry : aVar.a().entrySet()) {
                this.ab.t(entry.getKey());
                this.ab.r(entry.getKey(), null);
            }
            this.ac = null;
            return;
        }
        this.ab.t(c().f);
        this.ab.r(c().f, null);
    }

    public void C() {
        if (c().u()) {
            this.ab.p();
            this.ab.n(null);
        }
    }

    public void D(RtcVideoView rtcVideoView) {
        if (c().u()) {
            this.ab.n(rtcVideoView);
            this.ab.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        super.l();
        this.ab.f10614a = this;
    }

    public void s(List<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            c().v(((com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.h) V.next()).b);
        }
        c().v(c().g);
        this.ab.c(list);
    }

    public void y() {
        com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.video.m w = w();
        if (w.b == 1) {
            w.b = 2;
        } else {
            w.b = 1;
        }
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onFirstVideoFrameArrived(String str, int i, int i2) {
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onVideoFrameSizeChanged(String str, int i, int i2) {
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onBusinessContext(String str, String str2) {
        PddRtc$PddRtcEventListener$$CC.onBusinessContext(this, str, str2);
    }

    @Override // com.xunmeng.pddrtc.PddRtc.PddRtcEventListener
    public void onSessionConnected() {
    }
}
