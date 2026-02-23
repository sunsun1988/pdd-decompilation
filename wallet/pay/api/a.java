package com.xunmeng.pinduoduo.wallet.pay.api;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.j;
import com.xunmeng.pinduoduo.walletapi.b;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements b {
    private Context c;
    private j d;

    private void e(j jVar, b.a aVar) {
        boolean z;
        if (jVar != null) {
            if (aVar != null && aVar.c) {
                z = true;
            } else {
                z = false;
            }
            jVar.a(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.walletapi.b
    public boolean a(b.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JM", "0");
        boolean z = false;
        if (this.c == null) {
            return false;
        }
        j jVar = this.d;
        String str = null;
        if (jVar != null && jVar.isShowing()) {
            j jVar2 = this.d;
            if (aVar != null) {
                str = aVar.f25923a;
            }
            jVar2.b(str);
        } else {
            if (aVar != null && aVar.b) {
                z = true;
            }
            if (aVar != null) {
                str = aVar.f25923a;
            }
            this.d = j.h(this.c, z, str);
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.walletapi.b
    public void b(b.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ki", "0");
        j jVar = this.d;
        if (jVar != null) {
            e(jVar, aVar);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kj", "0");
        e(j.e(), aVar);
    }

    public a(Context context) {
        this.c = context;
    }
}
