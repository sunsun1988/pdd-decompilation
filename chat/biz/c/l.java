package com.xunmeng.pinduoduo.chat.biz.c;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l extends com.xunmeng.pinduoduo.chat.api.foundation.a {

    /* renamed from: a  reason: collision with root package name */
    public final Map<Integer, Map<Long, m>> f9083a = new HashMap();
    public final Map<Integer, Long> b = new HashMap();
    private final a g = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a implements Runnable {
        private int d;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(l.this.f9083a, Integer.valueOf(this.d));
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Long l = (Long) entry.getKey();
                    m mVar = (m) entry.getValue();
                    if (l.equals((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(l.this.b, Integer.valueOf(this.d)))) {
                        if (!mVar.c(p.c(l))) {
                            mVar.a(p.c(l));
                        }
                    } else {
                        mVar.b(p.c(l));
                    }
                }
            }
        }

        public void c(int i) {
            this.d = i;
        }

        public int b() {
            return this.d;
        }
    }

    public static l c() {
        return (l) o.a(l.class);
    }

    public void d(int i, long j, m mVar) {
        if (i > 0) {
            Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f9083a, Integer.valueOf(i));
            if (map == null) {
                map = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.f9083a, Integer.valueOf(i), map);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, Long.valueOf(j), mVar);
            Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, Integer.valueOf(i));
            if (l == null || j > p.c(l)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, Integer.valueOf(i), Long.valueOf(j));
                e(i);
            }
        }
    }

    public void f(int i) {
        if (i > 0) {
            this.f9083a.remove(Integer.valueOf(i));
            this.b.remove(Integer.valueOf(i));
            if (this.g.b() == i) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.g);
            }
        }
    }

    public void e(int i) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.g);
        this.g.c(i);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("GoodsVideoService#postPlay", this.g, 800L);
    }
}
