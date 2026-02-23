package com.xunmeng.pinduoduo.sku_checkout.checkout.components;

import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private View f21232a;
    public boolean f;
    protected InterfaceC0863a g;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0863a {
        boolean isOrdering();
    }

    public a(View view, InterfaceC0863a interfaceC0863a) {
        this(view, interfaceC0863a, false);
    }

    protected abstract void d(View view);

    public a(View view, InterfaceC0863a interfaceC0863a, boolean z) {
        this.f21232a = view;
        this.f = z;
        this.g = interfaceC0863a;
        d(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean h() {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ak() && this.g.isOrdering()) {
            return true;
        }
        return false;
    }

    public View i() {
        return this.f21232a;
    }
}
