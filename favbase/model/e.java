package com.xunmeng.pinduoduo.favbase.model;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e<T> extends MutableLiveData<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f15172a = -1;
    public T b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a<T> implements Observer<T> {

        /* renamed from: a  reason: collision with root package name */
        private int f15173a;
        private Observer<T> b;
        private e<T> c;
        private boolean d;

        @Override // android.arch.lifecycle.Observer
        public void onChanged(T t) {
            if (this.f15173a >= this.c.f15172a) {
                if (this.d && this.c.b != null) {
                    this.b.onChanged(this.c.b);
                    return;
                }
                return;
            }
            this.f15173a = this.c.f15172a;
            this.b.onChanged(t);
        }

        a(Observer<T> observer, e<T> eVar, boolean z) {
            this.f15173a = eVar.f15172a;
            this.b = observer;
            this.c = eVar;
            this.d = z;
        }
    }

    public void e() {
        this.b = null;
    }

    @Override // android.arch.lifecycle.LiveData
    public void observe(LifecycleOwner lifecycleOwner, Observer<T> observer) {
        c(lifecycleOwner, observer, false);
    }

    public void c(LifecycleOwner lifecycleOwner, Observer<T> observer, boolean z) {
        super.observe(lifecycleOwner, new a(observer, this, z));
    }

    public void d(T t) {
        this.b = t;
        postValue(t);
    }

    @Override // android.arch.lifecycle.MutableLiveData, android.arch.lifecycle.LiveData
    public void postValue(T t) {
        this.f15172a++;
        super.postValue(t);
    }

    @Override // android.arch.lifecycle.MutableLiveData, android.arch.lifecycle.LiveData
    public void setValue(T t) {
        this.f15172a++;
        super.setValue(t);
    }
}
