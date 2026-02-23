package com.xunmeng.pinduoduo.apm.avoid;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class QueuedWorkANRAvoidHelper {
    private static boolean c;
    private static Looper d;
    private static Object e;
    private static Field f;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class ProxyFinishersList<T> extends LinkedList<T> {
        private final LinkedList<T> sFinishers;

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(T t) {
            return this.sFinishers.add(t);
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public T poll() {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "ProxyFinishersList poll.");
            return null;
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
        public boolean remove(Object obj) {
            return this.sFinishers.remove(obj);
        }

        public ProxyFinishersList(LinkedList<T> linkedList) {
            this.sFinishers = linkedList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class ProxySWork<T> extends LinkedList<T> {
        private final LinkedList<T> proxy;
        private final Handler sHandler;

        private void delegateWork() {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "ProxySWork delegateWork enter, works size = " + l.w(this.proxy));
            if (l.w(this.proxy) == 0) {
                return;
            }
            final LinkedList linkedList = (LinkedList) this.proxy.clone();
            this.proxy.clear();
            this.sHandler.post(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.avoid.QueuedWorkANRAvoidHelper.ProxySWork.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            });
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(T t) {
            return this.proxy.add(t);
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.proxy.clear();
        }

        @Override // java.util.LinkedList
        public Object clone() {
            if (Build.VERSION.SDK_INT < 31) {
                delegateWork();
                return new LinkedList();
            }
            return this.proxy.clone();
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
        public int size() {
            if (Build.VERSION.SDK_INT >= 31) {
                delegateWork();
                QueuedWorkANRAvoidHelper.b();
                return 0;
            }
            return l.w(this.proxy);
        }

        public ProxySWork(LinkedList<T> linkedList, Looper looper) {
            this.proxy = linkedList;
            this.sHandler = new Handler(looper);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return true;
        }
    }

    public static synchronized void a() {
        synchronized (QueuedWorkANRAvoidHelper.class) {
            if (c) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "has init, return.");
                return;
            }
            c = true;
            if (Build.VERSION.SDK_INT >= 26 && Build.VERSION.SDK_INT < 33) {
                Class<?> cls = Class.forName("android.app.QueuedWork");
                Method declaredMethod = cls.getDeclaredMethod("getHandler", new Class[0]);
                declaredMethod.setAccessible(true);
                d = ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper();
                Field declaredField = cls.getDeclaredField("sLock");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                e = obj;
                synchronized (obj) {
                    Field declaredField2 = cls.getDeclaredField("sFinishers");
                    declaredField2.setAccessible(true);
                    declaredField2.set(null, new ProxyFinishersList((LinkedList) declaredField2.get(null)));
                }
                f = cls.getDeclaredField("sWork");
                b();
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "os version < O || >= TIRAMISU, return.");
        }
    }

    public static void b() {
        try {
            if (f == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "proxy sWork sWork Field is null.");
                return;
            }
            synchronized (e) {
                f.setAccessible(true);
                f.set(null, new ProxySWork((LinkedList) f.get(null), d));
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid.ANR", "proxy sWork success.");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Avoid.ANR", "proxy sWork fail.", th);
        }
    }
}
