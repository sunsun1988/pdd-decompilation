package com.xunmeng.pinduoduo.meepo.core.f;

import com.xunmeng.pinduoduo.meepo.core.base.k;
import com.xunmeng.pinduoduo.meepo.core.f.c;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(Method method, k kVar, Object[] objArr, c.a aVar) {
        try {
            method.invoke(kVar, objArr);
        } catch (Exception e) {
            if (aVar != null) {
                aVar.b(kVar, e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.f.c
    public Object a(final k kVar, final Method method, final Object[] objArr, final c.a aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "BackgroundInvoker#invoke", new NoLogRunnable(method, kVar, objArr, aVar) { // from class: com.xunmeng.pinduoduo.meepo.core.f.b

            /* renamed from: a  reason: collision with root package name */
            private final Method f18131a;
            private final k b;
            private final Object[] c;
            private final c.a d;

            @Override // java.lang.Runnable
            public void run() {
                a.b(this.f18131a, this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18131a = method;
                this.b = kVar;
                this.c = objArr;
                this.d = aVar;
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return z.a(this);
            }
        });
        return null;
    }
}
