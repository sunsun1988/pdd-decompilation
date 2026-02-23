package com.xunmeng.pinduoduo.arch.vita.c;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.arch.vita.utils.q;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements d {
    private final PddHandler e = HandlerBuilder.shareHandler(ThreadBiz.BS);
    private final String f;
    private final String g;
    private long h;
    private long i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void d() {
        Map<String, String> c = q.a("event", "notFinish").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(this.f)).b("perceiveType", this.g).c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sY\u0005\u0007%s", "0", c);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("builtin_comp", c, null, null, null);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.c.d
    public void b() {
        this.e.removeCallbacksAndMessages(this);
        Map<String, String> c = q.a("event", "decompressSucc").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(this.f)).b("perceiveType", this.g).c();
        Map<String, Long> c2 = q.a("costTime", Long.valueOf(SystemClock.elapsedRealtime() - this.h)).b("costCpuTime", Long.valueOf(SystemClock.currentThreadTimeMillis() - this.i)).c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sW\u0005\u0007%s\u0005\u0007%s", "0", c, c2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("builtin_comp", c, null, null, c2);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.c.d
    public void c(String str) {
        this.e.removeCallbacksAndMessages(this);
        Map<String, String> c = q.a("event", "decompressFail").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(this.f)).b("perceiveType", this.g).c();
        Map<String, String> c2 = q.a("errMsg", str).c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sX\u0005\u0007%s\u0005\u0007%s", "0", c, c2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("builtin_comp", c, c2, null, null);
    }

    public e(String str, String str2) {
        this.f = str;
        this.g = str2;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.c.d
    public void a() {
        this.h = SystemClock.elapsedRealtime();
        this.i = SystemClock.currentThreadTimeMillis();
        this.e.postAtTime("Vita#reportBackup", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.c.f

            /* renamed from: a  reason: collision with root package name */
            private final e f8428a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8428a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8428a = this;
            }
        }, this, SystemClock.uptimeMillis() + VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        Map<String, String> c = q.a("event", "decompressStart").b("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(this.f)).b("perceiveType", this.g).c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sw\u0005\u0007%s", "0", c);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().a("builtin_comp", c, null, null, null);
    }
}
