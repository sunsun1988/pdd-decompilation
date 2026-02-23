package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class x implements MessageQueue.IdleHandler {

    /* renamed from: a  reason: collision with root package name */
    public final List<MainIdleTask> f22854a = new ArrayList();
    public final Map<MainIdleTask, Runnable> b = new HashMap();
    private final Handler f = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        MainIdleTask f22855a;

        a(MainIdleTask mainIdleTask) {
            this.f22855a = mainIdleTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.b.remove(this.f22855a);
            at atVar = new at(this.f22855a.threadBiz, this.f22855a.name, ThreadType.MainThread);
            atVar.p = true;
            atVar.f = this.f22855a.enqueueUptime;
            atVar.o = aw.f;
            atVar.s();
            String e = bb.e(this.f22855a.threadBiz, this.f22855a.name, bb.h(this.f22855a.threadBiz));
            long uptimeMillis = SystemClock.uptimeMillis();
            w.f("TP.TIdler", e, ThreadType.MainThread);
            this.f22855a.queueIdle();
            w.h("TP.TIdler", e, ThreadType.MainThread, SystemClock.uptimeMillis() - uptimeMillis);
            atVar.t();
            au.b().f(atVar);
            x.this.f22854a.remove(this.f22855a);
            if (x.this.f22854a.isEmpty()) {
                Looper.myQueue().removeIdleHandler(x.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(MainIdleTask mainIdleTask) {
        d(mainIdleTask, 5000L);
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f22854a);
        while (V.hasNext()) {
            MainIdleTask mainIdleTask = (MainIdleTask) V.next();
            at atVar = new at(mainIdleTask.threadBiz, mainIdleTask.name, ThreadType.MainThread);
            atVar.p = true;
            atVar.f = mainIdleTask.enqueueUptime;
            atVar.o = aw.f;
            atVar.s();
            String e = bb.e(mainIdleTask.threadBiz, mainIdleTask.name, bb.h(mainIdleTask.threadBiz));
            long uptimeMillis = SystemClock.uptimeMillis();
            w.f("TP.MIdler", e, ThreadType.MainThread);
            boolean queueIdle = mainIdleTask.queueIdle();
            w.h("TP.MIdler", e, ThreadType.MainThread, SystemClock.uptimeMillis() - uptimeMillis);
            Runnable remove = this.b.remove(mainIdleTask);
            if (remove != null) {
                this.f.removeCallbacks(remove);
            }
            atVar.t();
            if (!queueIdle) {
                V.remove();
            }
            au.b().f(atVar);
        }
        if (!this.f22854a.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(MainIdleTask mainIdleTask, long j) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f22854a.isEmpty()) {
                Looper.myQueue().addIdleHandler(this);
            }
            this.f22854a.add(mainIdleTask);
            a aVar = new a(mainIdleTask);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, mainIdleTask, aVar);
            this.f.postDelayed(aVar, j);
        } else if (aw.f22816a) {
        } else {
            throw new IllegalStateException("You can only do this in UI thread!");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(MainIdleTask mainIdleTask) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f22854a.remove(mainIdleTask);
            Runnable remove = this.b.remove(mainIdleTask);
            if (remove != null) {
                this.f.removeCallbacks(remove);
            }
            if (this.f22854a.isEmpty()) {
                Looper.myQueue().removeIdleHandler(this);
            }
        } else if (aw.f22816a) {
        } else {
            throw new IllegalStateException("You can only do this in UI thread!");
        }
    }
}
