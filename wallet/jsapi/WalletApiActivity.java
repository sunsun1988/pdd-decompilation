package com.xunmeng.pinduoduo.wallet.jsapi;

import android.content.Intent;
import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletApiActivity extends WalletBaseActivity implements com.xunmeng.pinduoduo.wallet.common.base.a {
    private String s = null;
    private c t;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "selectPayTool") != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.xunmeng.pinduoduo.wallet.jsapi.c q(java.lang.String r6, java.lang.String r7, com.xunmeng.pinduoduo.wallet.jsapi.c.a r8) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.jsapi.WalletApiActivity.q(java.lang.String, java.lang.String, com.xunmeng.pinduoduo.wallet.jsapi.c$a):com.xunmeng.pinduoduo.wallet.jsapi.c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void r(d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JV\u0005\u0007%s", "0", dVar);
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075JW", "0");
            return;
        }
        v(dVar);
        finish();
    }

    private void v(d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JX\u0005\u0007%s", "0", this.s);
        Message0 message0 = new Message0("DDpayApiResult");
        message0.put("extra_req_tag", this.s);
        message0.put("extra_result_code", Integer.valueOf(dVar.f25723a));
        message0.put("extra_result_data", dVar.b);
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.a
    public void a(int i, int i2, Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075K8\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        c cVar = this.t;
        if (cVar != null) {
            cVar.f(i, i2, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public boolean ax() {
        c cVar = this.t;
        if (cVar != null) {
            return cVar.g();
        }
        return super.ax();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        if (this.am != null && (this.am instanceof com.aimi.android.common.interfaces.c)) {
            return ((com.aimi.android.common.interfaces.c) this.am).getPageContext();
        }
        return this.ag;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    protected void ay() {
        Map<? extends String, ? extends String> map;
        Intent intent = getIntent();
        if (intent != null && (map = (Map) j.i(intent, BaseFragment.EXTRA_KEY_REFERER)) != null) {
            this.ag.clear();
            this.ag.putAll(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        a(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JSONObject a2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        JSONObject jSONObject = null;
        if (intent != null) {
            String f = j.f(intent, "extra_req_code");
            this.s = j.f(intent, "extra_req_tag");
            String f2 = j.f(intent, "extra_req_data");
            if (f2 != null) {
                try {
                    a2 = k.a(f2);
                } catch (JSONException e) {
                    Logger.e("DDPay.WalletApiActivity", e);
                }
            } else {
                a2 = new JSONObject();
            }
            jSONObject = a2;
            this.t = q(f, this.s, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.jsapi.a

                /* renamed from: a  reason: collision with root package name */
                private final WalletApiActivity f25713a;

                @Override // com.xunmeng.pinduoduo.wallet.jsapi.c.a
                public void onResult(d dVar) {
                    this.f25713a.r(dVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25713a = this;
                }
            });
        }
        c cVar = this.t;
        if (cVar != null && jSONObject != null) {
            if (bundle != null && cVar.h(bundle)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075JB", "0");
            } else {
                this.t.d(this, jSONObject);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075JC", "0");
            finish();
        }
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
}
