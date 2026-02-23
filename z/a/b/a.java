package com.xunmeng.pinduoduo.z.a.b;

import cc.suitalk.ipcinvoker.e;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.PMMReportType;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.z.a.b.a;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static final SecureRandom m = new SecureRandom();
    private final Map<String, String> n = new HashMap();
    private final Map<String, String> o = new HashMap();
    private final Map<String, Long> p = new HashMap();
    private final Map<String, Float> q = new HashMap();
    private final long r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.z.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0951a {
        void a(a aVar);
    }

    public static a a(long j) {
        return new a(j);
    }

    public static void b(final long j, final InterfaceC0951a interfaceC0951a) {
        if (interfaceC0951a == null) {
            return;
        }
        final PddHandler shareHandler = HandlerBuilder.shareHandler(ThreadBiz.BS);
        Runnable runnable = new Runnable(j, shareHandler, interfaceC0951a) { // from class: com.xunmeng.pinduoduo.z.a.b.b

            /* renamed from: a  reason: collision with root package name */
            private final long f26281a;
            private final PddHandler b;
            private final a.InterfaceC0951a c;

            @Override // java.lang.Runnable
            public void run() {
                a.s(this.f26281a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26281a = j;
                this.b = shareHandler;
                this.c = interfaceC0951a;
            }
        };
        if (e.k()) {
            shareHandler.post("IPCInvoker#report", runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c(int i) {
        if (m.nextInt(i) == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(InterfaceC0951a interfaceC0951a, long j) {
        interfaceC0951a.a(new a(j));
    }

    public a d(String str, String str2) {
        l.I(this.n, str, str2);
        return this;
    }

    public a e(String str, String str2) {
        l.I(this.o, str, str2);
        return this;
    }

    public a f(String str, long j) {
        l.I(this.p, str, Long.valueOf(j));
        return this;
    }

    public a g(String str, Object obj) {
        long j;
        if (str != null && obj != null) {
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (!(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Boolean) {
                        Map<String, Long> map = this.p;
                        if (p.g((Boolean) obj)) {
                            j = 1;
                        } else {
                            j = 0;
                        }
                        l.I(map, str, Long.valueOf(j));
                    } else {
                        l.I(this.o, str, String.valueOf(obj));
                    }
                } else {
                    l.I(this.p, str, Long.valueOf(((Number) obj).longValue()));
                }
            } else {
                l.I(this.q, str, Float.valueOf(((Number) obj).floatValue()));
            }
        }
        return this;
    }

    public a h(Map<String, Object> map) {
        if (map != null && l.M(map) > 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                g(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    public a i(Map<String, String> map) {
        if (map != null && l.M(map) > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                d(entry.getKey(), entry.getValue());
            }
        }
        return this;
    }

    private a(long j) {
        this.r = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(final long j, PddHandler pddHandler, final InterfaceC0951a interfaceC0951a) {
        if (!ITracker.PMMReport().isHitSampling(PMMReportType.CUSTOM_REPORT, j)) {
            return;
        }
        pddHandler.post("IPCInvoker#report", new Runnable(interfaceC0951a, j) { // from class: com.xunmeng.pinduoduo.z.a.b.c

            /* renamed from: a  reason: collision with root package name */
            private final a.InterfaceC0951a f26282a;
            private final long b;

            @Override // java.lang.Runnable
            public void run() {
                a.t(this.f26282a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26282a = interfaceC0951a;
                this.b = j;
            }
        });
    }

    public void j() {
        ITracker.PMMReport().customReport(new c.a().l(this.n).p(this.q).o(this.p).n(this.o).q(this.r).m().v());
    }
}
