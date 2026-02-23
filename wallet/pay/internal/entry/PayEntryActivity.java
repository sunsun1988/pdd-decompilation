package com.xunmeng.pinduoduo.wallet.pay.internal.entry;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.interfaces.TagFactory;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.error.v2.a;
import com.xunmeng.pinduoduo.wallet.common.util.p;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.MessageDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.widget.loading.PayingDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity;
import com.xunmeng.pinduoduo.wallet.pay.internal.confirm.PayConfirmExtraArgs;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.h;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.n;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayEntryActivity extends BasePayActivity implements h.b {
    private boolean aN;
    private boolean aO;
    private j aP;
    private h.a aQ;
    private Dialog aR;
    private String aU;
    private boolean aV;
    private boolean aS = false;
    private boolean aT = false;
    private final View.OnClickListener aW = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.a

        /* renamed from: a  reason: collision with root package name */
        private final PayEntryActivity f25828a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25828a.I(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25828a = this;
        }
    };
    boolean s = false;

    private void bi(boolean z) {
        h.a aVar;
        if (z && (aVar = this.aQ) != null) {
            aVar.a(false, 5);
        } else {
            bv(false);
        }
    }

    private void bs() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q3\u0005\u0007%s", "0", Boolean.valueOf(this.s));
        if (!this.s) {
            bv(true);
        }
    }

    public static void t(Activity activity, PayResultInfo payResultInfo, PayEntryExtraArgs payEntryExtraArgs, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lh\u0005\u0007%s", "0", payResultInfo);
        Intent intent = new Intent(activity, PayEntryActivity.class);
        if (payResultInfo != null) {
            com.xunmeng.pinduoduo.aop_defensor.j.o(intent, "extra_pay_result", payResultInfo);
        }
        if (payEntryExtraArgs != null) {
            com.xunmeng.pinduoduo.aop_defensor.j.o(intent, "extra_pay_args", payEntryExtraArgs);
        }
        if (z) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(335544320);
        }
        com.xunmeng.pinduoduo.sa.aop.b.a(activity, intent, "com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity#a");
        activity.finish();
    }

    public static Intent u(int i, boolean z, String str) {
        return v(false, i, z, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        r(7);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        String str;
        String str2;
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nd\u0005\u0007%s", "0", message0.name);
        super.onReceive(message0);
        if (this.aS && com.xunmeng.pinduoduo.aop_defensor.l.R("onWalletSetupIdentityComplete", message0.name)) {
            bt();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("onWalletH5AccountSetupComplete", message0.name)) {
            JSONObject jSONObject = message0.payload;
            String str3 = null;
            if (jSONObject != null) {
                str3 = jSONObject.optString("bind_id");
                str = jSONObject.optString("pay_token");
                str2 = jSONObject.optString("prepay_id");
                z = jSONObject.optBoolean("external_card_bind_status");
            } else {
                str = null;
                str2 = com.pushsdk.a.d;
                z = false;
            }
            if (!TextUtils.isEmpty(str2) && !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, this.aP.d)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075Nx\u0005\u0007%s\u0005\u0007%s", "0", this.aP.d, str2);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "recv_prepay_id", str2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "param_prepay_id", this.aP.d);
                WalletMarmot.d(WalletMarmot.MarmotError.PAY_BIND_PREPAY_ID_MISMATCH).g(hashMap).l();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nw\u0005\u0007%s", "0", str2);
            unRegisterEvent("onWalletH5AccountSetupComplete");
            this.aT = true;
            com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.b();
            bVar.f25823a = str;
            bVar.b = str3;
            bVar.f = z;
            bVar.g = this.aP.l();
            h.a aVar = this.aQ;
            if (aVar != null) {
                aVar.d(bVar);
            } else {
                bw(false);
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("sub3dsFailedFromH5", message0.name)) {
            JSONObject jSONObject2 = message0.payload;
            if (jSONObject2 != null && TextUtils.equals(jSONObject2.optString("seq_id"), this.aU) && TextUtils.equals(jSONObject2.optString("prepay_id"), this.aP.d)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ny", "0");
                this.aV = true;
            }
            unRegisterEvent("sub3dsFailedFromH5");
        }
    }

    private String aX(int i) {
        return com.xunmeng.pinduoduo.wallet.common.c.a.c(i, this.aP.i);
    }

    private void bb(Intent intent) {
        PayResultInfo payResultInfo;
        if (com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_to_pay", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mn", "0");
            be(intent);
            return;
        }
        Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_result");
        boolean a2 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "set_password_cancel_back", false);
        PayEntryExtraArgs payEntryExtraArgs = null;
        if (i instanceof PayResultInfo) {
            payResultInfo = (PayResultInfo) i;
        } else {
            payResultInfo = null;
        }
        if (payResultInfo != null) {
            Serializable i2 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_args");
            if (i2 instanceof PayEntryExtraArgs) {
                payEntryExtraArgs = (PayEntryExtraArgs) i2;
            }
            if (payEntryExtraArgs != null && payEntryExtraArgs.guideBindCard && payEntryExtraArgs.guideBindCardUrl != null) {
                Intent intent2 = getIntent();
                if (intent2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.j.o(intent2, "extra_pay_result", payResultInfo);
                }
                bc(payEntryExtraArgs.guideBindCardUrl);
                return;
            } else if (payEntryExtraArgs != null && payEntryExtraArgs.payEntryExtra3DsArgs != null && payEntryExtraArgs.payEntryExtra3DsArgs.foreignCardPay3DSCheck) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075MB", "0");
                bd(payEntryExtraArgs.payEntryExtra3DsArgs.securityCode);
                return;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075MC", "0");
                if (payResultInfo.getPayResult() != 1 && a2) {
                    payResultInfo.setPayResultCode(-201);
                }
                bf(payResultInfo);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MD", "0");
        r(6);
    }

    private void bc(String str) {
        String str2;
        Logger.logI("DDPay.PayEntryActivity", "[goGuideBindCard]: " + str, "0");
        if (this.aP.c != null) {
            str2 = this.aP.c.wormholeExtMap;
        } else {
            str2 = null;
        }
        Uri.Builder buildUpon = r.a(str).buildUpon();
        if (!TextUtils.isEmpty(str2)) {
            buildUpon.appendQueryParameter("wormhole_ext_map", str2);
        }
        RouterService.getInstance().builder(this, buildUpon.build().toString()).w(5).r();
    }

    private void be(Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075N0", "0");
        E();
        com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.b();
        bVar.f25823a = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "PAYTOKEN_CB_KEY");
        bVar.b = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "BINDID_CB_KEY");
        boolean z = true;
        if (com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "card_bind_source", 0) != 1) {
            z = false;
        }
        bVar.c = z;
        bVar.d = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "USE_BALANCE", false);
        bVar.e = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_sign_pay", false);
        bVar.f = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "external_card_bind_status", false);
        bVar.g = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "extra_sign_type", 0);
        bVar.h = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_wormhole_extend_map_info");
        h.a aVar = this.aQ;
        if (aVar != null) {
            aVar.d(bVar);
        } else {
            bw(false);
        }
    }

    private a.InterfaceC0934a bh(final boolean z) {
        return new a.InterfaceC0934a(this, z) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.f
            private final PayEntryActivity b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.a.InterfaceC0934a
            public void a(boolean z2, int i, int i2, JsonElement jsonElement) {
                this.b.J(this.c, z2, i, i2, jsonElement);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bj(int i) {
        PayConfirmExtraArgs payConfirmExtraArgs = new PayConfirmExtraArgs();
        if (i == 8) {
            payConfirmExtraArgs.virtual_pay = true;
        } else if (i == 9) {
            payConfirmExtraArgs.extra_title = true;
        } else if (i == 10) {
            payConfirmExtraArgs.extra_title = true;
            payConfirmExtraArgs.click_close = true;
        }
        B(payConfirmExtraArgs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bk(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "\u0005\u00075O8"
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logI(r0, r1, r2)
            r0 = 1
            r4.aS = r0
            java.lang.String r0 = com.xunmeng.pinduoduo.wallet.common.util.p.j()
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            android.net.Uri$Builder r0 = r1.path(r0)
            java.lang.String r1 = "setup_scene"
            java.lang.String r2 = "1"
            r0.appendQueryParameter(r1, r2)
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L31
            org.json.JSONObject r5 = com.xunmeng.pinduoduo.aop_defensor.k.a(r5)     // Catch: org.json.JSONException -> L2b
            goto L32
        L2b:
            r5 = move-exception
            java.lang.String r1 = "DDPay.PayEntryActivity"
            com.xunmeng.core.log.Logger.e(r1, r5)
        L31:
            r5 = 0
        L32:
            if (r5 == 0) goto L4c
            java.util.Iterator r1 = r5.keys()
        L38:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = r5.optString(r2)
            r0.appendQueryParameter(r2, r3)
            goto L38
        L4c:
            com.xunmeng.pinduoduo.api_router.interfaces.RouterService r5 = com.xunmeng.pinduoduo.api_router.interfaces.RouterService.getInstance()
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.toString()
            com.xunmeng.pinduoduo.api_router.interfaces.d r5 = r5.builder(r4, r0)
            r0 = 2
            com.xunmeng.pinduoduo.api_router.interfaces.d r5 = r5.w(r0)
            r5.r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity.bk(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bl(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075O9", "0");
        JSONObject jSONObject = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                jSONObject.put("trade_id", this.aP.d);
            } catch (JSONException e) {
                Logger.e("DDPay.PayEntryActivity", e);
            }
        }
        int i = 1001;
        if (jSONObject != null) {
            i = jSONObject.optInt("biz_type", 1001);
        }
        new j.a(this, "FAST_BIND_SET_PWD", i).n(jSONObject).c(3).o().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bm(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "\u0005\u00075Oa"
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logI(r0, r1, r2)
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L63
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1d
            r5.<init>(r9)     // Catch: java.lang.Exception -> L1d
            r1 = r5
            goto L23
        L1d:
            r5 = move-exception
            java.lang.String r6 = "DDPay.PayEntryActivity"
            com.xunmeng.core.log.Logger.e(r6, r5)
        L23:
            java.lang.String r5 = "url"
            java.lang.String r5 = r1.optString(r5)
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L63
            java.lang.String[] r6 = new java.lang.String[r3]
            java.lang.String r7 = "onWalletH5AccountSetupComplete"
            r6[r4] = r7
            r8.registerEvent(r6)
            java.lang.String r4 = "wormhole_ext_map"
            java.lang.String r1 = r1.optString(r4)
            android.net.Uri r5 = com.xunmeng.pinduoduo.aop_defensor.r.a(r5)
            android.net.Uri$Builder r5 = r5.buildUpon()
            android.net.Uri$Builder r1 = r5.appendQueryParameter(r4, r1)
            com.xunmeng.pinduoduo.api_router.interfaces.RouterService r4 = com.xunmeng.pinduoduo.api_router.interfaces.RouterService.getInstance()
            android.net.Uri r1 = r1.build()
            java.lang.String r1 = r1.toString()
            com.xunmeng.pinduoduo.api_router.interfaces.d r1 = r4.builder(r8, r1)
            r4 = 4
            com.xunmeng.pinduoduo.api_router.interfaces.d r1 = r1.w(r4)
            r1.r()
            goto L64
        L63:
            r3 = 0
        L64:
            if (r3 != 0) goto L82
            java.lang.String r1 = "\u0005\u00075Oq"
            com.xunmeng.core.log.Logger.logI(r0, r1, r2)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "HighLayerParam"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r0, r1, r9)
            com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot$MarmotError r9 = com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot.MarmotError.PAY_POP_INVALID_URL_PARAM
            com.xunmeng.core.track.api.b r9 = com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot.d(r9)
            com.xunmeng.core.track.api.b r9 = r9.g(r0)
            r9.l()
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity.bm(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bn(boolean z) {
        int i;
        String str = this.aP.d;
        if (z) {
            i = 2;
        } else {
            i = 3;
        }
        com.xunmeng.pinduoduo.wallet.common.card.j.f(this, str, i).f(this.aP.h).j(x(true, this.aO)).k(u(this.aP.l(), this.aO, null)).o().e();
    }

    private void bp(HttpError httpError, int i) {
        Bundle bundle;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_info", this.aP.toString());
        if (getIntent() != null) {
            bundle = com.xunmeng.pinduoduo.aop_defensor.j.n(getIntent());
        } else {
            bundle = null;
        }
        if (bundle != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bundle", bundle.toString());
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                hashMap.put("always_finish_activity", String.valueOf(Settings.System.getInt(getContentResolver(), "always_finish_activities", 0)));
            } catch (Exception e) {
                Logger.e("DDPay.PayEntryActivity", e);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_code", String.valueOf(i));
        if (httpError != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error", httpError.toString());
            int error_code = httpError.getError_code();
            if (error_code == 2000034) {
                if (i == 8) {
                    WalletMarmot.d(WalletMarmot.MarmotError.PAY_GUIDE_BIND_CARD_TRADE_ALREADY_PAID).g(hashMap).l();
                    return;
                } else {
                    WalletMarmot.d(WalletMarmot.MarmotError.WALLET_PAY_TRADE_ALREADY_PAID).g(hashMap).l();
                    return;
                }
            } else if (error_code == 2000035) {
                WalletMarmot.d(WalletMarmot.MarmotError.PAY_ORDER_ALREADY_CLOSED).g(hashMap).l();
                return;
            }
        }
        WalletMarmot.d(WalletMarmot.MarmotError.WALLET_PAY_LOAD_PAY_INFO_ERROR).g(hashMap).l();
    }

    private String bq(PayInfoResult payInfoResult) {
        if (payInfoResult != null && !TextUtils.isEmpty(payInfoResult.payingOpenUrl)) {
            return payInfoResult.payingOpenUrl;
        }
        return p.h();
    }

    private JSONObject br() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(this.aP.g);
        } catch (Exception e) {
            Logger.e("DDPay.PayEntryActivity", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("prepay_id", this.aP.d);
            jSONObject.put("merchant_id", this.aP.e);
        } catch (Exception e2) {
            Logger.e("DDPay.PayEntryActivity", e2);
        }
        return jSONObject;
    }

    private void bt() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qz", "0");
        this.s = true;
        bn(true);
        bu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bv(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.aP.c != null && this.aP.c.jumpToH5 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        h.a aVar = this.aQ;
        if (aVar == null) {
            if (z && !z2) {
                z3 = true;
            }
            bw(z3);
            return;
        }
        if (z && !z2) {
            z3 = true;
        }
        aVar.e(z3);
    }

    private void bw(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QB", "0");
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(3);
        if (z) {
            payResultInfo.setPayResultCode(-201);
        }
        G(l.m(payResultInfo));
    }

    public static Intent v(boolean z, int i, boolean z2, String str) {
        Intent intent = new Intent();
        intent.setClass(NewBaseApplication.getContext(), PayEntryActivity.class);
        intent.putExtra("extra_to_pay", true);
        intent.putExtra("extra_sign_pay", z);
        intent.putExtra("extra_sign_type", i);
        intent.putExtra("extra_wormhole_extend_map_info", str);
        if (z2) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(335544320);
        }
        return intent;
    }

    public static Intent w(boolean z) {
        Intent intent = new Intent();
        intent.setClass(NewBaseApplication.getContext(), PayEntryActivity.class);
        if (z) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(335544320);
        }
        return intent;
    }

    public static Intent x(boolean z, boolean z2) {
        Intent intent = new Intent();
        intent.setClass(NewBaseApplication.getContext(), PayEntryActivity.class);
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(3);
        com.xunmeng.pinduoduo.aop_defensor.j.o(intent, "extra_pay_result", payResultInfo);
        intent.putExtra("set_password_cancel_back", z);
        if (z2) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(335544320);
        }
        return intent;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void A(PayInfoResult payInfoResult, final boolean z) {
        final boolean z2;
        Logger.logI("DDPay.PayEntryActivity", "[showBindCardHighLayer] isVerified: " + z, "0");
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075O7", "0");
            return;
        }
        if (payInfoResult.jumpToH5 == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        new n(new n.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity.1
            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
            public void d(int i, String str) {
                switch (i) {
                    case 1:
                        PayEntryActivity.this.bv(true);
                        return;
                    case 2:
                        WalletMarmot.d(WalletMarmot.MarmotError.PAY_OPEN_DEPRECATED_LAYER).l();
                        PayEntryActivity.this.aP.h = str;
                        if (z) {
                            PayEntryActivity.this.bn(false);
                            return;
                        } else {
                            PayEntryActivity.this.bk(str);
                            return;
                        }
                    case 3:
                        c();
                        return;
                    case 4:
                        PayEntryActivity.this.aP.h = str;
                        PayEntryActivity.this.bl(str);
                        return;
                    case 5:
                        PayEntryActivity.this.aP.h = str;
                        PayEntryActivity.this.bn(!z);
                        return;
                    case 6:
                        PayEntryActivity.this.aP.h = str;
                        PayEntryActivity.this.bm(str);
                        return;
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        PayEntryActivity.this.aP.h = str;
                        PayEntryActivity.this.bj(i);
                        return;
                    default:
                        if (!z2) {
                            PayEntryActivity.this.bv(false);
                            return;
                        }
                        return;
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
            public void b() {
                PayEntryActivity.this.aF();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.n.a
            public void c() {
                PayEntryActivity.this.aF();
                if (z2) {
                    PayEntryActivity.this.B(null);
                } else {
                    PayEntryActivity.this.bo();
                }
                WalletMarmot.d(WalletMarmot.MarmotError.PAY_POP_LOAD_FAILED).l();
            }
        }).j(this, bq(payInfoResult), br());
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void B(PayConfirmExtraArgs payConfirmExtraArgs) {
        com.xunmeng.pinduoduo.wallet.pay.internal.b.c(this, this.aP.c, this.aP.e, this.aP.d, this.aP.i, this.aO, payConfirmExtraArgs);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void C(k kVar) {
        String str;
        HttpError httpError = kVar.b;
        Object[] objArr = new Object[2];
        objArr[0] = String.valueOf(kVar.f25833a);
        if (httpError != null) {
            str = httpError.toString();
        } else {
            str = "null";
        }
        objArr[1] = str;
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Or\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        if (httpError != null) {
            if (httpError.getError_code() == 3100041 && !TextUtils.isEmpty(kVar.c)) {
                h.a aVar = this.aQ;
                if (aVar != null) {
                    aVar.b(false, 3, kVar.c);
                } else {
                    bw(false);
                }
            } else if (httpError.getError_code() == 2022110301) {
                Message0 message0 = new Message0("ddpay_fail_guide_other_payment_type");
                message0.put("prepay_id", this.aP.d);
                MessageCenter.getInstance().send(message0);
                PayResultInfo payResultInfo = new PayResultInfo();
                payResultInfo.setPayResult(3);
                payResultInfo.setPayResultCode(2022110301);
                payResultInfo.setPayResultString(httpError.getError_msg());
                G(l.m(payResultInfo));
            } else {
                this.f25743a.c(this, httpError.getError_code(), httpError.getError_msg(), bh(kVar.d));
            }
        }
        if (!kVar.d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075OY", "0");
            bp(httpError, kVar.e);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void D(Exception exc) {
        Logger.w("DDPay.PayEntryActivity", exc);
        if (!isFinishing()) {
            StandardDialog create = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).content(aX(R.string.wallet_common_err_network)).confirm(aX(R.string.wallet_common_retry)).cancel(aX(R.string.wallet_common_cancel)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.g

                /* renamed from: a  reason: collision with root package name */
                private final PayEntryActivity f25831a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25831a.H(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25831a = this;
                }
            }).onCancel(this.aW).setOnCloseBtnClickListener(this.aW).create();
            this.aR = create;
            create.show();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void F() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pb", "0");
        MessageDialogFragment a2 = MessageDialogFragment.a(2000L, aX(R.string.wallet_pay_pay_success_msg));
        a2.b(new MessageDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryActivity.2
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.loading.MessageDialogFragment.a
            public void a() {
                com.xunmeng.pinduoduo.walletapi.a.b bVar = new com.xunmeng.pinduoduo.walletapi.a.b();
                bVar.f25922a = 1;
                PayEntryActivity.this.G(bVar);
            }
        });
        aG(a2, "frag_tag_dialog");
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void G(com.xunmeng.pinduoduo.walletapi.a.b bVar) {
        if (this.aN) {
            com.xunmeng.pinduoduo.wallet.pay.internal.b.e(this, bVar);
            return;
        }
        new com.xunmeng.pinduoduo.wallet.pay.internal.a().a(this, this.aP.f25832a, this.aP.b, bVar);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(View view) {
        this.aQ.e(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(JSONObject jSONObject) {
        h.a aVar;
        Logger.logI("DDPay.PayEntryActivity", "[toUnfreezeAccount] onDismiss res: " + jSONObject, "0");
        if (jSONObject != null && jSONObject.optInt("close_type") == 1 && (aVar = this.aQ) != null) {
            aVar.a(true, 4);
        } else {
            bv(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        boolean z;
        boolean z2;
        Bundle n;
        Logger.logI("DDPay.PayEntryActivity", "[onActivityResult] requestCode: " + i, "0");
        if (i == 2) {
            bs();
            return;
        }
        PayResultInfo payResultInfo = null;
        String str2 = null;
        if (i == 3) {
            if (intent != null && (n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent)) != null) {
                String string = n.getString("bind_id");
                String string2 = n.getString("pay_token");
                z2 = n.getBoolean("external_card_bind_status", false);
                z = n.containsKey("pay_token");
                str = string;
                str2 = string2;
            } else {
                str = null;
                z = false;
                z2 = false;
            }
            if (z) {
                com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar = new com.xunmeng.pinduoduo.wallet.pay.internal.data.b();
                bVar.f25823a = str2;
                bVar.b = str;
                bVar.f = z2;
                bVar.g = this.aP.l();
                h.a aVar = this.aQ;
                if (aVar == null) {
                    bw(false);
                    return;
                } else {
                    aVar.d(bVar);
                    return;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PM", "0");
            bv(true);
        } else if (i == 4) {
            Logger.logI("DDPay.PayEntryActivity", "[onActivityResult] h5BindSuccess: " + this.aT, "0");
            if (!this.aT) {
                unRegisterEvent("onWalletH5AccountSetupComplete");
                bv(true);
            }
        } else if (i == 5) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PN", "0");
            Serializable i3 = com.xunmeng.pinduoduo.aop_defensor.j.i(getIntent(), "extra_pay_result");
            if (i3 instanceof PayResultInfo) {
                payResultInfo = (PayResultInfo) i3;
            }
            if (payResultInfo != null) {
                bf(payResultInfo);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PO", "0");
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_GUIDE_BIND_NO_PAY_RESULT).l();
            r(8);
        } else if (i == 6) {
            h.a aVar2 = this.aQ;
            if (aVar2 == null) {
                PayResultInfo payResultInfo2 = new PayResultInfo();
                payResultInfo2.setPayResult(3);
                G(l.m(payResultInfo2));
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Q2", "0");
            } else if (this.aV) {
                aVar2.e(false);
            } else {
                com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar2 = new com.xunmeng.pinduoduo.wallet.pay.internal.data.b();
                bVar2.f = true;
                this.aQ.d(bVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity, com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        int i = 1;
        this.Q.setProperty(7, 1);
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c0941);
        this.aP = new j();
        if (bundle != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LE", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "activity", PayEntryActivity.class.getCanonicalName());
            if (getIntent() != null) {
                bundle2 = com.xunmeng.pinduoduo.aop_defensor.j.n(getIntent());
            } else {
                bundle2 = null;
            }
            if (bundle2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bundle", bundle2.toString());
            }
            WalletMarmot.d(WalletMarmot.MarmotError.ACTIVITY_RECREATE).g(hashMap).l();
        }
        if (aY()) {
            com.xunmeng.pdd_av_foundation.a.a.c();
            return;
        }
        boolean z = false;
        registerEvent("onWalletSetupIdentityComplete");
        aZ();
        com.xunmeng.pinduoduo.wallet.pay.internal.a.d a2 = com.xunmeng.pinduoduo.wallet.pay.internal.b.b.c().a();
        a2.a(new TagFactory(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.b

            /* renamed from: a  reason: collision with root package name */
            private final PayEntryActivity f25829a;

            @Override // com.aimi.android.common.interfaces.TagFactory
            public Object requestTag() {
                return this.f25829a.requestTag();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25829a = this;
            }
        });
        j jVar = this.aP;
        jVar.getClass();
        a2.b(c.a(jVar));
        l lVar = new l(this.aP, a2);
        this.aQ = lVar;
        lVar.r(this);
        if (this.aN && this.aP.c != null) {
            this.aQ.c(this.aP.c);
        } else {
            h.a aVar = this.aQ;
            if (bundle == null) {
                z = true;
            }
            if (bundle != null) {
                i = 2;
            }
            aVar.a(z, i);
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LW", "0");
        super.onNewIntent(intent);
        bb(intent);
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void y(boolean z) {
        if (z) {
            bg();
        } else {
            aC();
        }
    }

    private boolean aY() {
        PayResultInfo payResultInfo;
        Intent intent = getIntent();
        if (intent == null) {
            return false;
        }
        Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_result");
        PayEntryExtraArgs payEntryExtraArgs = null;
        if (i instanceof PayResultInfo) {
            payResultInfo = (PayResultInfo) i;
        } else {
            payResultInfo = null;
        }
        if (payResultInfo == null) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075LX", "0");
        Serializable i2 = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_args");
        if (i2 instanceof PayEntryExtraArgs) {
            payEntryExtraArgs = (PayEntryExtraArgs) i2;
        }
        if (payEntryExtraArgs != null && payEntryExtraArgs.guideBindCard && payEntryExtraArgs.guideBindCardUrl != null) {
            bc(payEntryExtraArgs.guideBindCardUrl);
            return true;
        } else if (payEntryExtraArgs != null && payEntryExtraArgs.payEntryExtra3DsArgs != null && payEntryExtraArgs.payEntryExtra3DsArgs.foreignCardPay3DSCheck) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LY", "0");
            bd(payEntryExtraArgs.payEntryExtra3DsArgs.securityCode);
            return true;
        } else {
            bf(payResultInfo);
            return true;
        }
    }

    private void aZ() {
        Intent intent = getIntent();
        ba();
        if (intent != null) {
            this.aN = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_pay_req_from_landing_page", false);
            this.aO = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_pay_req_ddp_entry", false);
            if (this.aN) {
                this.aP.e = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_merchant_id");
                this.aP.d = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_prepay_id");
                Serializable i = com.xunmeng.pinduoduo.aop_defensor.j.i(intent, "extra_pay_req_pay_info");
                if (i instanceof PayInfoResult) {
                    this.aP.c = (PayInfoResult) i;
                }
                this.aP.f = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_pay_req_from_other_app", false);
                return;
            }
            com.xunmeng.pinduoduo.walletapi.a.a aVar = new com.xunmeng.pinduoduo.walletapi.a.a();
            aVar.e(com.xunmeng.pinduoduo.aop_defensor.j.n(intent));
            this.aP.d = aVar.f25921a;
            this.aP.e = aVar.b;
            this.aP.g = aVar.d;
            this.aP.f25832a = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_pay_req_app_pkg_name");
            this.aP.b = aVar.c;
            if (TextUtils.isEmpty(aVar.f25921a) || TextUtils.isEmpty(aVar.b)) {
                WalletMarmot.d(WalletMarmot.MarmotError.PAY_REQ_EMPTY).l();
            }
            try {
                this.aP.k(new JSONObject(aVar.d).optString("wallet_dis_language"));
                return;
            } catch (Exception e) {
                Logger.logI("DDPay.PayEntryActivity", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mm", "0");
    }

    private void ba() {
        Map<String, String> map;
        Intent intent = getIntent();
        if (intent != null && (map = (Map) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_REFERER)) != null) {
            this.af = map;
        }
    }

    private void bd(final String str) {
        com.xunmeng.pinduoduo.wallet.common.widget.k.d(this, aX(R.string.wallet_pay_3ds_toast));
        q.b("DDPay.PayEntryActivity#go3DSCheck", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.d

            /* renamed from: a  reason: collision with root package name */
            private final PayEntryActivity f25830a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25830a.ar(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25830a = this;
                this.b = str;
            }
        }, 1500L);
    }

    private void bf(PayResultInfo payResultInfo) {
        E();
        h.a aVar = this.aQ;
        if (aVar != null) {
            aVar.f(payResultInfo);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nc", "0");
        G(l.m(payResultInfo));
    }

    private void bg() {
        if (com.xunmeng.pinduoduo.wallet.pay.internal.ui.j.d()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Nz", "0");
            com.xunmeng.pinduoduo.wallet.pay.internal.ui.j.h(this, true, null);
            return;
        }
        aG(PayingDialogFragment.b(this.aP.i), WalletBaseFragment.FRAGMENT_TAG_LOADING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bo() {
        if (!isFinishing()) {
            StandardDialog create = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this).content(aX(R.string.wallet_pay_popup_failed)).confirm(aX(R.string.wallet_common_err_known)).setOnCloseBtnClickListener(this.aW).onConfirm(this.aW).create();
            this.aR = create;
            create.show();
        }
    }

    private void bu() {
        String pageUrl;
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b);
        if (u > 0) {
            for (int i = u - 1; i >= 0; i--) {
                PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i);
                if (pageStack != null && (pageUrl = pageStack.getPageUrl()) != null && pageUrl.contains(p.j())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075QA", "0");
                    Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                    message0.put("page_hash", Integer.valueOf(pageStack.page_hash));
                    MessageCenter.getInstance().send(message0);
                    return;
                }
            }
        }
    }

    public void E() {
        aF();
        Dialog dialog = this.aR;
        if (dialog != null && dialog.isShowing()) {
            this.aR.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public void aF() {
        super.aF();
        com.xunmeng.pinduoduo.wallet.pay.internal.ui.j.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(String str) {
        this.aU = StringUtil.get32UUID();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "prepay_id", this.aP.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "seq_id", this.aU);
        String c = com.xunmeng.pinduoduo.wallet.common.util.m.c("/sub_3ds.html", hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cvv", str);
            jSONObject.put("extra", jSONObject2);
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QO", "0");
        }
        registerEvent("sub3dsFailedFromH5");
        RouterService.getInstance().builder(this, c).s(jSONObject).w(6).r();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!isFinishing()) {
            HttpCall.cancel(this.O);
        }
        bv(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("onWalletSetupIdentityComplete", "onWalletH5AccountSetupComplete", "sub3dsFailedFromH5");
        h.a aVar = this.aQ;
        if (aVar != null) {
            aVar.q(false);
        }
        com.xunmeng.pdd_av_foundation.a.a.d();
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

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity
    protected void r(int i) {
        E();
        h.a aVar = this.aQ;
        if (aVar != null) {
            aVar.a(false, i);
        } else {
            bw(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.b
    public void z() {
        if (isFinishing()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075NM", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075NN", "0");
        Uri.Builder buildUpon = r.a(com.xunmeng.pinduoduo.wallet.common.util.a.b()).buildUpon();
        buildUpon.appendQueryParameter("show_type", "1");
        com.xunmeng.pinduoduo.popup.j.w().c("wallet_lego_identity_verify").b(buildUpon.toString()).o(com.pushsdk.a.e).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.e
            private final PayEntryActivity b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                this.b.K(jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).l().A(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(boolean z, boolean z2, int i, int i2, JsonElement jsonElement) {
        bi(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.BasePayActivity, com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public boolean ax() {
        return false;
    }
}
