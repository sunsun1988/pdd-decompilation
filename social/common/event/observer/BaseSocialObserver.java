package com.xunmeng.pinduoduo.social.common.event.observer;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.event.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseSocialObserver implements Observer<b>, f {
    private a<b> observerHandler;
    private LifecycleOwner owner;
    List<b> queue = new ArrayList();
    private boolean shouldSkipEvent;

    private synchronized void executeAction() {
        if (l.u(this.queue) > 0) {
            merge();
            executeNow();
            clearQueue();
        }
    }

    protected abstract void executeNow();

    protected abstract void merge();

    protected abstract boolean shouldMerged();

    private void clearQueue() {
        this.queue.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int compareWithScid(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            return jSONObject.optString("scid").compareTo(jSONObject2.optString("scid"));
        }
        return 0;
    }

    @Override // android.arch.lifecycle.Observer
    public void onChanged(b bVar) {
        if (this.shouldSkipEvent) {
            this.shouldSkipEvent = false;
        } else if (bVar == null) {
        } else {
            this.queue.add(bVar);
            if (!shouldMerged() || this.owner.getLifecycle().c().isAtLeast(Lifecycle.State.STARTED)) {
                executeAction();
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void unregisterObserver() {
        a<b> aVar = this.observerHandler;
        if (aVar != null) {
            aVar.d(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void executeOnStart() {
        if (shouldMerged()) {
            executeAction();
        }
    }

    public void setObserverInfo(LifecycleOwner lifecycleOwner, a<b> aVar, boolean z) {
        lifecycleOwner.getLifecycle().a(this);
        this.owner = lifecycleOwner;
        this.observerHandler = aVar;
        this.shouldSkipEvent = z;
    }
}
