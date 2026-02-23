package com.xunmeng.pinduoduo.chat.foundation.baseComponent.component;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.a;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsComponent<PROPS extends BaseProps, M extends d, V extends b, P extends a> extends AbsLifecycleComponent<PROPS, M, V, P> {
    private Map<String, AbsComponent> childrenComponentMap = new HashMap();
    private List<e> listenerList = new CopyOnWriteArrayList();
    public Context mContext;
    public AbsComponent parentComponent;
    private PROPS props;
    private View uiView;

    public void broadcastEvent(Event event) {
        AbsComponent<PROPS, M, V, P> absComponent = this;
        while (true) {
            AbsComponent<PROPS, M, V, P> absComponent2 = absComponent.parentComponent;
            if (absComponent2 != null) {
                absComponent = absComponent2;
            } else {
                absComponent.handleEventBroadcast(event);
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.f
    public boolean dispatchSingleEvent(Event event) {
        AbsComponent<PROPS, M, V, P> absComponent = this;
        while (true) {
            AbsComponent<PROPS, M, V, P> absComponent2 = absComponent.parentComponent;
            if (absComponent2 != null) {
                absComponent = absComponent2;
            } else {
                return absComponent.handleFromSingleEvent(event);
            }
        }
    }

    public AbsComponent findComponent(String str) {
        AbsComponent<PROPS, M, V, P> absComponent = this;
        while (true) {
            AbsComponent<PROPS, M, V, P> absComponent2 = absComponent.parentComponent;
            if (absComponent2 != null) {
                absComponent = absComponent2;
            } else {
                return absComponent.traverseGetComponent(str);
            }
        }
    }

    private void unRegisterAllEventListener() {
        this.listenerList.clear();
    }

    public void addChildComponent(AbsComponent absComponent, Context context, View view, PROPS props) {
        if (absComponent != null) {
            absComponent.parentComponent = this;
            absComponent.onComponentCreate(context, view, props);
            l.I(this.childrenComponentMap, absComponent.getName(), absComponent);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public final void addComponentEventListener(e eVar) {
        if (!this.listenerList.contains(eVar)) {
            this.listenerList.add(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.d
    public boolean dispatchEvent(Event event) {
        AbsComponent absComponent = this.parentComponent;
        if (absComponent != null) {
            if (absComponent.dispatchEvent(event)) {
                return true;
            }
            return handleEvent(event);
        }
        return handleEvent(event);
    }

    public boolean handleEvent(Event event) {
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsComponent absComponent : map.values()) {
                if (absComponent.handleEvent(event)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public final void notifyOutListener(Event event) {
        Iterator V = l.V(this.listenerList);
        while (V.hasNext()) {
            ((e) V.next()).handleEvent(event);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public void onComponentCreate(Context context, View view, PROPS props) {
        this.mContext = context;
        this.props = props;
        getView();
        getModel();
        getPresenter();
        getPresenter().D = this;
        getPresenter().E = this;
        getPresenter().F = this;
        getView().P = this;
        getView().Q = this;
        getView().R = this;
        this.uiView = getView().f(context, view, props);
        getView().T(getPresenter());
        getPresenter().a();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public void onComponentDestroy() {
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null && l.M(map) > 0) {
            for (AbsComponent absComponent : this.childrenComponentMap.values()) {
                absComponent.onComponentDestroy();
            }
        }
        getPresenter().M();
        getView().g();
        unRegisterAllEventListener();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public void onComponentPause() {
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null && l.M(map) > 0) {
            for (AbsComponent absComponent : this.childrenComponentMap.values()) {
                absComponent.onComponentPause();
            }
        }
        getPresenter().K();
        getView().l();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public void onComponentResume() {
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null && l.M(map) > 0) {
            for (AbsComponent absComponent : this.childrenComponentMap.values()) {
                absComponent.onComponentResume();
            }
        }
        getPresenter().L();
        getView().S();
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public void unRegisterComponentEventListener(e eVar) {
        if (this.listenerList.contains(eVar)) {
            this.listenerList.remove(eVar);
        }
    }

    private void handleEventBroadcast(Event event) {
        handleEventFromBroadcast(event);
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsComponent absComponent : map.values()) {
                absComponent.handleEventBroadcast(event);
            }
        }
    }

    private boolean handleFromSingleEvent(Event event) {
        if (handleSingleEvent(event)) {
            return true;
        }
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsComponent absComponent : map.values()) {
                if (absComponent.handleFromSingleEvent(event)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    protected void handleEventFromBroadcast(Event event) {
        getPresenter().I(event);
    }

    protected boolean handleSingleEvent(Event event) {
        return getPresenter().J(event);
    }

    public AbsComponent traverseGetComponent(String str) {
        if (l.R(getName(), str)) {
            return this;
        }
        Map<String, AbsComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsComponent absComponent : map.values()) {
                AbsComponent traverseGetComponent = absComponent.traverseGetComponent(str);
                if (traverseGetComponent != null) {
                    return traverseGetComponent;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public final PROPS getProps() {
        return this.props;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent
    public final View getUIView() {
        return this.uiView;
    }
}
