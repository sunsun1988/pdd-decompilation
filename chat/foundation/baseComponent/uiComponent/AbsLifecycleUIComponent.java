package com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsLifecycleUIComponent<PROPS extends BaseProps> implements DefaultLifecycleObserver, a<PROPS> {
    protected abstract Map<String, AbsUIComponent> getChildrenComponentMap();

    public final void onLifecycleDestroy() {
        if (getChildrenComponentMap() != null && l.M(getChildrenComponentMap()) > 0) {
            for (AbsUIComponent absUIComponent : getChildrenComponentMap().values()) {
                absUIComponent.onLifecycleDestroy();
            }
        }
        onComponentDestroy();
    }

    public final void onLifecyclePause() {
        if (getChildrenComponentMap() != null && l.M(getChildrenComponentMap()) > 0) {
            for (AbsUIComponent absUIComponent : getChildrenComponentMap().values()) {
                absUIComponent.onLifecyclePause();
            }
        }
        onComponentPause();
    }

    public final void onLifecycleResume() {
        if (getChildrenComponentMap() != null && l.M(getChildrenComponentMap()) > 0) {
            for (AbsUIComponent absUIComponent : getChildrenComponentMap().values()) {
                absUIComponent.onLifecycleResume();
            }
        }
        onComponentResume();
    }

    public final void onLifecycleStart() {
        if (getChildrenComponentMap() != null && l.M(getChildrenComponentMap()) > 0) {
            for (AbsUIComponent absUIComponent : getChildrenComponentMap().values()) {
                absUIComponent.onLifecycleStart();
            }
        }
        onComponentStart();
    }

    public final void onLifecycleStop() {
        if (getChildrenComponentMap() != null && l.M(getChildrenComponentMap()) > 0) {
            for (AbsUIComponent absUIComponent : getChildrenComponentMap().values()) {
                absUIComponent.onLifecycleStop();
            }
        }
        onComponentStop();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        onLifecycleDestroy();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        onLifecyclePause();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        onLifecycleResume();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        onLifecycleStart();
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        onLifecycleStop();
    }

    public void onComponentDestroy() {
    }

    public void onComponentPause() {
    }

    public void onComponentResume() {
    }

    public void onComponentStart() {
    }

    public void onComponentStop() {
    }
}
