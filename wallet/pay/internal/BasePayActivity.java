package com.xunmeng.pinduoduo.wallet.pay.internal;

import android.os.Bundle;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity;
import com.xunmeng.pinduoduo.wallet.common.error.v2.g;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BasePayActivity extends WalletBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    protected g f25743a;

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    /* renamed from: q */
    public abstract ViewGroup getRootView();

    protected abstract void r(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f25743a = new g(com.xunmeng.pinduoduo.wallet.common.error.b.b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public boolean ax() {
        return false;
    }
}
