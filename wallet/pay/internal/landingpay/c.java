package com.xunmeng.pinduoduo.wallet.pay.internal.landingpay;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface c {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a extends com.xunmeng.pinduoduo.wallet.common.base.d<b> {
        void a();

        boolean b();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b extends com.xunmeng.pinduoduo.wallet.common.base.e {
        void a(boolean z);

        void c();

        void d();

        void e(int i, HttpError httpError);

        void hideLoading();
    }
}
