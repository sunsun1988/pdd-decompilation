package com.xunmeng.pinduoduo.timeline.work.a;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.j;
import com.xunmeng.pinduoduo.timeline.work.a.a;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private final Set<LiveData> d = Collections.newSetFromMap(new IdentityHashMap());

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.work.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    static class C0920a<T> extends j<T> {
        private final a c;

        /* JADX WARN: Multi-variable type inference failed */
        C0920a(a aVar, LiveData<T> liveData) {
            this.c = aVar;
            a(liveData, new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.work.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0920a f25063a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f25063a.setValue(obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25063a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.arch.lifecycle.j, android.arch.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            this.c.b(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.arch.lifecycle.j, android.arch.lifecycle.LiveData
        public void onInactive() {
            super.onInactive();
            this.c.c(this);
        }
    }

    public <T> LiveData<T> a(LiveData<T> liveData) {
        return new C0920a(this, liveData);
    }

    public void b(LiveData liveData) {
        this.d.add(liveData);
    }

    public void c(LiveData liveData) {
        this.d.remove(liveData);
    }
}
