package com.xunmeng.pinduoduo.timeline.work.a;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.j;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.work.a.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.work.a.c$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1<In> implements Observer<In> {

        /* renamed from: a  reason: collision with root package name */
        Out f25064a = null;
        final /* synthetic */ Object b;
        final /* synthetic */ android.arch.a.c.a c;
        final /* synthetic */ j d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, Out] */
        public final /* synthetic */ void e(Object obj, android.arch.a.c.a aVar, Object obj2, j jVar) {
            synchronized (obj) {
                ?? a2 = aVar.a(obj2);
                PLog.logI("LiveDataUtils", "onChange newOutput is " + ((Object) a2) + ", mCurrentOutput is " + this.f25064a + " , equals is " + q.a(this.f25064a, a2), "0");
                Out out = this.f25064a;
                if (out == 0 && a2 != 0) {
                    this.f25064a = a2;
                    jVar.postValue(a2);
                } else if (out != 0 && !out.equals(a2)) {
                    this.f25064a = a2;
                    jVar.postValue(a2);
                }
            }
        }

        AnonymousClass1(Object obj, android.arch.a.c.a aVar, j jVar) {
            this.b = obj;
            this.c = aVar;
            this.d = jVar;
        }

        @Override // android.arch.lifecycle.Observer
        public void onChanged(final In in2) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final Object obj = this.b;
            final android.arch.a.c.a aVar = this.c;
            final j jVar = this.d;
            threadPool.ioTask(threadBiz, "LiveDataUtils#dedupedMappedLiveDataFor", new Runnable(this, obj, aVar, in2, jVar) { // from class: com.xunmeng.pinduoduo.timeline.work.a.d

                /* renamed from: a  reason: collision with root package name */
                private final c.AnonymousClass1 f25065a;
                private final Object b;
                private final android.arch.a.c.a c;
                private final Object d;
                private final j e;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25065a.e(this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25065a = this;
                    this.b = obj;
                    this.c = aVar;
                    this.d = in2;
                    this.e = jVar;
                }
            });
        }
    }

    public static <In, Out> LiveData<Out> a(LiveData<In> liveData, android.arch.a.c.a<In, Out> aVar) {
        Object obj = new Object();
        j jVar = new j();
        jVar.a(liveData, new AnonymousClass1(obj, aVar, jVar));
        return jVar;
    }
}
