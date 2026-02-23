package com.xunmeng.pinduoduo.sensitive_api_impl.l;

import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.text.TextUtils;
import com.aimi.android.common.g.c;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, String> f20593a = new ConcurrentHashMap();
    public final Map<Integer, String> b = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static b f20596a = new b();
    }

    public boolean e(String str) {
        return TextUtils.equals(str, "org.webrtc.voiceengine.WebRtcAudioRecord");
    }

    public void f(AudioRecord audioRecord, String str) {
        j(this.f20593a, audioRecord.hashCode(), str);
    }

    public void g(AudioRecord audioRecord, String str) {
        k(this.f20593a, audioRecord.hashCode(), str);
    }

    public void h(MediaRecorder mediaRecorder, String str) {
        j(this.b, mediaRecorder.hashCode(), str);
    }

    public void i(MediaRecorder mediaRecorder, String str) {
        k(this.b, mediaRecorder.hashCode(), str);
    }

    b() {
        c.h(new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.l.b.1
            @Override // com.aimi.android.common.g.a
            public void onAppBackground() {
                b.this.d();
            }

            @Override // com.aimi.android.common.g.a
            public void onAppExit() {
            }

            @Override // com.aimi.android.common.g.a
            public void onAppFront() {
            }

            @Override // com.aimi.android.common.g.a
            public void onAppStart() {
            }
        });
    }

    private void j(Map<Integer, String> map, int i, String str) {
        if (map.containsKey(Integer.valueOf(i))) {
            String e = com.xunmeng.pinduoduo.aop_defensor.c.e(map, Integer.valueOf(i));
            Logger.logE("Pdd.SensitiveAR", "call start twice:" + e + "  " + str, "0");
            return;
        }
        map.put(Integer.valueOf(i), str);
    }

    private void k(Map<Integer, String> map, int i, String str) {
        if (!map.containsKey(Integer.valueOf(i))) {
            Logger.logE("Pdd.SensitiveAR", "did not called start:" + str, "0");
            return;
        }
        map.remove(Integer.valueOf(i));
    }

    void d() {
        ThreadPool.getInstance().newMainHandler(ThreadBiz.SA).postDelayed("AudioRecorderManager#checkUnstopRecord", new Runnable() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.l.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (c.f().g()) {
                    for (String str : b.this.f20593a.values()) {
                        if (!b.this.e(str)) {
                            com.xunmeng.pinduoduo.sensitive_api_impl.b.c("AudioRecord", str);
                        }
                    }
                    b.this.f20593a.clear();
                    for (String str2 : b.this.b.values()) {
                        if (!b.this.e(str2)) {
                            com.xunmeng.pinduoduo.sensitive_api_impl.b.c("MediaRecorder", str2);
                        }
                    }
                    b.this.b.clear();
                }
            }
        }, 500L);
    }

    public static b c() {
        return a.f20596a;
    }
}
