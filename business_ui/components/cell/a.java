package com.xunmeng.pinduoduo.business_ui.components.cell;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected Context f8870a;
    protected ViewGroup b;
    public View c;
    protected boolean d;

    public abstract void e();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract void j(d dVar);

    public <V extends View> V f(int i) {
        return (V) this.c.findViewById(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, ViewGroup viewGroup, boolean z) {
        this.f8870a = context;
        this.b = viewGroup;
        this.d = z;
        if (z) {
            this.d = com.aimi.android.common.auth.b.S();
        }
        this.c = LayoutInflater.from(context).inflate(g(), viewGroup, true);
        e();
    }
}
