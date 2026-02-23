package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Vibrator;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public AudioManager f10659a;
    private MediaPlayer l;
    private BroadcastReceiver p;
    private Vibrator q;
    private boolean m = false;
    private boolean n = false;
    private boolean o = false;
    private boolean r = false;
    private boolean s = false;

    public void e() {
        this.n = false;
        this.o = false;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072XN", "0");
        MediaPlayer mediaPlayer = this.l;
        if (mediaPlayer == null) {
            return;
        }
        this.m = true;
        try {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
        } catch (Exception e) {
            PLog.i("chat_voice_android_SoundPlayer", e);
        }
        this.l = null;
    }

    public void h() {
        try {
            Vibrator vibrator = this.q;
            if (vibrator != null) {
                vibrator.cancel();
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(boolean z, MediaPlayer mediaPlayer) {
        this.n = false;
        if (this.m) {
            return;
        }
        b(z);
    }

    private Vibrator A() {
        if (this.q == null) {
            this.q = (Vibrator) l.P(NewBaseApplication.getContext(), "vibrator");
        }
        return this.q;
    }

    private void w() {
        if (this.r) {
            return;
        }
        n.a(NewBaseApplication.getContext(), y(), new IntentFilter("android.media.RINGER_MODE_CHANGED"));
    }

    private void x() {
        if (this.p != null && this.r) {
            try {
                NewBaseApplication.getContext().unregisterReceiver(this.p);
            } catch (Exception e) {
                PLog.e("chat_voice_android_SoundPlayer", "release broadCast error, ", e);
            }
        }
        this.r = false;
    }

    private BroadcastReceiver y() {
        if (this.p == null) {
            this.p = new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.SoundPlayer$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (l.R(intent.getAction(), "android.media.RINGER_MODE_CHANGED") && a.this.f10659a != null && a.this.f10659a.getRingerMode() != 2) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00072WY", "0");
                        a.this.h();
                        a.this.e();
                    }
                }
            };
        }
        return this.p;
    }

    private AudioManager z() {
        if (this.f10659a == null) {
            this.f10659a = (AudioManager) l.P(NewBaseApplication.getContext(), "audio");
        }
        return this.f10659a;
    }

    public void b(final boolean z) {
        if (this.n) {
            return;
        }
        boolean t = t();
        boolean t2 = p.b().c().t();
        if (z && z() != null && z().getRingerMode() != 2 && !t) {
            return;
        }
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072X2", "0");
            this.m = false;
            if (Build.VERSION.SDK_INT >= 21) {
                AudioManager z2 = z();
                if (z2 == null) {
                    return;
                }
                int u = u();
                z2.setMode(v());
                AudioAttributes build = new AudioAttributes.Builder().setUsage(7).setLegacyStreamType(u).build();
                if ((z || t2 || this.o) && !t) {
                    z2.setSpeakerphoneOn(true);
                } else {
                    z2.setSpeakerphoneOn(false);
                }
                this.l = MediaPlayer.create(NewBaseApplication.getContext(), R.raw.pdd_res_0x7f0e0000, build, Math.max(z2.generateAudioSessionId(), 0));
            } else {
                MediaPlayer mediaPlayer = this.l;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                }
                this.l = MediaPlayer.create(NewBaseApplication.getContext(), (int) R.raw.pdd_res_0x7f0e0000);
            }
            MediaPlayer mediaPlayer2 = this.l;
            if (mediaPlayer2 == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072Xc", "0");
                return;
            }
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener(this, z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.b

                /* renamed from: a  reason: collision with root package name */
                private final a f10660a;
                private final boolean b;

                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer3) {
                    this.f10660a.k(this.b, mediaPlayer3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10660a = this;
                    this.b = z;
                }
            });
            this.l.start();
            this.n = true;
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072XC", "0");
            this.n = false;
        }
    }

    public void c(final boolean z) {
        this.o = z;
        m.a.a(z()).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.c

            /* renamed from: a  reason: collision with root package name */
            private final boolean f10661a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((AudioManager) obj).setSpeakerphoneOn(this.f10661a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10661a = z;
            }
        });
    }

    public void d() {
        e();
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072XD", "0");
            if (Build.VERSION.SDK_INT >= 21) {
                AudioManager z = z();
                AudioAttributes build = new AudioAttributes.Builder().setUsage(2).setLegacyStreamType(0).build();
                z.setMode(3);
                this.l = MediaPlayer.create(NewBaseApplication.getContext(), R.raw.pdd_res_0x7f0e0001, build, Math.max(z.generateAudioSessionId(), 0));
            } else {
                MediaPlayer mediaPlayer = this.l;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                }
                this.l = MediaPlayer.create(NewBaseApplication.getContext(), (int) R.raw.pdd_res_0x7f0e0001);
            }
            MediaPlayer mediaPlayer2 = this.l;
            if (mediaPlayer2 == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072Xc", "0");
                return;
            }
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.d

                /* renamed from: a  reason: collision with root package name */
                private final a f10662a;

                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer3) {
                    this.f10662a.i(mediaPlayer3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10662a = this;
                }
            });
            this.l.start();
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072XM", "0");
        }
    }

    public void g() {
        try {
            if (this.s) {
                return;
            }
            if (z() != null && z().getRingerMode() == 0) {
                return;
            }
            if (A() != null) {
                this.s = true;
                com.xunmeng.pinduoduo.sensitive_api.o.a.c(A(), new long[]{100, 1000, 1000}, 1, "com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.play.SoundPlayer");
            }
            w();
        } catch (Throwable th) {
            PLog.e("chat_voice_android_Vibrator", "vibrate ", th);
        }
    }

    private boolean t() {
        int f = f();
        if (f != 4 && f != 3) {
            return false;
        }
        return true;
    }

    public int f() {
        int i;
        AudioManager z = z();
        if (z != null) {
            if (z.isWiredHeadsetOn()) {
                i = 3;
            } else if (z.isBluetoothA2dpOn() || z.isBluetoothScoOn()) {
                i = 4;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yc\u0005\u0007%s", "0", Integer.valueOf(i));
            return i;
        }
        i = 1;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yc\u0005\u0007%s", "0", Integer.valueOf(i));
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(MediaPlayer mediaPlayer) {
        e();
    }

    private int u() {
        return 0;
    }

    private int v() {
        return 3;
    }
}
