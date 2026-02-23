package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.item;

import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.PopupContainer.ag;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.b;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a<M extends d, V extends b> extends com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.a<M, V> {
    public ag z;

    public void A(PopupComponent<? super BaseProps, ?, ?, ?> popupComponent, BaseProps baseProps, boolean z) {
        ag agVar = this.z;
        if (agVar != null) {
            agVar.d(popupComponent, baseProps, z);
        }
    }

    public boolean B() {
        ag agVar = this.z;
        if (agVar == null || agVar.g() <= 1) {
            return false;
        }
        return true;
    }

    public void C() {
        ag agVar = this.z;
        if (agVar != null) {
            agVar.e(true);
        }
    }

    public a(V v, M m) {
        super(v, m);
    }
}
