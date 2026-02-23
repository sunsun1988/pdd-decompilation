package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class v implements com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e {
    public com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e d;

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e
    public void a(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075AY\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e eVar = this.d;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e
    public void c(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bg\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e eVar = this.d;
        if (eVar != null) {
            eVar.c(i);
        }
        this.d = null;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e
    public void b(int i, float f) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e eVar = this.d;
        if (eVar != null) {
            eVar.b(i, f);
        }
    }

    public boolean e() {
        if (this.d != null) {
            return true;
        }
        return false;
    }
}
