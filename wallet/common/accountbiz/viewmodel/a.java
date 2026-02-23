package com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f25416a = new a();

    private a() {
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageCenter.getInstance().send(new Message0("onWalletPaymentSettingStatusChanged"));
    }
}
