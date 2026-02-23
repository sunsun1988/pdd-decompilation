package com.xunmeng.pinduoduo.wallet_api.entity;

import android.os.Bundle;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.opensdk.a {
    public String e;

    @Override // com.xunmeng.pinduoduo.opensdk.a
    public void d(Bundle bundle) {
        super.d(bundle);
        bundle.putString("_ddp_resp_prepay_id_", this.e);
    }

    @Override // com.xunmeng.pinduoduo.opensdk.a
    protected int c() {
        return 1;
    }
}
