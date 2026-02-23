package com.xunmeng.pinduoduo.business_ui.components.tag;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    Context f8876a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Drawable f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int g();

    public Drawable b(int i) {
        return this.f8876a.getResources().getDrawable(i);
    }

    public int c(int i) {
        return this.f8876a.getResources().getColor(i);
    }

    public a(Context context) {
        this.f8876a = context;
    }
}
