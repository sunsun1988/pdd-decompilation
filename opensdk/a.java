package com.xunmeng.pinduoduo.opensdk;

import android.os.Bundle;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public int f18616a;
    public String b;

    protected abstract int c();

    public void d(Bundle bundle) {
        bundle.putInt("_pdd_resp_ret_", this.f18616a);
        bundle.putString("_pdd_resp_info_", this.b);
        bundle.putInt("_pdd_op_type_", c());
    }
}
