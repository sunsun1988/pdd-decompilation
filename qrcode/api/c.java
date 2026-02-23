package com.xunmeng.pinduoduo.qrcode.api;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f19669a;
    public int b;
    public int c;
    public int d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private c f = new c(null);

        public a a(String str) {
            this.f.f19669a = str;
            return this;
        }

        public a b(int i) {
            this.f.b = i;
            return this;
        }

        public a c(int i) {
            this.f.c = i;
            return this;
        }

        public a d(EccLevel eccLevel) {
            this.f.d = c.e(eccLevel);
            return this;
        }

        public c e() {
            return this.f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.qrcode.api.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19670a;

        static {
            int[] iArr = new int[EccLevel.values().length];
            f19670a = iArr;
            try {
                iArr[EccLevel.M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19670a[EccLevel.Q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19670a[EccLevel.H.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19670a[EccLevel.L.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int e(EccLevel eccLevel) {
        int i = AnonymousClass1.f19670a[eccLevel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                return 8;
            }
            return 6;
        }
        return 4;
    }

    /* synthetic */ c(AnonymousClass1 anonymousClass1) {
        this();
    }

    private c() {
    }
}
