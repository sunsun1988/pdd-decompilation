package com.xunmeng.pinduoduo.shook;

import com.xunmeng.pinduoduo.dynamic_so.aa;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class ShadowHook {

    /* renamed from: a  reason: collision with root package name */
    public static int f20834a = 2;
    public static long b = -1;
    public static final c c = null;
    public static final int d = Mode.SHARED.getValue();
    private static boolean f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum RecordItem {
        TIMESTAMP,
        CALLER_LIB_NAME,
        OP,
        LIB_NAME,
        SYM_NAME,
        SYM_ADDR,
        NEW_ADDR,
        BACKUP_LEN,
        ERRNO,
        STUB
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {
        private c d = ShadowHook.c;
        private int e = ShadowHook.d;
        private boolean f = false;

        public a c() {
            a aVar = new a();
            aVar.a(this.d);
            aVar.c(this.e);
            aVar.e(this.f);
            return aVar;
        }

        public b b(Mode mode) {
            this.e = mode.getValue();
            return this;
        }

        public b a(c cVar) {
            this.d = cVar;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface c {
        void c(String str);
    }

    private static native String nativeGetArch();

    private static native int nativeGetInitErrno();

    private static native String nativeGetRecords(int i);

    private static native int nativeInit(int i, boolean z);

    private static native void nativeSetDebuggable(boolean z);

    private static native String nativeToErrmsg(int i);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum Mode {
        SHARED(0),
        UNIQUE(1);
        
        private final int value;

        Mode(int i) {
            this.value = i;
        }

        int getValue() {
            return this.value;
        }
    }

    public static synchronized int e(a aVar) {
        synchronized (ShadowHook.class) {
            if (f) {
                return f20834a;
            }
            f = true;
            long currentTimeMillis = System.currentTimeMillis();
            if (!g(aVar)) {
                f20834a = 100;
                b = System.currentTimeMillis() - currentTimeMillis;
                return f20834a;
            }
            f20834a = nativeInit(aVar.d(), aVar.f());
            b = System.currentTimeMillis() - currentTimeMillis;
            return f20834a;
        }
    }

    private static boolean g(a aVar) {
        if (aVar != null) {
            try {
                if (aVar.b() != null) {
                    aVar.b().c("shadowhook");
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        aa.a("shadowhook");
        return true;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private c g;
        private int h;
        private boolean i;

        public c b() {
            return this.g;
        }

        public int d() {
            return this.h;
        }

        public boolean f() {
            return this.i;
        }

        public void a(c cVar) {
            this.g = cVar;
        }

        public void c(int i) {
            this.h = i;
        }

        public void e(boolean z) {
            this.i = z;
        }
    }
}
