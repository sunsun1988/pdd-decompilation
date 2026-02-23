package com.xunmeng.pinduoduo.personal_center.util;

import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class s<T> extends CMTCallback<T> {

    /* renamed from: a  reason: collision with root package name */
    private a f19214a;
    public long g = 1000;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public PddHandler f19216a = ThreadPool.getInstance().newMainHandler(ThreadBiz.Personal);
        d b;

        public void c() {
            this.f19216a.removeCallbacksAndMessages(null);
        }

        private a() {
        }

        public a(d dVar) {
            this.b = dVar;
        }
    }

    public abstract void f(int i, T t);

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
    public void onResponseSuccess(final int i, final T t) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.personal_center.util.s.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                s.this.f(i, t);
            }
        };
        a aVar = this.f19214a;
        if (aVar != null && !aVar.b.b()) {
            this.f19214a.f19216a.postDelayed("WatchCallback#onResponseSuccess", runnable, this.g);
        } else {
            runnable.run();
        }
    }

    public s(a aVar) {
        this.f19214a = aVar;
    }
}
