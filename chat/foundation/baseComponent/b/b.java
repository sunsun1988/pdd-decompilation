package com.xunmeng.pinduoduo.chat.foundation.baseComponent.b;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.a;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.AbsComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class b<PROPS extends BaseProps, P extends a> implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.d {
    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.c P;
    public f Q;
    public AbsComponent R;

    /* renamed from: a  reason: collision with root package name */
    private P f11039a;

    public abstract View f(Context context, View view, PROPS props);

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.d
    public final boolean dispatchEvent(Event event) {
        return U().handleEvent(event);
    }

    public final void T(P p) {
        this.f11039a = p;
    }

    public void S() {
    }

    public final P U() {
        return this.f11039a;
    }

    public void g() {
    }

    public void l() {
    }
}
