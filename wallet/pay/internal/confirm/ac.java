package com.xunmeng.pinduoduo.wallet.pay.internal.confirm;

import android.arch.lifecycle.Observer;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.sms.SmsButtonInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.a.c;
import com.xunmeng.pinduoduo.wallet.pay.internal.c.c;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.DeductIncreaseParam;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayCombineInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayGuideBindCardInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PollError;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PollErrorInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryExtra3DsArgs;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryExtraArgs;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ac implements z.a {
    public z.b B;
    public boolean C;
    private ab ai;
    private com.xunmeng.pinduoduo.wallet.pay.internal.a.d aj;
    private z.b ak;
    private com.xunmeng.pinduoduo.wallet.pay.internal.c.c al;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends com.xunmeng.pinduoduo.wallet.common.network.a<ChallengeFactorResp> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25777a;

        AnonymousClass2(String str) {
            this.f25777a = str;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: c */
        public void onResponseErrorWithAction(int i, HttpError httpError, ChallengeFactorResp challengeFactorResp, Action action) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lt", "0");
            ac.this.B.aF();
            ac.this.G(i, httpError);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: d */
        public void onResponseSuccess(int i, ChallengeFactorResp challengeFactorResp) {
            ac.this.B.aF();
            if (challengeFactorResp != null && challengeFactorResp.challengeFactor != null) {
                ac.this.B.A(challengeFactorResp, this.f25777a);
            } else {
                ac.this.G(0, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            ac.this.k(true);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
        public void onFailure(Exception exc) {
            ac.this.B.aF();
            ac.this.B.aN(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.bd

                /* renamed from: a  reason: collision with root package name */
                private final ac.AnonymousClass2 f25804a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25804a.e(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25804a = this;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 extends com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25778a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: e */
        public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lm\u0005\u0007%s", "0", httpError);
            ac.this.B.F(false);
        }

        AnonymousClass3(String str, String str2, String str3) {
            this.f25778a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: f */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ln", "0");
            ac.this.B.F(true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(String str, String str2, String str3, View view) {
            ac.this.s(str, str2, str3);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
        public void onFailure(Exception exc) {
            ac.this.B.aF();
            z.b bVar = ac.this.B;
            final String str = this.f25778a;
            final String str2 = this.b;
            final String str3 = this.c;
            bVar.aN(new View.OnClickListener(this, str, str2, str3) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.be

                /* renamed from: a  reason: collision with root package name */
                private final ac.AnonymousClass3 f25805a;
                private final String b;
                private final String c;
                private final String d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25805a.g(this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25805a = this;
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass4 extends com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f25779a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: f */
        public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lk\u0005\u0007%s", "0", httpError);
            if (this.f25779a) {
                ac.this.B.E(false);
            } else {
                ac.this.B.F(false);
            }
        }

        AnonymousClass4(boolean z, String str, String str2, String str3) {
            this.f25779a = z;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: g */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ll", "0");
            if (this.f25779a) {
                ac.this.B.E(true);
            } else {
                ac.this.B.F(true);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(String str, String str2, String str3, boolean z, View view) {
            ac.this.t(str, str2, str3, z);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
        public void onFailure(Exception exc) {
            ac.this.B.aF();
            z.b bVar = ac.this.B;
            final String str = this.b;
            final String str2 = this.c;
            final String str3 = this.d;
            final boolean z = this.f25779a;
            bVar.aN(new View.OnClickListener(this, str, str2, str3, z) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.bf

                /* renamed from: a  reason: collision with root package name */
                private final ac.AnonymousClass4 f25806a;
                private final String b;
                private final String c;
                private final String d;
                private final boolean e;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25806a.h(this.b, this.c, this.d, this.e, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25806a = this;
                    this.b = str;
                    this.c = str2;
                    this.d = str3;
                    this.e = z;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        boolean a(int i, HttpError httpError, JSONObject jSONObject, Action action);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean X(PayInfoResult payInfoResult, int i, HttpError httpError, JSONObject jSONObject, Action action) {
        boolean z;
        if (jSONObject != null && jSONObject.optBoolean("valid_virtual_ticket")) {
            z = false;
        } else {
            z = true;
        }
        if (z && payInfoResult != null) {
            payInfoResult.virtualTicketInfo = null;
        }
        return false;
    }

    private com.xunmeng.pinduoduo.wallet.pay.internal.a.a ao(android.support.v4.util.c<JSONObject> cVar) {
        return ap(cVar, null);
    }

    private com.xunmeng.pinduoduo.wallet.pay.internal.a.a ap(android.support.v4.util.c<JSONObject> cVar, a aVar) {
        return aq(null, cVar, aVar);
    }

    public void G(int i, HttpError httpError) {
        H(i, httpError, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(JSONObject jSONObject, ErrorInfo errorInfo) {
        aw(jSONObject, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(JSONObject jSONObject, ErrorInfo errorInfo) {
        aw(jSONObject, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean V(int i, HttpError httpError, JSONObject jSONObject, Action action) {
        boolean z;
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OG\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError, action);
        this.B.aF();
        if (httpError != null) {
            i = httpError.getError_code();
        }
        if (2000072 != i) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075OR", "0");
        this.ai.s = true;
        this.ai.v = 5;
        if (jSONObject != null && jSONObject.optInt("biometric_id_re_contract") == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            WalletMarmot.d(WalletMarmot.MarmotError.FINGERPRINT_EXCEPTION_KEY_INCONSISTENT).l();
            this.B.G();
            this.ai.F(true, false);
        }
        if (httpError != null) {
            str = httpError.getError_msg();
        } else {
            str = null;
        }
        n(str);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void y(int i, HttpError httpError, Action action) {
        H(i, httpError, null, action);
    }

    private String am() {
        PayInfoResult payInfoResult = this.ai.f25776a;
        if (payInfoResult != null) {
            return payInfoResult.bottomTip;
        }
        return null;
    }

    private boolean an(JSONObject jSONObject, int... iArr) {
        if (this.al == null) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.c cVar = new com.xunmeng.pinduoduo.wallet.pay.internal.c.c();
            this.al = cVar;
            cVar.a(new c.b<>(4, PayGuideBindCardInfo.class, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ad
                private final ac b;

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.c.c.a
                public boolean a(Object obj, String str) {
                    return this.b.ah((PayGuideBindCardInfo) obj, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
            this.al.a(new c.b<>(1, null, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ae
                private final ac b;

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.c.c.a
                public boolean a(Object obj, String str) {
                    return this.b.ag(obj, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
            this.al.a(new c.b<>(2, DeductIncreaseParam.class, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ap
                private final ac b;

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.c.c.a
                public boolean a(Object obj, String str) {
                    return this.b.af((DeductIncreaseParam) obj, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
            this.al.a(new c.b<>(3, null, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.aw
                private final ac b;

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.c.c.a
                public boolean a(Object obj, String str) {
                    return this.b.ae(obj, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
            this.al.a(new c.b<>(5, null, new c.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ax
                private final ac b;

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.c.c.a
                public boolean a(Object obj, String str) {
                    return this.b.ad(obj, str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
        }
        return this.al.b(jSONObject, iArr);
    }

    private com.xunmeng.pinduoduo.wallet.pay.internal.a.a aq(final String str, final android.support.v4.util.c<JSONObject> cVar, final a aVar) {
        return new com.xunmeng.pinduoduo.wallet.pay.internal.a.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.1
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.a
            public void a(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                boolean z = false;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ls\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError, action);
                ac.this.B.aF();
                if (!com.aimi.android.common.util.j.l(NewBaseApplication.getContext()) && httpError == null) {
                    ac.this.B.aN(null);
                    return;
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    z = aVar2.a(i, httpError, jSONObject, action);
                }
                if (!z) {
                    if (!TextUtils.isEmpty(str)) {
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lu", "0");
                            }
                        }
                        jSONObject.put("security_code", str);
                    }
                    ac.this.H(i, httpError, jSONObject, action);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.b
            public void b(JSONObject jSONObject) {
                android.support.v4.util.c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.accept(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.b
            public void c(String str2) {
                ac.this.B.aF();
                ToastUtil.showCustomToast(str2);
                ac.this.B.au();
            }
        };
    }

    private void ar() {
        this.B.as();
    }

    private void as() {
        if (this.C) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075NS", "0");
            return;
        }
        this.C = true;
        this.B.aC();
        this.aj.d(com.xunmeng.pinduoduo.wallet.pay.internal.c.d.r(this.ai), new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.5
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ac.this.C = false;
                ac.this.B.aF();
                ac.this.B.aR(jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                ac.this.C = false;
                ac.this.B.aF();
                ac.this.v();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                ac.this.C = false;
                ac.this.B.aF();
                ac.this.v();
            }
        });
    }

    private void at() {
        List<PayTypeData> list;
        ab abVar = this.ai;
        if (abVar.f25776a != null) {
            list = this.ai.f25776a.payTypeDataList;
        } else {
            list = null;
        }
        abVar.H(list);
        c(com.xunmeng.pinduoduo.wallet.pay.internal.c.d.a(this.ai.f25776a));
        PayPromotion s = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.s(this.ai);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.p(this.ai.G(), s);
        this.ai.m = s;
    }

    private boolean au() {
        PayInfoResult payInfoResult = this.ai.f25776a;
        boolean z = false;
        if (payInfoResult != null) {
            int i = payInfoResult.biomContractStatus;
            if (i == 1) {
                z = true;
            }
            if (i != 0 && i != 1) {
                this.ai.v = 4;
            }
        }
        return z;
    }

    private boolean av() {
        PayInfoResult payInfoResult = this.ai.f25776a;
        if (payInfoResult != null && payInfoResult.biomContractStatus == 1) {
            return true;
        }
        return false;
    }

    private void aw(JSONObject jSONObject, boolean z) {
        SmsButtonInfo smsButtonInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = com.pushsdk.a.d;
        if (jSONObject != null) {
            String optString = jSONObject.optString("verify_sms_title");
            String optString2 = jSONObject.optString("verify_sms_text");
            String optString3 = jSONObject.optString("pay_token");
            str3 = jSONObject.optString("phone_no");
            str4 = jSONObject.optString("security_code");
            str5 = jSONObject.optString("verify_sms_type");
            smsButtonInfo = (SmsButtonInfo) JSONFormatUtils.fromJson(jSONObject.optJSONObject("button_model"), SmsButtonInfo.class);
            str = optString;
            str6 = optString3;
            str2 = optString2;
        } else {
            smsButtonInfo = null;
            str = com.pushsdk.a.d;
            str2 = str;
            str3 = str2;
            str4 = str3;
            str5 = str4;
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.e();
        eVar.f25826a = str6;
        eVar.c = str3;
        eVar.d = str;
        eVar.e = str2;
        eVar.i = true;
        eVar.j = z;
        eVar.b = str4;
        eVar.f = str5;
        eVar.g = smsButtonInfo;
        eVar.h = true;
        this.B.aL(eVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void A(final com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, String str) {
        this.B.u();
        final c.b bVar = new c.b();
        bVar.d = eVar.f25826a;
        bVar.b = str;
        bVar.c = this.ai.b;
        final String str2 = StringUtil.get32UUID();
        com.xunmeng.pinduoduo.wallet.common.dc.b.a().createKeyPair(str2, new Observer(this, bVar, str2, eVar) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.aj

            /* renamed from: a  reason: collision with root package name */
            private final ac f25786a;
            private final c.b b;
            private final String c;
            private final com.xunmeng.pinduoduo.wallet.pay.internal.data.e d;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25786a.T(this.b, this.c, this.d, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25786a = this;
                this.b = bVar;
                this.c = str2;
                this.d = eVar;
            }
        });
    }

    public void E(com.xunmeng.pinduoduo.wallet.pay.internal.data.d dVar) {
        String str;
        String str2;
        this.B.t();
        String str3 = this.ai.b;
        String str4 = this.ai.c;
        if (this.ai.f25776a != null) {
            str = this.ai.f25776a.orderAmount;
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str2 = this.ai.f25776a.extendPayInfo;
        } else {
            str2 = com.pushsdk.a.d;
        }
        c.k kVar = new c.k(str3, str4, str, str2, dVar.f25825a, dVar.b, com.xunmeng.pinduoduo.wallet.pay.internal.c.d.v(this.ai.G()));
        kVar.q = this.ai.z;
        this.aj.j(kVar, ao(new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.bb

            /* renamed from: a  reason: collision with root package name */
            private final ac f25802a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25802a.Z((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25802a = this;
            }
        }));
    }

    public void F(String str) {
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(1);
        PayEntryExtraArgs payEntryExtraArgs = new PayEntryExtraArgs();
        if (!TextUtils.isEmpty(str)) {
            payEntryExtraArgs.guideBindCardUrl = str;
            payEntryExtraArgs.guideBindCard = true;
        }
        this.B.aK(payResultInfo, payEntryExtraArgs);
    }

    public void H(int i, HttpError httpError, final JSONObject jSONObject, final Action action) {
        new com.xunmeng.pinduoduo.wallet.common.error.v2.d().addInterceptor(2000324, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ak

            /* renamed from: a  reason: collision with root package name */
            private final ac f25787a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25787a.S(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25787a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000329, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.al

            /* renamed from: a  reason: collision with root package name */
            private final ac f25788a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25788a.R(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25788a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000082, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.am

            /* renamed from: a  reason: collision with root package name */
            private final ac f25789a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25789a.Q(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25789a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000073, new ErrorMethodInvoker(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.an

            /* renamed from: a  reason: collision with root package name */
            private final ac f25790a;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25790a.P(errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25790a = this;
            }
        }).addInterceptor(3100037, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ao

            /* renamed from: a  reason: collision with root package name */
            private final ac f25791a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25791a.O(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25791a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(3200104, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.aq

            /* renamed from: a  reason: collision with root package name */
            private final ac f25792a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25792a.N(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25792a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000441, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ar

            /* renamed from: a  reason: collision with root package name */
            private final ac f25793a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25793a.M(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25793a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2022110301, new ErrorMethodInvoker(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.as

            /* renamed from: a  reason: collision with root package name */
            private final ac f25794a;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25794a.L(errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25794a = this;
            }
        }).c(1, new ErrorMethodInvoker(this, action, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.at

            /* renamed from: a  reason: collision with root package name */
            private final ac f25795a;
            private final Action b;
            private final JSONObject c;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25795a.K(this.b, this.c, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25795a = this;
                this.b = action;
                this.c = jSONObject;
            }
        }).c(3, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.au

            /* renamed from: a  reason: collision with root package name */
            private final ac f25796a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25796a.J(this.b, errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25796a = this;
                this.b = jSONObject;
            }
        }).handle(ErrorInfo.create(httpError, jSONObject, action, i), new ErrorMethodInvoker(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.av

            /* renamed from: a  reason: collision with root package name */
            private final ac f25797a;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo) {
                this.f25797a.I(errorInfo);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25797a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(ErrorInfo errorInfo) {
        this.B.at(errorInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        String str2;
        if (jSONObject != null) {
            str = jSONObject.optString("error_code_model_list");
        } else {
            str = null;
        }
        PollErrorInfo pollErrorInfo = (PollErrorInfo) JSONFormatUtils.fromJson(str, PollErrorInfo.class);
        if (pollErrorInfo != null) {
            this.ai.t = pollErrorInfo.bannerErrorMsg;
            List<PollError> list = pollErrorInfo.errorCodeList;
            if (list != null) {
                List<PayTypeData> G = this.ai.G();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    PollError pollError = (PollError) V.next();
                    if (pollError != null) {
                        JsonObject jsonObject = new JsonObject();
                        String str3 = pollError.errorMsg;
                        String str4 = com.pushsdk.a.d;
                        if (str3 != null) {
                            str2 = pollError.errorMsg;
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        jsonObject.addProperty("ignore_msg", str2);
                        if (pollError.url != null) {
                            str4 = pollError.url;
                        }
                        jsonObject.addProperty("ignore_url", str4);
                        jsonObject.addProperty("jump_type", Integer.valueOf(pollError.jumpType));
                        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.m(com.xunmeng.pinduoduo.wallet.pay.internal.c.d.e(G, pollError.bindId), G, jsonObject, false);
                    }
                }
            }
        }
        this.B.K(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(Action action, JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        boolean z;
        PayTypeData t = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.t(this.ai.G(), this.ai.d);
        JsonObject jsonObject = new JsonObject();
        String str6 = com.pushsdk.a.d;
        if (action != null && action.ignoreMsg != null) {
            str = action.ignoreMsg;
        } else {
            str = com.pushsdk.a.d;
        }
        if (action != null && action.ignoreUrl != null) {
            str2 = action.ignoreUrl;
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (jSONObject != null) {
            str3 = jSONObject.optString("phone_no");
        } else {
            str3 = com.pushsdk.a.d;
        }
        boolean z2 = false;
        if (action != null) {
            i = action.jumpType;
        } else {
            i = 0;
        }
        jsonObject.addProperty("ignore_msg", str);
        jsonObject.addProperty("ignore_url", str2);
        jsonObject.addProperty("jump_type", Integer.valueOf(i));
        jsonObject.addProperty("phone_no", str3);
        ab abVar = this.ai;
        if (jSONObject != null) {
            str4 = jSONObject.optString("channel_type");
        } else {
            str4 = com.pushsdk.a.d;
        }
        abVar.y = str4;
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.m(this.ai.d, this.ai.G(), jsonObject, true);
        if (action != null) {
            str5 = action.payToken;
        } else {
            str5 = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(str5) && t != null && this.ai.u <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.ai.K();
            c(t);
            this.B.aS(str5, str);
            return;
        }
        ab abVar2 = this.ai;
        if (action != null) {
            str6 = action.ignoreTitle;
        }
        abVar2.t = str6;
        z.b bVar = this.B;
        if (i != 1) {
            z2 = true;
        }
        bVar.ar(true, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(ErrorInfo errorInfo) {
        Message0 message0 = new Message0("ddpay_fail_guide_other_payment_type");
        message0.put("prepay_id", this.ai.b);
        MessageCenter.getInstance().send(message0);
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(3);
        payResultInfo.setPayResultCode(2022110301);
        payResultInfo.setPayResultString(errorInfo.errorMsg);
        this.B.aw(payResultInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(JSONObject jSONObject, ErrorInfo errorInfo) {
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(-1);
        PayEntryExtraArgs payEntryExtraArgs = new PayEntryExtraArgs();
        PayEntryExtra3DsArgs payEntryExtra3DsArgs = new PayEntryExtra3DsArgs();
        payEntryExtra3DsArgs.foreignCardPay3DSCheck = true;
        if (jSONObject != null) {
            payEntryExtra3DsArgs.securityCode = jSONObject.optString("security_code");
        }
        payEntryExtraArgs.payEntryExtra3DsArgs = payEntryExtra3DsArgs;
        this.B.aK(payResultInfo, payEntryExtraArgs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(JSONObject jSONObject, ErrorInfo errorInfo) {
        com.xunmeng.pinduoduo.wallet.pay.internal.data.d dVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.d();
        if (jSONObject != null) {
            dVar.f25825a = jSONObject.optString("pay_token");
            dVar.b = jSONObject.optString("first_fail_pay_tool");
        }
        E(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(ErrorInfo errorInfo) {
        this.B.aM();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        if (jSONObject != null) {
            str = jSONObject.optString("security_code");
        } else {
            str = com.pushsdk.a.d;
        }
        this.B.aO(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        String str2 = com.pushsdk.a.d;
        if (jSONObject != null) {
            str2 = jSONObject.optString("pay_token");
            str = jSONObject.optString("security_code");
            Logger.logI("DDPay.PayConfirmPresenter", "pay token is empty: " + TextUtils.isEmpty(str2), "0");
        } else {
            str = com.pushsdk.a.d;
        }
        this.B.aQ(str2, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(c.b bVar, final String str, final com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, String str2) {
        bVar.f25745a = str2;
        this.aj.r(bVar, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.7
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                String str3;
                String str4;
                ac.this.B.aF();
                if (jSONObject != null) {
                    str3 = jSONObject.optString("cert_index");
                } else {
                    str3 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.wallet.common.dc.b.a().updateLocalCertIndex(str, str3);
                if (jSONObject != null) {
                    str4 = jSONObject.optString("pay_token");
                } else {
                    str4 = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.wallet.pay.internal.data.h hVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.h();
                hVar.b = str4;
                hVar.e = true;
                hVar.c = com.pushsdk.a.d;
                ac.this.i(hVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                String str3;
                ac.this.B.aF();
                eVar.i = false;
                eVar.j = true;
                z.b bVar2 = ac.this.B;
                com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar2 = eVar;
                if (httpError != null) {
                    str3 = httpError.getError_msg();
                } else {
                    str3 = null;
                }
                bVar2.aT(eVar2, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(JSONObject jSONObject) {
        this.B.aF();
        if (!this.ai.h || !an(jSONObject, 4)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OF", "0");
            ar();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void W(JSONObject jSONObject) {
        this.B.aF();
        if (!an(jSONObject, 2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OS", "0");
            this.B.as();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(JSONObject jSONObject) {
        this.B.aF();
        ar();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pk", "0");
        this.B.aF();
        this.B.as();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void a() {
        boolean z;
        boolean z2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075KX", "0");
        at();
        this.ai.e = au();
        this.ai.j = am();
        PayInfoResult payInfoResult = this.ai.f25776a;
        if (payInfoResult != null) {
            boolean z3 = true;
            if (payInfoResult.signDefaultSelected == 1 && !TextUtils.isEmpty(payInfoResult.signContent)) {
                z = true;
            } else {
                z = false;
            }
            this.ai.k = z;
            ab abVar = this.ai;
            if (!com.xunmeng.pinduoduo.wallet.pay.internal.entry.l.l(payInfoResult) && payInfoResult.jumpToH5 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            abVar.h = z2;
            this.ai.z = payInfoResult.wormholeExtendMapInfo;
            if (!this.ai.h) {
                this.ai.i = (!TextUtils.equals(payInfoResult.payAuthType, "VIRTUAL_TICKET") || payInfoResult.virtualTicketInfo == null || TextUtils.isEmpty(payInfoResult.virtualTicketInfo.virtualTicket)) ? false : false;
            }
        }
        if (!com.xunmeng.pinduoduo.wallet.pay.internal.c.d.d(this.ai.f25776a)) {
            this.B.K(false);
        } else if (this.ai.A) {
            j(null);
        } else {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(JSONObject jSONObject) {
        this.B.aF();
        if (!this.ai.h || !an(jSONObject, 4)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PD", "0");
            ar();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(com.xunmeng.pinduoduo.wallet.pay.internal.data.g gVar, JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qb", "0");
        this.B.aF();
        if (!an(jSONObject, gVar.c ? new int[]{1} : new int[]{2, 5})) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qj", "0");
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(JSONObject jSONObject) {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qk", "0");
        if (an(jSONObject, 5)) {
            return;
        }
        this.B.aF();
        if (!an(jSONObject, 2, 3)) {
            if (this.ai.f) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ql", "0");
                if (jSONObject != null) {
                    str = jSONObject.optString("pay_token");
                } else {
                    str = null;
                }
                this.ai.E(false);
                this.B.B(str);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qm", "0");
            ar();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ad(Object obj, String str) {
        this.B.D(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ae(Object obj, String str) {
        this.B.C(str);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean af(DeductIncreaseParam deductIncreaseParam, String str) {
        if (deductIncreaseParam != null) {
            this.B.I(deductIncreaseParam, str);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ah(PayGuideBindCardInfo payGuideBindCardInfo, String str) {
        if (payGuideBindCardInfo != null && !TextUtils.isEmpty(payGuideBindCardInfo.url)) {
            F(payGuideBindCardInfo.url);
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lx", "0");
        this.B.au();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void c(PayTypeData payTypeData) {
        if (payTypeData != null && payTypeData.payType == 0) {
            PayTypeData payTypeData2 = this.ai.d;
            if (com.xunmeng.pinduoduo.wallet.pay.internal.c.d.k(payTypeData2) && Boolean.TRUE.equals(com.xunmeng.pinduoduo.wallet.pay.internal.c.d.j(payTypeData2))) {
                this.ai.l = true;
                this.ai.w = false;
                PayCombineInfo payCombineInfo = payTypeData2.combineInfo;
                if (payCombineInfo != null) {
                    payCombineInfo.forbidShowCombineEntityValue = false;
                    return;
                }
                return;
            }
            this.ai.d = payTypeData;
            return;
        }
        if (com.xunmeng.pinduoduo.wallet.pay.internal.c.d.k(payTypeData)) {
            if (this.ai.J() == null) {
                this.ai.l = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.i(payTypeData);
            }
            if (this.ai.L() == null) {
                this.ai.w = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.j(payTypeData);
            }
            PayCombineInfo payCombineInfo2 = payTypeData.combineInfo;
            if (payCombineInfo2 != null) {
                payCombineInfo2.forbidShowCombineEntityValue = Boolean.TRUE.equals(this.ai.L());
            }
        }
        this.ai.d = payTypeData;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void d() {
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(1);
        this.B.aw(payResultInfo);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void e() {
        PayInfoResult payInfoResult = this.ai.f25776a;
        boolean z = false;
        if (payInfoResult == null || payInfoResult.virtualTicketInfo == null || TextUtils.isEmpty(payInfoResult.virtualTicketInfo.virtualTicket)) {
            this.ai.i = false;
        }
        if (!this.ai.h && !this.ai.i) {
            if (this.ai.e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lo", "0");
                this.B.w();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lp", "0");
            if (!this.ai.s) {
                this.ai.s = (!av() || this.B.z()) ? true : true;
            }
            this.B.v();
            return;
        }
        this.B.x();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void g(String str, String str2) {
        String str3;
        String str4 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075M5", "0");
        this.B.s();
        String str5 = this.ai.b;
        String str6 = this.ai.c;
        if (this.ai.f25776a != null) {
            str3 = this.ai.f25776a.orderAmount;
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str4 = this.ai.f25776a.extendPayInfo;
        }
        c.i iVar = new c.i(str5, str6, str3, str4, str);
        iVar.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(iVar, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(iVar, this.ai.J(), this.ai.d, this.ai.m);
        if (this.ai.f) {
            iVar.b = "1010";
        }
        iVar.c = this.ai.g;
        iVar.k = this.ai.k;
        iVar.l = this.ai.I();
        iVar.s = this.ai.v;
        iVar.q = this.ai.z;
        if (this.ai.C) {
            iVar.d = "{\"one_click_pay\":\"close_popup\"}";
        }
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(iVar, str2, this.ai.m);
        }
        this.aj.h(iVar, aq(str2, new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ay

            /* renamed from: a  reason: collision with root package name */
            private final ac f25798a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25798a.ac((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25798a = this;
            }
        }, null));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void h(final com.xunmeng.pinduoduo.wallet.pay.internal.data.g gVar) {
        String str;
        String str2;
        this.B.s();
        String str3 = this.ai.b;
        String str4 = this.ai.c;
        if (this.ai.f25776a != null) {
            str = this.ai.f25776a.orderAmount;
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str2 = this.ai.f25776a.extendPayInfo;
        } else {
            str2 = com.pushsdk.a.d;
        }
        c.C0941c c0941c = new c.C0941c(str3, str4, str, str2, gVar.b);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(c0941c, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(c0941c, this.ai.J(), this.ai.d, this.ai.m);
        c0941c.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        c0941c.k = this.ai.k;
        c0941c.l = this.ai.I();
        c0941c.q = this.ai.z;
        c0941c.b = this.ai.g;
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(c0941c, gVar.f25822a, this.ai.m);
        }
        this.aj.i(c0941c, ao(new android.support.v4.util.c(this, gVar) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.az

            /* renamed from: a  reason: collision with root package name */
            private final ac f25799a;
            private final com.xunmeng.pinduoduo.wallet.pay.internal.data.g b;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25799a.ab(this.b, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25799a = this;
                this.b = gVar;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void i(com.xunmeng.pinduoduo.wallet.pay.internal.data.h hVar) {
        String str;
        String str2;
        this.B.s();
        String str3 = this.ai.b;
        String str4 = this.ai.c;
        if (this.ai.f25776a != null) {
            str = this.ai.f25776a.orderAmount;
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str2 = this.ai.f25776a.extendPayInfo;
        } else {
            str2 = com.pushsdk.a.d;
        }
        c.n nVar = new c.n(str3, str4, str, str2, hVar.b);
        nVar.A = hVar.d;
        nVar.d = hVar.c;
        boolean z = false;
        nVar.b = false;
        if (com.xunmeng.pinduoduo.wallet.pay.internal.c.a.c()) {
            if (this.ai.J() != null) {
                z = com.xunmeng.pinduoduo.aop_defensor.p.g(this.ai.J());
            }
            nVar.c = z;
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(nVar, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(nVar, this.ai.J(), this.ai.d, this.ai.m);
        nVar.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        nVar.k = this.ai.k;
        nVar.l = this.ai.I();
        nVar.s = this.ai.v;
        nVar.q = this.ai.z;
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(nVar, hVar.f25822a, this.ai.m);
        }
        if (TextUtils.isEmpty(hVar.b) && hVar.e) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mf", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payTag", "DDPay.PayConfirmPresenter");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ticket", hVar.c);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "processId", hVar.d);
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_TOKEN_EMPTY).g(hashMap).l();
        }
        com.xunmeng.pinduoduo.wallet.pay.internal.a.a ao = ao(new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ba

            /* renamed from: a  reason: collision with root package name */
            private final ac f25801a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25801a.aa((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25801a = this;
            }
        });
        if (hVar.e) {
            this.aj.e(nVar, ao);
        } else {
            this.aj.f(nVar, ao);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void j(String str) {
        String str2;
        String str3;
        String str4 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MJ", "0");
        this.B.s();
        final PayInfoResult payInfoResult = this.ai.f25776a;
        String str5 = this.ai.b;
        String str6 = this.ai.c;
        if (payInfoResult != null) {
            str2 = payInfoResult.orderAmount;
        } else {
            str2 = com.pushsdk.a.d;
        }
        if (payInfoResult != null) {
            str3 = payInfoResult.extendPayInfo;
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (payInfoResult != null && payInfoResult.virtualTicketInfo != null) {
            str4 = payInfoResult.virtualTicketInfo.virtualTicket;
        }
        c.o oVar = new c.o(str5, str6, str2, str3, str4);
        oVar.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(oVar, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(oVar, this.ai.J(), this.ai.d, this.ai.m);
        oVar.k = this.ai.k;
        oVar.l = this.ai.I();
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(oVar, str, this.ai.m);
        }
        this.aj.g(oVar, aq(str, new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.bc

            /* renamed from: a  reason: collision with root package name */
            private final ac f25803a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25803a.Y((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25803a = this;
            }
        }, new a(payInfoResult) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.af
            private final PayInfoResult b;

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.a
            public boolean a(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                return ac.X(this.b, i, httpError, jSONObject, action);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = payInfoResult;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void l(boolean z, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MV", "0");
        if (z) {
            this.B.s();
        }
        c.d dVar = new c.d();
        dVar.f25747a = this.ai.b;
        this.aj.k(dVar, new AnonymousClass2(str));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void m(boolean z) {
        this.ai.E(z);
        this.ai.s = true;
        n(null);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void n(String str) {
        this.ai.e = false;
        this.ai.i = false;
        this.ai.j = str;
        this.B.v();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void o(String str) {
        this.ai.e = true;
        this.ai.j = str;
        this.B.w();
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void p(ChallengeFactorResp challengeFactorResp, String str, String str2) {
        String str3;
        String str4 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nh", "0");
        this.B.s();
        String str5 = this.ai.b;
        String str6 = this.ai.c;
        if (this.ai.f25776a != null) {
            str3 = this.ai.f25776a.orderAmount;
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str4 = this.ai.f25776a.extendPayInfo;
        }
        c.e eVar = new c.e(str5, str6, str3, str4, challengeFactorResp.challengeFactor, str, challengeFactorResp.penetrateField);
        eVar.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(eVar, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(eVar, this.ai.J(), this.ai.d, this.ai.m);
        eVar.k = this.ai.k;
        eVar.l = this.ai.I();
        eVar.q = this.ai.z;
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(eVar, str2, this.ai.m);
        }
        this.aj.l(eVar, aq(str2, new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ag

            /* renamed from: a  reason: collision with root package name */
            private final ac f25784a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25784a.W((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25784a = this;
            }
        }, new a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ah
            private final ac b;

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.a
            public boolean a(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                return this.b.V(i, httpError, jSONObject, action);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    public void q(boolean z) {
        this.B = this.ak;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void s(String str, String str2, String str3) {
        c.h hVar = new c.h();
        hVar.f25751a = str;
        hVar.b = str2;
        hVar.c = str3;
        this.aj.m(hVar, new AnonymousClass3(str, str2, str3));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void t(String str, String str2, String str3, boolean z) {
        String str4;
        c.h hVar = new c.h();
        hVar.f25751a = str;
        hVar.b = str2;
        hVar.c = str3;
        if (z) {
            str4 = "2";
        } else {
            str4 = "1";
        }
        hVar.e = str4;
        hVar.d = this.ai.b;
        this.aj.n(hVar, new AnonymousClass4(z, str, str2, str3));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void v() {
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(3);
        this.B.aw(payResultInfo);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void w(final String str, final String str2, final boolean z) {
        String str3 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075O1", "0");
        this.B.aC();
        c.m mVar = new c.m();
        mVar.f25755a = this.ai.b;
        PayTypeData payTypeData = this.ai.d;
        if (payTypeData != null) {
            str3 = payTypeData.bindId;
        }
        mVar.b = str3;
        this.aj.p(mVar, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.6
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                ac.this.B.aF();
                ac.this.G(i, httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: f */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ac.this.B.aF();
                if (jSONObject != null) {
                    com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.e();
                    eVar.f25826a = str;
                    eVar.c = jSONObject.optString("phone_no");
                    eVar.d = jSONObject.optString("verify_sms_title");
                    eVar.e = jSONObject.optString("verify_sms_text");
                    eVar.i = false;
                    eVar.j = z;
                    eVar.b = str2;
                    ac.this.B.aL(eVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                ac.this.B.aF();
                ac.this.B.aN(null);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void x(com.xunmeng.pinduoduo.wallet.pay.internal.data.f fVar) {
        String str;
        String str2;
        this.B.aC();
        String str3 = this.ai.b;
        String str4 = this.ai.c;
        if (this.ai.f25776a != null) {
            str = this.ai.f25776a.orderAmount;
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.ai.f25776a != null) {
            str2 = this.ai.f25776a.extendPayInfo;
        } else {
            str2 = com.pushsdk.a.d;
        }
        c.l lVar = new c.l(str3, str4, str, str2, fVar.b, fVar.c);
        lVar.r = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.f(lVar, this.ai.d);
        com.xunmeng.pinduoduo.wallet.pay.internal.c.d.g(lVar, this.ai.J(), this.ai.d, this.ai.m);
        lVar.k = this.ai.k;
        lVar.l = this.ai.I();
        lVar.s = this.ai.v;
        if (this.ai.M()) {
            com.xunmeng.pinduoduo.wallet.pay.internal.c.d.h(lVar, fVar.f25822a, this.ai.m);
        }
        this.aj.o(lVar, ao(new android.support.v4.util.c(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ai

            /* renamed from: a  reason: collision with root package name */
            private final ac f25785a;

            @Override // android.support.v4.util.c
            public void accept(Object obj) {
                this.f25785a.U((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25785a = this;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void z(DeductIncreaseParam deductIncreaseParam, String str) {
        this.B.u();
        c.f fVar = new c.f();
        fVar.f25749a = deductIncreaseParam.contractId;
        fVar.b = str;
        fVar.c = (int) deductIncreaseParam.targetAmount;
        fVar.d = this.ai.b;
        this.aj.s(fVar, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.confirm.ac.8
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ac.this.B.aF();
                ac.this.B.H(true);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                ac.this.B.aF();
                ac.this.B.H(false);
            }
        });
    }

    public ac(ab abVar, com.xunmeng.pinduoduo.wallet.pay.internal.a.d dVar) {
        z.b bVar = (z.b) com.xunmeng.pinduoduo.wallet.common.util.e.a(z.b.class);
        this.ak = bVar;
        this.C = false;
        this.ai = abVar;
        this.aj = dVar;
        this.B = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ag(Object obj, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.B.aP(str);
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public boolean u() {
        if (com.xunmeng.pinduoduo.wallet.pay.internal.c.b.a().c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nr", "0");
            as();
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    /* renamed from: D */
    public void r(z.b bVar) {
        this.B = bVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void f(String str) {
        aa.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.confirm.z.a
    public void k(boolean z) {
        aa.b(this, z);
    }
}
