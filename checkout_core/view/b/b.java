package com.xunmeng.pinduoduo.checkout_core.view.b;

import android.content.Context;
import android.view.View;
import com.android.efix.d;
import com.android.efix.e;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13211a;
    public a b;
    public View c;
    public boolean d;
    public Context e;

    public abstract void f(View view);

    public boolean isLoading() {
        e c = d.c(new Object[0], this, f13211a, false, 5568);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.b.isLoading();
    }

    public boolean isPaying() {
        e c = d.c(new Object[0], this, f13211a, false, 5571);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.b.isPaying();
    }

    public b(Context context, View view, a aVar) {
        this.d = false;
        this.e = context;
        this.b = aVar;
        this.c = view;
        this.d = com.aimi.android.common.auth.b.S();
        f(view);
    }
}
