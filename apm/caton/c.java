package com.xunmeng.pinduoduo.apm.caton;

import android.os.Build;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    static boolean a() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().o().Y() - com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("last_monitor_frame_time", 0L) > 864000000) {
            return true;
        }
        return false;
    }

    static void b() {
        com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("last_monitor_frame_time", com.xunmeng.pinduoduo.apm.common.c.h().o().Y()).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        if (com.xunmeng.pinduoduo.apm.common.protocol.a.a().j()) {
            e(new com.xunmeng.pinduoduo.apm.caton.a.c() { // from class: com.xunmeng.pinduoduo.apm.caton.c.1
                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map b() {
                    return com.xunmeng.pinduoduo.apm.common.b.d.a(this);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map d(Throwable th) {
                    return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
                }

                @Override // com.xunmeng.pinduoduo.apm.caton.a.c
                public void a(FpsAndDropFrameInfo fpsAndDropFrameInfo) {
                }
            });
        } else if (!a()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.FrameRecorder", "initFrameRecorder not beyond monitor interval, return.");
        } else {
            e(new com.xunmeng.pinduoduo.apm.caton.a.c() { // from class: com.xunmeng.pinduoduo.apm.caton.c.2
                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map b() {
                    return com.xunmeng.pinduoduo.apm.common.b.d.a(this);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.b.c
                public Map d(Throwable th) {
                    return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
                }

                @Override // com.xunmeng.pinduoduo.apm.caton.a.c
                public void a(FpsAndDropFrameInfo fpsAndDropFrameInfo) {
                }
            });
            b();
        }
    }

    static boolean d() {
        if (!com.xunmeng.pinduoduo.apm.common.c.h().u() || !b.u().m) {
            return false;
        }
        if (!b.u().A().g()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.FrameRecorder", "initFrameRecorder not enable, return.");
            return false;
        }
        return true;
    }

    public static void e(com.xunmeng.pinduoduo.apm.caton.a.c cVar) {
        if (!d()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.FrameRecorder", "initFrameRecorder FrameRecorder not Enable, return.");
        } else if (Build.VERSION.SDK_INT < 16) {
        } else {
            g.b().e(cVar);
        }
    }

    public static void f(com.xunmeng.pinduoduo.apm.caton.a.c cVar) {
        if (!d() || Build.VERSION.SDK_INT < 16) {
            return;
        }
        g.b().f(cVar);
    }
}
