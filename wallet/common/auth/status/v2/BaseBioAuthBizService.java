package com.xunmeng.pinduoduo.wallet.common.auth.status.v2;

import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.view.Window;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BaseBioAuthBizService implements android.arch.lifecycle.f, TagFactory, com.xunmeng.pinduoduo.wallet.common.base.c {
    protected final com.xunmeng.pinduoduo.wallet.common.base.services.a dialogFragmentManager;
    protected FragmentActivity mActivity;
    protected com.xunmeng.pinduoduo.wallet.common.fingerprint.c mFingerprintHelper;
    protected final com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b mInputData;
    protected final a mResultCallback;
    protected final com.xunmeng.pinduoduo.wallet.common.auth.status.a mModel = com.xunmeng.pinduoduo.wallet.common.d.a.d(this);
    private final LoadingViewHolder mLoadingViewHolder = new LoadingViewHolder();
    private final List<Object> requestTags = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(int i, String str);

        void b(FragmentActivity fragmentActivity, boolean z, String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void forwardPasswordAuth(boolean z, String str) {
        a aVar = this.mResultCallback;
        if (aVar != null) {
            aVar.b(this.mActivity, z, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public FragmentManager getDialogFragmentManager() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideLoading() {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            this.mLoadingViewHolder.hideLoading();
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075CV", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyResult(int i, String str) {
        a aVar = this.mResultCallback;
        if (aVar != null) {
            aVar.a(i, str);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Cu", "0");
        HttpCall.cancel(this.requestTags);
        this.mActivity = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showLoading() {
        Dialog dialog;
        Window window;
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            View findViewById = this.mActivity.findViewById(16908290);
            List<Fragment> fragments = this.mActivity.getSupportFragmentManager().getFragments();
            if (!fragments.isEmpty()) {
                Fragment fragment = (Fragment) l.y(fragments, l.u(fragments) - 1);
                if ((fragment instanceof DialogFragment) && (dialog = ((DialogFragment) fragment).getDialog()) != null && (window = dialog.getWindow()) != null) {
                    findViewById = window.getDecorView();
                }
            }
            this.mLoadingViewHolder.showLoading(findViewById, (String) null, true, LoadingType.BLACK.name);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Cv", "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showNetworkFailureTip(View.OnClickListener onClickListener) {
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this.mActivity).title(ImString.get(R.string.wallet_common_err_network)).confirm(ImString.get(R.string.wallet_common_err_known)).onConfirm(onClickListener).setOnCloseBtnClickListener(onClickListener).create().show();
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075D1", "0");
        }
    }

    public BaseBioAuthBizService(FragmentActivity fragmentActivity, a aVar, com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b bVar) {
        this.mActivity = fragmentActivity;
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().a(this);
        }
        this.mResultCallback = aVar;
        this.mInputData = bVar;
        this.dialogFragmentManager = new com.xunmeng.pinduoduo.wallet.common.base.services.a("DDPay.BaseBioAuthBizService", this);
    }

    public BaseBioAuthBizService(FragmentActivity fragmentActivity, a aVar, com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b bVar, com.xunmeng.pinduoduo.wallet.common.base.services.a aVar2, com.xunmeng.pinduoduo.wallet.common.fingerprint.c cVar) {
        this.mActivity = fragmentActivity;
        if (fragmentActivity != null) {
            fragmentActivity.getLifecycle().a(this);
        }
        this.mResultCallback = aVar;
        this.mInputData = bVar;
        this.dialogFragmentManager = aVar2;
        this.mFingerprintHelper = cVar;
    }

    @Override // com.aimi.android.common.interfaces.TagFactory
    public Object requestTag() {
        String str = StringUtil.get32UUID();
        this.requestTags.add(str);
        return str;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public void showLoading(String str, String... strArr) {
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public FragmentActivity getActivity() {
        return this.mActivity;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.c
    public boolean isLegallyLoading() {
        return false;
    }
}
