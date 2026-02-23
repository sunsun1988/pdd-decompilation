package com.xunmeng.pinduoduo.wallet.common.auth.passwd.b;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c implements b {
    private final Activity f;

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void a(JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.putExtra("key_password_set_result", String.valueOf(jSONObject));
        Activity activity = this.f;
        if (activity != null) {
            activity.setResult(-1, intent);
            this.f.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void b(int i) {
        Intent intent = new Intent();
        intent.putExtra("foreset_error_code", i);
        Activity activity = this.f;
        if (activity != null) {
            activity.setResult(0, intent);
            this.f.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void c() {
        Intent intent = new Intent();
        intent.putExtra("is_success", true);
        Activity activity = this.f;
        if (activity != null) {
            activity.setResult(-1, intent);
            this.f.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void d(String str) {
        Activity activity = this.f;
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void e(String str) {
        Intent intent = new Intent();
        intent.putExtra("pay_token", str);
        Activity activity = this.f;
        if (activity != null) {
            activity.setResult(-1, intent);
            this.f.finish();
        }
    }

    public c(Activity activity) {
        this.f = activity;
    }
}
