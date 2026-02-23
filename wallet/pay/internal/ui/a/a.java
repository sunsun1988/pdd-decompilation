package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a<T> implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    protected Context f25877a;
    protected final Fragment b;

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(View view, boolean z) {
        int i;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // android.arch.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.b.getLifecycle();
    }

    public a(Fragment fragment) {
        this.b = fragment;
        this.f25877a = fragment.getContext();
    }
}
