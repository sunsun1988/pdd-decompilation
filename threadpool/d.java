package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static final Queue<a> c = new ConcurrentLinkedQueue();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a implements c {
        public final String c;
        public final String d;
        public final Throwable e;

        @Override // com.xunmeng.pinduoduo.threadpool.c
        public Map<String, String> a() {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Caller", this.c);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "Callee", this.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "BadType", "Interrupt");
            return hashMap;
        }

        private a(String str, String str2, Throwable th) {
            this.c = str;
            this.d = str2;
            this.e = th;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.c
        public Throwable b() {
            return this.e;
        }
    }

    public static c b() {
        return c.poll();
    }

    public static void a(Thread thread) {
        Thread currentThread = Thread.currentThread();
        if (thread.getId() != currentThread.getId()) {
            String name = thread.getName();
            if ((thread instanceof ak) && (currentThread instanceof ak) && ((ak) thread).f22809a.equals(((ak) currentThread).f22809a)) {
                if (!name.startsWith(ThreadBiz.Reserved.getShortName() + "#")) {
                    return;
                }
            }
            long id = thread.getId();
            String name2 = currentThread.getName();
            Logger.logI("Tp.BR", com.xunmeng.pinduoduo.aop_defensor.h.i(Locale.getDefault(), "%s-%d is interrupted by %s-%d", name, Long.valueOf(id), name2, Long.valueOf(currentThread.getId())), "0");
            c.offer(new a(name2, name, new Throwable()));
        }
    }
}
