package com.xunmeng.pinduoduo.wallet.common.card;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService;
import com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BioAuthAftercareService;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.card.r;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.foreign.entity.ForeignBindResult;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r implements o.d {
    public static int s;
    private CardBiz.d I;
    public o.e h;
    public final o.c i;
    public CardEntity j;
    public com.xunmeng.pinduoduo.wallet.common.card.entity.d k;
    public String l;
    public CardBiz.b m;
    public final aa n;
    public final com.xunmeng.pinduoduo.wallet.common.fastbind.d o;
    public o.a p;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.card.r$10  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass10 implements CardBiz.d {
        AnonymousClass10() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public void a(Bundle bundle) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EZ", "0");
            if (r.this.n.q) {
                r.this.n.s = null;
                r.this.y(true);
            } else if (r.this.n.x != null && !TextUtils.isEmpty(r.this.n.x.payToken)) {
                r.this.n.s = r.this.n.x.payToken;
                r.this.y(true);
            } else {
                r.this.h.z(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.w
                    private final r.AnonymousClass10 b;

                    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b
                    public void a(Object obj) {
                        this.b.d((String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public boolean b(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
            int i2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fz", "0");
            if (i == 3) {
                r.this.h.aR();
                return false;
            }
            o.e eVar2 = r.this.h;
            if (i == 1) {
                i2 = R.string.wallet_common_verify_sms_success;
            } else {
                i2 = R.string.wallet_common_addcard_suc;
            }
            eVar2.C(ImString.get(i2));
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(String str) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Gs", "0");
            if (r.this.n.x != null && r.this.n.x.needReopenFingerprint) {
                r.this.n.x.needReopenFingerprint = false;
                if ((r.this.h instanceof FragmentActivity) && !TextUtils.isEmpty(str)) {
                    r.this.t(str);
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hd", "0");
                r.this.n.s = str;
                r.this.y(true);
                return;
            }
            r.this.n.s = str;
            r.this.y(true);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
        public boolean a(j.b bVar, aa aaVar) {
            return com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.c.a(this, bVar, aaVar);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.card.r$12  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass12 implements CardBiz.d {
        AnonymousClass12() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public void a(Bundle bundle) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EX", "0");
            r.this.y(false);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public boolean b(final com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EY", "0");
            if (i == 3) {
                r.this.h.aR();
                return false;
            }
            Runnable runnable = new Runnable(this, eVar) { // from class: com.xunmeng.pinduoduo.wallet.common.card.x

                /* renamed from: a  reason: collision with root package name */
                private final r.AnonymousClass12 f25523a;
                private final com.xunmeng.pinduoduo.wallet.common.card.entity.e b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25523a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25523a = this;
                    this.b = eVar;
                }
            };
            if (i == 1) {
                r.this.h.D(ImString.get(R.string.wallet_common_verify_sms_success), runnable);
            } else {
                runnable.run();
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
            if (r.this.h != null) {
                r.this.h.t(eVar, new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.y
                    private final r.AnonymousClass12 b;

                    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b
                    public void a(Object obj) {
                        this.b.e((JSONObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(JSONObject jSONObject) {
            r.this.z(jSONObject, true);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
        public boolean a(j.b bVar, aa aaVar) {
            return com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.c.a(this, bVar, aaVar);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.card.r$13  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass13 implements CardBiz.d {
        AnonymousClass13() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public void a(Bundle bundle) {
            Bundle bundle2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EU", "0");
            Bundle bundle3 = r.this.n.w;
            if (bundle3 != null) {
                bundle2 = (Bundle) bundle3.getParcelable("EXTRA_JSON_BUNDLE_KEY");
            } else {
                bundle2 = null;
            }
            if (bundle2 != null) {
                r.this.h.v(bundle2, bundle, r.this.o);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075EV", "0");
            r.this.h.B();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
        public boolean a(j.b bVar, aa aaVar) {
            if (!new com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.a().a(bVar, aaVar)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075ET", "0");
                r.this.h.B();
                return false;
            }
            return true;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public boolean b(final com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EW", "0");
            if (r.this.n.u) {
                r.this.h.t(eVar, new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b(this, eVar) { // from class: com.xunmeng.pinduoduo.wallet.common.card.z
                    private final r.AnonymousClass13 b;
                    private final com.xunmeng.pinduoduo.wallet.common.card.entity.e c;

                    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b
                    public void a(Object obj) {
                        this.b.d(this.c, (JSONObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = eVar;
                    }
                });
            } else {
                r.this.n.H(eVar.payToken, eVar.bindId, JSONFormatUtils.toJson(eVar));
                r.this.h.aR();
            }
            return r.this.n.u;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, JSONObject jSONObject) {
            if (jSONObject != null) {
                r.this.n.H(jSONObject.optString("pay_token"), eVar.bindId, jSONObject.toString());
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075F1", "0");
            }
            r.this.z(jSONObject, true);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.card.r$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 implements CardBiz.d {
        boolean c = false;

        AnonymousClass3() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public void a(Bundle bundle) {
            String str;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EC", "0");
            Bundle bundle2 = r.this.n.w;
            boolean z = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075EF\u0005\u0007%s", "0", bundle2);
            final JSONObject jSONObject = null;
            if (bundle2 != null) {
                str = bundle2.getString("mobile");
            } else {
                str = null;
            }
            this.c = (bundle2 == null || com.xunmeng.pinduoduo.basekit.commonutil.b.a(bundle2.getString("need_set_pswd")) != 1) ? false : false;
            com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar = (com.xunmeng.pinduoduo.wallet.common.card.entity.b) JSONFormatUtils.fromJson(r.this.n.d, com.xunmeng.pinduoduo.wallet.common.card.entity.b.class);
            if (bundle2 != null) {
                try {
                    String string = bundle2.getString("resend_body");
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    }
                } catch (Exception e) {
                    Logger.e("DDPay.CardPresenter", e);
                }
            }
            r.this.k.d = str;
            r.this.u(new CardBiz.b(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.common.card.u
                private final r.AnonymousClass3 b;
                private final JSONObject c;

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.b
                public void a(String str2) {
                    this.b.f(this.c, str2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = jSONObject;
                }
            });
            r.this.p.b(bVar);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
        public boolean b(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
            int i2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fb", "0");
            if (this.c) {
                r.this.h.t(eVar, new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.v
                    private final r.AnonymousClass3 b;

                    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b
                    public void a(Object obj) {
                        this.b.e((JSONObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } else {
                o.e eVar2 = r.this.h;
                if (i == 1) {
                    i2 = R.string.wallet_common_verify_sms_success;
                } else {
                    i2 = R.string.wallet_common_addcard_suc;
                }
                eVar2.C(ImString.get(i2));
            }
            return this.c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(JSONObject jSONObject) {
            r.this.z(jSONObject, true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(JSONObject jSONObject, String str) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ff", "0");
            r.this.i.c(r.this.h.A(), jSONObject, r.this.p);
            if (r.this.h instanceof Activity) {
                com.xunmeng.pinduoduo.wallet.common.util.n.f((Activity) r.this.h, 8);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
        public boolean a(j.b bVar, aa aaVar) {
            return com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.c.a(this, bVar, aaVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(Object obj, CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JI", "0");
        this.i.b(obj, cardEntity, dVar, this.n.b, this.n.g, this.n.z(), this.n.C(), str, this.p);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void c(Object obj) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075G4\u0005\u0007%s", "0", this.n);
        o.e eVar = this.h;
        if (eVar != null) {
            eVar.y();
        }
        Q();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void d(Object obj, String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GK\u0005\u0007%s", "0", this.n);
        this.h.aC();
        this.i.e(obj, this.l, str, str2, this.n.z(), new o.b() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.5
            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ev", "0");
                if (eVar != null) {
                    r.this.D(eVar, 1);
                } else {
                    d(0, null, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void d(int i, HttpError httpError, Action action) {
                if (r.this.h == null) {
                    return;
                }
                Logger.logI("DDPay.CardPresenter", "onSignError code " + i, "0");
                r.this.h.aF();
                r.this.h.w(i, httpError, action, 1);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void f() {
                p.a(this);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    public void q(boolean z) {
        this.h = null;
    }

    public void y(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GL\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), this.n.s);
        o.e eVar = this.h;
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075GM", "0");
        } else {
            eVar.u(new CardBiz.c().g(z ? 1 : 0).e(this.n.s).f(a().g).h(new CardBiz.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.6
                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.a
                public void a(String str, int i) {
                    r rVar = r.this;
                    rVar.x(rVar.F(), str);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.a
                public void b(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar2) {
                    if (!TextUtils.isEmpty(eVar2.bindId)) {
                        r.this.D(eVar2, 2);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.a
                public void c(ForeignBindResult foreignBindResult) {
                    r.this.D(foreignBindResult, 3);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.a
                public void d(CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar) {
                    r.this.j = cardEntity;
                    r.this.k = dVar;
                    if (r.this.n.n) {
                        r rVar = r.this;
                        rVar.v(rVar.h.A(), cardEntity, dVar);
                        return;
                    }
                    r rVar2 = r.this;
                    rVar2.w(rVar2.h.A(), cardEntity, dVar.d, dVar.f);
                }
            }));
        }
    }

    public static boolean E(int i) {
        int i2 = s;
        if (i2 == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075J9", "0");
            i2 = (int) ScreenUtil.getScreenHeight();
        }
        Logger.logI("DDPay.CardPresenter", "screen height: " + i2, "0");
        if (ScreenUtil.px2dip(i2) < i) {
            return true;
        }
        return false;
    }

    private CardBiz.d K() {
        return new CardBiz.d() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.1
            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
            public void a(Bundle bundle) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wallet context", r.this.n.toString());
                WalletMarmot.d(WalletMarmot.MarmotError.CARD_BIZ_EXEC_FAILED).g(hashMap).l();
                r.this.h.B();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.b
            public boolean a(j.b bVar, aa aaVar) {
                return com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.c.a(this, bVar, aaVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.d
            public boolean b(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
                return false;
            }
        };
    }

    private CardBiz.d L() {
        return new AnonymousClass10();
    }

    private CardBiz.d M() {
        return new AnonymousClass12();
    }

    private CardBiz.d N() {
        return new AnonymousClass13();
    }

    private CardBiz.d O() {
        return new AnonymousClass3();
    }

    private void Q() {
        CardBiz.b bVar = this.m;
        if (bVar != null) {
            bVar.a(null);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Er", "0");
        }
    }

    private void R(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hr", "0");
        if (this.h == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hs", "0");
            return;
        }
        MessageCenter.getInstance().send(new Message0("onWalletPayPasswordSetCompleted"));
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("set_password", "1");
        } catch (JSONException e) {
            Logger.e("DDPay.CardPresenter", e);
        }
        AMNotification.get().broadcast("onWalletPayPasswordSetCompleted", jSONObject2);
        this.h.C(ImString.get(R.string.wallet_common_account_set_password_success));
    }

    public void B() {
        new WalletFaceIdentifyDialog.b().a((BankCardActivity) this.h).c("ddp_bind_card_risk").b(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.9
            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str, boolean z) {
                Logger.logW("DDPay.CardPresenter", com.xunmeng.pinduoduo.aop_defensor.h.h("face anti spoofing fail, code %d , error %s", Integer.valueOf(i), str), "0");
                if (r.this.h != null) {
                    r.this.h.x("bind_card_sms_countdown_stop", Boolean.TRUE);
                }
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str) {
                if (i != 0) {
                    Logger.logW("DDPay.CardPresenter", com.xunmeng.pinduoduo.aop_defensor.h.h("code is not 0 ,code is %d", Integer.valueOf(i)), "0");
                } else if (TextUtils.isEmpty(str)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Eq", "0");
                } else {
                    BankCardActivity bankCardActivity = (BankCardActivity) r.this.h;
                    if (bankCardActivity != null) {
                        ActivityToastUtil.showActivityToast(bankCardActivity, (int) R.string.wallet_common_face_identify_confirm_success_toast);
                    }
                    if (r.this.m != null) {
                        r.this.m.a(str);
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00075Er", "0");
                    }
                }
            }
        }).g(new WalletFaceIdentifyDialog.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.8
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void c() {
                if (r.this.h != null) {
                    r.this.h.x("bind_card_sms_countdown_stop", Boolean.TRUE);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog.a
            public void b() {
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

    public void C(com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar) {
        String str;
        com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar = this.k;
        if (dVar != null) {
            str = dVar.d;
        } else {
            str = null;
        }
        String str2 = str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075I2\u0005\u0007%S\u0005\u0007%s", "0", this.k, str2);
        this.h.q(str2, this.j.cardId, this.j.bankName, bVar, this.j);
    }

    public void D(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, int i) {
        if (this.h == null) {
            return;
        }
        boolean z = true;
        boolean z2 = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075I9\u0005\u0007%s", "0", eVar);
        this.h.aF();
        Intent intent = this.n.j;
        if (intent != null) {
            intent.putExtra("BINDID_CB_KEY", eVar.bindId);
            intent.putExtra("PAYTOKEN_CB_KEY", eVar.payToken);
            if (i == 3) {
                intent.putExtra("external_card_bind_status", true);
            }
        }
        Intent intent2 = this.n.i;
        if (intent2 != null) {
            intent2.putExtra("BINDID_CB_KEY", eVar.bindId);
            intent2.putExtra("PAYTOKEN_CB_KEY", eVar.payToken);
            if (this.n.k == 1) {
                intent2.putExtra("USE_BALANCE", this.n.m);
                intent2.putExtra("card_bind_source", this.n.k);
            }
            if (i == 3) {
                intent2.putExtra("external_card_bind_status", true);
            }
        }
        aa a2 = a();
        if (i != 2) {
            z = false;
        }
        a2.o = z;
        if (this.I != null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Iy", "0");
            z2 = this.I.b(eVar, i);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Iz", "0");
        }
        AMNotification.get().broadcast("onWalletBankCardBindSuccess", com.pushsdk.a.d);
        Message0 message0 = new Message0("onWalletBankCardBindSuccess");
        message0.put("need_set_pwd", Boolean.valueOf(z2));
        MessageCenter.getInstance().send(message0);
    }

    public Object F() {
        o.e eVar = this.h;
        if (eVar != null) {
            return eVar.A();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(Object obj, CardEntity cardEntity, String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Je", "0");
        this.i.d(obj, this.n.s, cardEntity, str, str2, this.n.g, this.n.b, this.n.z(), this.n.C(), str3, this.p);
        o.e eVar = this.h;
        if (eVar instanceof Activity) {
            com.xunmeng.pinduoduo.wallet.common.util.n.f((Activity) eVar, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void b(Intent intent, Bundle bundle) {
        if (intent == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075E6", "0");
        } else if (this.h == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075EB", "0");
        } else {
            CardBiz.d P = P(intent);
            this.I = P;
            P.a(bundle);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void e(List<Object> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075HA", "0");
        o.e eVar = this.h;
        if (eVar != null) {
            eVar.aF();
        }
        HttpCall.cancel(list);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void f(JSONObject jSONObject) {
        if (this.h == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075IG\u0005\u0007%s", "0", jSONObject);
        if (jSONObject != null) {
            String optString = jSONObject.optString("bind_id");
            String optString2 = jSONObject.optString("pay_token");
            Intent intent = this.n.j;
            if (intent != null) {
                intent.putExtra("BINDID_CB_KEY", optString);
                intent.putExtra("PAYTOKEN_CB_KEY", optString2);
                intent.putExtra("key_set_pwd_result", jSONObject.toString());
            }
            Intent intent2 = this.n.i;
            if (intent2 != null) {
                intent2.putExtra("BINDID_CB_KEY", optString);
                intent2.putExtra("PAYTOKEN_CB_KEY", optString2);
                intent2.putExtra("key_set_pwd_result", jSONObject.toString());
                if (this.n.k == 1) {
                    intent2.putExtra("USE_BALANCE", this.n.m);
                    intent2.putExtra("card_bind_source", this.n.k);
                }
            }
        }
        this.h.aR();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d
    public void g(int i) {
        Logger.logI("DDPay.CardPresenter", "[completeWithAction] " + i, "0");
        Intent intent = this.n.j;
        if (intent != null) {
            intent.putExtra("extra_key_complete_action", i);
        }
        this.h.aR();
    }

    public void t(String str) {
        com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b bVar = new com.xunmeng.pinduoduo.wallet.common.auth.status.bean.b();
        bVar.f25448a = String.valueOf(this.n.b);
        bVar.b = this.n.g;
        new BioAuthAftercareService((FragmentActivity) this.h, new BaseBioAuthBizService.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.11
            @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
            public void a(int i, String str2) {
                r.this.n.s = str2;
                r.this.y(true);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.auth.status.v2.BaseBioAuthBizService.a
            public void b(FragmentActivity fragmentActivity, boolean z, String str2) {
            }
        }, bVar).authFingerprintForReopen(str);
    }

    public void v(final Object obj, final CardEntity cardEntity, final com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar) {
        o.e eVar = this.h;
        if (eVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075FT", "0");
            return;
        }
        eVar.y();
        u(new CardBiz.b(this, obj, cardEntity, dVar) { // from class: com.xunmeng.pinduoduo.wallet.common.card.s
            private final r b;
            private final Object c;
            private final CardEntity d;
            private final com.xunmeng.pinduoduo.wallet.common.card.entity.d e;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.b
            public void a(String str) {
                this.b.H(this.c, this.d, this.e, str);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = obj;
                this.d = cardEntity;
                this.e = dVar;
            }
        });
        Q();
    }

    public void w(final Object obj, final CardEntity cardEntity, final String str, final String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075FU", "0");
        o.e eVar = this.h;
        if (eVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075FV", "0");
            return;
        }
        eVar.y();
        u(new CardBiz.b(this, obj, cardEntity, str, str2) { // from class: com.xunmeng.pinduoduo.wallet.common.card.t
            private final r b;
            private final Object c;
            private final CardEntity d;
            private final String e;
            private final String f;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz.b
            public void a(String str3) {
                this.b.G(this.c, this.d, this.e, this.f, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = obj;
                this.d = cardEntity;
                this.e = str;
                this.f = str2;
            }
        });
        Q();
    }

    public void x(Object obj, String str) {
        this.i.g(obj, str, new o.b() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.4
            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void d(int i, HttpError httpError, Action action) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075EI\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ez", "0");
                if (eVar != null) {
                    r.this.D(eVar, 2);
                } else {
                    d(0, null, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
            public void f() {
                p.a(this);
            }
        });
    }

    public void z(JSONObject jSONObject, boolean z) {
        if (this.h == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075GV\u0005\u0007%s", "0", jSONObject);
        Intent intent = this.n.j;
        if (intent != null && jSONObject != null) {
            intent.putExtra("PAYTOKEN_CB_KEY", jSONObject.optString("pay_token"));
            intent.putExtra("key_set_pwd_result", jSONObject.toString());
        }
        Intent intent2 = this.n.i;
        if (intent2 != null && jSONObject != null) {
            intent2.putExtra("PAYTOKEN_CB_KEY", jSONObject.optString("pay_token"));
            intent2.putExtra("key_set_pwd_result", jSONObject.toString());
        }
        if (z) {
            R(jSONObject);
        } else {
            this.h.aR();
        }
    }

    public r() {
        o.c a2 = com.xunmeng.pinduoduo.wallet.common.d.a.a();
        this.i = a2;
        this.j = new CardEntity();
        this.k = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
        aa aaVar = new aa();
        this.n = aaVar;
        this.o = new com.xunmeng.pinduoduo.wallet.common.fastbind.d() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.2

            /* renamed from: a  reason: collision with root package name */
            com.xunmeng.pinduoduo.wallet.common.card.entity.e f25504a;

            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void b(String str, int i) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075E5\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i));
                if (r.this.h == null) {
                    return;
                }
                com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar = this.f25504a;
                if (eVar != null && TextUtils.equals(eVar.bizId, str)) {
                    r.this.n.H(this.f25504a.payToken, this.f25504a.bindId, null);
                    r.this.h.aR();
                    return;
                }
                r.this.h.B();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                this.f25504a = eVar;
                r.this.D(eVar, 2);
            }
        };
        this.p = new o.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.r.7
            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.a
            public void b(com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar) {
                if (r.this.h == null) {
                    return;
                }
                r.this.h.aF();
                String str = com.pushsdk.a.d;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Es", "0");
                if (bVar != null) {
                    r rVar = r.this;
                    String str2 = bVar.f25486a;
                    rVar.l = str2;
                    if (!TextUtils.isEmpty(str2)) {
                        r.this.C(bVar);
                        return;
                    }
                }
                r.this.h.aS(ImString.getString((int) R.string.wallet_common_error_unknown));
                HashMap hashMap = new HashMap();
                if (bVar != null) {
                    str = bVar.f25486a;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "signReq", str);
                hashMap.putAll(r.this.n.I());
                ITracker.error().e(30085).d(20005).f(WalletMarmot.b(20005)).g(hashMap).l();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.a
            public void c(int i, HttpError httpError, Action action) {
                if (r.this.h == null) {
                    return;
                }
                Logger.logI("DDPay.CardPresenter", "onBindError " + i, "0");
                r.this.h.aF();
                if (httpError != null && httpError.getError_code() == 2000367) {
                    r.this.B();
                } else {
                    r.this.h.w(i, httpError, action, 0);
                }
            }
        };
        a2.a(aaVar);
    }

    private CardBiz.d J(String str) {
        if (!TextUtils.isEmpty(str)) {
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case -2057962847:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "FAST_BIND_SET_PWD")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1580623821:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "BIND_CARD_SET_PWD")) {
                        c = 1;
                        break;
                    }
                    break;
                case -546633613:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "VERIFY_SMS")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1885613522:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "BIND_CARD")) {
                        c = 0;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c == 3) {
                            return N();
                        }
                    } else {
                        return O();
                    }
                } else {
                    return M();
                }
            } else {
                return L();
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075EG\u0005\u0007%s", "0", this.n);
        return K();
    }

    private CardBiz.d P(Intent intent) {
        Bundle n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
        if (n != null) {
            j.b n2 = j.b.n(n);
            String str = n2.f25493a;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fg\u0005\u0007%s\u0005\u0007%s", "0", str, n2);
            CardBiz.d J = J(str);
            J.a(n2, this.n);
            return J;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Fa", "0");
        return K();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    /* renamed from: A */
    public void r(o.e eVar) {
        this.h = eVar;
    }

    public void u(CardBiz.b bVar) {
        this.m = bVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.d, com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a
    public aa a() {
        return this.n;
    }
}
