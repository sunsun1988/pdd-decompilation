package com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import okhttp3.af;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.net_adapter.hera.specialcode.a {
    @Override // com.xunmeng.pinduoduo.net_adapter.hera.specialcode.a
    public boolean a(ah ahVar, QuickCall quickCall, String str, com.xunmeng.pinduoduo.net_adapter.hera.specialcode.c cVar) {
        String str2;
        boolean z;
        if (b.a().useVerifyAuthTokenFeature() && !TextUtils.isEmpty(str)) {
            int p = ahVar.p();
            af n = ahVar.n();
            boolean r = quickCall.r();
            com.xunmeng.pinduoduo.net_base.hera.model.d b = com.xunmeng.pinduoduo.arch.quickcall.a.b.b(n);
            if (n != null && n.j() != null) {
                str2 = n.j().toString();
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (p == 200) {
                boolean onApiSuccess = VerifyAuthTokenProcessor.onApiSuccess(str2, str);
                if (!r) {
                    if (onApiSuccess) {
                        z = c.b().c(str2, new Pair<>(quickCall, cVar));
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (b != null) {
                            b.aC = true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
