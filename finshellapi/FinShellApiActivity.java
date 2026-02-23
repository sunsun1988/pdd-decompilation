package com.xunmeng.pinduoduo.finshellapi;

import android.os.Bundle;
import com.xunmeng.pdd_av_foundation.a.a;
import com.xunmeng.pinduoduo.auth_pay.finshellpay.BaseFinShellApiActivity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FinShellApiActivity extends BaseFinShellApiActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.BaseFinShellApiActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.c();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        a.d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        a.f();
    }
}
