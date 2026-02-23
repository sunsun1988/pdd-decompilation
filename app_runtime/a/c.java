package com.xunmeng.pinduoduo.app_runtime.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface c<T> {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements c<Boolean> {
        private final boolean d;

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        /* renamed from: c */
        public Boolean b() {
            return Boolean.valueOf(this.d);
        }

        public a(boolean z) {
            this.d = z;
        }

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        public String a() {
            return "battery_state_change";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b implements c<Boolean> {
        private final boolean d;

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        /* renamed from: c */
        public Boolean b() {
            return Boolean.valueOf(this.d);
        }

        public b(boolean z) {
            this.d = z;
        }

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        public String a() {
            return "foreground_change";
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_runtime.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0418c implements c<Integer> {
        private final int d;

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        /* renamed from: c */
        public Integer b() {
            return Integer.valueOf(this.d);
        }

        public C0418c(int i) {
            this.d = i;
        }

        @Override // com.xunmeng.pinduoduo.app_runtime.a.c
        public String a() {
            return "screen_state_change";
        }
    }

    String a();

    T b();
}
