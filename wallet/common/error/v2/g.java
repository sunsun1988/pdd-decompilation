package com.xunmeng.pinduoduo.wallet.common.error.v2;

import android.text.TextUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends a {
    @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.a
    public com.xunmeng.pinduoduo.wallet.common.error.e b(int i, String str) {
        com.xunmeng.pinduoduo.wallet.common.error.e eVar;
        if (this.f25528a != null) {
            eVar = this.f25528a.a(i, str);
        } else {
            eVar = null;
        }
        if (eVar == null) {
            eVar = new com.xunmeng.pinduoduo.wallet.common.error.e(2);
        }
        com.xunmeng.pinduoduo.wallet.common.error.b b = com.xunmeng.pinduoduo.wallet.common.error.b.b();
        if (TextUtils.isEmpty(eVar.c)) {
            if (!TextUtils.isEmpty(str)) {
                eVar.c = str;
            } else {
                eVar.c = b.d(R.string.wallet_common_error_unknown);
            }
        }
        if (TextUtils.isEmpty(eVar.d)) {
            eVar.d = b.d(R.string.wallet_common_confirm);
        }
        if (TextUtils.isEmpty(eVar.e)) {
            eVar.e = b.d(R.string.wallet_common_cancel);
        }
        return eVar;
    }

    public g(com.xunmeng.pinduoduo.wallet.common.error.f fVar) {
        super(fVar);
    }
}
