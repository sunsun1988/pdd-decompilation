package com.xunmeng.pinduoduo.app_default_home.newc;

import android.arch.lifecycle.ViewModel;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewCustomerViewModel extends ViewModel {
    private com.xunmeng.basiccomponent.titan.push.b c;
    private int d;

    public void a(com.xunmeng.basiccomponent.titan.push.b bVar) {
        if (this.c == null) {
            this.c = bVar;
            this.d = com.xunmeng.basiccomponent.titan.i.o(10070, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000723k", "0");
        com.xunmeng.basiccomponent.titan.i.v(10070, this.d);
        this.c = null;
    }

    public void b() {
        onCleared();
    }
}
