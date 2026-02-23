package com.xunmeng.pinduoduo.wallet.common.auth.status.v2;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.AuthBiometricResponse;
import com.xunmeng.pinduoduo.wallet.common.auth.status.bean.QueryAuthModeResponse;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintAuthenticateDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintException;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.f;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BioAuthBizService extends BaseBioAuthBizService {
    private boolean mNeedReopenFingerprint;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements f.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChallengeFactorResp f25454a;
        private boolean n = false;

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void c(int i) {
            String str;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dd\u0005\u0007%s", "0", Integer.valueOf(i));
            BioAuthBizService bioAuthBizService = BioAuthBizService.this;
            bioAuthBizService.mNeedReopenFingerprint = bioAuthBizService.mFingerprintHelper.m(i);
            if (BioAuthBizService.this.mNeedReopenFingerprint) {
                str = ImString.getString((int) R.string.wallet_common_finger_downgrade_verify_tip);
            } else {
                str = null;
            }
            BioAuthBizService bioAuthBizService2 = BioAuthBizService.this;
            bioAuthBizService2.forwardPasswordAuth(bioAuthBizService2.mNeedReopenFingerprint, str);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void h(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, int i, CharSequence charSequence) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Dk\u0005\u0007%s", "0", charSequence);
            BioAuthBizService.this.dialogFragmentManager.c(fingerprintAuthenticateDialogFragment);
            if (p()) {
                BioAuthBizService bioAuthBizService = BioAuthBizService.this;
                bioAuthBizService.forwardPasswordAuth(bioAuthBizService.mNeedReopenFingerprint, ImString.getString((int) R.string.wallet_common_finger_failed_verify_tip));
            }
        }

        AnonymousClass2(ChallengeFactorResp challengeFactorResp) {
            this.f25454a = challengeFactorResp;
        }

        private void o() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075E0", "0");
            if (p()) {
                BioAuthBizService bioAuthBizService = BioAuthBizService.this;
                bioAuthBizService.forwardPasswordAuth(bioAuthBizService.mNeedReopenFingerprint, null);
            }
        }

        private boolean p() {
            if (this.n) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075E1", "0");
                return false;
            }
            this.n = true;
            return true;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public Map<String, String> d(String str) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "challenge_factor", this.f25454a.challengeFactor);
            return hashMap;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public FingerprintAuthenticateDialogFragment.a e() {
            return FingerprintAuthenticateDialogFragment.d().c(false).a(ImString.getString((int) R.string.wallet_common_finger_dialog_enable_title)).e(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.f

                /* renamed from: a  reason: collision with root package name */
                private final BioAuthBizService.AnonymousClass2 f25460a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25460a.m(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25460a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void f(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            BioAuthBizService.this.dialogFragmentManager.a(fingerprintAuthenticateDialogFragment, "DDPay.BioAuthBizService");
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void g(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, String str, String str2) {
            BioAuthBizService.this.dialogFragmentManager.c(fingerprintAuthenticateDialogFragment);
            if (p()) {
                BioAuthBizService.this.onFingerprintAuthSuccess(this.f25454a, str2);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void i(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dl", "0");
            if (fingerprintAuthenticateDialogFragment != null) {
                fingerprintAuthenticateDialogFragment.b(ImString.getString((int) R.string.wallet_common_dialog_finger_auth_title_fail));
                fingerprintAuthenticateDialogFragment.c(ImString.get(R.string.wallet_common_finger_switch_pwd_verify), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.g

                    /* renamed from: a  reason: collision with root package name */
                    private final BioAuthBizService.AnonymousClass2 f25461a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25461a.l(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25461a = this;
                    }
                }, ImString.getString((int) R.string.wallet_common_cancel), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.h

                    /* renamed from: a  reason: collision with root package name */
                    private final BioAuthBizService.AnonymousClass2 f25462a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25462a.k(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25462a = this;
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void j(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            BioAuthBizService.this.dialogFragmentManager.c(fingerprintAuthenticateDialogFragment);
            o();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void k(View view) {
            o();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void l(View view) {
            o();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void m(View view) {
            o();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 extends com.xunmeng.pinduoduo.wallet.common.network.a<AuthBiometricResponse> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChallengeFactorResp f25455a;
        final /* synthetic */ String b;

        AnonymousClass3(ChallengeFactorResp challengeFactorResp, String str) {
            this.f25455a = challengeFactorResp;
            this.b = str;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: d */
        public void onResponseSuccess(int i, AuthBiometricResponse authBiometricResponse) {
            String str;
            BioAuthBizService.this.hideLoading();
            if (authBiometricResponse != null) {
                str = authBiometricResponse.token;
            } else {
                str = null;
            }
            boolean z = false;
            if (!TextUtils.isEmpty(str)) {
                BioAuthBizService.this.notifyResult(0, str);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Db", "0");
            BioAuthBizService bioAuthBizService = BioAuthBizService.this;
            if (authBiometricResponse != null && authBiometricResponse.isNeedReopen()) {
                z = true;
            }
            bioAuthBizService.mNeedReopenFingerprint = z;
            BioAuthBizService bioAuthBizService2 = BioAuthBizService.this;
            bioAuthBizService2.forwardPasswordAuth(bioAuthBizService2.mNeedReopenFingerprint, null);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: e */
        public void onResponseErrorWithAction(int i, HttpError httpError, AuthBiometricResponse authBiometricResponse, Action action) {
            boolean z;
            String str;
            BioAuthBizService.this.hideLoading();
            BioAuthBizService bioAuthBizService = BioAuthBizService.this;
            if (authBiometricResponse != null && authBiometricResponse.isNeedReopen()) {
                z = true;
            } else {
                z = false;
            }
            bioAuthBizService.mNeedReopenFingerprint = z;
            if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                str = httpError.getError_msg();
            } else {
                str = null;
            }
            BioAuthBizService bioAuthBizService2 = BioAuthBizService.this;
            bioAuthBizService2.forwardPasswordAuth(bioAuthBizService2.mNeedReopenFingerprint, str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(ChallengeFactorResp challengeFactorResp, String str, View view) {
            BioAuthBizService.this.onFingerprintAuthSuccess(challengeFactorResp, str);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
        public void onFailure(Exception exc) {
            BioAuthBizService.this.hideLoading();
            BioAuthBizService bioAuthBizService = BioAuthBizService.this;
            final ChallengeFactorResp challengeFactorResp = this.f25455a;
            final String str = this.b;
            bioAuthBizService.showNetworkFailureTip(new View.OnClickListener(this, challengeFactorResp, str) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.i

                /* renamed from: a  reason: collision with root package name */
                private final BioAuthBizService.AnonymousClass3 f25463a;
                private final ChallengeFactorResp b;
                private final String c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25463a.f(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25463a = this;
                    this.b = challengeFactorResp;
                    this.c = str;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authFingerprint(ChallengeFactorResp challengeFactorResp) {
        String str = null;
        if (this.mActivity == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Dw", "0");
            notifyResult(60003, null);
            return;
        }
        if (this.mFingerprintHelper == null) {
            this.mFingerprintHelper = new com.xunmeng.pinduoduo.wallet.common.fingerprint.c();
        }
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dx", "0");
            this.mFingerprintHelper.f();
            com.xunmeng.pinduoduo.wallet.common.fingerprint.f.c(this.mFingerprintHelper, new AnonymousClass2(challengeFactorResp));
        } catch (FingerprintException e) {
            Logger.w("DDPay.BioAuthBizService", "[authFingerprint]", e);
            com.xunmeng.pinduoduo.wallet.common.fingerprint.b.a(e, false);
            boolean l = this.mFingerprintHelper.l(e);
            this.mNeedReopenFingerprint = l;
            if (l) {
                str = ImString.getString((int) R.string.wallet_common_finger_downgrade_verify_tip);
            }
            forwardPasswordAuth(this.mNeedReopenFingerprint, str);
        }
    }

    private boolean checkFingerprintDeviceSupport(String str) {
        if (this.mFingerprintHelper == null) {
            this.mFingerprintHelper = new com.xunmeng.pinduoduo.wallet.common.fingerprint.c();
        }
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075D4\u0005\u0007%s", "0", str);
            return this.mFingerprintHelper.j();
        } catch (FingerprintException e) {
            Logger.w("DDPay.BioAuthBizService", str, e);
            com.xunmeng.pinduoduo.wallet.common.fingerprint.b.a(e, false);
            this.mNeedReopenFingerprint = false;
            forwardPasswordAuth(false, null);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNetworkFailureTip() {
        showNetworkFailureTip(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.e

            /* renamed from: a  reason: collision with root package name */
            private final BioAuthBizService f25459a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25459a.lambda$showNetworkFailureTip$0$BioAuthBizService(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25459a = this;
            }
        });
    }

    public void authenticate(String str) {
        Logger.logI("DDPay.BioAuthBizService", "[authenticate] for: " + str, "0");
        this.mNeedReopenFingerprint = false;
        if (AbTest.instance().isFlowControl("ab_wallet_bio_auth_precheck_device_5980", false)) {
            if (this.mActivity == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075D3", "0");
                notifyResult(60003, null);
                return;
            } else if (!checkFingerprintDeviceSupport("[authenticate.queryAuthMode]")) {
                return;
            }
        }
        showLoading();
        this.mModel.b(str, new com.xunmeng.pinduoduo.wallet.common.network.a<QueryAuthModeResponse>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseSuccess(int i, QueryAuthModeResponse queryAuthModeResponse) {
                boolean z = true;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075CN\u0005\u0007%s", "0", queryAuthModeResponse);
                if ((queryAuthModeResponse == null || !queryAuthModeResponse.isBiometricAvailable()) ? false : false) {
                    BioAuthBizService.this.mModel.a(new com.xunmeng.pinduoduo.wallet.common.network.a<ChallengeFactorResp>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthBizService.1.1
                        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                        /* renamed from: b */
                        public void onResponseSuccess(int i2, ChallengeFactorResp challengeFactorResp) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CM\u0005\u0007%s", "0", challengeFactorResp);
                            BioAuthBizService.this.hideLoading();
                            if (challengeFactorResp != null && !TextUtils.isEmpty(challengeFactorResp.challengeFactor)) {
                                BioAuthBizService.this.authFingerprint(challengeFactorResp);
                            } else {
                                BioAuthBizService.this.forwardPasswordAuth(BioAuthBizService.this.mNeedReopenFingerprint, null);
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                        /* renamed from: c */
                        public void onResponseErrorWithAction(int i2, HttpError httpError, ChallengeFactorResp challengeFactorResp, Action action) {
                            BioAuthBizService.this.hideLoading();
                            BioAuthBizService.this.forwardPasswordAuth(BioAuthBizService.this.mNeedReopenFingerprint, null);
                        }

                        @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
                        public void onFailure(Exception exc) {
                            BioAuthBizService.this.hideLoading();
                            BioAuthBizService.this.showNetworkFailureTip();
                        }
                    });
                    return;
                }
                BioAuthBizService.this.hideLoading();
                BioAuthBizService bioAuthBizService = BioAuthBizService.this;
                bioAuthBizService.forwardPasswordAuth(bioAuthBizService.mNeedReopenFingerprint, null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, QueryAuthModeResponse queryAuthModeResponse, Action action) {
                BioAuthBizService.this.hideLoading();
                BioAuthBizService bioAuthBizService = BioAuthBizService.this;
                bioAuthBizService.forwardPasswordAuth(bioAuthBizService.mNeedReopenFingerprint, null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                BioAuthBizService.this.hideLoading();
                BioAuthBizService.this.showNetworkFailureTip();
            }
        });
    }

    public BioAuthAftercareService getAftercareService() {
        return new BioAuthAftercareService(this.mActivity, this.mResultCallback, this.mInputData, this.dialogFragmentManager, this.mFingerprintHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFingerprintAuthSuccess(ChallengeFactorResp challengeFactorResp, String str) {
        showLoading();
        com.xunmeng.pinduoduo.wallet.common.auth.status.bean.a aVar = new com.xunmeng.pinduoduo.wallet.common.auth.status.bean.a();
        aVar.f25447a = challengeFactorResp.challengeFactor;
        aVar.b = str;
        aVar.c = this.mInputData.d();
        aVar.d = this.mInputData.e();
        aVar.e = challengeFactorResp.penetrateField;
        this.mModel.c(aVar, new AnonymousClass3(challengeFactorResp, str));
    }

    public void checkReopenFingerprintOnPasswordAuth(String str) {
        if (!TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CR", "0");
            if (this.mNeedReopenFingerprint) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075CS", "0");
                this.mNeedReopenFingerprint = false;
                getAftercareService().authFingerprintForReopen(str);
                return;
            }
            notifyResult(0, str);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CT", "0");
        notifyResult(60006, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showNetworkFailureTip$0$BioAuthBizService(View view) {
        notifyResult(60006, null);
    }

    public BioAuthBizService(FragmentActivity fragmentActivity, BaseBioAuthBizService.a aVar, com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b bVar) {
        super(fragmentActivity, aVar, bVar);
    }
}
