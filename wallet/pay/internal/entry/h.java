package com.xunmeng.pinduoduo.wallet.pay.internal.entry;

import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmExtraArgs;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a extends com.xunmeng.pinduoduo.wallet.common.base.d<b> {
        void a(boolean z, int i);

        void b(boolean z, int i, String str);

        void c(PayInfoResult payInfoResult);

        void d(com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar);

        void e(boolean z);

        void f(PayResultInfo payResultInfo);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b extends com.xunmeng.pinduoduo.wallet.common.base.e {
        void A(PayInfoResult payInfoResult, boolean z);

        void B(PayConfirmExtraArgs payConfirmExtraArgs);

        void C(k kVar);

        void D(Exception exc);

        void F();

        void G(com.xunmeng.pinduoduo.walletapi.a.b bVar);

        void aF();

        void y(boolean z);

        void z();
    }
}
