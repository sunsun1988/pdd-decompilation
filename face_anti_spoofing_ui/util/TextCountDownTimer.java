package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TextCountDownTimer implements DefaultLifecycleObserver {
    public final Runnable countDownRunnable = new Runnable() { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.TextCountDownTimer.1
        @Override // java.lang.Runnable
        public void run() {
            if (TextCountDownTimer.access$006(TextCountDownTimer.this) > 0) {
                l.O(TextCountDownTimer.this.mCountDownText, String.valueOf(TextCountDownTimer.this.num));
                g.b("FaceAntiSpoofing.TextCountDownTimer#timing", TextCountDownTimer.this.countDownRunnable, 1000L);
                return;
            }
            Logger.logI("FaceAntiSpoofing.TextCountDownTimer", "[onFinish] isActive:" + TextCountDownTimer.this.isActive, "0");
            TextCountDownTimer.this.mCountDownText.setVisibility(8);
            if (TextCountDownTimer.this.isActive) {
                TextCountDownTimer.this.mOnCountDownListener.q();
            }
        }
    };
    public boolean isActive;
    public final TextView mCountDownText;
    public final a mOnCountDownListener;
    public int num;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void q();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.isActive = true;
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.isActive = false;
        cancelTiming();
    }

    static /* synthetic */ int access$006(TextCountDownTimer textCountDownTimer) {
        int i = textCountDownTimer.num - 1;
        textCountDownTimer.num = i;
        return i;
    }

    public void cancelTiming() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073mg", "0");
        g.c(this.countDownRunnable);
        this.mCountDownText.setVisibility(8);
    }

    public void startTiming() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073m1", "0");
        this.mCountDownText.setVisibility(0);
        TextView textView = this.mCountDownText;
        this.num = 3;
        l.O(textView, String.valueOf(3));
        g.c(this.countDownRunnable);
        g.b("FaceAntiSpoofing.TextCountDownTimer#timing", this.countDownRunnable, 1000L);
    }

    public TextCountDownTimer(TextView textView, a aVar) {
        this.mCountDownText = textView;
        this.mOnCountDownListener = aVar;
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.f(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.c(this, lifecycleOwner);
    }
}
