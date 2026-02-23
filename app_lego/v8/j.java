package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class j implements com.xunmeng.pinduoduo.lego.view.e {

    /* renamed from: a  reason: collision with root package name */
    private Context f7530a;
    private com.xunmeng.pinduoduo.lego.view.b b;

    public j(Context context, com.xunmeng.pinduoduo.lego.view.b bVar) {
        if (context != null) {
            this.f7530a = context;
            this.b = bVar;
            return;
        }
        throw new NullPointerException("Context must not be null in LegoV8PageProvider");
    }

    @Override // com.xunmeng.pinduoduo.lego.view.e
    public com.xunmeng.pinduoduo.lego.view.b e() {
        return this.b;
    }
}
