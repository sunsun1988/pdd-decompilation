package com.xunmeng.pinduoduo.app_toast.utils;

import android.os.Build;
import android.speech.tts.TextToSpeech;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public TextToSpeech f7987a;
    public int b = 0;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final i f7990a = new i();
    }

    private synchronized void d() {
        boolean e = e();
        boolean enableAccessibility = DeviceUtil.enableAccessibility();
        Logger.logI("ToastTextToSpeech", "enableAccessibility=" + enableAccessibility + ",ab=" + e, "0");
        if (enableAccessibility && e) {
            if (this.b == 0 && this.f7987a == null) {
                this.b = 1;
                this.f7987a = new TextToSpeech(NewBaseApplication.getContext(), new TextToSpeech.OnInitListener() { // from class: com.xunmeng.pinduoduo.app_toast.utils.i.1
                    @Override // android.speech.tts.TextToSpeech.OnInitListener
                    public void onInit(int i) {
                        Logger.logI("ToastTextToSpeech", "onInit initStatus=" + i, "0");
                        if (i == 0) {
                            i.this.b = 2;
                            if (i.this.f7987a != null) {
                                int language = i.this.f7987a.setLanguage(Locale.getDefault());
                                Logger.logI("ToastTextToSpeech", "setLanguage=" + language, "0");
                                return;
                            }
                            return;
                        }
                        i.this.b = 3;
                    }
                });
            }
        }
    }

    public void c(final CharSequence charSequence) {
        boolean z;
        try {
            final boolean enableAccessibility = DeviceUtil.enableAccessibility();
            final boolean e = e();
            Logger.logI("ToastTextToSpeech", "initStatus=" + this.b + ",enableAccessibility=" + enableAccessibility + ",ab=" + e, "0");
            if (this.b == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                d();
            }
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.app_toast.utils.i.2
                @Override // java.lang.Runnable
                public void run() {
                    if (i.this.b == 2 && enableAccessibility && e && charSequence != null && i.this.f7987a != null) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            i.this.f7987a.speak(charSequence, 1, null, null);
                        } else {
                            i.this.f7987a.speak(charSequence.toString(), 1, null);
                        }
                    }
                }
            };
            if (z) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PddUI, "ToastTextToSpeech#speak", runnable, 200L);
            } else {
                runnable.run();
            }
        } catch (Throwable th) {
            Logger.e("ToastTextToSpeech", th);
        }
    }

    public i() {
        d();
    }

    private boolean e() {
        return AbTest.instance().isFlowControl("ab_toast_speech_6100", true);
    }
}
