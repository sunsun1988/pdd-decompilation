package com.xunmeng.pinduoduo.chat.api.d;

import android.content.Intent;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class e {
    private Map<Integer, a<?>> d = new HashMap();

    public abstract <I, O> void a(int i, c<I, O> cVar, I i2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a<O> {

        /* renamed from: a  reason: collision with root package name */
        final com.xunmeng.pinduoduo.chat.api.d.a<O> f8955a;
        final c<?, O> b;

        a(com.xunmeng.pinduoduo.chat.api.d.a<O> aVar, c<?, O> cVar) {
            this.f8955a = aVar;
            this.b = cVar;
        }
    }

    private <O> void e(int i, Intent intent, a<O> aVar) {
        aVar.f8955a.a(aVar.b.b(i, intent));
    }

    public <I, O> d<I> b(final int i, final c<I, O> cVar, com.xunmeng.pinduoduo.chat.api.d.a<O> aVar) {
        l.I(this.d, Integer.valueOf(i), new a(aVar, cVar));
        return new d<I>() { // from class: com.xunmeng.pinduoduo.chat.api.d.e.1
            @Override // com.xunmeng.pinduoduo.chat.api.d.d
            public void a(I i2) {
                e.this.a(i, cVar, i2);
            }
        };
    }

    public boolean c(int i, int i2, Intent intent) {
        a<?> remove = this.d.remove(Integer.valueOf(i));
        if (remove != null && remove.f8955a != null && remove.b != null) {
            e(i2, intent, remove);
            return true;
        }
        return false;
    }
}
