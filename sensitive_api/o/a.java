package com.xunmeng.pinduoduo.sensitive_api.o;

import android.media.AudioAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.m.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(Vibrator vibrator, long j, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        if (com.xunmeng.pinduoduo.sensitive_api.g.a.a().b().a().b("vibrate", j, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nc\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j));
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(j);
    }

    public static void b(Vibrator vibrator, long j, AudioAttributes audioAttributes, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        if (com.xunmeng.pinduoduo.sensitive_api.g.a.a().b().a().b("vibrate", j, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nc\u0005\u0007%s\u0005\u0007%s", "0", str, Long.valueOf(j));
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(j, audioAttributes);
    }

    public static void c(Vibrator vibrator, long[] jArr, int i, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(jArr, i);
    }

    public static void d(Vibrator vibrator, long[] jArr, int i, AudioAttributes audioAttributes, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(jArr, i, audioAttributes);
    }

    public static void e(Vibrator vibrator, VibrationEffect vibrationEffect, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(vibrationEffect);
    }

    public static void f(Vibrator vibrator, VibrationEffect vibrationEffect, AudioAttributes audioAttributes, String str) {
        if (b.a().b("14", "93", str)) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("14", "93", str);
        vibrator.vibrate(vibrationEffect, audioAttributes);
    }

    public static VibrationEffect g(long j, int i, String str) {
        if (com.xunmeng.pinduoduo.sensitive_api.g.a.a().b().a().b("createOneShot", j, str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074NE", "0");
            return VibrationEffect.createOneShot(200L, i);
        }
        return VibrationEffect.createOneShot(j, i);
    }
}
