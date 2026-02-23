package com.xunmeng.pinduoduo.app_pay.core.cell;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7675a;
    private final String c;
    private final String d;
    private final String e;

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d, com.xunmeng.pinduoduo.app_pay.core.cell.a
    public void dispatch() {
        if (com.android.efix.d.c(new Object[0], this, f7675a, false, 4020).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bZ", "0");
        this.callback.d(91, this.mPayInfo);
        com.xunmeng.pinduoduo.app_pay.f.b("Pay.BankTransferCell#dispatch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.core.cell.c

            /* renamed from: a  reason: collision with root package name */
            private final b f7676a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7676a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7676a = this;
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        boolean z;
        String j;
        this.callback.d(92, this.mPayInfo);
        if (!TextUtils.isEmpty(this.e) && !com.xunmeng.pinduoduo.aop_defensor.l.R("null", this.e)) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("Pay.BankTransferCell", "use acsUrl? " + z, "0");
        if (z) {
            j = this.e;
        } else {
            j = com.xunmeng.pinduoduo.app_pay.core.j.j(this.c, this.d);
        }
        RouterService.getInstance().go(this.mFragment.getContext(), j, null);
        sendMessage(1);
        super.dispatch();
    }

    public b(d dVar, String str, String str2, String str3) {
        super(dVar);
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.d
    int getPeriod() {
        return 4;
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.cell.a
    a next() {
        return null;
    }
}
