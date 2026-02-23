package com.xunmeng.pinduoduo.push.a.a;

import com.xunmeng.pinduoduo.arch.foundation.a.e;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.push.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0798a<T> extends com.xunmeng.pinduoduo.arch.foundation.internal.b.a.a<T> {
        private e<T> c;

        @Override // com.xunmeng.pinduoduo.arch.foundation.internal.b.a.a
        protected T b() {
            e<T> eVar = this.c;
            this.c = null;
            if (eVar == null) {
                return null;
            }
            return eVar.get();
        }

        public C0798a(e<T> eVar) {
            this.c = eVar;
        }
    }

    public static <T> e<T> a(e<T> eVar) {
        return new C0798a(eVar);
    }
}
