package com.xunmeng.pinduoduo.arch.vita.n;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.arch.vita.af;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h implements p {
    private final Set<String> d = new CopyOnWriteArraySet();
    private final al e;

    public h(al alVar) {
        this.e = alVar;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.p
    public void a(final List<String> list) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.p()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "FirstHitManagerImpl#compFirstHitProcess", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.arch.vita.n.i

            /* renamed from: a  reason: collision with root package name */
            private final h f8578a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8578a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8578a = this;
                this.b = list;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.n.p
    public void b(String str, String str2, String str3) {
        List<String> c = af.a().c(str, str3);
        com.xunmeng.pinduoduo.arch.vita.inner.k.a().f(c, str);
        if (!TextUtils.equals(str, "com.xunmeng.pinduoduo.web") || !com.xunmeng.pinduoduo.arch.vita.utils.a.p()) {
            if (c != null && com.xunmeng.pinduoduo.aop_defensor.l.u(c) == 1) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(c, 0);
            } else {
                return;
            }
        }
        String str4 = str;
        if (this.d.contains(str4)) {
            return;
        }
        this.d.add(str4);
        long currentTimeMillis = System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.b().n();
        com.xunmeng.pinduoduo.arch.vita.utils.e.g(str4, !TextUtils.isEmpty(str2), str3, this.e.c(str4), currentTimeMillis, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(List list) {
        String str;
        boolean z;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (!this.d.contains(str2)) {
                this.d.add(str2);
                long currentTimeMillis = System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.b().n();
                LocalComponentInfo d = this.e.d(str2);
                if (d != null) {
                    str = d.version;
                    z = true;
                } else {
                    str = "0.0.0";
                    z = false;
                }
                com.xunmeng.pinduoduo.arch.vita.utils.e.g(str2, z, com.pushsdk.a.d, str, currentTimeMillis, true);
            }
        }
    }
}
