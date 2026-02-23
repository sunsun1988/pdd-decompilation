package com.xunmeng.pinduoduo.meepo.core.f;

import android.os.Looper;
import com.xunmeng.pinduoduo.meepo.core.base.k;
import com.xunmeng.pinduoduo.meepo.core.f.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements c {
    private boolean b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.f.c
    public Object a(final k kVar, final Method method, final Object[] objArr, final c.a aVar) {
        if (b()) {
            try {
                method.invoke(kVar, objArr);
                return null;
            } catch (Exception e) {
                if (aVar != null) {
                    aVar.b(kVar, e);
                    return null;
                }
                return null;
            }
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).post("MainThreadInvoker#invoke", new Runnable() { // from class: com.xunmeng.pinduoduo.meepo.core.f.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    method.invoke(kVar, objArr);
                } catch (Exception e2) {
                    c.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.b(kVar, e2);
                    }
                }
            }
        });
        return null;
    }
}
