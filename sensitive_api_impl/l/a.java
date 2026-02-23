package com.xunmeng.pinduoduo.sensitive_api_impl.l;

import android.media.AudioRecord;
import android.media.MediaRecorder;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.sensitive_api_impl.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static Boolean g;

    public static void a(AudioRecord audioRecord, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "0", str);
        if (!com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("0", "startRecording", str)) {
            if (h()) {
                b.c().f(audioRecord, str);
            }
            audioRecord.startRecording();
            Object[] c = com.xunmeng.pinduoduo.sa.c.b.a().c();
            if (c != null) {
                for (Object obj : c) {
                    ((com.xunmeng.pinduoduo.sa.c.a) obj).b(audioRecord, str);
                }
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Od", "0");
        throw new IllegalStateException("intercept startRecording");
    }

    public static void b(AudioRecord audioRecord, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "1", str);
        if (h()) {
            b.c().g(audioRecord, str);
        }
        audioRecord.stop();
        Object[] c = com.xunmeng.pinduoduo.sa.c.b.a().c();
        if (c != null) {
            for (Object obj : c) {
                ((com.xunmeng.pinduoduo.sa.c.a) obj).c(audioRecord, str);
            }
        }
    }

    public static void c(AudioRecord audioRecord, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "88", str);
        if (h()) {
            b.c().g(audioRecord, str);
        }
        audioRecord.release();
        Object[] c = com.xunmeng.pinduoduo.sa.c.b.a().c();
        if (c != null) {
            for (Object obj : c) {
                ((com.xunmeng.pinduoduo.sa.c.a) obj).d(audioRecord, str);
            }
        }
    }

    public static void d(MediaRecorder mediaRecorder, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "2", str);
        if (!com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("0", GestureAction.ACTION_START, str)) {
            if (h()) {
                b.c().h(mediaRecorder, str);
            }
            mediaRecorder.start();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Oo", "0");
        throw new IllegalStateException("intercept MediaRecorder.start");
    }

    public static void e(MediaRecorder mediaRecorder, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "1", str);
        if (h()) {
            b.c().i(mediaRecorder, str);
        }
        mediaRecorder.stop();
    }

    public static void f(MediaRecorder mediaRecorder, String str) throws IllegalStateException {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("0", "88", str);
        if (h()) {
            b.c().i(mediaRecorder, str);
        }
        mediaRecorder.release();
    }

    private static boolean h() {
        if (g == null) {
            g = Boolean.valueOf(c.a());
        }
        return g.booleanValue();
    }
}
