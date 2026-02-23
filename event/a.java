package com.xunmeng.pinduoduo.event;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Class<? extends c> b;
    private com.xunmeng.pinduoduo.event.f.a c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0620a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14626a = new a();
    }

    public static com.xunmeng.pinduoduo.event.f.a a() {
        return C0620a.f14626a.c;
    }

    private static void d() {
        b = com.xunmeng.pinduoduo.event_impl.a.class;
    }

    a() {
        Class<? extends c> cls = b;
        if (cls != null) {
            try {
                this.c = cls.newInstance().a();
            } catch (Exception unused) {
            }
        }
        e();
    }

    static {
        d();
    }

    private void e() {
    }
}
