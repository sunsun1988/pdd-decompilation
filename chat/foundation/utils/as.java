package com.xunmeng.pinduoduo.chat.foundation.utils;

import com.xunmeng.pinduoduo.chat.foundation.utils.as;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class as {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11368a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.foundation.utils.as$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1<T> implements a<T> {
        public static com.android.efix.a b;
        Runnable c = null;
        final /* synthetic */ a d;
        final /* synthetic */ long e;

        @Override // com.xunmeng.pinduoduo.chat.foundation.utils.as.a
        public void a(final T t) {
            if (com.android.efix.d.c(new Object[]{t}, this, b, false, 21569).f1422a) {
                return;
            }
            if (this.c != null) {
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).removeCallbacks(this.c);
            }
            final a aVar = this.d;
            this.c = new Runnable(aVar, t) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.at

                /* renamed from: a  reason: collision with root package name */
                private final as.a f11369a;
                private final Object b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11369a.a(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11369a = aVar;
                    this.b = t;
                }
            };
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).postDelayed("SampleUtils#debounce", this.c, this.e);
        }

        AnonymousClass1(a aVar, long j) {
            this.d = aVar;
            this.e = j;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a<T> {
        void a(T t);
    }

    public static <T> a<T> b(a<T> aVar, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, new Long(j)}, null, f11368a, true, 21568);
        if (c.f1422a) {
            return (a) c.b;
        }
        aVar.getClass();
        return new AnonymousClass1(aVar, j);
    }
}
