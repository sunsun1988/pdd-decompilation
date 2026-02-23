package com.xunmeng.pinduoduo.walletapi.a;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends c {

    /* renamed from: a  reason: collision with root package name */
    public String f25921a;
    public String b;
    public String c;
    public String d;

    public boolean g() {
        if (TextUtils.isEmpty(this.f25921a) || TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.walletapi.a.c
    public void e(Bundle bundle) {
        super.e(bundle);
        if (bundle != null) {
            this.f25921a = bundle.getString("extra_pay_req_prepay_id");
            this.b = bundle.getString("extra_pay_req_merchant_id");
            this.c = bundle.getString("extra_callback_scheme");
            this.d = bundle.getString("extra_pay_req_params");
        }
    }

    @Override // com.xunmeng.pinduoduo.walletapi.a.c
    public void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            bundle.putString("extra_pay_req_prepay_id", this.f25921a);
            bundle.putString("extra_pay_req_merchant_id", this.b);
            bundle.putString("extra_callback_scheme", this.c);
            bundle.putString("extra_pay_req_params", this.d);
        }
    }
}
