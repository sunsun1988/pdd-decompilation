package com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.c;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.f;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class AbsUIComponent<PROPS extends BaseProps> extends AbsLifecycleUIComponent<PROPS> implements c, f {
    private Map<String, AbsUIComponent> childrenComponentMap = new ConcurrentHashMap();
    private Map<String, AbsUIComponent> eventTargetComponentMap = new ConcurrentHashMap();
    public Context mContext;
    public View mUIView;
    public AbsUIComponent parentComponent;
    private PROPS props;

    public final void broadcastEvent(Event event) {
        AbsUIComponent<PROPS> absUIComponent = this;
        while (true) {
            AbsUIComponent<PROPS> absUIComponent2 = absUIComponent.parentComponent;
            if (absUIComponent2 != null) {
                absUIComponent = absUIComponent2;
            } else {
                absUIComponent.handleEventBroadcast(event);
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.f
    public final boolean dispatchSingleEvent(Event event) {
        AbsUIComponent<PROPS> absUIComponent = this;
        while (true) {
            AbsUIComponent<PROPS> absUIComponent2 = absUIComponent.parentComponent;
            if (absUIComponent2 != null) {
                absUIComponent = absUIComponent2;
            } else {
                return absUIComponent.handleFromSingleEvent(event);
            }
        }
    }

    public final AbsUIComponent findComponent(String str) {
        AbsUIComponent<PROPS> absUIComponent = this;
        while (true) {
            AbsUIComponent<PROPS> absUIComponent2 = absUIComponent.parentComponent;
            if (absUIComponent2 != null) {
                absUIComponent = absUIComponent2;
            } else {
                return absUIComponent.traverseGetComponent(str);
            }
        }
    }

    private boolean handleFromSingleEvent(Event event) {
        if (this.eventTargetComponentMap.containsKey(event.name)) {
            return ((AbsUIComponent) l.h(this.eventTargetComponentMap, event.name)).handleFromSingleEvent(event);
        }
        if (handleSingleEvent(event)) {
            return true;
        }
        Map<String, AbsUIComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsUIComponent absUIComponent : map.values()) {
                if (absUIComponent.handleFromSingleEvent(event)) {
                    if (!this.eventTargetComponentMap.containsKey(event.name)) {
                        l.I(this.eventTargetComponentMap, event.name, absUIComponent);
                    }
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void addChildComponent(AbsUIComponent absUIComponent, Context context, View view, PROPS props) {
        if (absUIComponent != null) {
            absUIComponent.parentComponent = this;
            absUIComponent.onComponentCreate(context, view, props);
            l.I(this.childrenComponentMap, absUIComponent.getName(), absUIComponent);
        }
    }

    public void onComponentCreate(Context context, View view, PROPS props) {
        this.mContext = context;
        this.props = props;
    }

    private void handleEventBroadcast(Event event) {
        handleBroadcastEvent(event);
        Map<String, AbsUIComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsUIComponent absUIComponent : map.values()) {
                absUIComponent.handleEventBroadcast(event);
            }
        }
    }

    private AbsUIComponent traverseGetComponent(String str) {
        if (l.R(getName(), str)) {
            return this;
        }
        Map<String, AbsUIComponent> map = this.childrenComponentMap;
        if (map != null) {
            for (AbsUIComponent absUIComponent : map.values()) {
                AbsUIComponent traverseGetComponent = absUIComponent.traverseGetComponent(str);
                if (traverseGetComponent != null) {
                    return traverseGetComponent;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleBroadcastEvent(Event event) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean handleSingleEvent(Event event) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsLifecycleUIComponent
    protected final Map<String, AbsUIComponent> getChildrenComponentMap() {
        return this.childrenComponentMap;
    }

    public Context getContext() {
        return this.mContext;
    }

    public final PROPS getProps() {
        return this.props;
    }
}
