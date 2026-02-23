package com.xunmeng.pinduoduo.chat.newChat.base.msglist.b;

import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.c;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.f;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private f e;
    private c f;

    public void c(AbsUIComponent absUIComponent) {
        this.e = null;
        this.f = null;
    }

    public static a a() {
        return (a) o.a(a.class);
    }

    public void b(AbsUIComponent absUIComponent) {
        this.e = absUIComponent;
        this.f = absUIComponent;
    }

    public boolean d(Event event) {
        f fVar = this.e;
        if (fVar != null) {
            return fVar.dispatchSingleEvent(event);
        }
        return false;
    }
}
