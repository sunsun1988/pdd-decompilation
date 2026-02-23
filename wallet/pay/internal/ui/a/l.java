package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PaySignInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l extends com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.a<PaySignInfo> {
    public a d;
    private com.xunmeng.pinduoduo.wallet.common.auth.passwd.i j;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public void f(PaySignInfo paySignInfo) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075N9\u0005\u0007%s", "0", paySignInfo);
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.i iVar = this.j;
        if (iVar != null && paySignInfo != null) {
            boolean b = iVar.b(paySignInfo.signTipText);
            this.j.e(paySignInfo.signDefSelected);
            this.j.f(b);
        }
    }

    public void e(View view) {
        if (this.j == null) {
            View findViewById = view.findViewById(R.id.pdd_res_0x7f090cd5);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091b68);
            TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f090c0a);
            if (findViewById != null && textView != null && textView2 != null) {
                com.xunmeng.pinduoduo.wallet.common.auth.passwd.i iVar = new com.xunmeng.pinduoduo.wallet.common.auth.passwd.i(this.b, findViewById, textView, textView2);
                this.j = iVar;
                iVar.f25435a = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.a.m

                    /* renamed from: a  reason: collision with root package name */
                    private final l f25883a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25883a.i();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25883a = this;
                    }
                };
            }
        }
    }

    public boolean g() {
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.i iVar = this.j;
        if (iVar != null && iVar.d()) {
            return true;
        }
        return false;
    }

    public boolean h() {
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.i iVar = this.j;
        if (iVar != null && iVar.c()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.i iVar;
        a aVar = this.d;
        if (aVar != null && (iVar = this.j) != null) {
            aVar.a(iVar.c());
        }
    }

    public l(Fragment fragment) {
        super(fragment);
    }
}
