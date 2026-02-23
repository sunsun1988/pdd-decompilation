package com.xunmeng.pinduoduo.amui.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a<Output> {
        private com.xunmeng.pinduoduo.amui.a.a<Output> c;
        private com.xunmeng.pinduoduo.amui.a.a<Output> d;
        private com.xunmeng.pinduoduo.amui.a.a<Output> e;
        private com.xunmeng.pinduoduo.amui.a.a<Output> f;

        public static <Output> a<Output> a(com.xunmeng.pinduoduo.amui.a.a<Output> aVar) {
            return new a<>(aVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0012, code lost:
            if (r5 != null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
            r5.a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
            if (r5 != null) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
            r5 = r4.f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004b, code lost:
            if (r5 == null) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
            return r5.a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public Output b(java.lang.String r5) {
            /*
                r4 = this;
                com.xunmeng.pinduoduo.amui.a.a<Output> r0 = r4.c     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
                if (r0 == 0) goto L10
                java.lang.Object r5 = r0.a()     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
                com.xunmeng.pinduoduo.amui.a.a<Output> r0 = r4.e
                if (r0 == 0) goto Lf
                r0.a()
            Lf:
                return r5
            L10:
                com.xunmeng.pinduoduo.amui.a.a<Output> r5 = r4.e
                if (r5 == 0) goto L49
            L14:
                r5.a()
                goto L49
            L18:
                r5 = move-exception
                goto L55
            L1a:
                r0 = move-exception
                boolean r1 = com.xunmeng.pinduoduo.basekit.common.NewAppConfig.debuggable()     // Catch: java.lang.Throwable -> L18
                if (r1 != 0) goto L54
                java.lang.String r1 = "ExceptionSafe"
                java.lang.String r2 = "OutputChain, execute"
                r3 = 0
                java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L18
                com.tencent.mars.xlog.PLog.printErrStackTrace(r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L18
                boolean r1 = com.xunmeng.pinduoduo.amui.b.a.b()     // Catch: java.lang.Throwable -> L18
                if (r1 == 0) goto L34
                com.xunmeng.pinduoduo.amui.a.b.a(r0, r5)     // Catch: java.lang.Throwable -> L18
            L34:
                com.xunmeng.pinduoduo.amui.a.a<Output> r5 = r4.d     // Catch: java.lang.Throwable -> L18
                if (r5 == 0) goto L44
                java.lang.Object r5 = r5.a()     // Catch: java.lang.Throwable -> L18
                com.xunmeng.pinduoduo.amui.a.a<Output> r0 = r4.e
                if (r0 == 0) goto L43
                r0.a()
            L43:
                return r5
            L44:
                com.xunmeng.pinduoduo.amui.a.a<Output> r5 = r4.e
                if (r5 == 0) goto L49
                goto L14
            L49:
                com.xunmeng.pinduoduo.amui.a.a<Output> r5 = r4.f
                if (r5 == 0) goto L52
                java.lang.Object r5 = r5.a()
                return r5
            L52:
                r5 = 0
                return r5
            L54:
                throw r0     // Catch: java.lang.Throwable -> L18
            L55:
                com.xunmeng.pinduoduo.amui.a.a<Output> r0 = r4.e
                if (r0 == 0) goto L5c
                r0.a()
            L5c:
                goto L5e
            L5d:
                throw r5
            L5e:
                goto L5d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.amui.a.b.a.b(java.lang.String):java.lang.Object");
        }

        private a(com.xunmeng.pinduoduo.amui.a.a<Output> aVar) {
            this.c = aVar;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.amui.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0342b {
        private c d;
        private c e;
        private c f;

        public static C0342b a(c cVar) {
            return new C0342b(cVar);
        }

        public void c(String str) {
            c cVar;
            try {
                try {
                    c cVar2 = this.d;
                    if (cVar2 != null) {
                        cVar2.a();
                    }
                    cVar = this.f;
                    if (cVar == null) {
                        return;
                    }
                } catch (Exception e) {
                    if (!NewAppConfig.debuggable()) {
                        PLog.printErrStackTrace("ExceptionSafe", e, "VoidChain, execute", new Object[0]);
                        if (com.xunmeng.pinduoduo.amui.b.a.b()) {
                            b.a(e, str);
                        }
                        c cVar3 = this.e;
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                        cVar = this.f;
                        if (cVar == null) {
                            return;
                        }
                    } else {
                        throw e;
                    }
                }
                cVar.a();
            } catch (Throwable th) {
                c cVar4 = this.f;
                if (cVar4 != null) {
                    cVar4.a();
                }
                throw th;
            }
        }

        private C0342b(c cVar) {
            this.d = cVar;
        }

        public C0342b b(c cVar) {
            this.e = cVar;
            return this;
        }
    }

    public static void a(Exception exc, String str) {
        try {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071TG", "0");
            com.xunmeng.pinduoduo.apm.crash.core.a.l().v(exc);
        } catch (Exception e) {
            PLog.printErrStackTrace("ExceptionSafe", e, "VoidChain", new Object[0]);
        }
    }
}
