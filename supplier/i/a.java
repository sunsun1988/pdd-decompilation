package com.xunmeng.pinduoduo.supplier.i;

import android.content.Context;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.supplier.b;
import com.xunmeng.pinduoduo.supplier.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends b implements c {
    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.e = (String) cls.getMethod("getOAID", Context.class).invoke(cls.newInstance(), context);
            Logger.i("Identifier", "oaid is: %s", this.e);
            g(this.e);
        } catch (Exception unused) {
        }
        this.f = true;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        return this.e;
    }
}
