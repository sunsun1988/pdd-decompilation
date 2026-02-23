package com.xunmeng.pinduoduo.wallet.common.base.services;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LiveDataBus extends ViewModel {
    private static final int INIT_VERSION = -1;
    private static final String TAG = "DDPay.LiveDataBus";
    private final Map<String, BusLiveData<?>> busMap = new ConcurrentHashMap();
    private LifecycleOwner lifecycleOwner;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class BusLiveData<T> extends MutableLiveData<T> {
        private static final String TAG = "DDPay.BusLiveData";
        private T stickyValue;
        private int version = -1;
        private final List<WeakReference<Observer<?>>> observers = new LinkedList();

        @Override // android.arch.lifecycle.LiveData
        public void observe(LifecycleOwner lifecycleOwner, Observer<T> observer) {
            observe(lifecycleOwner, observer, false);
        }

        public void observe(Observer<T> observer) {
            observe((Observer) observer, false);
        }

        public Observer<T> observeEternal(Observer<T> observer) {
            return observeEternal(observer, false);
        }

        public void removeStickyValue() {
            this.stickyValue = null;
        }

        public BusLiveData() {
        }

        public void observe(LifecycleOwner lifecycleOwner, Observer<T> observer, boolean z) {
            a aVar = new a(observer, this, z);
            super.observe(lifecycleOwner, aVar);
            this.observers.add(new WeakReference<>(aVar));
        }

        public void observe(Observer<T> observer, boolean z) {
            observe(LiveDataBus.this.lifecycleOwner, observer, z);
        }

        public Observer<T> observeEternal(Observer<T> observer, boolean z) {
            a aVar = new a(observer, this, z);
            super.observeForever(aVar);
            this.observers.add(new WeakReference<>(aVar));
            return aVar;
        }

        public Iterator<WeakReference<Observer<?>>> observerIterator() {
            return l.V(this.observers);
        }

        public void postStickyValue(T t) {
            this.stickyValue = t;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ep", "0");
            postValue(t);
        }

        @Override // android.arch.lifecycle.MutableLiveData, android.arch.lifecycle.LiveData
        public void postValue(T t) {
            this.version++;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075DK", "0");
            super.postValue(t);
        }

        public void setStickyValue(T t) {
            this.stickyValue = t;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Eo", "0");
            setValue(t);
        }

        @Override // android.arch.lifecycle.MutableLiveData, android.arch.lifecycle.LiveData
        public void setValue(T t) {
            this.version++;
            Logger.logI(TAG, "[setValue]: " + t, "0");
            super.setValue(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class a<T> implements Observer<T> {
        private int b;
        private Observer<? super T> c;
        private BusLiveData<T> d;
        private boolean e;

        a(Observer<? super T> observer, BusLiveData<T> busLiveData, boolean z) {
            this.b = ((BusLiveData) busLiveData).version;
            this.c = observer;
            this.d = busLiveData;
            this.e = z;
        }

        @Override // android.arch.lifecycle.Observer
        public void onChanged(T t) {
            if (this.b >= ((BusLiveData) this.d).version) {
                if (this.e && ((BusLiveData) this.d).stickyValue != null) {
                    this.c.onChanged((Object) ((BusLiveData) this.d).stickyValue);
                    return;
                }
                return;
            }
            this.b = ((BusLiveData) this.d).version;
            this.c.onChanged(t);
        }
    }

    public BusLiveData<Object> getChannel(String str) {
        return getChannel(str, Object.class);
    }

    public <T> BusLiveData<T> getChannel(String str, Class<T> cls) {
        if (!this.busMap.containsKey(str)) {
            l.I(this.busMap, str, new BusLiveData());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075D0\u0005\u0007%s\u0005\u0007%s", "0", str, cls.getSimpleName());
        return (BusLiveData) l.h(this.busMap, str);
    }

    public static LiveDataBus getInstance(FragmentActivity fragmentActivity) {
        LiveDataBus liveDataBus = (LiveDataBus) ViewModelProviders.of(fragmentActivity).get(LiveDataBus.class);
        liveDataBus.setLifecycleOwner(fragmentActivity);
        return liveDataBus;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        for (Map.Entry<String, BusLiveData<?>> entry : this.busMap.entrySet()) {
            BusLiveData<?> value = entry.getValue();
            Iterator<WeakReference<Observer<?>>> observerIterator = value.observerIterator();
            while (observerIterator.hasNext()) {
                Observer<?> observer = observerIterator.next().get();
                if (observer != null) {
                    value.removeObserver(observer);
                }
            }
        }
        this.busMap.clear();
        this.lifecycleOwner = null;
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.lifecycleOwner = lifecycleOwner;
    }
}
