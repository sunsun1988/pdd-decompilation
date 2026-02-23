package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AccountFragment extends PDDFragment {
    private Activity d;
    private String e = com.pushsdk.a.d;

    /* JADX INFO: Access modifiers changed from: private */
    public void g(boolean z) {
        if (z) {
            RouterService.getInstance().go(this.d, com.xunmeng.pinduoduo.login.a.a.v(this.e), null);
        } else {
            RouterService.getInstance().go(this.d, com.xunmeng.pinduoduo.login.a.a.u(this.e), null);
        }
        finish();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.TagFactory
    public synchronized Object requestTag() {
        return super.requestTag();
    }

    private void f() {
        if (com.aimi.android.common.auth.b.K()) {
            if (com.xunmeng.pinduoduo.api_login.b.a.a().b().l() == LoginInfo.LoginType.WX.app_id) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Oe", "0");
                a();
                return;
            }
            DialogHelper.showContentWithBottomTwoBtnCloseBtn(getActivity(), ImString.get(R.string.app_login_account_content), false, ImString.get(R.string.app_login_cancel), null, ImString.get(R.string.app_login_account_ok), new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.AccountFragment.1
                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view) {
                    RouterService.getInstance().go(AccountFragment.this.getContext(), "login.html", null);
                }
            }, null, new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.login.AccountFragment.2
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    AccountFragment.this.finish();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Od", "0");
                }
            });
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Of", "0");
            return;
        }
        RouterService.getInstance().go(getContext(), "login.html", null);
        finish();
    }

    public void a() {
        HttpCall.get().url(com.xunmeng.pinduoduo.login.a.a.z()).tag(requestTag()).method("GET").header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.AccountFragment.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (AccountFragment.this.isAdded() && jSONObject != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Oa\u0005\u0007%s", "0", jSONObject);
                    JSONObject optJSONObject = jSONObject.optJSONObject("is_bind_white");
                    JSONObject optJSONObject2 = jSONObject.optJSONObject("binded_mobile");
                    if (optJSONObject != null && optJSONObject2 != null) {
                        boolean optBoolean = optJSONObject.optBoolean("value");
                        if (!TextUtils.isEmpty(optJSONObject2.optString(PayChannel.IconContentVO.TYPE_TEXT)) && optBoolean) {
                            AccountFragment.this.g(true);
                            return;
                        } else {
                            AccountFragment.this.g(false);
                            return;
                        }
                    }
                    AccountFragment.this.g(false);
                    return;
                }
                AccountFragment.this.g(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                AccountFragment.this.g(false);
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                AccountFragment.this.g(false);
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String url;
        if (!com.xunmeng.pinduoduo.login.a.a.A()) {
            finish();
        }
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c02b2, viewGroup, false);
        this.d = getActivity();
        Bundle arguments = getArguments();
        if (arguments != null) {
            ForwardProps forwardProps = (ForwardProps) arguments.getParcelable(BaseFragment.EXTRA_KEY_PROPS);
            Logger.logI("Pdd.AccountFragment", "props:" + forwardProps, "0");
            if (forwardProps != null && (url = forwardProps.getUrl()) != null) {
                this.e = r.a(url).getQuery();
            }
        }
        f();
        return this.rootView;
    }
}
