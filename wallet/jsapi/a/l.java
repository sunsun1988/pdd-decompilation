package com.xunmeng.pinduoduo.wallet.jsapi.a;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService;
import com.xunmeng.pinduoduo.wallet.jsapi.c;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l extends b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25721a;
    private BioAuthBizService m;

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void e(Fragment fragment, final JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{fragment, jSONObject}, this, f25721a, false, 18368).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JS", "0");
        String optString = jSONObject.optString("business_scene_code");
        if (!TextUtils.isEmpty(optString)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kb", "0");
            com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b bVar = new com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b();
            bVar.c = jSONObject;
            final WeakReference weakReference = new WeakReference(fragment);
            BioAuthBizService bioAuthBizService = new BioAuthBizService(fragment.getActivity(), new BaseBioAuthBizService.a() { // from class: com.xunmeng.pinduoduo.wallet.jsapi.a.l.1
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
                public void a(int i, String str) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, c, false, 18366).f1422a) {
                        return;
                    }
                    l.this.l("[doService] onResult", i, str);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
                public void b(FragmentActivity fragmentActivity, boolean z, String str) {
                    Fragment fragment2;
                    if (!com.android.efix.d.c(new Object[]{fragmentActivity, new Byte(z ? (byte) 1 : (byte) 0), str}, this, c, false, 18367).f1422a && (fragment2 = (Fragment) weakReference.get()) != null) {
                        l.this.k(fragment2, jSONObject, str);
                    }
                }
            }, bVar);
            this.m = bioAuthBizService;
            bioAuthBizService.authenticate(optString);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kc", "0");
        k(fragment, jSONObject, null);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public void f(int i, int i2, Intent intent) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f25721a, false, 18370).f1422a) {
            return;
        }
        if (intent != null) {
            str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "pay_token");
        } else {
            str = null;
        }
        if (this.m != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kq", "0");
            if (c() == i) {
                this.m.checkReopenFingerprintOnPasswordAuth(str);
            }
        } else if (c() == i && i2 == -1) {
            l("[onPwdActivityResult]", 60006, str);
        } else {
            l("[onActivityResult]", 60000, str);
        }
    }

    public void k(Fragment fragment, JSONObject jSONObject, String str) {
        if (com.android.efix.d.c(new Object[]{fragment, jSONObject, str}, this, f25721a, false, 18369).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kd", "0");
        try {
            jSONObject.put("type", 1);
            if (str != null) {
                jSONObject.put("verify_tip", str);
            }
        } catch (Throwable th) {
            Logger.e("DDPay.VerifyPwdService", th);
        }
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(fragment.getContext(), "wallet_passwd.html").s(jSONObject).x(c(), fragment));
    }

    public void l(String str, int i, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), str2}, this, f25721a, false, 18371).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.jsapi.d dVar = new com.xunmeng.pinduoduo.wallet.jsapi.d(this.i);
        if (!TextUtils.isEmpty(str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KM\u0005\u0007%s", "0", str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pay_token", str2);
            } catch (JSONException e) {
                Logger.e("DDPay.VerifyPwdService", e);
            }
            dVar.f25723a = 0;
            dVar.b = jSONObject.toString();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KZ\u0005\u0007%s", "0", str);
            dVar.f25723a = i;
        }
        j(dVar);
    }

    public l(c.a aVar, String str) {
        super(aVar, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.jsapi.a.b, com.xunmeng.pinduoduo.wallet.jsapi.c
    public int c() {
        return 10007;
    }
}
