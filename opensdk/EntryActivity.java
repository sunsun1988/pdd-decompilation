package com.xunmeng.pinduoduo.opensdk;

import android.content.Intent;
import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.entity.a;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EntryActivity extends BaseActivity {
    private int b = 0;
    private String m = com.pushsdk.a.d;

    private c t(int i) {
        if (i != 1) {
            return null;
        }
        return new com.xunmeng.pinduoduo.wallet_api.a();
    }

    private int u(int i) {
        if (i != 1) {
            if (i != 2) {
                return -1;
            }
            return 103;
        }
        return 102;
    }

    private void n() {
        if (this.b == 0) {
            if (!r()) {
                finish();
            } else if (!com.aimi.android.common.auth.b.K()) {
                o();
                this.b = 1;
            } else {
                s();
                this.b = 2;
            }
        }
    }

    private void o() {
        com.xunmeng.pinduoduo.api_login.b.a.a().b().t(this, new a.C0352a().k(101).j("2").m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("_pdd_resp_ret_", i);
        bundle.putString("_pdd_resp_info_", str);
        q(bundle);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("_pdd_key_status", this.b);
        bundle.putString("_pdd_req_referrer_", this.m);
        super.onSaveInstanceState(bundle);
    }

    private void q(Bundle bundle) {
        String f = j.f(getIntent(), "_pdd_req_pkg_name_");
        if (f == null) {
            finish();
            return;
        }
        String str = f + ".pddapi.PddEntryActivity";
        Intent intent = new Intent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        try {
            intent.setClassName(f, str);
            intent.addFlags(268435456);
            com.xunmeng.pinduoduo.sa.aop.b.a(this, intent, "com.xunmeng.pinduoduo.opensdk.EntryActivity#a");
        } catch (Exception e) {
            Logger.logE("Pdd.EntryActivity", "returnBackToSdk startActivity err" + e, "0");
        }
        finish();
    }

    private boolean r() {
        Intent intent = getIntent();
        String f = j.f(intent, "_pdd_req_pkg_name_");
        String a2 = d.a(this);
        this.m = a2;
        if (f == null || !l.R(f, a2)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074fv\u0005\u0007%s\u0005\u0007%s", "0", this.m, f);
        }
        try {
            String lowerCase = com.xunmeng.pinduoduo.aop_defensor.d.a(getPackageManager(), f, 64).signatures[0].toCharsString().toLowerCase();
            String f2 = j.f(intent, "_pdd_req_pkg_signature_");
            if (!l.R(lowerCase, f2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074g1\u0005\u0007%s\u0005\u0007%s", "0", lowerCase, f2);
                return false;
            }
            String digest = MD5Utils.digest(f2);
            intent.putExtra("_pdd_req_pkg_signature_", digest);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074g2\u0005\u0007%s", "0", digest);
            return true;
        } catch (Exception e) {
            Logger.logE("Pdd.EntryActivity", "dealWithReq get signature err:" + e, "0");
            return false;
        }
    }

    private void s() {
        Intent intent = getIntent();
        int b = j.b(intent, "_pdd_op_type_", 0);
        c t = t(b);
        int u = u(b);
        if (t == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074g8\u0005\u0007%s", "0", Integer.valueOf(b));
            p(-201, "not_support_type:" + b);
            return;
        }
        intent.putExtra("_pdd_req_referrer_", this.m);
        t.a(this, u, intent, new b() { // from class: com.xunmeng.pinduoduo.opensdk.EntryActivity.1
            @Override // com.xunmeng.pinduoduo.opensdk.b
            public void c(int i, String str) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074eP\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
                EntryActivity.this.p(i, str);
            }

            @Override // com.xunmeng.pinduoduo.opensdk.b
            public boolean b(AuthResp authResp) {
                if (authResp != null && authResp.return_code == 0) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Object[] objArr = new Object[3];
        boolean z = false;
        objArr[0] = Integer.valueOf(i);
        objArr[1] = Integer.valueOf(i2);
        if (intent == null) {
            z = true;
        }
        objArr[2] = Boolean.valueOf(z);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074fp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        if (i2 != -1) {
            return;
        }
        if (i != 101) {
            if (i == 102) {
                if (intent == null) {
                    p(-201, "result data is null, requestCode:102");
                } else {
                    q(j.n(intent));
                }
            }
        } else if (!com.aimi.android.common.auth.b.K()) {
            p(-201, "login_failed");
        } else {
            s();
            this.b = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.b = bundle.getInt("_pdd_key_status", 0);
            this.m = bundle.getString("_pdd_req_referrer_");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eO\u0005\u0007%s", "0", Integer.valueOf(this.b));
        n();
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.b = 0;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074eU", "0");
        n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected int getStatusBarColor() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isChangeStatusBarColor() {
        return true;
    }
}
