package com.xunmeng.pinduoduo.wallet.pay.internal.confirm;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.interfaces.TagFactory;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.card.n;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.error.v2.h;
import com.xunmeng.pinduoduo.wallet.common.fastbind.FastBindHandler;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintAuthenticateDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintException;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.f;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.sms.g;
import com.xunmeng.pinduoduo.wallet.common.sms.k;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.MessageDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.PayingDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.DeductIncreaseParam;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.DetainResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.GuideBindCardResp;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionCard;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PaySignInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryExtraArgs;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.n;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayBaseDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayChangeCardDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayFaceDetectSuccessDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.PaySecurityCodeDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.PayMethodConfirmUI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayConfirmActivity extends BasePayActivity implements z.b {
    private ab bK;
    private z.a bL;
    private PayConfirmDialogFragment bM;
    private PayConfirmFingerprintDialogFragment bN;
    private com.xunmeng.pinduoduo.wallet.common.sms.g bP;
    private com.xunmeng.pinduoduo.wallet.common.sms.k bS;
    private boolean bT;
    private boolean bX;
    @EventTrackInfo(key = "page_name", value = "duoduowallet_payment")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "78122")
    private String pageSn;
    private final com.xunmeng.pinduoduo.wallet.common.fingerprint.c bO = new com.xunmeng.pinduoduo.wallet.common.fingerprint.c();
    private boolean bQ = true;
    private final FastBindHandler bR = new FastBindHandler();
    private final Runnable bU = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.a

        /* renamed from: a  reason: collision with root package name */
        private final PayConfirmActivity f25775a;

        @Override // java.lang.Runnable
        public void run() {
            this.f25775a.s();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25775a = this;
        }
    };
    private final View.OnClickListener bV = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.b

        /* renamed from: a  reason: collision with root package name */
        private final PayConfirmActivity f25800a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25800a.bf(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25800a = this;
        }
    };
    private final View.OnClickListener bW = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.l

        /* renamed from: a  reason: collision with root package name */
        private final PayConfirmActivity f25811a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25811a.be(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25811a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements f.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChallengeFactorResp f25761a;
        final /* synthetic */ String b;
        private boolean o = false;

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void c(int i) {
            int i2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kx\u0005\u0007%s", "0", Integer.valueOf(i));
            boolean m = PayConfirmActivity.this.bO.m(i);
            ab abVar = PayConfirmActivity.this.bK;
            if (m) {
                i2 = 3;
            } else {
                i2 = 9;
            }
            abVar.v = i2;
            PayConfirmActivity.this.bL.m(m);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void h(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, int i, CharSequence charSequence) {
            int i2;
            boolean z = true;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075L7\u0005\u0007%s", "0", charSequence);
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Le\u0005\u0007%s", "0", charSequence);
            if (this.o) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Lf", "0");
                return;
            }
            this.o = true;
            z = (Build.VERSION.SDK_INT < 23 || i != 7) ? false : false;
            ab abVar = PayConfirmActivity.this.bK;
            if (z) {
                i2 = 6;
            } else {
                i2 = 9;
            }
            abVar.v = i2;
            PayConfirmActivity.this.bL.m(false);
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("4879141");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "biomatric_result", "0");
            EventTrackSafetyUtils.trackEvent(PayConfirmActivity.this, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
        }

        AnonymousClass1(ChallengeFactorResp challengeFactorResp, String str) {
            this.f25761a = challengeFactorResp;
            this.b = str;
        }

        private void p() {
            PayConfirmActivity.this.w();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public Map<String, String> d(String str) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "challenge_factor", this.f25761a.challengeFactor);
            return hashMap;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public FingerprintAuthenticateDialogFragment.a e() {
            return FingerprintAuthenticateDialogFragment.d().c(true).b(PayConfirmActivity.this.bK.D).a(PayConfirmActivity.this.bY(R.string.wallet_common_dialog_finger_pay_title)).d(5802102).e(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.t

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity.AnonymousClass1 f25816a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25816a.n(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25816a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void f(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            PayConfirmActivity.this.cu(fingerprintAuthenticateDialogFragment);
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(PayConfirmActivity.this, "4879139");
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void g(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, String str, String str2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KD", "0");
            PayConfirmActivity.this.aI(fingerprintAuthenticateDialogFragment);
            if (this.o) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075KE", "0");
                return;
            }
            this.o = true;
            PayConfirmActivity.this.bL.p(this.f25761a, str2, this.b);
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("4879141");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "biomatric_result", "1");
            EventTrackSafetyUtils.trackEvent(PayConfirmActivity.this, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void i(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LH", "0");
            if (fingerprintAuthenticateDialogFragment != null) {
                fingerprintAuthenticateDialogFragment.b(PayConfirmActivity.this.bY(R.string.wallet_common_dialog_finger_auth_title_fail));
                fingerprintAuthenticateDialogFragment.c(PayConfirmActivity.this.bY(R.string.wallet_common_switch_pwd_pay), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.u

                    /* renamed from: a  reason: collision with root package name */
                    private final PayConfirmActivity.AnonymousClass1 f25817a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25817a.m(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25817a = this;
                    }
                }, PayConfirmActivity.this.bY(R.string.wallet_common_cancel), new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.v

                    /* renamed from: a  reason: collision with root package name */
                    private final PayConfirmActivity.AnonymousClass1 f25818a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25818a.l(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25818a = this;
                    }
                });
                Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("4879141");
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "biomatric_result", "0");
                EventTrackSafetyUtils.trackEvent(PayConfirmActivity.this, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void j(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            PayConfirmActivity.this.aI(fingerprintAuthenticateDialogFragment);
            PayConfirmActivity.this.bK.v = 7;
            p();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void l(View view) {
            PayConfirmActivity.this.w();
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4879140");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void m(View view) {
            PayConfirmActivity.this.bL.n(null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void n(View view) {
            p();
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4879140");
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity$10  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass10 implements com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a {
        final /* synthetic */ String c;

        AnonymousClass10(String str) {
            this.c = str;
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void a(int i, String str) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KS", "0");
            com.xunmeng.pinduoduo.wallet.pay.internal.data.g gVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.g();
            gVar.b = str;
            gVar.c = true;
            gVar.f25822a = this.c;
            PayConfirmActivity.this.bL.h(gVar);
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void b(int i, String str, boolean z) {
            Logger.logI("DDPay.PayConfirmActivity", "i: " + i + ", s: " + str, "0");
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.PayConfirmActivity#toFacePay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.x

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity.AnonymousClass10 f25820a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25820a.e();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25820a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            PayConfirmActivity.this.bL.e();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity$11  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass11 implements com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a {
        AnonymousClass11() {
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void a(int i, String str) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KS", "0");
            com.xunmeng.pinduoduo.wallet.pay.internal.data.g gVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.g();
            gVar.b = str;
            gVar.c = false;
            PayConfirmActivity.this.bL.h(gVar);
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void b(int i, String str, boolean z) {
            Logger.logI("DDPay.PayConfirmActivity", "i: " + i + ", s: " + str, "0");
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.PayConfirmActivity#jumpToExecFacePay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.y

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity.AnonymousClass11 f25821a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25821a.d();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25821a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            PayConfirmActivity.this.bL.e();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements f.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f25767a;
        final /* synthetic */ String b;

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void c(int i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kv\u0005\u0007%s", "0", Integer.valueOf(i));
            if (this.f25767a) {
                PayConfirmActivity.this.bL.d();
            } else {
                PayConfirmActivity.this.F(false);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void h(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, int i, CharSequence charSequence) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075L3\u0005\u0007%s", "0", charSequence);
            PayConfirmActivity.this.aI(fingerprintAuthenticateDialogFragment);
            PayConfirmActivity.this.F(false);
        }

        AnonymousClass2(boolean z, String str) {
            this.f25767a = z;
            this.b = str;
        }

        private void m() {
            PayConfirmActivity.this.bL.d();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public Map<String, String> d(String str) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "public_key", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_token", this.b);
            return hashMap;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public FingerprintAuthenticateDialogFragment.a e() {
            int i;
            View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.w

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity.AnonymousClass2 f25819a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25819a.l(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25819a = this;
                }
            };
            FingerprintAuthenticateDialogFragment.a b = FingerprintAuthenticateDialogFragment.d().c(true).b(PayConfirmActivity.this.bK.D);
            PayConfirmActivity payConfirmActivity = PayConfirmActivity.this;
            if (this.f25767a) {
                i = R.string.wallet_common_dialog_finger_reset_title;
            } else {
                i = R.string.wallet_common_dialog_finger_open_title;
            }
            return b.a(payConfirmActivity.bY(i)).e(onClickListener);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void f(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KG", "0");
            PayConfirmActivity.this.cu(fingerprintAuthenticateDialogFragment);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void g(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment, String str, String str2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KH", "0");
            PayConfirmActivity.this.aI(fingerprintAuthenticateDialogFragment);
            if (this.f25767a) {
                PayConfirmActivity.this.bL.s(this.b, str, str2);
            } else {
                PayConfirmActivity.this.bL.t(this.b, str, str2, false);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void i(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075L4", "0");
            if (fingerprintAuthenticateDialogFragment != null) {
                fingerprintAuthenticateDialogFragment.b(PayConfirmActivity.this.bY(R.string.wallet_common_dialog_finger_auth_title_fail));
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a
        public void j(FingerprintAuthenticateDialogFragment fingerprintAuthenticateDialogFragment) {
            PayConfirmActivity.this.aI(fingerprintAuthenticateDialogFragment);
            m();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void l(View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075L5", "0");
            m();
        }
    }

    private void cC() {
        cD(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ca() {
        this.bQ = false;
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PayConfirmActivity#hideBackground", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.o

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmActivity f25813a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25813a.bj();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25813a = this;
            }
        }, 300L);
    }

    private void ce(String str) {
        cf(str, false);
    }

    private PayConfirmDialogFragment cg() {
        PayConfirmDialogFragment payConfirmDialogFragment = (PayConfirmDialogFragment) cl(false, false);
        this.bM = payConfirmDialogFragment;
        payConfirmDialogFragment.O(new PayConfirmDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.3
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void i(boolean z) {
                String str = "0";
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lj\u0005\u0007%s", "0", Boolean.valueOf(z));
                PayConfirmActivity.this.bK.k = z;
                EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4634038);
                if (z) {
                    str = "1";
                }
                pageElSn.appendSafely("deduct_status", str).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void c() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KI", "0");
                PayConfirmActivity.this.bL.v();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void d() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KJ", "0");
                PayConfirmActivity.this.K(true);
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383453).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void e() {
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383457).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void f(String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KK", "0");
                if (PayConfirmActivity.this.J(1, str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075L1", "0");
                } else if (PayConfirmActivity.this.bM == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075L2", "0");
                } else {
                    PayConfirmActivity.this.bM.dismissAllowingStateLoss();
                    PayConfirmActivity.this.ca();
                    PayConfirmActivity.this.bL.f(str);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void g() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Li", "0");
                PayConfirmActivity.this.cD(false);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void h(boolean z) {
                PayConfirmActivity payConfirmActivity = PayConfirmActivity.this;
                payConfirmActivity.cn(payConfirmActivity.bM, z);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void j(String str, PayConfirmDialogFragment.UiParams uiParams) {
                PayConfirmActivity.this.cm(str, uiParams, false);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void k() {
                PayConfirmActivity.this.bL.o(null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void l(PayConfirmDialogFragment payConfirmDialogFragment2) {
                if (payConfirmDialogFragment2 == PayConfirmActivity.this.bM) {
                    PayConfirmActivity.this.bM = null;
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmDialogFragment.a
            public void b(int i) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Kt", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ku", "0");
                PayConfirmActivity.this.bK.o = i;
                if (PayConfirmActivity.this.bL.u() && PayConfirmActivity.this.bM != null) {
                    PayConfirmActivity.this.bM.d();
                }
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383452).track();
            }
        });
        return this.bM;
    }

    private PayConfirmFingerprintDialogFragment ch() {
        PayConfirmFingerprintDialogFragment payConfirmFingerprintDialogFragment = (PayConfirmFingerprintDialogFragment) cl(true, false);
        this.bN = payConfirmFingerprintDialogFragment;
        payConfirmFingerprintDialogFragment.M(cj(false));
        return this.bN;
    }

    private PayConfirmFingerprintDialogFragment ci() {
        PayConfirmFingerprintDialogFragment payConfirmFingerprintDialogFragment = (PayConfirmFingerprintDialogFragment) cl(true, true);
        this.bN = payConfirmFingerprintDialogFragment;
        payConfirmFingerprintDialogFragment.M(cj(true));
        return this.bN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ct(final CardInfo cardInfo, final boolean z) {
        cb(false);
        if (this.bS == null) {
            this.bS = new com.xunmeng.pinduoduo.wallet.common.sms.k(this, z ? 3 : 0, new k.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.16
                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void c(String str) {
                    PayConfirmActivity.this.cB(str, cardInfo.bindId);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void d(int i, HttpError httpError, Action action) {
                    PayConfirmActivity.this.bL.y(i, httpError, action);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void e() {
                    if (z) {
                        if (PayConfirmActivity.this.bP != null) {
                            PayConfirmActivity.this.cb(true);
                            PayConfirmActivity.this.bP.show();
                            return;
                        }
                        PayConfirmActivity.this.bL.b();
                        return;
                    }
                    PayConfirmActivity.this.ar(true, false);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void f() {
                    PayConfirmActivity.this.u();
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void g() {
                    PayConfirmActivity.this.aF();
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void h() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075KC", "0");
                    PayConfirmActivity.this.bL.v();
                }
            });
        }
        this.bS.f(cardInfo, this.bK.y, this.bK.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cu(DialogFragment dialogFragment) {
        cb(true);
        aG(dialogFragment, "frag_tag_dialog");
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void B(String str) {
        cf(str, true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void F(boolean z) {
        if (z) {
            ToastUtil.showActivityToast(this, bY(R.string.wallet_common_finger_reset_success_tip));
            this.bO.e(false);
            com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PayConfirmActivity#onPayedAndReset", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.r

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity f25814a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25814a.bg();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25814a = this;
                }
            }, 1000L);
        } else if (!isFinishing()) {
            cb(false);
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).title(bY(R.string.wallet_common_finger_payed_but_reset_fail_title)).content(bY(R.string.wallet_common_finger_payed_but_reset_fail_content)).confirm(bY(R.string.wallet_common_err_known)).setOnCloseBtnClickListener(this.bV).onConfirm(this.bV).show();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void K(boolean z) {
        ar(z, true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aL(final com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar) {
        cb(true);
        if (this.bP == null) {
            com.xunmeng.pinduoduo.wallet.common.sms.g gVar = new com.xunmeng.pinduoduo.wallet.common.sms.g(this, eVar.c);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.sms.a_0");
            this.bP = gVar;
        }
        if (eVar.j) {
            com.xunmeng.pinduoduo.wallet.common.dc.b.e();
        }
        this.bP.d = new g.b() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.8
            @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
            public void c(String str) {
                PayConfirmActivity.this.bP.dismiss();
                if (eVar.j) {
                    PayConfirmActivity.this.bL.A(eVar, str);
                    return;
                }
                com.xunmeng.pinduoduo.wallet.pay.internal.data.f fVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.f();
                fVar.b = eVar.f25826a;
                fVar.c = str;
                fVar.f25822a = eVar.b;
                PayConfirmActivity.this.bL.x(fVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
            public void d() {
                PayConfirmActivity.this.bP.i();
                PayConfirmActivity.this.bL.w(eVar.f25826a, eVar.b, eVar.j);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
            public void e() {
                PayConfirmActivity.this.bL.b();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
            public void f() {
                PayConfirmActivity.this.bP.dismiss();
                PayTypeData payTypeData = PayConfirmActivity.this.bK.d;
                if (payTypeData != null) {
                    PayConfirmActivity.this.ct(payTypeData, true);
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Kl", "0");
                PayConfirmActivity.this.bL.b();
            }
        };
        this.bP.f25649a = eVar.c;
        if (this.bP.isShowing()) {
            return;
        }
        this.bP.e(eVar.c);
        this.bP.f(eVar.d, eVar.e);
        if (eVar.h) {
            this.bP.g(eVar.f, eVar.g);
        }
        if (eVar.i) {
            this.bP.j();
            this.bP.show();
            return;
        }
        this.bP.h();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aM() {
        cb(true);
        com.xunmeng.pinduoduo.wallet.common.sms.g gVar = this.bP;
        if (gVar != null && !gVar.isShowing()) {
            this.bP.h();
        }
        ToastUtil.showCustomToast(bY(R.string.wallet_common_pay_sms_auth_failed));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aT(final com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, String str) {
        cb(false);
        AlertDialogHelper.Builder confirm = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).confirm(bY(R.string.wallet_common_err_known));
        if (TextUtils.isEmpty(str)) {
            str = bY(R.string.wallet_pay_dc_no_http_response_error);
        }
        confirm.content(str).onConfirm(new View.OnClickListener(this, eVar) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.j

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmActivity f25809a;
            private final com.xunmeng.pinduoduo.wallet.pay.internal.data.e b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25809a.aV(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25809a = this;
                this.b = eVar;
            }
        }).setOnCloseBtnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.k

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmActivity f25810a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25810a.aU(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25810a = this;
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075KB\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        super.onActivityResult(i, i2, intent);
        if (i != 1001) {
            if (i != 6002) {
                if (i == 6003) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lc", "0");
                    this.bL.b();
                    return;
                }
                return;
            }
            Logger.logI("DDPay.PayConfirmActivity", "[onActivityResult] h5 verify: " + this.bX, "0");
            if (this.bX) {
                this.bN.dismissAllowingStateLoss();
                this.bL.i(new com.xunmeng.pinduoduo.wallet.pay.internal.data.h());
                return;
            }
            this.bL.v();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075La", "0");
        this.bL.d();
    }

    public boolean y() {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LO", "0");
            this.bO.f();
            return false;
        } catch (FingerprintException e) {
            Logger.w("DDPay.PayConfirmActivity", "[authenticateFingerprint]", e);
            com.xunmeng.pinduoduo.wallet.common.fingerprint.b.a(e, false);
            boolean l = this.bO.l(e);
            cd(e);
            this.bL.m(l);
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public boolean z() {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mt", "0");
            this.bO.f();
            return false;
        } catch (FingerprintException e) {
            Logger.w("DDPay.PayConfirmActivity", "[authenticateFingerprint]", e);
            com.xunmeng.pinduoduo.wallet.common.fingerprint.b.a(e, false);
            this.bK.E(this.bO.l(e));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String bY(int i) {
        return com.xunmeng.pinduoduo.wallet.common.c.a.c(i, this.bK.D);
    }

    private void cA(PayPromotionCard payPromotionCard, String str, String str2) {
        int i;
        int i2;
        PayConfirmDialogFragment payConfirmDialogFragment = this.bM;
        if (payConfirmDialogFragment != null && payConfirmDialogFragment.n()) {
            this.bM.M();
        }
        String a2 = com.xunmeng.pinduoduo.wallet.common.util.n.a();
        Logger.logI("DDPay.PayConfirmActivity", "[jumpToFastBind] fastBindBizId: " + a2, "0");
        n.a q = com.xunmeng.pinduoduo.wallet.common.fastbind.a.l(a2).j(payPromotionCard.bankCode).f(a2).o(this.bK.b).u(payPromotionCard.cardType).p(str).q(str2);
        if (this.bK.f25776a != null) {
            i = this.bK.f25776a.payPassWordStatus;
        } else {
            i = 0;
        }
        n.a l = q.l(i);
        if (this.bK.h) {
            i2 = 1007;
        } else {
            i2 = BotMessageConstants.LOGIN_CODE_COUPON;
        }
        this.bR.registerAndForward(this, l.h(i2).B(), new com.xunmeng.pinduoduo.wallet.common.fastbind.d() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.17
            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void b(String str3, int i3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075L8\u0005\u0007%s\u0005\u0007%s", "0", str3, Integer.valueOf(i3));
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075L9", "0");
                PayConfirmActivity.this.cB(eVar.payToken, eVar.bindId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cB(String str, String str2) {
        boolean z;
        boolean z2 = false;
        int i = 1;
        if (this.bK.k && !this.bK.p) {
            z = true;
        } else {
            z = false;
        }
        Intent v = PayEntryActivity.v(z, this.bK.I(), this.bT, this.bK.z);
        v.putExtra("extra_to_pay", true);
        v.putExtra("PAYTOKEN_CB_KEY", str);
        v.putExtra("BINDID_CB_KEY", str2);
        if (this.bK.J() != null) {
            z2 = com.xunmeng.pinduoduo.aop_defensor.p.g(this.bK.J());
        }
        v.putExtra("USE_BALANCE", z2);
        if (this.bK.h) {
            i = 3;
        }
        v.putExtra("card_bind_source", i);
        com.xunmeng.pinduoduo.sa.aop.b.a(this, v, "com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity#c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cD(boolean z) {
        Intent intent;
        PayConfirmDialogFragment payConfirmDialogFragment = this.bM;
        if (payConfirmDialogFragment != null && payConfirmDialogFragment.n()) {
            this.bM.M();
        }
        j.a h = com.xunmeng.pinduoduo.wallet.common.card.j.h(this);
        if (z) {
            intent = PayEntryActivity.w(this.bT);
        } else {
            intent = null;
        }
        h.j(intent).k(PayEntryActivity.w(this.bT)).o().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cb(boolean z) {
        this.bQ = z;
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            if (z) {
                rootView.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f0603a8));
            } else {
                rootView.setBackgroundColor(0);
            }
        }
    }

    private void cc() {
        boolean b = this.bO.b();
        boolean c = this.bO.c();
        boolean z = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LJ\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(b), Boolean.valueOf(c));
        ab abVar = this.bK;
        if (b && c) {
            z = true;
        }
        abVar.g = z;
    }

    private void cd(FingerprintException fingerprintException) {
        if (fingerprintException != null) {
            int error = fingerprintException.getError();
            if (error != 3) {
                if (error != 4) {
                    this.bK.v = 9;
                    return;
                } else {
                    this.bK.v = 3;
                    return;
                }
            }
            this.bK.v = 2;
        }
    }

    private void cf(String str, boolean z) {
        com.xunmeng.pinduoduo.wallet.common.fingerprint.f.a(this, this.bO, new AnonymousClass2(z, str));
    }

    private PayConfirmFingerprintDialogFragment.a cj(final boolean z) {
        return new PayConfirmFingerprintDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.4
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void k(boolean z2) {
                String str = "0";
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lz\u0005\u0007%s", "0", Boolean.valueOf(z2));
                PayConfirmActivity.this.bK.k = z2;
                EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4634038);
                if (z2) {
                    str = "1";
                }
                pageElSn.appendSafely("deduct_status", str).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void d() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KN", "0");
                PayConfirmActivity.this.bL.v();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void e() {
                PayConfirmActivity.this.K(true);
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383453).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void f() {
                int i;
                if (z) {
                    if (PayConfirmActivity.this.bK.i) {
                        i = 6688450;
                        if (PayConfirmActivity.this.bN != null) {
                            PayConfirmActivity.this.bN.dismissAllowingStateLoss();
                        }
                        if (PayConfirmActivity.this.J(3, null)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KY", "0");
                            return;
                        }
                        PayConfirmActivity.this.bL.j(null);
                    } else if (PayConfirmActivity.this.bK.f25776a != null && PayConfirmActivity.this.bK.f25776a.verifyLevel >= 1) {
                        i = 5544127;
                        if (PayConfirmActivity.this.bN != null) {
                            PayConfirmActivity.this.bN.dismissAllowingStateLoss();
                        }
                        PayConfirmActivity.this.bL.i(new com.xunmeng.pinduoduo.wallet.pay.internal.data.h());
                    } else {
                        i = 6511896;
                        PayConfirmActivity.this.bX = false;
                        PayConfirmActivity.this.registerEvent("onWalletSetupIdentityComplete");
                        Uri.Builder path = new Uri.Builder().path(com.xunmeng.pinduoduo.wallet.common.util.p.j());
                        path.appendQueryParameter("from_pay_bind_popup", "1");
                        path.appendQueryParameter("setup_identity_notify", "1");
                        path.appendQueryParameter("use_weak_wallet", "1");
                        RouterService.getInstance().builder(PayConfirmActivity.this, path.build().toString()).w(6002).r();
                    }
                    EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(i).track();
                    return;
                }
                if (PayConfirmActivity.this.bN != null) {
                    PayConfirmActivity.this.bN.dismissAllowingStateLoss();
                }
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4384294).appendSafely("bio_payment_type", "1").track();
                if (PayConfirmActivity.this.J(2, null)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075KY", "0");
                } else {
                    PayConfirmActivity.this.bL.k(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public boolean g() {
                return !z;
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void h() {
                int i;
                if (z) {
                    if (PayConfirmActivity.this.bK.i) {
                        i = 6688449;
                    } else if (PayConfirmActivity.this.bK.f25776a != null && PayConfirmActivity.this.bK.f25776a.verifyLevel >= 1) {
                        i = 5544127;
                    } else {
                        i = 6511896;
                    }
                    EventTrackSafetyUtils.with(PayConfirmActivity.this).impr().pageElSn(i).track();
                    return;
                }
                EventTrackSafetyUtils.with(PayConfirmActivity.this).impr().pageElSn(4384294).appendSafely("bio_payment_type", "1").track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void i() {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4846001");
                PayConfirmActivity.this.bL.n(null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void j(boolean z2) {
                PayConfirmActivity payConfirmActivity = PayConfirmActivity.this;
                payConfirmActivity.cn(payConfirmActivity.bN, z2);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void l(String str, PayMethodConfirmUI.UiParams uiParams) {
                PayConfirmActivity.this.cm(str, uiParams, true);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void m(PayConfirmFingerprintDialogFragment payConfirmFingerprintDialogFragment) {
                if (PayConfirmActivity.this.bN == payConfirmFingerprintDialogFragment) {
                    PayConfirmActivity.this.bN = null;
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayConfirmFingerprintDialogFragment.a
            public void c() {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Kp", "0");
                    return;
                }
                if (PayConfirmActivity.this.bL.u() && PayConfirmActivity.this.bN != null) {
                    PayConfirmActivity.this.bN.d();
                }
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383452).track();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ck(final int i, final String str) {
        com.xunmeng.pinduoduo.wallet.common.util.a.e(4, this.bK.D).n().r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this, i, str) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.f
            private final PayConfirmActivity b;
            private final int c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                this.b.aZ(this.c, this.d, jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
                this.d = str;
            }
        }).A(this);
    }

    private PayBaseDialogFragment cl(boolean z, boolean z2) {
        PayMethodConfirmUI.UiParams uiParams;
        String str;
        String str2;
        boolean z3;
        if (z) {
            uiParams = new PayMethodConfirmUI.UiParams();
        } else {
            uiParams = new PayConfirmDialogFragment.UiParams();
        }
        PayInfoResult payInfoResult = this.bK.f25776a;
        uiParams.language = this.bK.D;
        if (payInfoResult != null) {
            uiParams.amountDesc = payInfoResult.orderAmount;
            uiParams.amountTitle = payInfoResult.orderAmtTitle;
            uiParams.payMethodHeader = payInfoResult.payToolTitle;
            uiParams.signInfo = new PaySignInfo();
            uiParams.signInfo.signTipText = payInfoResult.signContent;
            uiParams.signInfo.signDefSelected = this.bK.k;
            uiParams.forbidSwitchPayTool = payInfoResult.forbidSwitchPayTool;
            uiParams.creditInstallRateInfo = payInfoResult.creditInstallRateInfo;
            uiParams.bubbleContent = payInfoResult.bubbleContent;
            uiParams.tradeSummary = payInfoResult.tradeSummary;
            uiParams.outerTipInfo = payInfoResult.outerTipInfo;
            if (!z) {
                PayConfirmDialogFragment.UiParams uiParams2 = (PayConfirmDialogFragment.UiParams) uiParams;
                uiParams2.showForgetPassword = payInfoResult.isDisplayForgetPassword;
                if (!this.bK.s && payInfoResult.switchPayPortal) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                uiParams2.displayToFingerPay = z3;
            }
            if (!z) {
                if (z2) {
                    if (this.bK.i) {
                        str = "VIRTUAL_TICKET";
                    } else {
                        str = "PAY_WITHOUT_OPEN";
                    }
                } else {
                    str = "PAY_PASSWORD";
                }
            } else {
                str = "PAY_BIOMETRIC";
            }
            String str3 = null;
            if (payInfoResult.topTitlesMap != null) {
                str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(payInfoResult.topTitlesMap, str);
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                uiParams.confirmTitle = str2;
            }
            if (this.bK.B) {
                if (payInfoResult.topTitlesPromptMap != null) {
                    str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(payInfoResult.topTitlesPromptMap, str);
                }
                uiParams.extraTitle = str3;
            }
        }
        uiParams.bottomTip = this.bK.j;
        uiParams.recommendPromotionShowed = this.bK.n;
        co(uiParams);
        if (z) {
            return PayConfirmFingerprintDialogFragment.K(uiParams);
        }
        return PayConfirmDialogFragment.K((PayConfirmDialogFragment.UiParams) uiParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cm(String str, PayMethodConfirmUI.UiParams uiParams, boolean z) {
        PayConfirmDialogFragment payConfirmDialogFragment;
        PayConfirmFingerprintDialogFragment payConfirmFingerprintDialogFragment;
        this.bK.n = true;
        uiParams.recommendPromotionShowed = true;
        PayTypeData e = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.e(this.bK.G(), str);
        if (e == null) {
            WalletMarmot.d(WalletMarmot.MarmotError.WALLET_PAY_RECOMMEND_INFO_NOT_FIND_BIND_ID).l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075N6", "0");
            return;
        }
        this.bL.c(e);
        co(uiParams);
        if (z && (payConfirmFingerprintDialogFragment = this.bN) != null) {
            payConfirmFingerprintDialogFragment.L();
        }
        if (!z && (payConfirmDialogFragment = this.bM) != null) {
            payConfirmDialogFragment.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cn(PayBaseDialogFragment payBaseDialogFragment, boolean z) {
        if (payBaseDialogFragment == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075N7", "0");
            return;
        }
        this.bK.l = Boolean.valueOf(z);
        PayPromotion cp = cp();
        if (cp != null) {
            cp.isSelectCard = this.bK.q;
            cp.isFirstIn = this.bK.p;
            cp.lastAmount = this.bK.r;
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.p(this.bK.G(), cp);
        this.bK.m = cp;
        payBaseDialogFragment.E(cp);
        payBaseDialogFragment.F(cp);
        payBaseDialogFragment.D();
        EventTrackSafetyUtils.with(this).click().pageElSn(4383456).appendSafely("combine_status", z ? "1" : "0").track();
    }

    private void co(PayMethodConfirmUI.UiParams uiParams) {
        boolean z;
        String str;
        PayTypeData payTypeData = this.bK.d;
        if (payTypeData != null) {
            int i = payTypeData.payType;
            if (i == 0 || i == 1) {
                uiParams.payCombineInfo = payTypeData.combineInfo;
                if (this.bK.J() != null) {
                    z = com.xunmeng.pinduoduo.aop_defensor.p.g(this.bK.J());
                } else {
                    z = false;
                }
                uiParams.isOpenBalance = z;
                PayPromotion cp = cp();
                com.xunmeng.pinduoduo.wallet.pay.internal.c.d.p(this.bK.G(), cp);
                this.bK.m = cp;
                uiParams.payPromotion = cp;
                if (uiParams.payPromotion != null) {
                    uiParams.payPromotion.isFirstIn = this.bK.p;
                    uiParams.payPromotion.lastAmount = this.bK.r;
                    uiParams.payPromotion.isSelectCard = this.bK.q;
                }
            }
            uiParams.cardScene = payTypeData.cardScene;
            int i2 = payTypeData.payType;
            if (i2 != 0) {
                if (i2 == 1) {
                    uiParams.payMethodIconUrl = payTypeData.getIconUrl();
                    uiParams.payMethodDesc = com.xunmeng.pinduoduo.wallet.common.a.a.l(payTypeData, false);
                    if (payTypeData.bankShort != null) {
                        str = payTypeData.bankShort;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    uiParams.bankShort = str;
                    uiParams.cardType = com.xunmeng.pinduoduo.wallet.common.a.a.c(payTypeData);
                    uiParams.payCardEnc = com.xunmeng.pinduoduo.wallet.common.a.a.g(payTypeData.cardEnc);
                    return;
                }
                return;
            }
            uiParams.payMethodIconUrl = DynamicImageRegistry.DynamicImage.BALANCE_ICON.imageUrl;
            uiParams.payMethodDesc = payTypeData.displayMainTitle;
            uiParams.useNewFontForMoney = true;
            if (TextUtils.isEmpty(uiParams.payMethodDesc)) {
                uiParams.payMethodDesc = bY(R.string.wallet_pay_method_balance_desc);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PayPromotion cp() {
        return com.xunmeng.pinduoduo.wallet.pay.internal.c.d.s(this.bK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cq(PayPromotionCard payPromotionCard, String str, String str2) {
        if (payPromotionCard.supportQuickBind) {
            cA(payPromotionCard, str, str2);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("is_auto_focus", !TextUtils.isEmpty(payPromotionCard.bankCode) ? 1 : 0);
        cy(bundle, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cs(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("pay_token", str);
        } catch (Throwable th) {
            Logger.e("DDPay.PayConfirmActivity", th);
        }
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(this, "wallet_passwd.html").s(jSONObject).w(1001));
    }

    private void cv() {
        aH("frag_tag_dialog");
    }

    private void cx() {
        aH("frag_tag_tip");
    }

    private void cy(Bundle bundle, String str, String str2) {
        boolean z;
        PayConfirmDialogFragment payConfirmDialogFragment = this.bM;
        if (payConfirmDialogFragment != null && payConfirmDialogFragment.n()) {
            this.bM.M();
        }
        boolean z2 = false;
        if (this.bK.J() != null) {
            z = com.xunmeng.pinduoduo.aop_defensor.p.g(this.bK.J());
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(str)) {
            if (this.bK.f25776a != null) {
                str = this.bK.f25776a.wormholeExtMap;
            } else {
                str = null;
            }
        }
        if (this.bK.h) {
            com.xunmeng.pinduoduo.wallet.common.card.j.f(this, this.bK.b, 3).g(str).h(str2).k(PayEntryActivity.u(this.bK.I(), this.bT, this.bK.z)).o().e();
            return;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("extra_key_skip_verify_pwd", true);
        j.a g = com.xunmeng.pinduoduo.wallet.common.card.j.g(this, this.bK.b, z);
        if (this.bK.k && !this.bK.p) {
            z2 = true;
        }
        g.k(PayEntryActivity.v(z2, this.bK.I(), this.bT, this.bK.z)).g(str).h(str2).m(bundle).o().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cz() {
        String str;
        if (this.bK.f25776a != null) {
            str = this.bK.z;
        } else {
            str = null;
        }
        cy(null, null, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void A(ChallengeFactorResp challengeFactorResp, String str) {
        com.xunmeng.pinduoduo.wallet.common.fingerprint.f.c(this.bO, new AnonymousClass1(challengeFactorResp, str));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void C(final String str) {
        cu(new CustomDialogFragment.c(R.layout.pdd_res_0x7f0c0948).f(true).e(R.id.pdd_res_0x7f091cbd, new CustomDialogFragment.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.p
            private final PayConfirmActivity b;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment.a
            public boolean a() {
                return this.b.bi();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).e(R.id.pdd_res_0x7f0919c7, new CustomDialogFragment.a(this, str) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.q
            private final PayConfirmActivity b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment.a
            public boolean a() {
                return this.b.bh(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        }).h());
        EventTrackSafetyUtils.with(this).impr().pageElSn(4637877).track();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void D(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mv", "0");
        String h = this.bO.h();
        if (TextUtils.isEmpty(h)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075N4", "0");
            E(false);
            return;
        }
        this.bL.t(str, h, null, true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void E(boolean z) {
        if (z) {
            this.bO.e(false);
        }
        aF();
        this.bL.d();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void G() {
        this.bO.g();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void H(boolean z) {
        if (z) {
            ToastUtil.showActivityToast(this, bY(R.string.wallet_pay_increase_signed_pay_limit_success));
            com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PayConfirmActivity#onIncreaseSignedPayLimit", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.s

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity f25815a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25815a.bd();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25815a = this;
                }
            }, 1000L);
        } else if (!isFinishing()) {
            cb(false);
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).title(bY(R.string.wallet_pay_increase_signed_pay_limit_fail_title)).content(bY(R.string.wallet_pay_increase_signed_pay_limit_fail_content)).confirm(bY(R.string.wallet_common_err_known)).setOnCloseBtnClickListener(this.bV).onConfirm(this.bV).show();
        }
    }

    public boolean J(final int i, final String str) {
        if (!this.bK.M() || this.bK.N()) {
            return false;
        }
        PaySecurityCodeDialogFragment.UiParams uiParams = new PaySecurityCodeDialogFragment.UiParams();
        PayTypeData payTypeData = this.bK.d;
        if (payTypeData != null) {
            uiParams.bankIconUrl = payTypeData.getIconUrl();
            uiParams.bankShort = payTypeData.bankShort;
            uiParams.cardType = com.xunmeng.pinduoduo.wallet.common.a.a.c(payTypeData);
            uiParams.cardEnc = payTypeData.cardEnc;
            uiParams.foreignCvvPopupDto = payTypeData.foreignCvvPopupDto;
        }
        uiParams.securityCodePay = i;
        final PaySecurityCodeDialogFragment e = PaySecurityCodeDialogFragment.e(uiParams);
        e.f(new PaySecurityCodeDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.5
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PaySecurityCodeDialogFragment.a
            public void e() {
                PayConfirmActivity.this.bL.e();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PaySecurityCodeDialogFragment.a
            public void f() {
                e.dismissAllowingStateLoss();
                PayConfirmActivity.this.ck(i, str);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PaySecurityCodeDialogFragment.a
            public void g(int i2, String str2) {
                e.dismissAllowingStateLoss();
                PayConfirmActivity.this.ca();
                if (i2 == 1) {
                    PayConfirmActivity.this.bL.g(str, str2);
                } else if (i2 == 2) {
                    PayConfirmActivity.this.bL.l(false, str2);
                } else if (i2 == 3) {
                    PayConfirmActivity.this.bL.j(str2);
                }
            }
        });
        cu(e);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public void aF() {
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.bU);
        super.aF();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aN(final View.OnClickListener onClickListener) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075NH", "0");
        ca();
        if (!isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).content(bY(R.string.wallet_common_err_network)).confirm(bY(R.string.wallet_common_retry)).cancel(bY(R.string.wallet_common_cancel)).onConfirm(new View.OnClickListener(this, onClickListener) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.h

                /* renamed from: a  reason: collision with root package name */
                private final PayConfirmActivity f25807a;
                private final View.OnClickListener b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25807a.aX(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25807a = this;
                    this.b = onClickListener;
                }
            }).onCancel(this.bW).setOnCloseBtnClickListener(this.bW).create().show();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aO(String str) {
        if (new WalletFaceIdentifyDialog.b().d(bY(R.string.wallet_pay_face_detect_content)).e(bY(R.string.wallet_pay_face_detect_text)).f(bY(R.string.wallet_pay_face_detect_retry_password)).c("ddp_pay").b(new AnonymousClass10(str)).g(new WalletFaceIdentifyDialog.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.9
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void b() {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4436119");
                PayConfirmActivity.this.bL.v();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void d() {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4436117");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void e() {
                com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "4436118");
                PayConfirmActivity.this.bL.e();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void c() {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.c.c(this);
            }
        }).a(this).h()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(this, "4436115");
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aQ(final String str, final String str2) {
        new WalletFaceIdentifyDialog.b().a(this).c("ddp_pay_risk").b(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.13
            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str3) {
                boolean z;
                Logger.logI("DDPay.PayConfirmActivity", "code: " + i, "0");
                if (TextUtils.isEmpty(str) && PayConfirmActivity.this.bK.h) {
                    z = true;
                } else {
                    z = false;
                }
                com.xunmeng.pinduoduo.wallet.pay.internal.data.h hVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.h();
                if (!z) {
                    hVar.b = str;
                }
                hVar.e = !z;
                hVar.c = str3;
                hVar.f25822a = str2;
                PayConfirmActivity.this.bL.i(hVar);
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str3, boolean z) {
                Logger.logI("DDPay.PayConfirmActivity", "error code: " + i, "0");
                PayConfirmActivity.this.bL.v();
            }
        }).g(new WalletFaceIdentifyDialog.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.i

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmActivity f25808a;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void b() {
                this.f25808a.aW();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25808a = this;
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void c() {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.c.c(this);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void d() {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.c.a(this);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void e() {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.c.b(this);
            }
        }).h();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aS(final String str, String str2) {
        PayChangeCardDialogFragment.UiParams uiParams = new PayChangeCardDialogFragment.UiParams();
        PayInfoResult payInfoResult = this.bK.f25776a;
        if (payInfoResult != null) {
            uiParams.amountDesc = payInfoResult.orderAmount;
        }
        co(uiParams);
        uiParams.ignoreMsg = str2;
        final PayChangeCardDialogFragment a2 = PayChangeCardDialogFragment.a(uiParams);
        a2.e(new PayChangeCardDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.15
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayChangeCardDialogFragment.a
            public void d() {
                PayConfirmActivity.this.bL.e();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayChangeCardDialogFragment.a
            public void e() {
                a2.dismissAllowingStateLoss();
                com.xunmeng.pinduoduo.wallet.pay.internal.data.h hVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.h();
                hVar.b = str;
                hVar.c = com.pushsdk.a.d;
                hVar.d = "4";
                hVar.e = true;
                PayConfirmActivity.this.bL.i(hVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayChangeCardDialogFragment.a
            public void f() {
                PayConfirmActivity.this.bK.t = com.pushsdk.a.d;
                PayConfirmActivity.this.K(true);
            }
        });
        cu(a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aU(View view) {
        this.bL.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aW() {
        this.bL.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aX(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ok", "0");
            onClickListener.onClick(view);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ol", "0");
        au();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aY() {
        this.bL.d();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void ar(boolean z, boolean z2) {
        boolean z3;
        List<PayPromotionCard> list;
        GuideBindCardResp guideBindCardResp;
        PayMethodListDialogFragment.UIParams uIParams = new PayMethodListDialogFragment.UIParams();
        PayInfoResult payInfoResult = this.bK.f25776a;
        uIParams.title = bY(R.string.wallet_pay_select_method);
        uIParams.language = this.bK.D;
        uIParams.showBack = z;
        uIParams.payTypeDataList = this.bK.G();
        uIParams.selectedPayType = this.bK.d;
        uIParams.showAddCard = true;
        boolean z4 = false;
        if (this.bK.J() != null) {
            z3 = com.xunmeng.pinduoduo.aop_defensor.p.g(this.bK.J());
        } else {
            z3 = false;
        }
        uIParams.isOpenBalance = z3;
        if (payInfoResult != null && payInfoResult.useNewCombineVersion) {
            z4 = true;
        }
        uIParams.useNewCombineVersion = z4;
        if (payInfoResult == null) {
            list = null;
        } else {
            list = payInfoResult.payPromotionCardList;
        }
        uIParams.promotionCardList = list;
        uIParams.errorMsg = this.bK.t;
        if (payInfoResult != null) {
            guideBindCardResp = payInfoResult.guideBindCardResp;
        } else {
            guideBindCardResp = null;
        }
        if (guideBindCardResp != null && guideBindCardResp.isPromotionStyleInfoValid()) {
            uIParams.promotionPrice = guideBindCardResp.promotionValue;
            uIParams.promotionTitle = guideBindCardResp.title;
        } else {
            uIParams.promotionPrice = null;
            uIParams.promotionTitle = null;
        }
        PayMethodListDialogFragment.a aVar = new PayMethodListDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.6
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void b() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kn", "0");
                PayConfirmActivity.this.bL.v();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void c() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KP", "0");
                PayConfirmActivity.this.bL.e();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void d(PayTypeData payTypeData) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KQ", "0");
                PayConfirmActivity.this.bK.q = true;
                PayPromotion cp = PayConfirmActivity.this.cp();
                if (!PayConfirmActivity.this.bK.p) {
                    if (cp != null && !TextUtils.isEmpty(cp.channelRealAmount)) {
                        PayConfirmActivity.this.bK.r = cp.channelRealAmount;
                    } else if (PayConfirmActivity.this.bK.f25776a != null) {
                        PayConfirmActivity.this.bK.r = PayConfirmActivity.this.bK.f25776a.orderAmount;
                    }
                }
                PayConfirmActivity.this.bL.c(payTypeData);
                PayConfirmActivity.this.bL.e();
                PayConfirmActivity.this.bK.q = false;
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383454).appendSafely("payment_bank_code", com.xunmeng.pinduoduo.wallet.pay.internal.c.d.l(payTypeData)).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void f(PayTypeData payTypeData) {
                EventTrackSafetyUtils.with(PayConfirmActivity.this).impr().pageElSn(4383454).appendSafely("payment_bank_code", com.xunmeng.pinduoduo.wallet.pay.internal.c.d.l(payTypeData)).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void h(PayPromotionCard payPromotionCard) {
                if (payPromotionCard != null) {
                    EventTrackSafetyUtils.with(PayConfirmActivity.this).impr().pageElSn(4383455).appendSafely("payment_bank_code", payPromotionCard.bankCode).appendSafely("payment_reduce_info", (Object) Integer.valueOf(payPromotionCard.cardType)).track();
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void i(CardInfo cardInfo) {
                if (cardInfo.displayMsgType == 0) {
                    com.xunmeng.pinduoduo.wallet.pay.internal.c.e.b(PayConfirmActivity.this, "6487510");
                    RouterService.getInstance().builder(PayConfirmActivity.this, cardInfo.displayMsgUrl).r();
                } else if (cardInfo.displayMsgType == 1) {
                    PayConfirmActivity.this.ct(cardInfo, false);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void e() {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075KV", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075KW", "0");
                PayConfirmActivity.this.cz();
                EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383455).track();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.a
            public void g(PayPromotionCard payPromotionCard) {
                boolean a2 = com.xunmeng.pinduoduo.util.aa.a();
                String str = com.pushsdk.a.d;
                if (a2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lq", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lw", "0");
                if (payPromotionCard != null) {
                    EventTrackSafetyUtils.with(PayConfirmActivity.this).click().pageElSn(4383455).appendSafely("payment_bank_code", payPromotionCard.bankCode).appendSafely("payment_card_type", (Object) Integer.valueOf(payPromotionCard.cardType)).track();
                    PayInfoResult payInfoResult2 = PayConfirmActivity.this.bK.f25776a;
                    if (payInfoResult2 != null) {
                        str = payInfoResult2.wormholeExtMap;
                    }
                    PayConfirmActivity.this.cq(payPromotionCard, str, PayConfirmActivity.this.bK.z);
                    return;
                }
                PayConfirmActivity.this.cz();
            }
        };
        PayMethodListDialogFragment a2 = PayMethodListDialogFragment.a(uIParams);
        a2.e(aVar);
        cu(a2);
        this.bK.n = true;
        if (z2) {
            this.bK.t = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.with(this).impr().pageElSn(4383455).track();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void as() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075NF", "0");
        MessageDialogFragment a2 = MessageDialogFragment.a(2000L, bY(R.string.wallet_pay_pay_success_msg));
        a2.b(new MessageDialogFragment.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.g
            private final PayConfirmActivity b;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.loading.MessageDialogFragment.a
            public void a() {
                this.b.aY();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        cw(a2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void at(ErrorInfo errorInfo) {
        com.xunmeng.pinduoduo.wallet.common.error.v2.h hVar = new com.xunmeng.pinduoduo.wallet.common.error.v2.h(errorInfo, new h.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.7
            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            public void c(boolean z, int i, int i2, JsonObject jsonObject) {
                if (i == -1 && com.xunmeng.pinduoduo.wallet.common.error.b.b().e(i2)) {
                    i = -8;
                }
                PayConfirmActivity.this.cE(i, jsonObject);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            protected List<Integer> d() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(1);
                arrayList.add(2);
                arrayList.add(6);
                arrayList.add(5);
                arrayList.add(4);
                arrayList.add(9);
                return arrayList;
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            protected String f() {
                return "4492722";
            }
        });
        cb(false);
        hVar.d(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void au() {
        com.xunmeng.pinduoduo.wallet.pay.internal.b.a(this, this.bT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ba(DeductIncreaseParam deductIncreaseParam, View view) {
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091ef2);
            TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091ef1);
            TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c7);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f090cb7);
            View findViewById2 = view.findViewById(R.id.pdd_res_0x7f09120c);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view.findViewById(R.id.pdd_res_0x7f091eef), 8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, bY(R.string.wallet_pay_dialog_payed_open_fingerprint_title_b));
            textView.setTextColor(-14306029);
            textView.setTypeface(Typeface.defaultFromStyle(0));
            ((TextView) view.findViewById(R.id.pdd_res_0x7f091ef0)).setVisibility(8);
            textView2.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, deductIncreaseParam.text);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, bY(R.string.wallet_pay_dialog_increase_signed_pay_limit_btn));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
            layoutParams.topMargin = ScreenUtil.dip2px(24.0f);
            findViewById.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView3.getLayoutParams();
            layoutParams2.topMargin = ScreenUtil.dip2px(22.0f);
            textView3.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) findViewById2.getLayoutParams();
            layoutParams3.topMargin = ScreenUtil.dip2px(2.0f);
            layoutParams3.bottomMargin = ScreenUtil.dip2px(10.0f);
            findViewById2.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bd() {
        this.bL.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void be(View view) {
        this.bL.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bg() {
        this.bL.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bj() {
        if (!this.bQ) {
            cb(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        this.bL.v();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity, com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i = 1;
        this.Q.setProperty(7, 1);
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c0943);
        this.bK = new ab();
        com.xunmeng.pinduoduo.wallet.pay.internal.a.d a2 = com.xunmeng.pinduoduo.wallet.pay.internal.b.b.c().a();
        a2.a(new TagFactory(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.m

            /* renamed from: a  reason: collision with root package name */
            private final PayConfirmActivity f25812a;

            @Override // com.aimi.android.common.interfaces.TagFactory
            public Object requestTag() {
                return this.f25812a.requestTag();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25812a = this;
            }
        });
        ab abVar = this.bK;
        abVar.getClass();
        a2.b(n.a(abVar));
        ac acVar = new ac(this.bK, a2);
        this.bL = acVar;
        acVar.r(this);
        getLifecycle().a(this.bR);
        Message0 message0 = new Message0("kPDDLiveFloatWindowMovePositionNotification");
        message0.put("page_name", "pdd_wallet_cashier");
        message0.put("window_bottom", Integer.valueOf(ScreenUtil.dip2px(com.xunmeng.pinduoduo.wallet.pay.internal.c.a.a())));
        MessageCenter.getInstance().send(message0);
        if (bZ()) {
            com.xunmeng.pinduoduo.wallet.common.util.n.f(this, 7);
            this.bL.a();
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this).impr().pageElSn(4383451);
            if (this.bK.x != null) {
                if (!com.xunmeng.pinduoduo.aop_defensor.p.g(this.bK.x)) {
                    i = 0;
                }
            } else {
                i = 2;
            }
            pageElSn.appendSafely("ddpay_bios_support", (Object) Integer.valueOf(i)).track();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kz", "0");
            ToastUtil.showActivityToast(this, bY(R.string.wallet_common_error_unknown));
            this.bL.v();
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity
    protected void r(int i) {
        this.bL.b();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void s() {
        aG(PayingDialogFragment.b(this.bK.D), WalletBaseFragment.FRAGMENT_TAG_LOADING);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void u() {
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PayConfirmActivity#delayedPayLoading", this.bU, 500L);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void x() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LN", "0");
        cb(true);
        cu(ci());
        this.bK.p = false;
    }

    private boolean bZ() {
        boolean z;
        Intent intent = getIntent();
        if (intent == null) {
            return false;
        }
        this.bK.c = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_merchant_id");
        this.bK.b = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_prepay_id");
        this.bK.O(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_language"));
        Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_req_pay_info");
        if (i instanceof PayInfoResult) {
            this.bK.f25776a = (PayInfoResult) i;
            z = true;
        } else {
            z = false;
        }
        this.bT = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_pay_req_ddp_entry", false);
        Serializable i2 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_req_confirm_param");
        if (i2 instanceof PayConfirmExtraArgs) {
            PayConfirmExtraArgs payConfirmExtraArgs = (PayConfirmExtraArgs) i2;
            this.bK.B = payConfirmExtraArgs.extra_title;
            this.bK.A = payConfirmExtraArgs.virtual_pay;
            this.bK.C = payConfirmExtraArgs.click_close;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cE(int i, JsonObject jsonObject) {
        JsonElement jsonElement;
        switch (i) {
            case CompleteModel.TYPE_SDK_COMPLETE /* -8 */:
            case 1:
                this.bL.v();
                return;
            case -7:
            case -2:
            case -1:
                this.bL.b();
                return;
            case CompleteModel.TYPE_SDK_TOKEN_CHANGE /* -6 */:
            case 2:
                com.xunmeng.pinduoduo.wallet.pay.internal.c.d.m(this.bK.d, this.bK.G(), jsonObject, true);
                K(true);
                return;
            case CompleteModel.TYPE_SDK_HOST_INVISIBLE /* -5 */:
            case 9:
                cz();
                return;
            case CompleteModel.TYPE_SDK_HOST_DESTROY /* -4 */:
            case 5:
                cC();
                return;
            case -3:
            case 6:
                this.bL.e();
                return;
            case 0:
            case 3:
            case 7:
            case 8:
            default:
                return;
            case 4:
                if (jsonObject != null && (jsonElement = jsonObject.get(BaseFragment.EXTRA_KEY_PUSH_URL)) != null) {
                    RouterService.getInstance().builder(this, jsonElement.getAsString()).w(6003).r();
                    return;
                }
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cr() {
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().b(this, com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b.i().k("ddp_pay").n(new AnonymousClass11()).q());
        ca();
        cv();
    }

    private void cw(DialogFragment dialogFragment) {
        ca();
        aF();
        aG(dialogFragment, "frag_tag_tip");
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void I(final DeductIncreaseParam deductIncreaseParam, final String str) {
        EventTrackSafetyUtils.with(this).impr().pageElSn(5172126).track();
        cu(new CustomDialogFragment.c(R.layout.pdd_res_0x7f0c0948).f(true).e(R.id.pdd_res_0x7f091cbd, new CustomDialogFragment.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.c
            private final PayConfirmActivity b;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment.a
            public boolean a() {
                return this.b.bc();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).e(R.id.pdd_res_0x7f0919c7, new CustomDialogFragment.a(this, deductIncreaseParam, str) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.d
            private final PayConfirmActivity b;
            private final DeductIncreaseParam c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment.a
            public boolean a() {
                return this.b.bb(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = deductIncreaseParam;
                this.d = str;
            }
        }).g(new CustomDialogFragment.b(this, deductIncreaseParam) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.e
            private final PayConfirmActivity b;
            private final DeductIncreaseParam c;

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.CustomDialogFragment.b
            public void a(View view) {
                this.b.ba(this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = deductIncreaseParam;
            }
        }).h());
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aK(PayResultInfo payResultInfo, PayEntryExtraArgs payEntryExtraArgs) {
        av();
        com.xunmeng.pinduoduo.wallet.pay.internal.b.b(this, payResultInfo, payEntryExtraArgs, this.bT);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aP(final String str) {
        PayFaceDetectSuccessDialogFragment a2 = PayFaceDetectSuccessDialogFragment.a();
        a2.e(new PayFaceDetectSuccessDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.12
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayFaceDetectSuccessDialogFragment.a
            public void c() {
                PayConfirmActivity.this.bL.d();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayFaceDetectSuccessDialogFragment.a
            public void d() {
                PayConfirmActivity.this.cs(str);
            }
        });
        cu(a2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aR(JSONObject jSONObject) {
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Oh", "0");
        } else if (jSONObject == null) {
            this.bL.v();
        } else {
            DetainResult detainResult = (DetainResult) JSONFormatUtils.fromJson(jSONObject, DetainResult.class);
            if (detainResult != null && detainResult.needDetain && !TextUtils.isEmpty(detainResult.detainUrl)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Oi", "0");
                new com.xunmeng.pinduoduo.wallet.pay.internal.entry.n(new n.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmActivity.14
                    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
                    public void d(int i, String str) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075KO\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
                        if (i != 0) {
                            if (i != 2) {
                                if (PayConfirmActivity.this.bM != null && PayConfirmActivity.this.bM.n()) {
                                    PayConfirmActivity.this.bM.N();
                                    return;
                                }
                                return;
                            }
                            PayConfirmActivity.this.cr();
                            return;
                        }
                        PayConfirmActivity.this.bL.v();
                    }

                    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
                    public void c() {
                        PayConfirmActivity.this.bL.v();
                    }

                    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
                    public void b() {
                        com.xunmeng.pinduoduo.wallet.pay.internal.c.b.a().d();
                    }
                }).k(this, detainResult.detainUrl, jSONObject);
                return;
            }
            this.bL.v();
        }
    }

    public void av() {
        cv();
        cx();
        aF();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aw(PayResultInfo payResultInfo) {
        av();
        com.xunmeng.pinduoduo.wallet.pay.internal.b.b(this, payResultInfo, null, this.bT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bb(DeductIncreaseParam deductIncreaseParam, String str) {
        EventTrackSafetyUtils.with(this).click().pageElSn(5172127).track();
        this.bL.z(deductIncreaseParam, str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bc() {
        EventTrackSafetyUtils.with(this).click().pageElSn(5172128).track();
        this.bL.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void bf(View view) {
        av();
        this.bL.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bh(String str) {
        EventTrackSafetyUtils.with(this).click().pageElSn(4637879).append("bio_payment_type", 1).track();
        ce(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean bi() {
        EventTrackSafetyUtils.with(this).click().pageElSn(4637878).track();
        this.bL.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.bL.q(false);
        getLifecycle().b(this.bR);
        unRegisterEvent("onWalletSetupIdentityComplete");
        Message0 message0 = new Message0("kPDDLiveFloatWindowResetPositionNotification");
        message0.put("page_name", "pdd_wallet_cashier");
        MessageCenter.getInstance().send(message0);
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("onWalletSetupIdentityComplete", message0.name)) {
            this.bX = true;
            unRegisterEvent("onWalletSetupIdentityComplete");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity
    /* renamed from: q */
    public ViewGroup getRootView() {
        return (ViewGroup) findViewById(R.id.pdd_res_0x7f090cd3);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void t() {
        aE(bY(R.string.wallet_pay_poll_loading), LoadingType.MULTILINE_MESSAGE.name);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void v() {
        cc();
        cb(true);
        cu(cg());
        ab abVar = this.bK;
        abVar.x = Boolean.valueOf(abVar.g);
        this.bK.p = false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void w() {
        if (y()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LL", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LM", "0");
        cb(true);
        cu(ch());
        this.bK.x = true;
        this.bK.p = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aV(com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, View view) {
        aL(eVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.b
    public void aC() {
        super.aC();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aZ(int i, String str, JSONObject jSONObject) {
        J(i, str);
    }
}
