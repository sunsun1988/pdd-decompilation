package com.xunmeng.pinduoduo.arch.foundation.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static final com.xunmeng.pinduoduo.arch.foundation.a.c<Object, Object> f = c.f8278a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.foundation.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0460a<T> extends com.xunmeng.pinduoduo.arch.foundation.internal.b.a.a<T> {
        private com.xunmeng.pinduoduo.arch.foundation.a.e<T> c;

        @Override // com.xunmeng.pinduoduo.arch.foundation.internal.b.a.a
        protected T b() {
            com.xunmeng.pinduoduo.arch.foundation.a.e<T> eVar = this.c;
            this.c = null;
            if (eVar == null) {
                return null;
            }
            return eVar.get();
        }

        public C0460a(com.xunmeng.pinduoduo.arch.foundation.a.e<T> eVar) {
            this.c = eVar;
        }
    }

    public static <T> com.xunmeng.pinduoduo.arch.foundation.a.e<T> b(com.xunmeng.pinduoduo.arch.foundation.a.e<T> eVar) {
        return new C0460a(eVar);
    }

    public static <T> com.xunmeng.pinduoduo.arch.foundation.a.e<T> c(final T t) {
        return new com.xunmeng.pinduoduo.arch.foundation.a.e(t) { // from class: com.xunmeng.pinduoduo.arch.foundation.b.b

            /* renamed from: a  reason: collision with root package name */
            private final Object f8277a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                Object g;
                g = a.g(this.f8277a);
                return g;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8277a = t;
            }
        };
    }

    public static <T> com.xunmeng.pinduoduo.arch.foundation.a.c<T, T> a() {
        return (com.xunmeng.pinduoduo.arch.foundation.a.c<T, T>) f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object h(Object obj) {
        return obj;
    }
}
