package com.xunmeng.pinduoduo.util.page_time;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PageLifecycleObserver implements android.arch.lifecycle.f {
    private a onPageLifecycleEvent;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void onHostPageDestroy() {
        this.onPageLifecycleEvent.a();
    }

    public PageLifecycleObserver(a aVar) {
        this.onPageLifecycleEvent = aVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        public void a() {
        }
    }
}
